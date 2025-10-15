package helpers;

import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.testng.Assert;

import com.example.base.BaseTest;
import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;

import io.restassured.response.Response;

public class onlineReturnHelper extends BaseTest{
 public static String sheet_name=ConfigReader.get("online_return_sheet_name");
    public static void set_sheet_name(String Sheet_name) {
        sheet_name = Sheet_name;
    }   
/********************************************************************************************************************************* */
  public static Map<String, Object> getOnlineReturnRequestBody(String rrn,String payee_mobile_number,String debitAccountId,String creditAccountId,String debitAccountBankId,String creditAccountBankId,String pspFee,String bankFee,String bearFee,String amount,String tipsFee,String convenienceFee,String interChangeValue,String interChangeAction,String settAmount,String payerIpa,String payerName,String payeeIpa,String payeeName,String settlementCycleId,String creditPoolAccount,String debitPoolAccount,String respCode,String balance,String address,String name,String customerDef,String payeeType,String payerType,String accountType,String debitAccountType,String creditAccountType,String requestType,String orgTxnId) {
        
        Map<String, Object> requestBody = new HashMap<>();
        
        requestBody.put("payeeMobileNumber", payee_mobile_number.toString());
        requestBody.put("transactionId", UUID.randomUUID().toString());
        requestBody.put("mandateID", null);
        requestBody.put("orgTxnId", orgTxnId);
        requestBody.put("msgId", UUID.randomUUID().toString());
        requestBody.put("requestType", requestType);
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
public static Map<String, Object> getOnlineReturnRequestBodyUsingExcel(int rowNumberAfterHeader) {
     setup();
    fundTransferHelper.set_sheet_name(sheet_name);
    Map<String, Object> requestBody=fundTransferHelper.getFundTransferRequestBodyUsingExcel(rowNumberAfterHeader);
    String txnid=UUID.randomUUID().toString();
    requestBody.put("transactionId",txnid);
    requestBody.put("requestType","DEBIT");
    fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    //System.out.println("we are here ");
    /*************** */
    //fundTransferHelper.set_sheet_name(returnsheetName);
    requestBody=fundTransferHelper.getFundTransferRequestBodyUsingExcel(rowNumberAfterHeader);
    requestBody.put("orgTxnId",txnid);
    requestBody.put("transactionId",UUID.randomUUID().toString());
    System.out.println("request body in row number : "+(rowNumberAfterHeader+2)+" is : "+requestBody);
        return requestBody;
    }  
/********************************************************************************/
public static Map<String,Object> generateOnlineReturnRequestBody(int rowNumberAfterHeader){
        setup();
        Map<String, Object> requestBody=new HashMap<>();
        requestBody.put("requestId", requestId);
        requestBody.put("timestamp", timestamp); 
        requestBody.put("payerMobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeMobileNumber").toString());        
        requestBody.put("payeeMobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "payerMobileNumber").toString());
        requestBody.put("transactionId", UUID.randomUUID().toString());
        requestBody.put("txnType","RETURN");
        requestBody.put("Remarks", "CREDIT");
        requestBody.put("mandateID", null);
        requestBody.put("msgId", UUID.randomUUID().toString());
        requestBody.put("requestType", "CREDIT");
        requestBody.put("debitAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountId").toString());
        requestBody.put("debitAccountBankId", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountBankId").toString());
        requestBody.put("debitAccountType", ExcelUtils.getCellData(rowNumberAfterHeader, "creditAccountType").toString());
        requestBody.put("creditAccountId", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountId").toString());
        requestBody.put("creditAccountBankId", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountBankId").toString());
        requestBody.put("creditAccountType", ExcelUtils.getCellData(rowNumberAfterHeader, "debitAccountType").toString());
        requestBody.put("blockId", null);
        requestBody.put("allowPartialCollect", null);
        requestBody.put("remainingHoldAmount", null);
        requestBody.put("blockExpDateTime", null);
        requestBody.put("pspFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "retPspFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("bankFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "retBankFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("bearFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "retBearFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("amount", new HashMap<String, Object>() {{
            put("orgValue", ExcelUtils.getCellData(rowNumberAfterHeader, "retAmount").toString());
            put("orgCurr", "EGP");
        }});
        requestBody.put("settAmount", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "retSettAmount").toString());
            put("curr", "EGP");
            put("fxRate", null);
        }});
        requestBody.put("interChange", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "retInterChangeValue").toString());
            put("curr", "EGP");
            put("action", ExcelUtils.getCellData(rowNumberAfterHeader, "retInterChangeAction").toString());
        }});
        requestBody.put("tipsFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "retTipsFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("convenienceFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "retConvenienceFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("rrn", "020417001047");
        requestBody.put("schemeId", null);
        requestBody.put("remarks", null);
        requestBody.put("payerIpa", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeIpa").toString());
        requestBody.put("payerName", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeName").toString()   );
        requestBody.put("payerType", ExcelUtils.getCellData(rowNumberAfterHeader, "payeeType").toString());
        requestBody.put("payerMerchantId", null);
        requestBody.put("payerMcc", null);
        requestBody.put("payerMerchantType", null);
        requestBody.put("payerMerchantSubType", null);
        requestBody.put("payeeIpa", ExcelUtils.getCellData(rowNumberAfterHeader, "payerIpa").toString());
        requestBody.put("payeeName", ExcelUtils.getCellData(rowNumberAfterHeader, "payerName").toString());
        requestBody.put("payeeType", ExcelUtils.getCellData(rowNumberAfterHeader, "payerType").toString());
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
        requestBody.put("accountType", "ACCOUNT");
        requestBody.put("currency", "EGP");	
        //System.out.println("here we are in row number "+rowNumberAfterHeader+"this is the request body :"+requestBody.toString());
        return requestBody;


}
/*********************************************************************************************************** */
public static Map<String, Object> getOnlineReturnRequestBodyUsingExcel_testing(int rowNumberAfterHeader,boolean transferSuccess,boolean returnSuccess) {
     setup();
    fundTransferHelper.set_sheet_name(sheet_name);
    Map<String, Object> requestBody=fundTransferHelper.getFundTransferRequestBodyUsingExcel(rowNumberAfterHeader);
    String txnid=UUID.randomUUID().toString();
    requestBody.put("transactionId",txnid);
    requestBody.put("requestType","DEBIT");
    requestBody.put("requestId", helper.generateTxRef(transferSuccess));
        System.out.println("request body for fund transfer in row number : "+(rowNumberAfterHeader+2)+" is : "+requestBody);

    fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    /*************** */
    //fundTransferHelper.set_sheet_name(returnsheetName);
    requestBody=generateOnlineReturnRequestBody(rowNumberAfterHeader);
    requestBody.put("orgTxnId",txnid);
    requestBody.put("transactionId",UUID.randomUUID().toString());
    requestBody.put("requestId", helper.generateTxRef(returnSuccess));
    requestBody.put("requestType","CREDIT");

    System.out.println("request body for online return  in row number : "+(rowNumberAfterHeader+2)+" is : "+requestBody);
        return requestBody;
    }  

/*********************************************************************************************************** */
public static Response sendOnlineReturnRequestUsingExcel(int rowNumberAfterHeader) {
    Map<String, Object> requestBody = getOnlineReturnRequestBodyUsingExcel(rowNumberAfterHeader);
    return fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    }  
/*********************************************************************************************************** */
public static Response sendOnlineReturnRequestUsingBody(Map<String, Object> requestBody) {
    return fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    }
/*********************************************************************************** */ 
public static void validateOnlineReturnResponse(Response response, int rowNumberAfterHeader,double expected_balance) {
    String actualRespCode = response.jsonPath().getString("respCode");
    String expectedRespCode = ExcelUtils.getCellData( rowNumberAfterHeader, "respCode").toString();

        Assert.assertEquals(actualRespCode, expectedRespCode);

        if (actualRespCode.equals("00000")) {
            //response.then().body("balance", equalTo(String.valueOf(expected_balance)));
            response.then().body("balanceCurr", equalTo("EGP"));
            response.then().body("customerDef", equalTo(ExcelUtils.getCellData( rowNumberAfterHeader, "customerDef").toString()));
            //response.then().body("address", equalTo(address));
            response.then().body("name", equalTo(ExcelUtils.getCellData( rowNumberAfterHeader, "payeeName").toString()));
        } 
}
}