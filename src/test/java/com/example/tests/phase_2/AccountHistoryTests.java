package com.example.tests.phase_2;
//import java.io.ObjectInputFilter.Config;
import java.util.Map;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.example.base.BaseTest;
import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
//import com.example.utils.ConfigReader;
//import com.example.utils.ExcelToJsonBuilder;
import com.example.utils.helper;

import io.restassured.response.*;
//import com.fasterxml.jackson.databind.node.ObjectNode;

import helpers.accountDataInquiryHelper;
import helpers.accountHistoryHelper;

public class AccountHistoryTests extends BaseTest{
        @BeforeClass(alwaysRun = true)
    public void setUp() {
       String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("mini_statement_sheet_name_phase_2");
        ExcelUtils.loadExcelSheet(path, sheet);
        environment = ConfigReader.get("Environment");
        accountHistoryHelper.set_sheet_name(sheet);
      
    }
 
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void BALINQ_request_using_Active_Retail_Account_with_fess_and_mandatory_fields_only_ref_1() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","1.1");
        System.out.println("ref number is :"+ref_number);
        String orginal=ExcelUtils.getCellData(ref_number, "accountId").toString();
        System.out.println("original account id is :"+orginal);
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.remove("settlementCycleId"); // Remove settlementCycleId as it's not used in this test
        
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void BALINQ_request_using_Active_Corporate_Account_with_fess_and_mandatory_fields_only_ref_1() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","1.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.remove("settlementCycleId"); // Remove settlementCycleId as it's not used in this test    
            
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void BALINQ_request_using_Active_Retail_Account_with_fess_and_all_fields_ref_2() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","2.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void BALINQ_request_using_Active_Corporate_Account_with_fess_and_all_fields_ref_2() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","2.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        System.out.println(requestBody+"this is the request body");
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ","meeza"})
public void BALINQ_request_using_Active_meeza_prepaid_with_fess_and_all_fields_ref_3() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","3");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
        double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_retail_Account_with_missing_mandatory_fees_fields_ref_4() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "4.1");
   double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.remove("pspFee");
        requestBody.remove("bankFee");
        requestBody.remove("bearFee");        

        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,org_balance);
    
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_corporate_Account_with_missing_mandatory_fees_fields_ref_4() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "4.2");
   double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.remove("pspFee");
        requestBody.remove("bankFee");
        requestBody.remove("bearFee");        
        
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,org_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_retail_Account_without_request_type_ref_5() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "5.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.remove("requestType");     
         
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,org_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_corporate_Account_without_request_type_ref_5() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "5.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
                 requestBody.remove("requestType");     
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,org_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_retail_Account_with_Invalid_request_type_ref_6() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "6.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
                 requestBody.put("requestType", "INVALID_TYPE"); // Set an invalid request type
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,org_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_corporate_Account_with_Invalid_request_type_ref_6() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "6.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
                 requestBody.put("requestType", "INVALID_TYPE"); // Set an invalid request type
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        accountHistoryHelper.validateBalinqResponse(response, ref_number,org_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ", "reversal"})
public void Check_Balance_retail_account_Reversal_ref_7() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "7.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
         
         String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("orgRequestId", orgRequestId); // Set orgRequestId for reversal
        response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ", "reversal"})
public void Check_Balance_corporate_account_Reversal_ref_7() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "7.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
         
         String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("orgRequestId", orgRequestId); // Set orgRequestId for reversal
        response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ", "reversal"})
public void Check_Balance_Reversal_without_orgRequestId_ref_8() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "8");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
         
         //String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.remove("orgRequestId"); // Set orgRequestId for reversal
        response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_Account_number_less_than_4_digits_ref_9() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "9");
     double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("accountId", "123"); // 3 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_Account_number_more_than_36_digits_ref_10() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "10");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("accountId", "1234567890123456789012345678901234567"); // 37 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_rrn_less_than_12_digits_ref_11() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "11");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("rrn", "12345678901"); // 11 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_rrn_more_than_12_digits_ref_12() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "12");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("rrn", "1234567890123"); // 13 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_retail_account_Mobile_Number_more_than_14_digits_ref_13() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "13.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("mobileNumber", "012345678901234"); // 15 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_corporate_account_Mobile_Number_more_than_14_digits_ref_13() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "13.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("mobileNumber", "012345678901234"); // 15 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_retail_account_Mobile_Number_less_than_14_digits_ref_14() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "14.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("mobileNumber", "0123456789012"); // 13 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_corporate_account_Mobile_Number_less_than_14_digits_ref_14() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "14.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("mobileNumber", "0123456789012"); // 13 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_closed_retail_account_ref_15() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "15.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_closed_corporate_account_ref_15() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "15.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ","meeza"})
