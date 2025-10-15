package helpers;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.math.BigDecimal;
//import java.io.ObjectInputFilter.Config;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.testng.Assert;
import org.testng.Reporter;

import com.example.utils.ConfigReader;
//import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import com.example.base.*;


public class fundTransferHelper extends BaseTest {
    public static String sheet_name;
    public static void set_sheet_name(String Sheet_name) {
        sheet_name = Sheet_name;
    }
    public static Map<String, Object> getFundTransferRequestBody(String rrn,String payee_mobile_number,String debitAccountId,String creditAccountId,String debitAccountBankId,String creditAccountBankId,String pspFee,String bankFee,String bearFee,String amount,String tipsFee,String convenienceFee,String interChangeValue,String interChangeAction,String settAmount,String payerIpa,String payerName,String payeeIpa,String payeeName,String settlementCycleId,String creditPoolAccount,String debitPoolAccount,String respCode,String balance,String address,String name,String customerDef,String payeeType,String payerType,String accountType,String debitAccountType,String creditAccountType,String requestType,String orgTxnId) {
            setup();

        Map<String, Object> requestBody = new HashMap<>();
        
        requestBody.put("payeeMobileNumber", payee_mobile_number.toString());
        requestBody.put("transactionId", UUID.randomUUID().toString());
        requestBody.put("mandateID", null);
        requestBody.put("orgTxnId", orgTxnId);
        requestBody.put("msgId", UUID.randomUUID().toString());
        requestBody.put("requestType", requestType);;
        requestBody.put("debitAccountId", debitAccountId);
        requestBody.put("debitAccountBankId", debitAccountBankId);
        requestBody.put("debitAccountType", debitAccountType);
        requestBody.put("creditAccountId", creditAccountId);
        requestBody.put("creditAccountBankId", creditAccountBankId);
        requestBody.put("creditAccountType", creditAccountType);
        requestBody.put("blockId", null);
        requestBody.put("allowPartialCollect", null);
        requestBody.put("remainingHoldAmount", null);
        requestBody.put("blockExpDateTime", null);
        requestBody.put("pspFee", new HashMap<String, Object>() {{
            put("value", pspFee);
            put("curr", "EGP");
        }});
        requestBody.put("bankFee", new HashMap<String, Object>() {{
            put("value", bankFee);
            put("curr", "EGP");
        }});
        requestBody.put("bearFee", new HashMap<String, Object>() {{
            put("value", bearFee);
            put("curr", "EGP");
        }});
        requestBody.put("amount", new HashMap<String, Object>() {{
            put("orgValue", amount);
            put("orgCurr", "EGP");
        }});
        requestBody.put("settAmount", new HashMap<String, Object>() {{
            put("value", settAmount);
            put("curr", "EGP");
            put("fxRate", null);
        }});
        requestBody.put("interChange", new HashMap<String, Object>() {{
            put("value", interChangeValue);
            put("curr", "EGP");
            put("action", interChangeAction);
        }});
        requestBody.put("tipsFee", new HashMap<String, Object>() {{
            put("value", tipsFee);
            put("curr", "EGP");
        }});
        requestBody.put("convenienceFee", new HashMap<String, Object>() {{
            put("value", convenienceFee);
            put("curr", "EGP");
        }});
        requestBody.put("rrn", UUID.randomUUID().toString());
        requestBody.put("schemeId", null);
        requestBody.put("remarks", null);
        requestBody.put("payerIpa", payerIpa);
        requestBody.put("payerName", payerName);
        requestBody.put("payerType", payerType);
        requestBody.put("payerMerchantId", null);
        requestBody.put("payerMcc", null);
        requestBody.put("payerMerchantType", null);
        requestBody.put("payerMerchantSubType", null);
        requestBody.put("payeeIpa", payeeIpa);
        requestBody.put("payeeName", payeeName);
        requestBody.put("payeeType", payeeType);
        requestBody.put("payeeMerchantId", null);
        requestBody.put("payeeMcc", null);
        requestBody.put("payeeMerchantType", null);
        requestBody.put("payeeMerchantSubType", null);
        requestBody.put("merchantMDR", null);
        requestBody.put("merchantRef", null);
        requestBody.put("settlementCycleId", settlementCycleId);
        requestBody.put("creditPoolAccount", creditPoolAccount);
        requestBody.put("debitPoolAccount", debitPoolAccount);
        requestBody.put("atmID", null);
        requestBody.put("atmLocation", null);
        requestBody.put("description", null);
        requestBody.put("accountType", accountType);
        requestBody.put("currency", "EGP");	
        return requestBody;
    }
/*********************************************************************************************************** */
public static Map<String, Object> getFundTransferRequestBodyUsingExcel(int rowNumberAfterHeader) {
        setup();
    ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);   
    Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("requestId", requestId);
        if(environment.equalsIgnoreCase("TESTING"))
             requestBody.put("requestId", helper.generateTxRef(true));

