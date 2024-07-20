
FROM openjdk:17
WORKDIR /app
COPY ./build/libs/BinanceApi-0.0.1-SNAPSHOT.jar /app/BinanceApi-0.0.1-SNAPSHOT.jar
CMD ["java", "-jar", "BinanceApi-0.0.1-SNAPSHOT.jar"]