public void Check_Balance_closed_meeza_prepaid_card_ref_16() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "16");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ","meeza"})
public void Check_Balance_expired_meeza_prepaid_card_ref_17() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "17");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_with_mobile_number_not_linked_with_retail_account_ref_18() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "18.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ"})
public void Check_Balance_with_mobile_number_not_linked_with_corporate_account_ref_18() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "18.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history","BALINQ","meeza"})
public void Check_Balance_with_mobile_number_not_linked_with_meeza_prepaid_card_ref_19() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "19");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response, ref_number,exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_Account_with_mandatory_fields_with_fees_ref_20() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "20.1");
     double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
    
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_Account_with_mandatory_fields_with_fees_ref_20() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "20.2");
     double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
    
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_Account_with_all_fields_with_fees_ref_21() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "21.1");
     double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
    
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_Account_with_all_fields_with_fees_ref_21() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "21.2");
     double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
    
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","meeza"})
public void MiniStatement_meeza_prepaid_cards_with_all_fields_with_fees_ref_22() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "22");
     double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
    
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_Account_with_all_fields_with_missing_fees_fields_ref_23() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "23.1");
     double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.remove("pspFee");
        requestBody.remove("bankFee");
        requestBody.remove("bearFee");
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, org_balance);
    
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_Account_with_all_fields_with_missing_fees_fields_ref_23() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "23.2");
     double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.remove("pspFee");
        requestBody.remove("bankFee");
        requestBody.remove("bearFee");
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, org_balance);
    
    
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_Account_without_request_type_ref_24() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "24");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.remove("requestType"); // Remove requestType as it's not used in this test
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 17: Check Mini statement- Account (with Invalid request type)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_Account_with_invalid_request_type_ref_25() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "25");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("requestType", "INVALID_TYPE"); // Set an invalid request type
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 18: Check Mini statement- Reversal
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void MiniStatement_retail_account_Reversal_ref_26() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "26.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId", orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 18: Check Mini statement- Reversal
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void MiniStatement_corporate_account_Reversal_ref_26() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "26.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId", orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 19: Check Mini statement- Reversal (without orgRequestId)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void MiniStatement_Reversal_without_orgRequestId_ref_27() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "27");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to BALINQ
      
    //String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.remove("orgRequestId"); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 20: Check Mini statement - Account number less than 4 digits
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_Account_number_less_than_4_digits_ref_28() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "28");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("accountId", "123"); // 3 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 21: Check Mini statement - Account number more than 36 digits
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_Account_number_more_than_36_digits_ref_29() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "29");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     requestBody.put("accountId", "1234567890123456789012345678901234567"); // 37 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 22: Check Mini statement - rrn less than 12 digits
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_rrn_less_than_12_digits_ref_30() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "30");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("rrn", "12345678901"); // 11 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 23: Check Mini statement - rrn more than 12 digits
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_rrn_more_than_12_digits_ref_31() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "31");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("rrn", "1234567890123"); // 13 digits
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_account_Mobile_Number_with_format_01XXXXXXXXX_ref_32() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "32.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("mobileNumber", "01XXXXXXXXX"); // Example format
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_account_Mobile_Number_with_format_01XXXXXXXXX_ref_32() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "32.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("mobileNumber", "01XXXXXXXXX"); // Example format
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_account_Mobile_Number_with_format_plus201XXXXXXXXX_ref_33() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "33.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("mobileNumber", "+201234567890"); // Example format
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_account_Mobile_Number_with_format_plus201XXXXXXXXX_ref_33() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "33.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("mobileNumber", "+201234567890"); // Example format
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_Closed_retail_account_ref_34() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "34.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_Closed_corporate_account_ref_34() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "34.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_account_Mobile_Number_not_linked_to_account_ref_35() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "35.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_account_Mobile_Number_not_linked_to_account_ref_35() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "35.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_account_lastTransactions_100_ref_36() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "36.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_account_lastTransactions_100_ref_36() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "36.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_account_lastTransactions_string_ref_37() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "37.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_account_lastTransactions_string_ref_37() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "37.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 38: Check Mini statement - Decline with insufficient funds if customer account balance is not sufficient to cover the fees
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_account_Decline_Insufficient_Funds_ref_38() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "38.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    if (environment.equalsIgnoreCase("TESTING")) 
     requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
     
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 38: Check Mini statement - Decline with insufficient funds if customer account balance is not sufficient to cover the fees
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_account_Decline_Insufficient_Funds_ref_38() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "38.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    if (environment.equalsIgnoreCase("TESTING")) 
     requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
     
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 39: Check Balance - Decline with insufficient funds if customer account balance is not sufficient to cover the fees
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_retail_account_Decline_Insufficient_Funds_ref_39() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "39.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
         if (environment.equalsIgnoreCase("TESTING"))   
     
     requestBody.put("requestId", helper.generateTxRef(false));

     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 39: Check Balance - Decline with insufficient funds if customer account balance is not sufficient to cover the fees
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_corporate_account_Decline_Insufficient_Funds_ref_39() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "39.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 40: Check Balance - Blocked account
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Blocked_retail_Account_ref_40() {
     int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "40.1");
     double org_balance = 1000.00;
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 40: Check Balance - Blocked account
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Blocked_corporate_Account_ref_40() {
     int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "40.2");
     double org_balance = 1000.00;
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 41: Check Balance - Account turned dormant after registration
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Dormant_Account_ref_41() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "41");
    double org_balance = 1000.00; // Assuming a fixed balance for dormant account
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 42: Check Mini statement - Account with 99 transactions
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_account_Account_with_99_transactions_ref_42() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "42.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 42: Check Mini statement - Account with 99 transactions
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_account_Account_with_99_transactions_ref_42() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "42.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 43: Check Balance - Addition Fields not mentioned in specification and bank shall process the request normally
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_retail_account_Additional_Fields_ref_43() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "43.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("extraField", "extraValue"); // Adding an extra field not specified in the requirements
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 43: Check Balance - Addition Fields not mentioned in specification and bank shall process the request normally
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_corporate_account_Additional_Fields_ref_43() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "43.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("extraField", "extraValue"); // Adding an extra field not specified in the requirements
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}


