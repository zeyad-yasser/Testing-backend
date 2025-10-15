package com.example.tests.phase_1;

import com.example.base.BaseTest;
import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;

import helpers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.*;
import io.restassured.response.Response;

public class CheckStatusTests extends BaseTest {
    private String  environment;
    @BeforeClass(alwaysRun = true)
    public void setUp() {
        String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("check_status_sheet_name");
        environment=ConfigReader.get("Environment");

        ExcelUtils.loadExcelSheet(path, sheet);
    }
   /********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "check_status"})
    public void using_Retail_Account_with_no_mobile_number_ref_30() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","30.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "ACCOUNT"));
        double expected_balance = org_balance + Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        Map<String,Object> requestBody=checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        requestBody.remove("payerMobileNumber");
        Response response;        
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);
        }
        else
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,expected_balance);
    }
    /********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "check_status"})
    public void using_corporate_Account_with_no_mobile_number_ref_30() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","30.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "ACCOUNT"));
        double expected_balance = org_balance + Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        Map<String,Object> requestBody=checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        requestBody.remove("payerMobileNumber");
         Response response;        
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);
        }
        else
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,expected_balance);
    }
    /********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "check_status"})
    public void using_Retail_debit_card_with_no_mobile_number_ref_30() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","30.3");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "CARD"));
        double expected_balance = org_balance + Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        Map<String,Object> requestBody=checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        requestBody.remove("payerMobileNumber");
        Response response;        
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);
        }
        else
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,expected_balance);
    }
    /********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "check_status"})
    public void using_corporate_debit_card_with_no_mobile_number_ref_30() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","30.4");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "CARD"));
        double expected_balance = org_balance + Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        Map<String,Object> requestBody=checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        requestBody.remove("payerMobileNumber");
        Response response;        
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);
        }
        else
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,expected_balance);
    }

/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "check_status"})
    public void using_credit_card_with_no_mobile_number_ref_30() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","30.5");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "CARD"));
        double expected_balance = org_balance + Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        Map<String,Object> requestBody=checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        requestBody.remove("payerMobileNumber");
        Response response;        
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);
        }
        else
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,expected_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "check_status"})
    public void using_prepaid_card_with_no_mobile_number_ref_31() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","31");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "CARD"));
        double expected_balance = org_balance + Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        Map<String,Object> requestBody=checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        requestBody.remove("payerMobileNumber");
        Response response;        
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);
        }
        else
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,expected_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "check_status"})
    public void using_corporate_Account_with_mobile_number_ref_33() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","33");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "ACCOUNT"));
        double expected_balance = org_balance + Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        Map<String,Object> requestBody=checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        Response response;        
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);
        }
        else
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,expected_balance);
    }

    
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return","check_status"})
    public void online_return_using_Retail_Account_with_fees_number_ref_47() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","47.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        Map<String,Object> requestBody=new HashMap<>();
        Response response;
        if(environment.equalsIgnoreCase("TESTING")){
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number,true,true);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);        
        }
         else {
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        }
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,org_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return","check_status"})
    public void online_return_using_Corporate_Account_with_fees_number_ref_47() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","47.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        Map<String,Object> requestBody=new HashMap<>();
        Response response;
        if(environment.equalsIgnoreCase("TESTING")){
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number,true,true);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);        
        }
         else {
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        }
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,org_balance);
    }

/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return","check_status"})
    public void online_return_using_prepaid_card_with_fees_number_ref_48() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","48");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
        Map<String,Object> requestBody=new HashMap<>();
        Response response;
        if(environment.equalsIgnoreCase("TESTING")){
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number,true,true);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);        
        }
         else {
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        }
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,org_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return","check_status"})
    public void online_return_using_Retail_Account_without_fees_number_ref_49() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","49.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        Map<String,Object> requestBody=new HashMap<>();
        Response response;
        if(environment.equalsIgnoreCase("TESTING")){
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number,true,true);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);        
        }
         else {
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        }
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,org_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return","check_status"})
    public void online_return_using_Corporate_Account_without_fees_number_ref_49() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","49.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        Map<String,Object> requestBody=new HashMap<>();
        Response response;
        if(environment.equalsIgnoreCase("TESTING")){
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number,true,true);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);        
        }
         else {
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        }
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,org_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return","check_status"})
    public void online_return_using_prepaid_card_without_fees_number_ref_50() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","50");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
        Map<String,Object> requestBody=new HashMap<>();
        Response response;
        if(environment.equalsIgnoreCase("TESTING")){
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number,true,true);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody,true);        
        }
         else {
         requestBody=checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response=checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        }
        checkStatusHelper.validateCheckStatusResponse(response, ref_number,org_balance);
    }
/********************************************************************************************************************************************
    @Test(groups = {"first_50", "regression", "refund","check_status"})
    public void check_status_using_prepaid_card_with_fees_number_ref_51() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","51");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "CARD"));
        Response response=checkStatusHelper.sendCheckStatusReturnRequestUsingExcel(ref_number,ConfigReader.get("check_status_sheet_name"));
        checkStatusHelper.validateCheckStatusOnlineReturnResponse(response, ref_number,org_balance);
    }*/
/****************************************************************** */
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_zero_fees_retail_ref_130() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "130.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_zero_fees_corporate_ref_130() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "130.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_bear_fees_lt_psp_plus_bank_retail_ref_131() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "131.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_bear_fees_lt_psp_plus_bank_corporate_ref_131() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "131.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_mismatch_mobile_zero_fees_retail_ref_132() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "132.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_mismatch_mobile_zero_fees_corporate_ref_132() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "132.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}