        requestBody.put("timestamp", timestamp); 
        requestBody.put("payerMobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "payerMobileNumber").toString());        
        requestBody.put("payeeMobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeMobileNumber").toString());
        requestBody.put("transactionId", UUID.randomUUID().toString());
        requestBody.put("txnType","PAY");
        requestBody.put("Remarks", ExcelUtils.getCellData(rowNumberAfterHeader, "requestType").toString());
        requestBody.put("mandateID", null);
        requestBody.put("orgTxnId", null);
        requestBody.put("msgId", UUID.randomUUID().toString());
        requestBody.put("requestType", ExcelUtils.getCellData(rowNumberAfterHeader, "requestType").toString());
        requestBody.put("debitAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountId").toString());
        requestBody.put("debitAccountBankId", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountBankId").toString());
        requestBody.put("debitAccountType", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountType").toString());
        requestBody.put("creditAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountId").toString());
        requestBody.put("creditAccountBankId", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountBankId").toString());
        requestBody.put("creditAccountType", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountType").toString());
        requestBody.put("blockId", null);
        requestBody.put("allowPartialCollect", null);
        requestBody.put("remainingHoldAmount", null);
        requestBody.put("blockExpDateTime", null);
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
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "convenienceFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("rrn", "020417001047");
        requestBody.put("schemeId", null);
        requestBody.put("remarks", null);
        requestBody.put("payerIpa", ExcelUtils.getCellData(rowNumberAfterHeader, "payerIpa").toString());
        requestBody.put("payerName", ExcelUtils.getCellData(rowNumberAfterHeader, "payerName").toString()   );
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
        requestBody.put("settlementCycleId", null);
        requestBody.put("creditPoolAccount", ExcelUtils.getCellData(rowNumberAfterHeader, "creditPoolAccount").toString());
        requestBody.put("debitPoolAccount", ExcelUtils.getCellData(rowNumberAfterHeader, "debitPoolAccount").toString());
        requestBody.put("atmID", null);
        requestBody.put("atmLocation", null);
        requestBody.put("description", null);
        requestBody.put("accountType", ExcelUtils.getCellData(rowNumberAfterHeader, "accountType").toString());
        requestBody.put("currency", "EGP");	
        //System.out.println("here we are in row number "+rowNumberAfterHeader+"this is the request body :"+requestBody.toString());
        return requestBody;
    }
/*********************************************************************************************************** */
public static Response sendFundTransferRequest(int rowNumberAfterHeader) {
    setup();
    ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);   
    Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("requestId", requestId);
        requestBody.put("timestamp", timestamp); 
        requestBody.put("payerMobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "payer_mobile_number").toString());        
        requestBody.put("payeeMobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "payee_mobile_number").toString());
        requestBody.put("transactionId", UUID.randomUUID().toString());
        requestBody.put("txnType","PAY");
        requestBody.put("Remarks", ExcelUtils.getCellData(rowNumberAfterHeader, "requestType").toString());
        requestBody.put("mandateID", null);
        requestBody.put("orgTxnId", null);
        requestBody.put("msgId", UUID.randomUUID().toString());
        requestBody.put("requestType", ExcelUtils.getCellData(rowNumberAfterHeader, "requestType").toString());
        requestBody.put("debitAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountId").toString());
        requestBody.put("debitAccountBankId", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountBankId").toString());
        requestBody.put("debitAccountType", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountType").toString());
        requestBody.put("creditAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountId").toString());
        requestBody.put("creditAccountBankId", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountBankId").toString());
        requestBody.put("creditAccountType", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountType").toString());
        requestBody.put("blockId", null);
        requestBody.put("allowPartialCollect", null);
        requestBody.put("remainingHoldAmount", null);
        requestBody.put("blockExpDateTime", null);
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
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "convenienceFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("rrn", UUID.randomUUID().toString());
        requestBody.put("schemeId", null);
        requestBody.put("remarks", null);
        requestBody.put("payerIpa", ExcelUtils.getCellData(rowNumberAfterHeader, "payerIpa").toString());
        requestBody.put("payerName", ExcelUtils.getCellData(rowNumberAfterHeader, "payerName").toString()   );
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
        requestBody.put("settlementCycleId", ExcelUtils.getCellData(rowNumberAfterHeader, "settlementCycleId").toString());
        requestBody.put("creditPoolAccount", ExcelUtils.getCellData(rowNumberAfterHeader, "creditPoolAccount").toString());
        requestBody.put("debitPoolAccount", ExcelUtils.getCellData(rowNumberAfterHeader, "debitPoolAccount").toString());
        requestBody.put("atmID", null);
        requestBody.put("atmLocation", null);
        requestBody.put("description", null);
        requestBody.put("accountType", ExcelUtils.getCellData(rowNumberAfterHeader, "accountType").toString());
        requestBody.put("currency", "EGP");	
        Response response = 
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
            .post("/fundtransfer")
            .then()
            .statusCode(200)
            .extract().response();

            return response;
    }
/*********************************************************************************************************** */
public static Response sendFundTransferRequestUsingBody(Map<String, Object> requestBody) {
    	
        Reporter.log("🟦 Request Body:\n" + requestBody.toString()+"\n", true);
    Response response = 
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
            .post("/fundtransfer")
            .then()
            .extract().response();

            return response;
    }
/*********************************************************************************************************** */
public static void validateFundTransferResponse(Response response, int rowNumberAfterHeader, double expected_balance,String expected_name) {
    ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), sheet_name);   
     String actualRespCode = response.jsonPath().getString("respCode");
        String status="PASS";
    int actualStatusCode = response.getStatusCode();
    System.out.println("expected balance in fund transfer credit is "+expected_balance);
    
        try{
            // First validate status code
        Assert.assertEquals(actualStatusCode, 200, "Unexpected HTTP status code");

     Assert.assertEquals(actualRespCode, ExcelUtils.getCellData(rowNumberAfterHeader, "respCode"));

        if (actualRespCode.equals("00000")) {
            String balanceStr = response.jsonPath().getString("balance");
            double actualBalance = Double.parseDouble(balanceStr);
            Assert.assertEquals(actualBalance, expected_balance, 0.01, "Balance mismatch");
            response.then().body("balanceCurr", notNullValue());
            response.then().body("customerDef", notNullValue());
            response.then().body("name", notNullValue());
            if(environment.equals("STAGING")) {

                response.then().body("idtype",notNullValue());
                response.then().body("idvalue",notNullValue());
                response.then().body("authCode",notNullValue());

        }
    }
     }
        catch (AssertionError e) {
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