/******************************************************************************************* */
// TC 44: Check Mini statement - Additional Fields not mentioned in specification
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_account_Additional_Fields_ref_44() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "44.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("extraField", "extraValue"); // Adding an extra field not specified in the requirements
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 44: Check Mini statement - Additional Fields not mentioned in specification
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_account_Additional_Fields_ref_44() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "44.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
 
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        requestBody.put("extraField", "extraValue"); // Adding an extra field not specified in the requirements
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_retail_account_Fees_Different_Amounts_psp_gt_zero_bank_and_bear_equal_zero_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_retail_account_Fees_Different_Amounts_bank_gt_zero_psp_and_bear_equal_zero_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);

    }
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_retail_account_Fees_Different_Amounts_bear_gt_zero_psp_and_bank_equal_zero_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_retail_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_gt_psp_plus_bank_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_retail_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_lt_psp_plus_bank_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_corporate_account_Fees_Different_Amounts_psp_gt_zero_bank_and_bear_equal_zero_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.6");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_corporate_account_Fees_Different_Amounts_bank_gt_zero_psp_and_bear_equal_zero_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.7");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);

    }
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_corporate_account_Fees_Different_Amounts_bear_gt_zero_psp_and_bank_equal_zero_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.8");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_corporate_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_gt_psp_plus_bank_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.9");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 45: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Testing_corporate_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_lt_psp_plus_bank_ref_45() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "45.11");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse(response,  ref_number,exp_balance);
}


/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_retail_account_Fees_Different_Amounts_psp_gt_zero_bank_and_bear_equal_zero_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     System.out.println("Expected balance after fees: " + exp_balance);
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     System.out.println("Request Body: " + requestBody);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_retail_account_Fees_Different_Amounts_bank_gt_zero_psp_and_bear_equal_zero_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);

    }
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_retail_account_Fees_Different_Amounts_bear_gt_zero_psp_and_bank_equal_zero_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_retail_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_gt_psp_plus_bank_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_retail_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_lt_psp_plus_bank_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_corporate_account_Fees_Different_Amounts_psp_gt_zero_bank_and_bear_equal_zero_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.6");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_corporate_account_Fees_Different_Amounts_bank_gt_zero_psp_and_bear_equal_zero_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.7");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);

    }
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_corporate_account_Fees_Different_Amounts_bear_gt_zero_psp_and_bank_equal_zero_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.8");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_corporate_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_gt_psp_plus_bank_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.9");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void miniStatement_Testing_corporate_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_lt_psp_plus_bank_ref_46() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "46.11");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}

