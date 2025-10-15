package helpers;

//import java.text.SimpleDateFormat;
//import java.util.Date;
import java.util.HashMap;
import java.util.Map;
//import java.util.UUID;
//import java.util.UUID;

import org.testng.Assert;
//import org.testng.annotations.BeforeMethod;
import org.testng.Reporter;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import com.example.base.BaseTest;
import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;

import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class accountNameInquiryHelper extends BaseTest {
    static String sheet_name= "name_inquiry";
    
    public static void set_sheet_name(String Sheet_name) {
        sheet_name = Sheet_name;
    }
/********************************************************************** */
    public static Map<String, Object> getAccountNameInquiryRequestBody(int rowNumberAfterHeader) {
        setup();
        ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);   
        Map<String, Object> requestBody = new HashMap<>();
        
        requestBody.put("requestId", requestId);
        requestBody.put("timestamp", timestamp); 
        requestBody.put("accountType", ExcelUtils.getCellData(rowNumberAfterHeader, "accountType"));
        requestBody.put("accountId", ExcelUtils.getCellData(rowNumberAfterHeader, "accountId"));
        requestBody.put("mobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "mobileNumber"));
                //requestBody.put("mobileNumber", "00201000000000");	

        //System.out.println(requestBody+"we are in row number\n "+rowNumberAfterHeader);

        return requestBody;
    }
/*********************************************************************************************************** */
public static Response sendAccountNameInquiryRequest(int rowNumberAfterHeader) {
    setup();    
    ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);   
     Map<String, Object> requestBody = new HashMap<>();
        
        requestBody.put("requestId", requestId);
        requestBody.put("timestamp", timestamp); 
        requestBody.put("accountType", ExcelUtils.cleanCellValue(ExcelUtils.getCellData(rowNumberAfterHeader, "accountType")));
        requestBody.put("accountId", ExcelUtils.cleanCellValue(ExcelUtils.getCellData(rowNumberAfterHeader, "accountId")));
        //requestBody.put("mobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "mobileNumber"));	
        requestBody.put("mobileNumber", "00201000000000");	

        Response response = 
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
            .post("/AccountNameInquiry")
            .then()
            .statusCode(200)
            .extract().response();

            return response;
    }
/************************************************************************************************************* */
public static Response sendAccountNameInquiryRequestUsingBody(Map<String, Object> requestBody)  {
	    
        Reporter.log("🟦 Request Body:\n" + requestBody.toString()+"\n", true);

    Response response = 
            given()
            .header("Content-Type", "application/json")
            .body(requestBody)
            .when()
            .post("/AccountNameInquiry")
            .then()
            .extract().response();

           return response;
    }
/****************************************************************** */
public static void validateAccountNameInquiryResponse(int rowNumberAfterHeader, Response response) {
    ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);   
    String actualRespCode = response.jsonPath().getString("respCode");
    String requestId = response.jsonPath().getString("requestId");
    int actualStatusCode = response.getStatusCode();
    String status = "PASS";

    try {
        // First validate status code
        Assert.assertEquals(actualStatusCode, 200, "Unexpected HTTP status code");
        Assert.assertEquals(actualRespCode, ExcelUtils.getCellData(rowNumberAfterHeader, "respCode"));

        if ("00000".equals(actualRespCode)) {
            String expected_name = ExcelUtils.getCellData(rowNumberAfterHeader, "name");
            response.then().body("name", equalTo(expected_name));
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
        } 
        else {
        Reporter.log("❌  Test FAILED "+  "\n", true);
        }
        Reporter.log("===============================================", true);
    }
}

}
