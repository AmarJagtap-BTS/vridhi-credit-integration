FROM java/jre11:1.0
ENV TZ="Asia/Kolkata"
COPY vridhi-credit-integration.jar /vridhi-credit-integration.jar
CMD ["java", "-jar", "-noverify", "/vridhi-credit-integration.jar"]
EXPOSE 8080