/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_CheckBalance_Testing_retail_account_Fees_Different_Amounts_psp_gt_zero_bank_and_bear_equal_zero_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_BALINQ_Testing_retail_account_Fees_Different_Amounts_bank_gt_zero_psp_and_bear_equal_zero_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);

    }
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_Balance_Testing_retail_account_Fees_Different_Amounts_bear_gt_zero_psp_and_bank_equal_zero_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_Balance_Testing_retail_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_gt_psp_plus_bank_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_Balance_Testing_retail_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_lt_psp_plus_bank_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_Balance_Testing_corporate_account_Fees_Different_Amounts_psp_gt_zero_bank_and_bear_equal_zero_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.6");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_Balance_Testing_corporate_account_Fees_Different_Amounts_bank_gt_zero_psp_and_bear_equal_zero_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.7");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_Balance_Testing_corporate_account_Fees_Different_Amounts_bear_gt_zero_psp_and_bank_equal_zero_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.8");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_Balance_corporate_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_gt_psp_plus_bank_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.9");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 47: Reversal Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","BALINQ"})
public void Reversal_Balance_corporate_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_lt_psp_plus_bank_ref_47() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "47.11");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));  
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to BALINQ
      
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* */
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_retail_account_Fees_Different_Amounts_psp_gt_zero_bank_and_bear_equal_zero_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
    System.out.println(requestBody +"before issue");
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     System.out.println(response.asString() +"after issue");
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    System.out.println(requestBody +"in issue");
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_retail_account_Fees_Different_Amounts_bank_gt_zero_psp_and_bear_equal_zero_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);

    }
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_retail_account_Fees_Different_Amounts_bear_gt_zero_psp_and_bank_equal_zero_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_retail_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_gt_psp_plus_bank_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_retail_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_lt_psp_plus_bank_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_corporate_account_Fees_Different_Amounts_psp_gt_zero_bank_and_bear_equal_zero_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.6");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);

}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_corporate_account_Fees_Different_Amounts_bank_gt_zero_psp_and_bear_equal_zero_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.7");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);

    }
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_corporate_account_Fees_Different_Amounts_bear_gt_zero_psp_and_bank_equal_zero_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.8");
   double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_corporate_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_gt_psp_plus_bank_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.9");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 46: Check Balance - Testing fees with different amounts (PSP, Bank, Bear)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void miniStatement_Reversal_Testing_corporate_account_Fees_Different_Amounts_psp_and_bank_gt_zero_and_bear_lt_psp_plus_bank_ref_48() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "48.11");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);

}

/******************************************************************************************* */
// TC 49: Check Balance - Acc balance is -ve (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_retail_Account_Balance_Negative_Zero_Fees_ref_49() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "49.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 49: Check Balance - Acc balance is -ve (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_corporate_Account_Balance_Negative_Zero_Fees_ref_49() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "49.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 50: Check Balance - Meeza balance is -ve (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","meeza"})
public void CheckBalance_Meeza_Balance_Negative_ZeroFees_ref_50() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "50");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 51: Check Balance - Acc balance is -ve (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_retail_Account_Balance_Negative_WithFees_ref_51() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "51.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
         if (environment.equalsIgnoreCase("TESTING"))  

     requestBody.put("requestId", helper.generateTxRef(false));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 51: Check Balance - Acc balance is -ve (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_corporate_Account_Balance_Negative_WithFees_ref_51() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "51.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 52: Check Balance - Meeza balance is -ve (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","meeza"})
public void CheckBalance_Meeza_Balance_Negative_WithFees_ref_52() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "52");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 53: Check Mini statement - Acc balance is -ve (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_Account_Balance_Negative_ZeroFees_ref_53() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "53.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 53: Check Mini statement - Acc balance is -ve (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_Account_Balance_Negative_ZeroFees_ref_53() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "53.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 54: Check Mini statement - Meeza balance is -ve (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","meeza"})
public void MiniStatement_Meeza_Balance_Negative_ZeroFees_ref_54() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "54");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee =  Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 55: Check Mini statement - Acc balance is -ve (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_Account_Balance_Negative_WithFees_ref_55() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "55.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if (environment.equalsIgnoreCase("TESTING"))
     requestBody.put("requestId", helper.generateTxRef(false));

     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 55: Check Mini statement - Acc balance is -ve (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_Account_Balance_Negative_WithFees_ref_55() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "55.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 56: Check Mini statement - Meeza balance is -ve (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","meeza"})
public void MiniStatement_Meeza_Balance_Negative_WithFees_ref_56() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "56");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 57: Check Balance - Acc balance is Zero (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_retail_Account_Balance_Zero_ZeroFees_ref_57() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "57.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 57: Check Balance - Acc balance is Zero (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_corporate_Account_Balance_Zero_ZeroFees_ref_57() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "57.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}


