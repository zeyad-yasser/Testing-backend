package com.example.tests;

import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.*;
import com.example.base.BaseTest;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;
import com.example.utils.ConfigReader;

import helpers.accountDataInquiryHelper;
import helpers.onlineReturnHelper;
import io.restassured.response.Response;

public class OnlineReturnTests extends BaseTest {
    @BeforeClass(alwaysRun = true)
    public void setUp() {
       String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("online_return_sheet_name");
        ExcelUtils.loadExcelSheet(path, sheet);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return"})
        public void using_Retail_Account_without_fees_number_ref_41() {
        Map<String, Object> requestbody=new HashMap<>();
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","41.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        if(environment.equalsIgnoreCase("STAGING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
        else if(environment.equalsIgnoreCase("TESTING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number,true,true);     
        Response response=onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
        onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
    
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return"})
    public void using_corporate_Account_without_fees_number_ref_41() {
        Map<String, Object> requestbody=new HashMap<>();
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","41.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        if(environment.equalsIgnoreCase("STAGING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
        else if(environment.equalsIgnoreCase("TESTING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number,true,true);     
        Response response=onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
        onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return"})
    public void using_prepaid_card_without_fees_number_ref_42() {
        Map<String, Object> requestbody=new HashMap<>();
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","42");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
        if(environment.equalsIgnoreCase("STAGING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
        else if(environment.equalsIgnoreCase("TESTING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number,true,true);     
        Response response=onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
        onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return"})
    public void using_Retail_Account_with_fees_number_ref_43() {
        Map<String, Object> requestbody=new HashMap<>();
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","43.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        if(environment.equalsIgnoreCase("STAGING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
        else if(environment.equalsIgnoreCase("TESTING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number,true,true);     
        Response response=onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
        onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return"})
    public void using_corporate_Account_with_fees_number_ref_43() {
        Map<String, Object> requestbody=new HashMap<>();
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","43.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        if(environment.equalsIgnoreCase("STAGING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
        else if(environment.equalsIgnoreCase("TESTING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number,true,true);     
        Response response=onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
        onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "online_return"})
    public void using_prepaid_card_with_fees_number_ref_44() {
        Map<String, Object> requestbody=new HashMap<>();
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","44");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
        if(environment.equalsIgnoreCase("STAGING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
        else if(environment.equalsIgnoreCase("TESTING"))
        requestbody=onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number,true,true);     
        Response response=onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
        onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
    }
    /****************************************************************************************************/
    /********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_retail_account_non_existing_original_debit_id_bear_fees_lt_psp_plus_bank_ref_154() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "154.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.remove("orgRequestId");

        Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_corporate_account_non_existing_original_debit_id_bear_fees_lt_psp_plus_bank_ref_154() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "154.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.remove("orgRequestId");

        Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/******************************************************************************************* */
@Test(groups = {  "regression", "online_return"})
public void credit_return_retail_account_failed_original_debit_id_zero_fees_ref_155() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "155.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, false, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_corporate_account_failed_original_debit_id_zero_fees_ref_155() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "155.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, false, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_retail_account_successful_original_debit_id_zero_fees_ref_156() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "156.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_corporate_account_successful_original_debit_id_zero_fees_ref_156() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "156.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/*************************************************************************************************************************************** */
@Test(groups = {  "regression", "online_return"})
public void credit_return_retail_account_successful_original_debit_id_mismatching_mobile_ref_157() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "157.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/*************************************************************************************************************************************** */
@Test(groups = {  "regression", "online_return"})
public void credit_return_corporate_account_successful_original_debit_id_mismatching_mobile_ref_157() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "157.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_retail_account_duplicated_request_id_ref_158() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "158.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response1 = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    Response response2 = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response2, ref_number, org_balance);

}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_corporate_account_duplicated_request_id_ref_158() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "158.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response1 = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    Response response2 = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response2, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_retail_account_missing_credit_account_id_ref_159() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "159.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.remove("creditAccountId");
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_corporate_account_missing_credit_account_id_ref_159() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "159.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.remove("creditAccountId");
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************

@Test(groups = {  "regression", "online_return"})
public void credit_return_successful_original_credit_id_zero_fees_ref_160() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "160");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
*/
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_retail_account_successful_original_transaction_active_no_credit_bear_fees_lt_psp_plus_bank_ref_161() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "161.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return"})
public void credit_return_corporate_account_successful_original_transaction_active_no_credit_bear_fees_lt_psp_plus_bank_ref_161() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "161.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return", "core_down"})
public void credit_return_retail_account_non_existing_original_debit_id_core_down_ref_162() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "162.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.put("requestId", helper.generateTxRefWhileDown(true));
    requestbody.remove("orgRequestId");

    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/
@Test(groups = {  "regression", "online_return", "core_down"})
public void credit_return_corporate_account_non_existing_original_debit_id_core_down_ref_162() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "162.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.put("requestId", helper.generateTxRefWhileDown(true));
    requestbody.remove("orgRequestId");
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}

/********************************************************************************************************************************************/
// Repeat the same pattern for the CMS test cases (TC 395–403):

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_non_existing_original_debit_id_zero_fees_ref_395() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "395");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_failed_existing_original_debit_id_zero_fees_ref_396() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "396");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_successful_existing_original_debit_id_zero_fees_ref_397() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "397");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_bear_fees_lt_psp_plus_bank_successful_existing_original_debit_id_ref_398() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "398");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_successful_existing_original_debit_id_mismatching_mobile_ref_399() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "399");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.put("mobileNumber", "mismatched_mobile");
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_duplicated_request_id_ref_400() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "400");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response1 = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    Response response2 = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response2, ref_number, org_balance);
}

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_successful_existing_original_debit_id_missing_credit_account_id_ref_401() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "401");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.remove("creditAccountId");
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_successful_existing_original_credit_id_zero_fees_ref_402() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "402");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}

@Test(groups = {"cms", "regression", "online_return"})
public void credit_return_active_prepaid_successful_existing_original_debit_id_cms_down_ref_403() {
    Map<String, Object> requestbody = new HashMap<>();
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "403");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String environment = ConfigReader.get("Environment");
    if (environment.equalsIgnoreCase("STAGING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel(ref_number);
    else if (environment.equalsIgnoreCase("TESTING"))
        requestbody = onlineReturnHelper.getOnlineReturnRequestBodyUsingExcel_testing(ref_number, true, true);
    requestbody.put("simulateCMSDown", true);
    Response response = onlineReturnHelper.sendOnlineReturnRequestUsingBody(requestbody);
    onlineReturnHelper.validateOnlineReturnResponse(response, ref_number, org_balance);
}
/********************************************************************************************************************************************/

}
