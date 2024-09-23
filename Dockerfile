
FROM openjdk:17
WORKDIR /app
COPY binance/build/libs/binance-0.0.1-SNAPSHOT.jar /app/binance-0.0.1-SNAPSHOT.jar
CMD ["java", "-jar", "binance-0.0.1-SNAPSHOT.jar"]