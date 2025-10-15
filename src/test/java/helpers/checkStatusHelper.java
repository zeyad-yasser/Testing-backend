package helpers;

//import static io.restassured.RestAssured.expect;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.testng.Assert;

import com.example.utils.ExcelUtils;
import com.example.utils.helper;
import com.example.base.*;
import com.example.utils.ConfigReader;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class checkStatusHelper extends BaseTest {
    public static String sheet_name = ConfigReader.get("check_status_sheet_name");
    public static void set_sheet_name(String Sheet_name) {
        sheet_name = Sheet_name;
    }   

/********************************************************************************************************************************* */
  public static Map<String, Object> getCheckStatusRequestBodyUsingExcel(int rowNumberAfterHeader) {
       setup();
        ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("timestamp", timestamp);
        requestBody.put("requestId", requestId);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("payerMobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "payerMobileNumber").toString());
        requestBody.put("payeeMobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeMobileNumber").toString());
        requestBody.put("transactionId", UUID.randomUUID().toString());
        requestBody.put("mandateID", null);
        requestBody.put("orgTxnId", null);
        requestBody.put("msgId", UUID.randomUUID().toString());
        requestBody.put("requestType", "CREDIT");
        requestBody.put("txnType", "PAY");
        requestBody.put("debitAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountId").toString());
        requestBody.put("debitAccountBankId", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountBankId").toString());
        requestBody.put("debitAccountType", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountType").toString());
        requestBody.put("creditAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountId").toString());
        requestBody.put("creditAccountBankId", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountBankId").toString());
        requestBody.put("creditAccountType", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountType").toString());
        requestBody.put("creditPoolAccount", ExcelUtils.getCellData(rowNumberAfterHeader, "creditPoolAccount").toString());
        requestBody.put("debitPoolAccount", ExcelUtils.getCellData(rowNumberAfterHeader, "debitPoolAccount").toString());
        requestBody.put("blockId", null);
        requestBody.put("pspFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "pspFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("bankFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "bankFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("bearFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "bearFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("amount", new HashMap<String, Object>() {{
            put("orgValue", ExcelUtils.getCellData(rowNumberAfterHeader, "amount").toString());
            put("orgCurr", "EGP");
        }});
        requestBody.put("settAmount", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "settAmount").toString());
            put("curr", "EGP");
            put("fxRate", null);
        }});
        requestBody.put("interChange", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "interChangeValue").toString());
            put("curr", "EGP");
            put("action", ExcelUtils.getCellData(rowNumberAfterHeader, "interChangeAction").toString());
        }});
        requestBody.put("tipsFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "tipsFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("convenienceFee", new HashMap<String, Object>() {{
            put("value",  ExcelUtils.getCellData(rowNumberAfterHeader, "convenienceFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("rrn", "020417001047");
        requestBody.put("schemeId", null);
        requestBody.put("remarks", "CREDIT");
        requestBody.put("payerIpa", ExcelUtils.getCellData(rowNumberAfterHeader, "payerIpa").toString());
        requestBody.put("payerName", ExcelUtils.getCellData(rowNumberAfterHeader, "payerName").toString());
        requestBody.put("payerType", ExcelUtils.getCellData(rowNumberAfterHeader, "payerType").toString());
        requestBody.put("payerMerchantId", null);
        requestBody.put("payerMcc", null);
        requestBody.put("payerMerchantType", null);
        requestBody.put("payerMerchantSubType", null);
        requestBody.put("payeeIpa", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeIpa").toString());
        requestBody.put("payeeName", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeName").toString());
        requestBody.put("payeeType", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeType").toString());
        requestBody.put("payeeMerchantId", null);
        requestBody.put("payeeMcc", null);
        requestBody.put("payeeMerchantType", null);
        requestBody.put("payeeMerchantSubType", null);
        requestBody.put("merchantMDR", null);
        requestBody.put("merchantRef", null);
       // requestBody.put("settlementCycleId", settlementCycleId);
        requestBody.put("atmID", null);
        requestBody.put("atmLocation", null);
        requestBody.put("description", null);
        requestBody.put("currency", "EGP");
        return requestBody;
        
    }
/*********************************************************************************************************** */
public static Map<String, Object> getCheckStatusReturnRequestBodyUsingExcel(int rowNumberAfterHeader) {
    ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);
    fundTransferHelper.set_sheet_name(sheet_name);
    Map<String, Object> requestBody=fundTransferHelper.getFundTransferRequestBodyUsingExcel(rowNumberAfterHeader);
    String txnid=UUID.randomUUID().toString();
    requestBody.put("transactionId",txnid);
    requestBody.put("requestType","DEBIT");
    fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    /*************** */
    requestBody=onlineReturnHelper.generateOnlineReturnRequestBody(rowNumberAfterHeader);
    requestBody.put("orgTxnId",txnid);
    requestBody.put("requestType","CREDIT");
    //fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    requestBody.put("requestId", UUID.randomUUID().toString());
        return requestBody;

    }  
/*********************************************************************************************************** */
public static Map<String, Object> getCheckStatusReturnRequestBodyUsingExcel_testing(int rowNumberAfterHeader,boolean transferSuccess,boolean returnSuccess) {
    setup();
    fundTransferHelper.set_sheet_name(sheet_name);
    Map<String, Object> requestBody=fundTransferHelper.getFundTransferRequestBodyUsingExcel(rowNumberAfterHeader);
    String txnid=UUID.randomUUID().toString();
    requestBody.put("transactionId",txnid);
    requestBody.put("requestType","DEBIT");
    requestBody.put("requestId", helper.generateTxRef(transferSuccess));
        //requestBody.put("settlementCycleId", "2510201012A");

        System.out.println("request body for fund transfer in row number : "+(rowNumberAfterHeader+2)+" is : "+requestBody);

    fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    /*************** */
    requestBody=onlineReturnHelper.generateOnlineReturnRequestBody(rowNumberAfterHeader);
    requestBody.put("orgTxnId",txnid);
    requestBody.put("requestId", helper.generateTxRef(returnSuccess));
    requestBody.put("requestType","CREDIT");
    //requestBody.put("settlementCycleId", "2510201012A");
    //fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        System.out.println("request body for online return in row number : "+(rowNumberAfterHeader+2)+" is : "+requestBody);

        return requestBody;
    }  
/*********************************************************************************************************** */
public static Response sendCheckStatusRequestUsingBody(Map<String, Object> requestBody) {
    
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
            .post("/fundtransfer")
            .then()
            .statusCode(200);
    requestBody.put("requestId",UUID.randomUUID());
    Response response = 
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
            .post("/checkstatus")
            .then()
            .statusCode(200)
            .extract().response();
        return response;
}
/*********************************************************************************************************** */
public static Response sendCheckStatusRequestUsingBody_Testing(Map<String, Object> requestBody, boolean transferSuccess) {
    
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
            .post("/fundtransfer")
            .then()
            .statusCode(200);
            System.out.println("we are before check"+requestBody);
    requestBody.put("requestId",helper.generateTxRef(transferSuccess));
    System.out.println("request body for check status is "+requestBody);
    Response response = 
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
            .post("/checkstatus")
            .then()
            .statusCode(200)
            .extract().response();
        return response;
}
/*********************************************************************************************************** */
public static Response sendCheckStatusRequestUsingExcel(int rowNumberAfterHeader,String sheetName) {

    Map<String, Object> requestBody = getCheckStatusRequestBodyUsingExcel(rowNumberAfterHeader);
    return sendCheckStatusRequestUsingBody(requestBody); 
}

/*********************************************************************************************************** 
public static Response sendCheckStatusReturnRequestUsingExcel(int rowNumberAfterHeader,String sheetName) {
    
    Map<String, Object> requestBody = getCheckStatusReturnRequestBodyUsingExcel(rowNumberAfterHeader,sheetName);
    return sendCheckStatusRequestUsingBody(requestBody); 
}  

/*********************************************************************************************************** */
public static void validateCheckStatusResponse(Response response, int rowNumberAfterHeader, double expected_balance) {

        ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);
        String actualRespCode = response.jsonPath().getString("respCode");
        Assert.assertEquals(actualRespCode, ExcelUtils.getCellData(rowNumberAfterHeader, "respCode").toString());

        if (actualRespCode.equals("00000")) {
            //response.then().body("balance", equalTo(expected_balance));
            response.then().body("balanceCurr", equalTo("EGP"));
            //response.then().body("idValue", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "idValue").toString()));
            //response.then().body("idType", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "idType").toString()));
            //response.then().body("address",equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "address").toString()));
            response.then().body("name", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "name").toString()));
            response.then().body("customerDef", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "customerDef").toString()));

        }
}
/*********************************************************************************** */ 
public static void validateCheckStatusOnlineReturnResponse(Response response, int rowNumberAfterHeader,double expected_balance) {
    String actualRespCode = response.jsonPath().getString("respCode");
    String expectedRespCode = ExcelUtils.getCellData( rowNumberAfterHeader, "respCode").toString();

        Assert.assertEquals(actualRespCode, expectedRespCode);

        if (actualRespCode.equals("00000")) {
            response.then().body("balance", equalTo(expected_balance));
            response.then().body("balanceCurr", equalTo("EGP"));
            response.then().body("idValue", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "idValue").toString()));
            response.then().body("idType", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "idType").toString()));
            response.then().body("address", notNullValue());
            response.then().body("name", equalTo(ExcelUtils.getCellData(rowNumberAfterHeader, "payeeName").toString()));
        }
}

}