/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status","online_return"})
public void check_status_already_successful_original_txn_retail_ref_133() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "133");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number, true, true);
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status","online_return"})
public void check_status_already_successful_original_txn_corporate_ref_135() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "135");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number, true, true);
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status","online_return"})
public void check_status_failed_original_txn_retail_ref_134() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "134.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number, true, false);
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, false);
    } else {
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status","online_return"})
public void check_status_failed_original_txn_corporate_ref_134() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "134.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number, true, false);
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, false);
    } else {
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}

/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_no_debit_retail_bear_fees_lt_psp_plus_bank_retail_ref_136() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "136.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestBody.remove("debitAccountId");
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
    requestBody.remove("debitAccountId");
    
    response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_no_debit_retail_bear_fees_lt_psp_plus_bank_corporate_ref_136() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "136.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestBody.remove("debitAccountId");
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
    requestBody.remove("debitAccountId");
    
    response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_no_credit_retail_bear_fees_lt_psp_plus_bank_retail_ref_137() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "137.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestBody.remove("creditAccountId");
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
    requestBody.remove("creditAccountId");
    
    response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_no_credit_retail_bear_fees_lt_psp_plus_bank_corporate_ref_137() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "137.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestBody.remove("creditAccountId");
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
    requestBody = checkStatusHelper.getCheckStatusReturnRequestBodyUsingExcel(ref_number);
    requestBody.remove("creditAccountId");
    
    response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_duplicated_request_id_retail_ref_138() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "138.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response1, response2;
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel_testing(ref_number, true, true);
        response1 = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
        response2 = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        response1 = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        response2 = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response2, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_duplicated_request_id_corporate_ref_138() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "138.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
    Response response1, response2;
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel_testing(ref_number, true, true);
        response1 = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
        response2 = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
        response1 = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
        response2 = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response2, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_missing_transaction_type_retail_ref_139() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "139.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.remove("txnType");
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        requestBody.remove("txnType");
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_missing_transaction_type_corporate_ref_139() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "139.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.remove("txnType");
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        requestBody.remove("txnType");
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_closed_retail_bear_fees_lt_psp_plus_bank_retail_ref_140() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "140.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_closed_bear_fees_lt_psp_plus_bank_corporate_ref_140() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "140.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_blocked_retail_bear_fees_lt_psp_plus_bank_retail_ref_141() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "141.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_blocked_bear_fees_lt_psp_plus_bank_corporate_ref_141() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "141.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_dormant_retail_bear_fees_lt_psp_plus_bank_retail_ref_142() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "142.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_dormant_bear_fees_lt_psp_plus_bank_corporate_ref_142() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "142.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_invalid_retail_bear_fees_lt_psp_plus_bank_retail_ref_143() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "143.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_non_existing_original_txn_invalid_bear_fees_lt_psp_plus_bank_corporate_ref_143() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "143.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status", "core_down"})
public void check_status_non_existing_original_txn_core_down_retail_ref_144() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "144.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status", "core_down"})
public void check_status_non_existing_original_txn_core_down_corporate_ref_144() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "144.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    Map<String, Object> requestBody = new HashMap<>();
        requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);

    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_prepaid_card_non_existing_txn_zero_fees_ref_375() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "375.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************* */