/******************************************************************************************* */
// TC 58: Check Balance - Meeza balance is Zero (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","meeza"})
public void CheckBalance_Meeza_Balance_Zero_ZeroFees_ref_58() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "58");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 59: Check Balance - Acc balance is Zero (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_retail_Account_Balance_Zero_WithFees_ref_59() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "59.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if (environment.equalsIgnoreCase("TESTING"))
     requestBody.put("requestId", helper.generateTxRef(false));     
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 59: Check Balance - Acc balance is Zero (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_corporate_Account_Balance_Zero_WithFees_ref_59() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "59.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if (environment.equalsIgnoreCase("TESTING"))
     requestBody.put("requestId", helper.generateTxRef(false));     
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 60: Check Balance - Meeza balance is Zero (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","meeza"})
public void CheckBalance_Meeza_Balance_Zero_WithFees_ref_60() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "60");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 61: Check Mini statement - Acc balance is Zero (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_Account_Balance_Zero_ZeroFees_ref_61() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "61.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 61: Check Mini statement - Acc balance is Zero (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_Account_Balance_Zero_ZeroFees_ref_61() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "61.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 62: Check Mini statement - Meeza balance is Zero (Zero fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","meeza"})
public void MiniStatement_Meeza_Balance_Zero_ZeroFees_ref_62() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "62");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 63: Check Mini statement - Acc balance is Zero (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_Account_Balance_Zero_WithFees_ref_63() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "63.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if (environment.equalsIgnoreCase("TESTING"))
     requestBody.put("requestId", helper.generateTxRef(false));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 63: Check Mini statement - Acc balance is Zero (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_Account_Balance_Zero_WithFees_ref_63() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "63.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 64: Check Mini statement - Meeza balance is Zero (With fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","meeza"})
public void MiniStatement_Meeza_Balance_Zero_WithFees_ref_64() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "64");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 65: Check Balance - Acc balance is less than fees
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_retail_Account_Balance_Less_Than_Fees_ref_65() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "65.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if(environment.equalsIgnoreCase("TESTING") ) 
         requestBody.put("requestId", helper.generateTxRef(false));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 65: Check Balance - Acc balance is less than fees
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_corporate_Account_Balance_Less_Than_Fees_ref_65() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "65.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if(environment.equalsIgnoreCase("TESTING") ) 
         requestBody.put("requestId", helper.generateTxRef(false));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 66: Check Balance - Meeza balance is less than fees
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","meeza"})
public void CheckBalance_Meeza_Balance_Less_Than_Fees_ref_66() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "66");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if(environment.equalsIgnoreCase("TESTING") ) 
         requestBody.put("requestId", helper.generateTxRef(false));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 67: Check Mini statement - Acc balance is less than fees
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_retail_Account_Balance_Less_Than_Fees_ref_67() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "67.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if (environment.equalsIgnoreCase("TESTING"))
     requestBody.put("requestId", helper.generateTxRef(false));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 67: Check Mini statement - Acc balance is less than fees
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MiniStatement_corporate_Account_Balance_Less_Than_Fees_ref_67() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "67.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 68: Check Mini statement - Meeza balance is less than fees
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","meeza"})
public void MiniStatement_Meeza_Balance_Less_Than_Fees_ref_68() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "68");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 69: Check Balance - When the bank is not able to process the request due to service unavailability
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","core_down"})
public void CheckBalance_retail_account_Service_Unavailable_ref_69() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "69.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if(environment.equalsIgnoreCase("TESTING") ) 
         requestBody.put("requestId", helper.generateTxRefWhileDown(true));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}
/******************************************************************************************* */
// TC 69: Check Balance - When the bank is not able to process the request due to service unavailability
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","core_down"})
public void CheckBalance_corporate_account_Service_Unavailable_ref_69() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "69.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if(environment.equalsIgnoreCase("TESTING") ) 
         requestBody.put("requestId", helper.generateTxRefWhileDown(true));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 70: Check Balance - In case reversal has been already processed by the bank
