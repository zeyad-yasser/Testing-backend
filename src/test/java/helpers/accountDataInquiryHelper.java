package helpers;

import static io.restassured.RestAssured.given;

//import java.io.ObjectInputFilter.Config;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.Reporter;

import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
 import com.example.base.*;
import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
public class accountDataInquiryHelper extends BaseTest{
    public static Response response;
    public static String sheet=ConfigReader.get("data_inquiry_sheet_name");
/*********************************************************************** */
    public static void setSheetName(String sheetName) {
        sheet = sheetName;
    }
/***************************************************************************** */
    public static Response getAccountDataInquiryResponse(String account_id,String account_type) {
                setup();    
        //ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), ConfigReader.get(sheet));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("requestId", requestId);
        requestBody.put("timestamp", timestamp); 
        requestBody.put("accountType",account_type);
        requestBody.put("accountId", account_id);
        response =
        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/AccountDataInquiry")
        .then()
            .statusCode(200)
            .extract().response();
            //System.out.println(response.asPrettyString());
        return response;
}
/****************************************************************** */
public static Map<String, Object> getAccountDataInquiryRequestBodyUsingExcel(int rowNumberAfterHeader) {
            setup();    

    ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet);
    Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("requestId", requestId);
        requestBody.put("timestamp", timestamp); 
        requestBody.put("accountType",ExcelUtils.getCellData(rowNumberAfterHeader, "accountType"));
        requestBody.put("accountId", ExcelUtils.getCellData(rowNumberAfterHeader, "accountId"));
        //System.out.println(requestBody+"we are in row number\n "+rowNumberAfterHeader);

        return requestBody;
}
/****************************************************************** */
public static Response sendAccountDataInquiryRequestUsingExcel(int rowNumberAfterHeader) {
        setup();    

    ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet);
    Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("requestId", requestId);
        requestBody.put("timestamp", timestamp); 
        requestBody.put("accountType",ExcelUtils.getCellData(rowNumberAfterHeader, "accountType"));
        requestBody.put("accountId", ExcelUtils.getCellData(rowNumberAfterHeader, "accountId"));
                        //System.out.println(requestBody+"we are in row number\n "+rowNumberAfterHeader);

        response =
        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/AccountDataInquiry")
        .then()
            .statusCode(200)
            .extract().response();
        return response;
}
/********************************************************************* */
public static Response sendAccountDataInquiryRequestUsingBody(Map<String, Object> requestBody) {
        Reporter.log("🟦 Request Body:\n" + requestBody.toString()+"\n", true);

    response =
        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/AccountDataInquiry")
        .then()
            .extract().response();
        return response;
}
/************************************************************************** */
public static String get_account_balance(String account_id,String account_type){
   //System.out.println("account id is :"+ account_id); 
    Response response=getAccountDataInquiryResponse(account_id,account_type);
    String balance;
    if(response.jsonPath().getString("respCode").equals("00000")) 
    balance=response.jsonPath().getString("accountBalance");
    else
    balance="50.00";
    return balance;
}
/********************************************************************* */
public static void validateAccountDataInquiryResponse(int rowNumberAfterHeader,Response response) {
        //double exp_balance=Double.parseDouble(ExcelUtils.getCellData(rowNumberAfterHeader, "balance"));
        String status="PASS";
        String cusType=ExcelUtils.getCellData(rowNumberAfterHeader, "type").toString();
        String exp_resp_code=ExcelUtils.getCellData(rowNumberAfterHeader, "respCode").toString();
        String actual_resp_code= response.jsonPath().getString("respCode");
    int actualStatusCode = response.getStatusCode();
        try{
            // First validate status code
        Assert.assertEquals(actualStatusCode, 200, "Unexpected HTTP status code");
        response.then().body("respCode", equalTo(exp_resp_code));
        if(actual_resp_code.equals("00000")) {
        response.then().body("name", notNullValue());
        response.then().body("mobileNumber", notNullValue());    
        response.then().body("accountStatus", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "accountStatus")));
        response.then().body("accountType", equalTo(cusType));
        if(cusType.equals("RETAIL")) {
            response.then().body("idType", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "idType")));
        } else if (cusType.equals("CORPORATE")) {
            response.then().body("idType", equalTo("CR"));
        }
        response.then().body("accountCurrency", notNullValue());
        response.then().body("idNumber", notNullValue());

        if(environment.equals("STAGING")) {
        response.then().body("accountBalance", notNullValue());
        
            response.then().body("accountAge", notNullValue());

        }
        else {
            response.then().body("accountBalance", notNullValue());
            response.then().body("accountAge", notNullValue());

        }
    }
    } catch (AssertionError e) {
        status = "FAIL";
        Reporter.log("❌ Assertion failed: " + e.getMessage(), true);
        throw e; // still fail the test
    } finally {
        

        String prettyResponse = response.getBody().asPrettyString();

        Reporter.log("============== Test Execution Log ==============\n", true);
        Reporter.log("🟨 Response Body:\n" + prettyResponse+"\n", true);
        Reporter.log("Test Status: " + "\n", true);
        if(status.equals("PASS")) {
        Reporter.log("🟩  Test PASSED "+  "\n", true);
        } else {
        Reporter.log("❌  Test FAILED "+  "\n", true);
        }
        Reporter.log("===============================================", true);
    }
      
    }
}

