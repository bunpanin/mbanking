# PHASE 1 download and install jdk
FROM ghcr.io/graalvm/jdk-community:25
# Create folder
WORKDIR app
ADD ./build/libs/mobile-banking-1.0.jar /app/
# run
ENTRYPOINT ["java", "-jar" , "/app/mobile-banking-1.0.jar"]
EXPOSE 8080