@Test(groups = {"phase_2", "regression", "account_history", "reversal","Balinq"})
public void CheckBalance_Reversal_Retail_Account_Already_Processed_ref_70() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "70.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 70: Check Balance - In case reversal has been already processed by the bank
@Test(groups = {"phase_2", "regression", "account_history", "reversal","Balinq"})
public void CheckBalance_Reversal_Corporate_Account_Already_Processed_ref_70() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "70.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* */
// TC 71: Check Balance - In case reversal cannot be processed due to invalid original message
@Test(groups = {"phase_2", "regression", "account_history", "reversal","Balinq"})
public void CheckBalance_Reversal_Retail_account_Invalid_Original_Message_ref_71() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "71.1");
   double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to MINISTMT
       
    //String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",ConfigReader.get("invalid_original_message_id")); 
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 71: Check Balance - In case reversal cannot be processed due to invalid original message
@Test(groups = {"phase_2", "regression", "account_history", "reversal","Balinq"})
public void CheckBalance_Reversal_corporate_account_Invalid_Original_Message_ref_71() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "71.2");
   double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to MINISTMT
       
    //String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",ConfigReader.get("invalid_original_message_id")); 
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* *
// TC 72: Check Balance - The new response code shall be used by payer bank in the event the bank would like to keep receiving the same reversal from IPN
@Test(groups = {"phase_2", "regression", "account_history", "reversal"})
public void CheckBalance_Reversal_New_Response_Code_ref_72() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "72");
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateErrorCode(response, ref_number, "12038");
}*/

/******************************************************************************************* */
// TC 73: Check Mini statement - When the bank is not able to process the request due to service unavailability
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "core_down"})
public void MiniStatement_retail_Service_Unavailable_ref_73() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "73.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if(environment.equalsIgnoreCase("TESTING") ) 
         requestBody.put("requestId", helper.generateTxRefWhileDown(true));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}
/******************************************************************************************* */
// TC 73: Check Mini statement - When the bank is not able to process the request due to service unavailability
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "core_down"})
public void MiniStatement_corporate_Service_Unavailable_ref_73() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "73.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if(environment.equalsIgnoreCase("TESTING") ) 
         requestBody.put("requestId", helper.generateTxRefWhileDown(true));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList( ref_number,response, exp_balance);
}

/******************************************************************************************* */
// TC 74: Check Mini statement - In case reversal has been already processed by the bank
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void MiniStatement_Reversal_Retail_Already_Processed_ref_74() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "74.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 74: Check Mini statement - In case reversal has been already processed by the bank
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void MiniStatement_Reversal_corporate_Already_Processed_ref_74() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "74.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* */
// TC 75: Check Mini statement - In case reversal cannot be processed due to invalid original message
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void MiniStatement_Reversal_retail_Invalid_Original_Message_ref_75() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "75.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    //String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",ConfigReader.get("invalid_original_message_id")); 
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}
/******************************************************************************************* */
// TC 75: Check Mini statement - In case reversal cannot be processed due to invalid original message
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void MiniStatement_Reversal_corporate_Invalid_Original_Message_ref_75() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "75.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    //String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",ConfigReader.get("invalid_original_message_id")); 
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* *
// TC 76: Check Mini statement - The new response code shall be used by payer bank in the event the bank would like to keep receiving the same reversal from IPN
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal"})
public void MiniStatement_Reversal_New_Response_Code_ref_76() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "76");
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateErrorCode(response, ref_number, "12038");
}*/

/******************************************************************************************* */
// TC 77: Check Balance - When the bank is not able to process the request due to service unavailability (Meeza)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ", "cms_down","meeza"})
public void CheckBalance_Meeza_Service_Unavailable_ref_77() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "77");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
     if(environment.equalsIgnoreCase("TESTING") ) 
         requestBody.put("requestId", helper.generateTxRefWhileDown(true));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateBalinqResponse( response, ref_number,exp_balance);
}

/******************************************************************************************* */
// TC 70: Check Balance - In case reversal has been already processed by the bank
@Test(groups = {"phase_2", "regression", "account_history", "reversal","Balinq","meeza"})
public void CheckBalance_Reversal_meeza_Already_Processed_ref_78() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "78");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* */
// TC 71: Check Balance - In case reversal cannot be processed due to invalid original message
@Test(groups = {"phase_2", "regression", "account_history", "reversal","Balinq","meeza"})
public void CheckBalance_Reversal_meeza_Invalid_Original_Message_ref_79() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "79");
   double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "BALINQ"); // Set requestType to MINISTMT
       
    //String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",ConfigReader.get("invalid_original_message_id")); 
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* *
// TC 80: Check Balance - The new response code shall be used by payer bank in the event the bank would like to keep receiving the same reversal from IPN (Meeza)
@Test(groups = {"phase_2", "regression", "account_history", "reversal","meeza"})
public void CheckBalance_Meeza_Reversal_New_Response_Code_ref_80() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "80");
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateErrorCode(response, ref_number, "12038");
}*/

