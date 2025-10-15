package com.example.base;

import io.restassured.RestAssured;
//import io.restassured.RestAssured.*;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;



//import org.testng.annotations.*;

import com.example.utils.ConfigReader;

import helpers.AuthValidator;
import helpers.LicenseValidator;

public class BaseTest {
    public static String timestamp;
    public static String requestId;
    public static String environment = ConfigReader.get("Environment");
    public static void setup() {
        timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date());
        requestId=UUID.randomUUID().toString();

    }
    static {
        
        LicenseValidator.validateExpiry();
        AuthValidator.validateAuth();
        try {
            if(environment.equalsIgnoreCase("TESTING"))
                RestAssured.baseURI = ConfigReader.get("baseURI");
            else
            //RestAssured.baseURI = "https://host.docker.internal";
            RestAssured.baseURI = "https://ipnservices.clouduat.emiratesnbd.com";
   
        //System.out.println("Base URI: " + RestAssured.baseURI);
            RestAssured.config = RestAssuredConfig.config().sslConfig(
                new SSLConfig()
                    .with().keyStore("certs/client-cert.p12", "changeit")     // client key+cert
                    .and().trustStore("certs/truststore.jks", "changeit")     // server trust
                    .and().allowAllHostnames()                               // skip hostname check
            );

        } catch (Exception e) {
            throw new RuntimeException("SSL setup failed", e);
        }

    
        

    }

}
