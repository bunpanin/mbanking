package com.panin.mobile_banking.feature.auth;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.panin.mobile_banking.domain.EmailVerification;
import com.panin.mobile_banking.domain.Role;
import com.panin.mobile_banking.domain.User;
import com.panin.mobile_banking.feature.auth.dto.JwtResponse;
import com.panin.mobile_banking.feature.auth.dto.LoginRequest;
import com.panin.mobile_banking.feature.auth.dto.RefreshTokenRequest;
import com.panin.mobile_banking.feature.auth.dto.RegisterRequest;
import com.panin.mobile_banking.feature.auth.dto.VerifyRequest;
import com.panin.mobile_banking.feature.user.UserRespository;
import com.panin.mobile_banking.mapper.UserMapper;
import com.panin.mobile_banking.util.RandomUtil;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService{

    private final UserRespository userRespository;
    private final UserMapper userMapper;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    private final JavaMailSender javaMailSender;
    private final EmailVeriftcationRepository emailVeriftcationRepository;

    @Value("${spring.mail.username}")
    private String myAccount;

    private final String TOKEN_TYPE= "Bearer";

    private final DaoAuthenticationProvider daoAuthenticationProvider;
    private final JwtAuthenticationProvider jwtAuthenticationProvider;
    private final JwtEncoder jwtEncoder;

    private JwtEncoder jwtEncoderRefreshToken;

    @Autowired
    @Qualifier("jwtEncoderRefreshToken")
    public void setJwtEncoderRefreshToken(JwtEncoder jwtEncoderRefreshToken){
        this.jwtEncoderRefreshToken = jwtEncoderRefreshToken;
    }


    @Override
    public void register(RegisterRequest registerRequest) throws MessagingException {
        if(userRespository.isNationalIdCardExisted(registerRequest.nationalCardId())){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "National Card ID already exists !"
            );
        }

        if(userRespository.existsByPhoneNumber(registerRequest.phoneNumber())){
            throw new ResponseStatusException( 
                HttpStatus.CONFLICT,
                "Phone Number already exists!"
            );
        }

        if(userRespository.existsByEmail(registerRequest.email())){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already exists!"
            );
        }

        if(!registerRequest.password().equals(registerRequest.comfirmedPassword())){
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Password do not match!"
            );
        }

        User user = userMapper.fromRegiserRequest(registerRequest);
        user.setUuid(UUID.randomUUID().toString());
        user.setIsAccountNonExpired(true);
        user.setIsAccountNonLocked(true);
        user.setIsCredentialsNonExpired(true);

        user.setIsVerified(false);
        user.setIsBlocked(false);
        user.setIsDeleted(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setProfileImage("user-avartar.jpg");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // Add Role
        List<Role> roles = new ArrayList<>();
        roles.add(roleRepository.findById(1).get());
        // roles.add(roleRepository.findById(5).orElseThrow()); 
        user.setRoles(roles);
        user = userRespository.save(user);

        // Send email for verification
        EmailVerification emailVerification = new EmailVerification();
        emailVerification.setVerificationCode(RandomUtil.random6Digits());
        emailVerification.setExpiryTime(LocalTime.now().plusMinutes(1));
        emailVerification.setUser(user);

        emailVeriftcationRepository.save(emailVerification);

        // Step 2. Prepare to sent mail
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
        helper.setSubject("Email Verification - MBankning");
        helper.setTo(user.getEmail());
        helper.setFrom(myAccount);
        helper.setText(emailVerification.getVerificationCode());

        javaMailSender.send(mimeMessage);
    }

    @Override
    public void verify(VerifyRequest verifyRequest) {
        // find email in entity User
        User user = userRespository
            .findByEmail(verifyRequest.email())
            .orElseThrow(()-> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found !"
                )
            );
        // find user or email in entity emailVerification
        EmailVerification emailVerification = emailVeriftcationRepository
            .findByUser(user)
            .orElseThrow(
                ()-> new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Verification failed !"
                )
            );
        
        if(!emailVerification.getVerificationCode().equals(verifyRequest.verificationCode())){
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Verification failed"
            );
        }

        if(emailVerification.getExpiryTime().isBefore(LocalTime.now())){
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Verification faild !"
            );
        }

        user.setIsVerified(true);
        user.setIsDeleted(false);
        userRespository.save(user);

        emailVeriftcationRepository.delete(emailVerification);
    }

    @Override
    public JwtResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {

        log.info("Hello");

        Authentication auth = new BearerTokenAuthenticationToken(refreshTokenRequest.token());

        auth = jwtAuthenticationProvider.authenticate(auth);

        log.info("Authorities: {}", auth.getAuthorities());

        Instant now = Instant.now();

        // Create access token claims set
        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
            .id(auth.getName())
            .issuedAt(now)
            .issuer("web")
            .audience(List.of("nextjs","reactjs"))
            .subject("Access Token")
            .expiresAt(now.plus(1, ChronoUnit.MINUTES))
            .build();

        JwtEncoderParameters jwtEncoderParameters = JwtEncoderParameters.from(jwtClaimsSet);
        Jwt jwt = jwtEncoder.encode(jwtEncoderParameters);

        String accessToken = jwt.getTokenValue();
        String refreshToken = refreshTokenRequest.token();

        return JwtResponse.builder()
            .tokenType(TOKEN_TYPE)
            .accessToken(accessToken)
            .refreshToken(refreshToken)
            .build();
    }

    @Override
    public JwtResponse login(LoginRequest loginRequest) {
        // Authentication auth = new UsernamePasswordAuthenticationToken(
        //     loginRequest.email(), 
        //     loginRequest.password()
        // );
        Authentication auth = new UsernamePasswordAuthenticationToken(
                loginRequest.email(),
                loginRequest.password()
        );

        auth = daoAuthenticationProvider.authenticate(auth);

         // Prepare SCOPE
        log.info("Authorities: {}", auth.getAuthorities());
        // ADMIN MANAGER USER
        String scope = auth.getAuthorities()
            .stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.joining(" "));
        log.info("SCOPE: {}", scope);

        Instant now = Instant.now();

        // Create access token claims set
        // JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
        //     .id(auth.getName())
        //     .issuedAt(now)
        //     .issuer("web")
        //     .audience(List.of("nextjs","reactjs"))
        //     .subject("Access Token")
        //     .expiresAt(now.plus(1, ChronoUnit.MINUTES))
        //     .claim("scope", scope)
        //     .build();
           JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                .id(auth.getName())
                .issuedAt(now)
                .issuer("web")
                .audience(List.of("nextjs", "reactjs"))
                .subject("Access Token")
                .expiresAt(now.plus(1, ChronoUnit.MINUTES))
                .claim("scope", scope)
                .build();

        // Create refresh token claims set
        // Use for renew token
         JwtClaimsSet jwtClaimsSetRefreshToken = JwtClaimsSet.builder()
                .id(auth.getName())
                .issuedAt(now)
                .issuer("web")
                .audience(List.of("nextjs", "reactjs"))
                .subject("Refresh Token")
                .expiresAt(now.plus(7, ChronoUnit.DAYS))
                .build();
        // JwtClaimsSet jwtClaimsSetRefreshToken = JwtClaimsSet.builder()
        //     .id(auth.getName())
        //     .issuedAt(now)
        //     .issuer("web")
        //     .audience(List.of("nextjs", "reactjs"))
        //     .subject("Refresh Token")
        //     .expiresAt(now.plus(7, ChronoUnit.DAYS))
        //     .build();

            JwtEncoderParameters jwtEncoderParameters = JwtEncoderParameters.from(jwtClaimsSet);
        Jwt jwt = jwtEncoder.encode(jwtEncoderParameters);

        JwtEncoderParameters jwtEncoderParametersRefreshToken = JwtEncoderParameters.from(jwtClaimsSetRefreshToken);
        Jwt jwtRefreshToken = jwtEncoderRefreshToken.encode(jwtEncoderParametersRefreshToken);

        String accessToken = jwt.getTokenValue();
        String refreshToken = jwtRefreshToken.getTokenValue();

        return JwtResponse.builder()
                .tokenType(TOKEN_TYPE)
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();

        // JwtEncoderParameters jwtEncoderParameters = JwtEncoderParameters.from(jwtClaimsSet);
        // Jwt jwt = jwtEncoder.encode(jwtEncoderParameters);

        // JwtEncoderParameters jwtEncoderParametersRefreshToken = JwtEncoderParameters.from(jwtClaimsSetRefreshToken);
        // Jwt jwtRefreshToken = jwtEncoderRefreshToken.encode(jwtEncoderParametersRefreshToken);

        // String accessToken = jwt.getTokenValue();
        // String refreshToken = jwtRefreshToken.getTokenValue();

        // return JwtResponse.builder()
        //     .tokenType(TOKEN_TYPE)
        //     .accessToken(accessToken)
        //     .refreshToken(refreshToken)
        //     .build();
    }
    
}