/******************************************************************************************* */
// TC 81: Check Mini statement - When the bank is not able to process the request due to service unavailability (Meeza)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"," cms_down","meeza"})
public void MiniStatement_Meeza_Service_Unavailable_ref_81() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "81");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
     double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
     double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
     double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;   
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING") ) 
            requestBody.put("requestId", helper.generateTxRefWhileDown(true));
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateHistoryList(  ref_number,response,exp_balance);
}

/******************************************************************************************* */
// TC 70: Check Balance - In case reversal has been already processed by the bank
@Test(groups = {"phase_2", "regression", "account_history", "reversal","ministatement","meeza"})
public void MiniStatement_Reversal_meeza_Already_Processed_ref_82() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "82");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",orgRequestId); // Set orgRequestId for reversal
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}

/******************************************************************************************* */
// TC 71: Check Balance - In case reversal cannot be processed due to invalid original message
@Test(groups = {"phase_2", "regression", "account_history", "reversal","ministatement","meeza"})
public void MiniStatement_Reversal_meeza_Invalid_Original_Message_ref_83() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "83");
   double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
     Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("requestType", "MINISTAT"); // Set requestType to MINISTMT
       
    //String orgRequestId = requestBody.get("requestId").toString();
     Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     requestBody=accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    requestBody.put("orgRequestId",ConfigReader.get("invalid_original_message_id")); 
    response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
     accountHistoryHelper.validateReversal( response,ref_number,org_balance);
}


/******************************************************************************************* *
// TC 84: Check Mini statement - The new response code shall be used by payer bank in the event the bank would like to keep receiving the same reversal from IPN (Meeza)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "reversal","meeza"})
public void MiniStatement_Meeza_Reversal_New_Response_Code_ref_84() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "84");
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateErrorCode(response, ref_number, "12038");
}*/
/******************************************************************************************* */
// Check Balance - Restricted/Blocked account
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_retail_Restricted_Blocked_Account_ref_85() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "85.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}
/******************************************************************************************* */
// Check Balance - Restricted/Blocked account
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_corporate_Restricted_Blocked_Account_ref_85() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "85.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}

/******************************************************************************************* */
// Check Balance - Dormant account
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Dormant_retail_Account_ref_86() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "86.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}
/******************************************************************************************* */
// Check Balance - Dormant account
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void CheckBalance_Dormant_corporate_Account_ref_86() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "86.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}

/******************************************************************************************* */
// BALINQ request using Active No Debit Retail Account and Zero fees
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","blocked"})
public void BALINQ_Active_No_Debit_Retail_Account_Zero_Fees_ref_87() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "87.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}
/******************************************************************************************* */
// BALINQ request using Active No Debit Retail Account and Zero fees
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","blocked"})
public void BALINQ_Active_No_Debit_corporate_Account_Zero_Fees_ref_87() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "87.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}


/******************************************************************************************* */
// BALINQ request using Active No Debit Retail Account with PSP fees > 0, Bank fees > 0 and Bear fees < (PSP fees + Bear fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","blocked"})
public void BALINQ_Active_No_Debit_Retail_Account_Fees_Combination_ref_88() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "88.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}
/******************************************************************************************* */
// BALINQ request using Active No Debit Retail Account with PSP fees > 0, Bank fees > 0 and Bear fees < (PSP fees + Bear fees)
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","blocked"})
public void BALINQ_Active_No_Debit_corporate_Account_Fees_Combination_ref_88() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "88.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}

/******************************************************************************************* */
// BALINQ request using Active Retail Account and mismatching mobile number
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void BALINQ_Active_Retail_Account_Mismatching_Mobile_ref_89() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "89.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}
/******************************************************************************************* */
// BALINQ request using Active Retail Account and mismatching mobile number
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ"})
public void BALINQ_Active_corporate_Account_Mismatching_Mobile_ref_89() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "89.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}


/******************************************************************************************* */
// BALINQ request using Invalid Account Type
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ","blocked"})
public void BALINQ_Invalid_Account_Type_ref_90() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "90");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}

/******************************************************************************************* */
// MINISTAT - Restricted/Blocked account
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MINISTAT_Restricted_retail_Blocked_Account_ref_91() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "91.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}
/******************************************************************************************* */
// MINISTAT - Restricted/Blocked account
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MINISTAT_Restricted_corporate_Blocked_Account_ref_91() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "91.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}

/******************************************************************************************* */
// MINISTAT - Restricted/Blocked account
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MINISTAT__retail_dormant_Account_ref_92() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "92.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}
/******************************************************************************************* */
// MINISTAT - Restricted/Blocked account
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MINISTAT_corporate_dormant_Account_ref_92() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "92.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}