@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_debit_card_non_existing_txn_zero_fees_ref_375() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "375.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************* */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_debit_card_non_existing_txn_zero_fees_ref_375() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "375.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************* */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_credit_card_non_existing_txn_zero_fees_ref_375() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "375.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************* */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_credit_card_non_existing_txn_zero_fees_ref_375() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "375.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
// Repeat for TC 376–385

@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_prepaid_card_non_existing_txn_bear_fees_lt_psp_plus_bank_fees_ref_376() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "376.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_debit_card_non_existing_txn_bear_fees_lt_psp_plus_bank_fees_ref_376() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "376.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/*************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_debit_card_non_existing_txn_bear_fees_lt_psp_plus_bank_fees_ref_376() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "376.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/*************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_credit_card_non_existing_txn_bear_fees_lt_psp_plus_bank_fees_ref_376() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "376.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/*************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_credit_card_non_existing_txn_bear_fees_lt_psp_plus_bank_ref_376() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "376.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_prepaid_card_mismatch_mobile_ref_377() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "377.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_debit_card_mismatch_mobile_ref_377() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "377.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/*************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_debit_card_mismatch_mobile_ref_377() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "377.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/*************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_credit_card_mismatch_mobile_ref_377() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "377.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/*************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_credit_card_mismatch_mobile_ref_377() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "377.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    Response response;
    if(environment.equalsIgnoreCase("TESTING")){
        response = checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true);
    } else {
        response = checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    }
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_prepaid_card_successful_existing_txn_ref_378() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "378.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "SUCCESS");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_debit_card_successful_existing_txn_ref_378() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "378.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "SUCCESS");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_debit_card_successful_existing_txn_ref_378() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "378.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "SUCCESS");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_credit_card_successful_existing_txn_ref_378() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "378.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "SUCCESS");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_credit_card_successful_existing_txn_ref_378() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "378.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "SUCCESS");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_prepaid_card_failed_existing_txn_ref_379() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "379.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "FAILED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_debit_card_failed_existing_txn_ref_379() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "379.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "FAILED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_debit_card_failed_existing_txn_ref_379() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "379.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "FAILED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_retail_credit_card_failed_existing_txn_ref_379() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "379.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "FAILED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_active_corporate_credit_card_failed_existing_txn_ref_379() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "379.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("originalTxnStatus", "FAILED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_expired_prepaid_card_bear_fees_non_existing_txn_ref_380() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "380.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("cardStatus", "EXPIRED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_expired_retail_debit_card_bear_fees_non_existing_txn_ref_380() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "380.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("cardStatus", "EXPIRED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_expired_corporate_debit_card_bear_fees_non_existing_txn_ref_380() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "380.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("cardStatus", "EXPIRED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_expired_retail_credit_card_bear_fees_non_existing_txn_ref_380() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "380.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("cardStatus", "EXPIRED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
@Test(groups = {"phase_1", "regression", "check_status"})
public void check_status_expired_corporate_credit_card_bear_fees_non_existing_txn_ref_380() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "380.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    Map<String, Object> requestBody = checkStatusHelper.getCheckStatusRequestBodyUsingExcel(ref_number);
    requestBody.put("cardStatus", "EXPIRED");
    Response response = environment.equalsIgnoreCase("TESTING") ?
        checkStatusHelper.sendCheckStatusRequestUsingBody_Testing(requestBody, true) :
        checkStatusHelper.sendCheckStatusRequestUsingBody(requestBody);
    checkStatusHelper.validateCheckStatusResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/

}
