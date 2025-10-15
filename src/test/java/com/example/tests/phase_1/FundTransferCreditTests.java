package com.example.tests.phase_1;
//import java.util.HashMap;
//import java.util.HashMap;
import java.util.Map;
//import java.util.UUID;

import org.testng.annotations.*;
//import java.util.UUID;
//import org.junit.BeforeClass;
//import org.testng.Assert;
import io.restassured.response.Response;
import com.example.base.BaseTest;
import com.example.utils.ConfigReader;
//import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;

import helpers.accountDataInquiryHelper;
import helpers.fundTransferHelper;

//import com.example.utils.ConfigReader;

//import io.restassured.http.ContentType;
//import static org.hamcrest.Matchers.*;
//import static io.restassured.RestAssured.*;

public class FundTransferCreditTests extends BaseTest{
    @BeforeClass(alwaysRun = true)
    public void setUp() {
       String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("fund_transfer_credit_sheet_name");
        fundTransferHelper.set_sheet_name(sheet);
        ExcelUtils.loadExcelSheet(path, sheet);
    }

/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_active_retail_account_zero_fees_ref_112() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "112");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_active_corporate_account_zero_fees_ref_117() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "117");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_retail_account_psp_gt_0_bank_bear_zero_ref_113() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "113.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_corporate_account_psp_gt_0_bank_bear_zero_ref_113() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "113.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_retail_account_psp_bear_zero_bank_gt_0_ref_114() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "114.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_corporate_account_psp_bear_zero_bank_gt_0_ref_114() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "114.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_retail_account_psp_0_bank_0_bear_gt_0_ref_115() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "115.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_corporate_account_psp_0_bank_0_bear_gt_0_ref_115() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "115.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_retail_account_bear_fees_lt_psp_plus_bank_ref_116() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "116");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_corporate_account_bear_fees_lt_psp_plus_bank_ref_118() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "118");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_active_retail_account_mismatch_mobile_ref_119() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "119.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_active_corporate_account_mismatch_mobile_ref_119() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "119.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit","blocked"})
public void credit_no_debit_retail_account_bear_fees_lt_psp_plus_bank_ref_120() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "120.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit","blocked"})
public void credit_no_debit_corporate_account_bear_fees_lt_psp_plus_bank_ref_120() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "120.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit","blocked"})
public void credit_no_credit_retail_account_bear_fees_lt_psp_plus_bank_ref_121() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "121.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/*************************************************************************************** */
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit","blocked"})
public void credit_no_credit_corporate_account_bear_fees_lt_psp_plus_bank_ref_121() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "121.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_blocked_retail_account_bear_fees_lt_psp_plus_bank_ref_122() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "122.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/************************************************************************************************************************************* */
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_blocked_corporate_account_bear_fees_lt_psp_plus_bank_ref_122() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "122.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_closed_retail_account_bear_fees_lt_psp_plus_bank_ref_123() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "123.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/******************************************************************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_closed_corporate_account_bear_fees_lt_psp_plus_bank_ref_123() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "123.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_dormant_retail_account_bear_fees_lt_psp_plus_bank_ref_124() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "124.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/************************************************************************************************************************************* */
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_dormant_corporate_account_bear_fees_lt_psp_plus_bank_ref_124() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "124.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_invalid_retail_account_ref_125() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "125");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/******************************************************************************************************************** *
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_invalid_corporate_account_ref_125() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "125.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_duplicated_request_id_retail_ref_126() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "126.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
}
/****************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_duplicated_request_id_corporate_ref_126() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "126.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_missing_mandated_payerName_retail_ref_127() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "127.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, null);
}
/*************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_missing_mandated_payerName_corporate_ref_127() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "127.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, null);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_zero_fees_invalid_gl_retail_ref_128() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "128.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/******************************************************************************************************************************************************* */
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit"})
public void credit_zero_fees_invalid_gl_corporate_ref_128() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "128.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("GLAccount", "invalid_gl");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit","core_down"})
public void credit_active_retail_account_core_down_ref_129() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "129.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if (environment.equalsIgnoreCase("TESTING")) 
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
    
   Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/***************************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression", "fund_transfer", "Credit","core_down"})
public void credit_active_corporate_account_core_down_ref_129() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "129.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "ACCOUNT"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if (environment.equalsIgnoreCase("TESTING")) 
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_zero_fees_ref_358() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "358.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************** */
/****************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_zero_fees_ref_358() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "358.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_zero_fees_ref_358() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "358.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_zero_fees_ref_358() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "358.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************************** */

@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_zero_fees_ref_358() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "358.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_psp_gt_0_bank_bear_eq_zero_ref_359() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "359.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/******************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_psp_gt_0_bank_bear_eq_zero_ref_359() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "359.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/*************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_psp_gt_0_bank_bear_eq_zero_ref_359() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "359.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/************************************************************************************************************* */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_psp_gt_0_bank_bear_eq_zero_ref_359() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "359.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/***************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_psp_gt_0_bank_bear_eq_zero_ref_359() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "359.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}