/******************************************************************************************* */
// MINISTAT request using Active No Debit Retail Account and Zero fees
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","blocked"})
public void MINISTAT_Active_No_Debit_Retail_Account_Zero_Fees_ref_93() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "93.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}
/******************************************************************************************* */
// MINISTAT request using Active No Debit Retail Account and Zero fees
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","blocked"})
public void MINISTAT_Active_No_Debit_corporate_Account_Zero_Fees_ref_93() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "93.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}


/******************************************************************************************* */
// MINISTAT request using Active No Debit Retail Account with PSP fees > 0, Bank fees > 0 and Bear fees < (PSP fees + Bear fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","blocked"})
public void MINISTAT_Active_No_Debit_Retail_Account_Fees_Combination_ref_94() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "94.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}
/******************************************************************************************* */
// MINISTAT request using Active No Debit Retail Account with PSP fees > 0, Bank fees > 0 and Bear fees < (PSP fees + Bear fees)
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","blocked"})
public void MINISTAT_Active_No_Debit_corporate_Account_Fees_Combination_ref_94() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "94.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}

/******************************************************************************************* */
// MINISTAT request using Active Retail Account and mismatching mobile number
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MINISTAT_Active_Retail_Account_Mismatching_Mobile_ref_95() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "95.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}
/******************************************************************************************* */
// MINISTAT request using Active Retail Account and mismatching mobile number
@Test(groups = {"phase_2", "regression", "account_history", "ministatement"})
public void MINISTAT_Active_corporate_Account_Mismatching_Mobile_ref_95() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "95.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}

/******************************************************************************************* */
// MINISTAT request using Invalid Account Type
@Test(groups = {"phase_2", "regression", "account_history", "ministatement","blocked"})
public void MINISTAT_Invalid_Account_Type_ref_96() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "96");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}


/******************************************************************************************* */
// Meeza - BALINQ request using Active Prepaid card and mismatching linked mobile number
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ", "meeza","blocked"})
public void BALINQ_Active_Prepaid_Card_Mismatching_Mobile_ref_97() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "97");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}

/******************************************************************************************* */
// Meeza - BALINQ request using Invalid Account Type
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ", "meeza","blocked"})
public void BALINQ_Invalid_Account_Type_Meeza_ref_98() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "98");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}


/******************************************************************************************* */
// Meeza - BALINQ request using Terminated Prepaid card
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ", "meeza","blocked"})
public void BALINQ_Terminated_Prepaid_Card_ref_99() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "99");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}

/******************************************************************************************* */
// Meeza - BALINQ request using Suspended (hot) Prepaid card
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ", "meeza","blocked"})
public void BALINQ_Suspended_Hot_Prepaid_Card_ref_100() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "100");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}


/******************************************************************************************* */
// Meeza - BALINQ request using Suspended (warm) Prepaid card
@Test(groups = {"phase_2", "regression", "account_history", "BALINQ", "meeza","blocked"})
public void BALINQ_Suspended_Warm_Prepaid_Card_ref_101() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "101");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateBalinqResponse(response, ref_number, exp_balance);
}

/******************************************************************************************* */
// Meeza - MINISTAT request using Active Prepaid card and mismatching linked mobile number
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "meeza","blocked"})
public void MINISTAT_Active_Prepaid_Card_Mismatching_Mobile_ref_102() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "102");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}

/******************************************************************************************* */
// Meeza - MINISTAT request using Invalid Account Type
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "meeza","blocked"})
public void MINISTAT_Invalid_Account_Type_Meeza_ref_103() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "103");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}

/******************************************************************************************* */
// Meeza - MINISTAT request using Terminated Prepaid card
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "meeza","blocked"})
public void MINISTAT_Terminated_Prepaid_Card_ref_104() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "104");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}
/******************************************************************************************* */
// Meeza - MINISTAT request using Terminated Prepaid card
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "meeza","blocked"})
public void MINISTAT_suspended_hot__Prepaid_Card_ref_105() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "105");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}
/******************************************************************************************* */
// Meeza - MINISTAT request using Terminated Prepaid card
@Test(groups = {"phase_2", "regression", "account_history", "ministatement", "meeza","blocked"})
public void MINISTAT_suspended_warm_Prepaid_Card_ref_106() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "106");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
    double psp_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double exp_balance = org_balance - psp_fee - bank_fee + bear_fee;
    Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
    Response response = accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
    accountHistoryHelper.validateHistoryList(ref_number, response, exp_balance);
}
}