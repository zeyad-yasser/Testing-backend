package helpers;

import java.text.SimpleDateFormat;
import java.util.Date;
//import java.text.SimpleDateFormat;
//import java.util.Date;
import java.util.HashMap;
import java.util.Map;
//import java.util.UUID;
//import java.util.UUID;

import org.testng.Assert;
//import org.testng.annotations.BeforeMethod;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.nullValue;

import com.example.base.BaseTest;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;

import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class authenticationHelper extends BaseTest {
    public static String token;
    static String sheet_name;
    public static void set_sheet_name(String Sheet_name) {
        sheet_name = Sheet_name;
        }
    public static String getToken() {
        return token;
    }
    public static void setToken(String token) {
        authenticationHelper.token = token;
    }
    
/****************************************************************************************************************** */
    public static Map<String,Object> getAuthenticateRequestBodyUsingExcel(int rowNumberAfterHeader){
        setup();
        Map<String,Object> requestBody = new HashMap<>();
        requestBody.put("requestId", requestId);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("timestamp", timestamp);
        requestBody.put("customerType", ExcelUtils.getCellData(rowNumberAfterHeader, "customerType"));
        requestBody.put("customerReference", null);
        requestBody.put("settlementCycleId", "20220615D");
        requestBody.put("mobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "mobileNumber"));
        
        requestBody.put("ac", null);
        requestBody.put("credmessage", new HashMap<String, Object>() {{
            put("type", "AUTHENTICATION");
            put("kIndex", new SimpleDateFormat("yyyyMMdd").format(new Date()) );
            put("authAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "authAccountId").toString());
            if(environment.equalsIgnoreCase("TESTING"))
            put("authBlock", "36638876C7174888");
            else
            put("authBlock", helper.testingGenerateZpk(true));
        }});
        return requestBody;
    }
/**************************************************************************************************************** */
public static Map<String,Object> getAuthenticationInfoUsingExcel(boolean authorizationStatus_testing,int rowNumberAfterHeader){
    setup();
    Map<String,Object> authenticationInfo = new HashMap<>();
    Map<String,Object> requestBody = new HashMap<>();
    requestBody.put("requestId", requestId);
    if(environment.equalsIgnoreCase("TESTING"))
    requestBody.put("requestId", helper.generateTxRef(authorizationStatus_testing));
    requestBody.put("timestamp", timestamp);
    requestBody.put("customerType", ExcelUtils.getCellData(rowNumberAfterHeader, "customerType"));
    requestBody.put("settlementCycleId", "20220615D");
    requestBody.put("mobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "mobileNumber"));
    
    requestBody.put("ac", null);
    requestBody.put("credmessage", new HashMap<String, Object>() {{
        put("type", "AUTHENTICATION");
        put("kIndex", new SimpleDateFormat("yyyyMMdd").format(new Date()) );
        put("authAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "authAccountId").toString());
        if(environment.equalsIgnoreCase("TESTING"))
            put("authBlock", "36638876C7174888");
            else
            put("authBlock", helper.testingGenerateZpk(true));    
        }});
    Response response=sendAuthenticateRequestUsingBody(requestBody);
            authenticationInfo.put("requestId",response.jsonPath().getString("requestId"));
                if(response.jsonPath().getString("respCode").equalsIgnoreCase("00000"))
            authenticationInfo.put("token",response.jsonPath().getString("authenticationApprovalToken"));
            else
            authenticationInfo.put("token",null);

    
    return authenticationInfo;
}
/****************************************************************************************************************** */
    public static Response sendAuthenticateRequestUsingBody(Map<String,Object> requestBody) {
        Response response = 
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/authenticate")
        .then()
            .statusCode(200)
            .extract().response();
            return response;
    }
/****************************************************************************************************************** */
    public static String validateAuthenticateResponse(Response response, int rowNumberAfterHeader) {
        String actualToken=nullValue().toString();
        String actualRespCode = response.jsonPath().getString("respCode");
        String expectedRespCode = ExcelUtils.getCellData( rowNumberAfterHeader, "respCode").toString();
        Assert.assertEquals(actualRespCode, expectedRespCode);
        if (actualRespCode.equals("00000")) {
            Assert.assertEquals(response.jsonPath().getString("customerReference"), ExcelUtils.getCellData(rowNumberAfterHeader, "expectedCustomerReference").toString()    );
           actualToken = response.jsonPath().getString("token");
            //setToken(actualToken);
            //Allure.addAttachment("Authentication Token", actualToken);
        }
        return actualToken;
    }
    
}