/********************************************************************************************************************************************/
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_psp_bear_eq_zero_bank_gt_0_ref_360() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "360.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_psp_bear_eq_zero_bank_gt_0_ref_360() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "360.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/************************************************************************************************************************* */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_psp_bear_eq_zero_bank_gt_0_ref_360() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "360.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/************************************************************************************************************************* */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_psp_bear_eq_zero_bank_gt_0_ref_360() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "360.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/*********************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_psp_bear_eq_zero_bank_gt_0_ref_360() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "360.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_psp_and_bank_eq_zero_bear_gt_0_ref_361() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "361.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_psp_and_bank_eq_zero_bear_gt_0_ref_361() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "361.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_psp_and_bank_eq_zero_bear_gt_0_ref_361() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "361.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_psp_and_bank_eq_zero_bear_gt_0_ref_361() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "361.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/**************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_psp_and_bank_eq_zero_bear_gt_0_ref_361() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "361.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_bear_fees_gt_psp_plus_bank_ref_362() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "362.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_bear_fees_gt_psp_plus_bank_ref_362() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "362.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************* */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_bear_fees_gt_psp_plus_bank_ref_362() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "362.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_bear_fees_gt_psp_plus_bank_ref_362() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "362.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_bear_fees_gt_psp_plus_bank_ref_362() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "362.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_bear_fees_lt_psp_plus_bank_ref_363() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "363.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_bear_fees_lt_psp_plus_bank_ref_363() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "363.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_bear_fees_lt_psp_plus_bank_ref_363() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "363.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_bear_fees_lt_psp_plus_bank_ref_363() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "363.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/******************************************************************************************************************************************************* */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_bear_fees_lt_psp_plus_bank_ref_363() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "363.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_invalid_gl_ref_364() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "364.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_invalid_gl_ref_364() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "364.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/*********************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_invalid_gl_ref_364() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "364.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/************************************************************************************************ */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_invalid_gl_ref_364() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "364.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/*******************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_invalid_gl_ref_364() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "364.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_missing_gl_ref_365() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "365.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("debitPoolAccount");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_missing_gl_ref_365() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "365.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("debitPoolAccount");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_missing_gl_ref_365() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "365.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("debitPoolAccount");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_missing_gl_ref_365() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "365.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("debitPoolAccount");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_missing_gl_ref_365() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "365.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("debitPoolAccount");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_prepaid_card_duplicated_request_id_ref_366() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "366.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_retail_debit_card_duplicated_request_id_ref_366() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "366.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_corporate_debit_card_duplicated_request_id_ref_366() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "366.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_retail_credit_card_duplicated_request_id_ref_366() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "366.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_corporate_credit_card_duplicated_request_id_ref_366() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "366.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_expired_prepaid_card_ref_367() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "367.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_expired_retail_debit_card_ref_367() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "367.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_expired_corporate_debit_card_ref_367() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "367.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_expired_retail_credit_card_ref_367() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "367.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_expired_corporate_credit_card_ref_367() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "367.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_suspended_hot_prepaid_card_ref_368() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "368.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}

/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_suspended_warm_prepaid_card_ref_369() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "369.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}

/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_terminated_prepaid_card_ref_370() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "370.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_terminated_retail_debit_card_ref_370() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "370.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_terminated_corporate_debit_card_ref_370() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "370.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_terminated_retail_credit_card_ref_370() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "370.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_terminated_corporate_credit_card_ref_370() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "370.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","cms_down"})
public void credit_active_prepaid_card_cms_down_ref_371() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "371.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
    requestBody.put("requestId", helper.generateTxRefWhileDown(true));

    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
 /****************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","cms_down"})
public void credit_active_retail_debit_card_cms_down_ref_371() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "371.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
    requestBody.put("requestId", helper.generateTxRefWhileDown(true));    
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","cms_down"})
public void credit_active_corporate_debit_card_cms_down_ref_371() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "371.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
    requestBody.put("requestId", helper.generateTxRefWhileDown(true));    
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","cms_down"})
public void credit_active_retail_credit_card_cms_down_ref_371() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "371.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
    requestBody.put("requestId", helper.generateTxRefWhileDown(true));    
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/****************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","cms_down"})
public void credit_active_corporate_credit_card_cms_down_ref_371() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "371.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
    requestBody.put("requestId", helper.generateTxRefWhileDown(true));    
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_additional_parameters_ref_372() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "372.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("extraParam", "extraValue");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/**************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_additional_parameters_ref_372() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "372.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("extraParam", "extraValue");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/**************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_additional_parameters_ref_372() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "372.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("extraParam", "extraValue");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/**************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_additional_parameters_ref_372() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "372.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("extraParam", "extraValue");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/******************************************************************************************************************************* */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_additional_parameters_ref_372() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "372.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("extraParam", "extraValue");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit","blocked"})
public void credit_active_prepaid_card_mismatching_mobile_ref_373() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "373.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_mismatching_mobile_ref_373() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "373.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/*************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_mismatching_mobile_ref_373() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "373.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/*************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_mismatching_mobile_ref_373() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "373.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/*************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_mismatching_mobile_ref_373() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "373.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    String exp_name = ExcelUtils.getCellData(ref_number, "payeeName");
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_prepaid_card_missing_mandated_payerName_ref_374() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "374.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, null);
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_debit_card_missing_mandated_payerName_ref_374() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "374.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, null);
}
/******************************************************************************************************************* */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_debit_card_missing_mandated_payerName_ref_374() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "374.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, null);
}
/******************************************************************************************************************* */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_retail_credit_card_missing_mandated_payerName_ref_374() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "374.4");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, null);
}
/************************************************************************************************************************** */
@Test(groups = {"phase_1", "regression","fund_transfer", "Credit"})
public void credit_active_corporate_credit_card_missing_mandated_payerName_ref_374() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "374.5");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "creditAccountId"), "CARD"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance + amount;
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
    fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, null);
}
/********************************************************************************************************************************************/

}
    

