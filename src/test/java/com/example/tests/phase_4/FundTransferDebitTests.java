package com.example.tests.phase_4;

//import java.util.HashMap;
//import java.util.HashMap;
import java.util.Map;
//import java.util.UUID;
import java.util.UUID;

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
import helpers.reversalHelper;

//import com.example.utils.ConfigReader;

//import io.restassured.http.ContentType;
//import static org.hamcrest.Matchers.*;
//import static io.restassured.RestAssured.*;

    
public class FundTransferDebitTests extends BaseTest {

    @BeforeClass(alwaysRun = true)
    public void setUp() {
       String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("fund_transfer_debit_sheet_name");
        ExcelUtils.loadExcelSheet(path, sheet);
        fundTransferHelper.set_sheet_name(sheet);
    }

    /********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void using_account_with_relation_type_P_with_mobile_number_ref_500() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","500");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName");
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        requestBody.remove("payeeMobileNumber");
        
        System.out.println("here we are in row number : "+(ref_number+2)+" and request body is : "+requestBody);
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_sufficient_balance_zero_fees_ref_56() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","56.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_sufficient_balance_zero_fees_ref_56() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","56.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_sufficient_balance_psp_fees_gt_0_bank_fees_and_bear_fees_eq_0_ref_57() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","57.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_sufficient_balance_psp_fees_gt_0_bank_fees_and_bear_fees_eq_0_ref_57() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","57.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_sufficient_balance_bank_fees_gt_0_psp_fees_and_bear_fees_eq_0_ref_58() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","58.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_sufficient_balance_bank_fees_gt_0_psp_fees_and_bear_fees_eq_0_ref_58() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","58.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_sufficient_balance_bank_fees_eq_0_psp_fees_eq_0_and_bear_fees_gt_0_ref_59() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","59.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_sufficient_balance_bank_fees_eq_0_psp_fees_eq_0_and_bear_fees_gt_0_ref_59() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","59.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_sufficient_balance_bear_fees_gt_psp_plus_bank_fees_ref_60() {
       int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","60.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_sufficient_balance_bear_fees_gt_psp_plus_bank_fees_ref_60() {
       int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","60.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_sufficient_balance_bear_fees_lt_psp_plus_bank_fees_ref_61() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","61.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_sufficient_balance_bear_fees_lt_psp_plus_bank_fees_ref_61() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","61.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_no_balance_zero_fees_ref_62() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","62.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_no_balance_zero_fees_ref_62() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","62.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_no_balance_bear_fees_lt_psp_plus_bank_fees_ref_63() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","63.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_no_balance_bear_fees_lt_psp_plus_bank_fees_ref_63() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","63.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_with_sufficient_balance_and_mismatching_linked_mobile_number_ref_64() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","64.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_with_sufficient_balance_and_mismatching_linked_mobile_number_ref_64() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","64.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_not_supported_account_ref_65() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","65");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }

/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_retail_account_using_duplicated_request_id_ref_66() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","66.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_corporate_account_using_duplicated_request_id_ref_66() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","66.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit","core_down"})
    public void debit_transaction_using_active_retail_account_number_while_core_down_ref_67() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","67.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit","core_down"})
    public void debit_transaction_using_active_corporate_account_number_while_core_down_ref_67() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","67.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }

/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_retail_account_number_with_missing_payer_name_ref_68() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","68.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        requestBody.remove("payerName");
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_corporate_account_number_with_missing_payer_name_ref_68() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","68.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        requestBody.remove("payerName");
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_no_debit_retail_account_and_bear_lt_psp_plus_bank_ref_69() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","69.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        
        requestBody.remove("debitAccountId");
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
    }
/********************************************************************************************************************************************
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_active_no_debit_corporate_account_and_bear_lt_psp_plus_bank_ref_69() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","69.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        
        requestBody.remove("debitAccountId");
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_dormant_retail_account_number_ref_70() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","70.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
    public void debit_transaction_using_dormant_corporate_account_number_ref_70() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","70.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","debit"})
    public void debit_request_using_restricted_blocked_retail_account_TC_71() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","71.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","debit"})
    public void debit_request_using_restricted_blocked_corporate_account_TC_71() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","71.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","debit"})
    public void debit_request_using_closed_retail_account_TC_72() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","72.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","debit"})
    public void debit_request_using_closed_corporate_account_TC_72() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","72.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************
    @Test(groups = {"phase_4", "regression", "fund_transfer","debit"})
    public void debit_request_using_active_corporate_account_bear_fees_lt_bank_fees_plus_psp_fees_TC_73() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","73");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name);
    }
/*******************************************************************************************************************************************/
    @Test(groups = {"phase_4", "regression", "fund_transfer","debit"})
    public void debit_request_using_active_retail_account_sufficient_balance_zero_fees_invalid_gl_account_number_TC_74() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","74");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true)); // 37 digits
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);

        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name); 
        }
        else{
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,exp_balance,exp_name);
        }
    }
/********************************************************************************************************************************************/
// TC 306: DEBIT request using Active Prepaid card with sufficient balance and Zero fees
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_sufficient_balance_zero_fees_ref_306() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "306.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 306: DEBIT request using Active Prepaid card with sufficient balance and Zero fees
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_sufficient_balance_zero_fees_ref_306() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "306.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 306: DEBIT request using Active Prepaid card with sufficient balance and Zero fees
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_corporate_debit_card_sufficient_balance_zero_fees_ref_306() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "306.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 307: DEBIT request using Active Prepaid card with sufficient balance, PSP fees > 0, Bank fees = 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_psp_fees_gt_0_bank_bear_zero_ref_307() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "307.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 307: DEBIT request using Active Prepaid card with sufficient balance, PSP fees > 0, Bank fees = 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_psp_fees_gt_0_bank_bear_zero_ref_307() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "307.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 307: DEBIT request using Active Prepaid card with sufficient balance, PSP fees > 0, Bank fees = 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_corporate_debit_card_psp_fees_gt_0_bank_bear_zero_ref_307() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "307.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 308: DEBIT request using Active Prepaid card with sufficient balance, PSP fees = 0, Bank fees > 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_bank_fees_gt_0_psp_bear_zero_ref_308() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "308.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 308: DEBIT request using Active Prepaid card with sufficient balance, PSP fees = 0, Bank fees > 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_bank_fees_gt_0_psp_bear_zero_ref_308() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "308.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 308: DEBIT request using Active Prepaid card with sufficient balance, PSP fees = 0, Bank fees > 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_corporate_debit_card_bank_fees_gt_0_psp_bear_zero_ref_308() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "308.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 309: DEBIT request using Active Prepaid card with sufficient balance, PSP fees = 0, Bank fees = 0 and Bear fees > 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_bear_fees_gt_0_psp_bank_zero_ref_309() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "309.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        System.out.println(requestBody+"tc_309.1");
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 309: DEBIT request using Active Prepaid card with sufficient balance, PSP fees = 0, Bank fees = 0 and Bear fees > 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_bear_fees_gt_0_psp_bank_zero_ref_309() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "309.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 309: DEBIT request using Active Prepaid card with sufficient balance, PSP fees = 0, Bank fees = 0 and Bear fees > 0
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_corporate_debit_card_bear_fees_gt_0_psp_bank_zero_ref_309() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "309.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 310: DEBIT request using Active Prepaid card with sufficient balance and Bear fees > (PSP fees + Bank fees)
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_bear_fees_gt_psp_plus_bank_ref_310() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "310.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
                System.out.println(requestBody+"tc_310.1");

        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }

}
/************************************************************************************************************************ */
// TC 310: DEBIT request using Active Prepaid card with sufficient balance and Bear fees > (PSP fees + Bank fees)
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_bear_fees_gt_psp_plus_bank_ref_310() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "310.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }

/********************************************************************************************** */}
// TC 310: DEBIT request using Active Prepaid card with sufficient balance and Bear fees > (PSP fees + Bank fees)
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_corporate_debit_card_bear_fees_gt_psp_plus_bank_ref_310() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "310.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 311: DEBIT request using Active Prepaid card with sufficient balance and Bear fees < (PSP fees + Bank fees)
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_bear_fees_lt_psp_plus_bank_ref_311() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "311.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 311: DEBIT request using Active Prepaid card with sufficient balance and Bear fees < (PSP fees + Bank fees)
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_bear_fees_lt_psp_plus_bank_ref_311() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "311.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 311: DEBIT request using Active Prepaid card with sufficient balance and Bear fees < (PSP fees + Bank fees)
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_corporate_debit_card_bear_fees_lt_psp_plus_bank_ref_311() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "311.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 312: DEBIT request using Active Prepaid card with No Balance and Zero fees
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_no_balance_zero_fees_ref_312() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "312.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 312: DEBIT request using Active Prepaid card with No Balance and Zero fees
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_no_balance_zero_fees_ref_312() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "312.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 312: DEBIT request using Active Prepaid card with No Balance and Zero fees
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_corporate_debit_card_no_balance_zero_fees_ref_312() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "312.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 313: DEBIT request using Active Prepaid card with sufficient balance, Bear fees < (PSP fees + Bank fees) and Invalid GL account
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_bear_fees_lt_psp_plus_bank_invalid_gl_ref_313() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "313.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 313: DEBIT request using Active Prepaid card with sufficient balance, Bear fees < (PSP fees + Bank fees) and Invalid GL account
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_bear_fees_lt_psp_plus_bank_invalid_gl_ref_313() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "313.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 314: DEBIT request with Missing GL Account
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_missing_gl_account_ref_314() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "314");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("debitAccountId");

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 315: DEBIT request using Active Prepaid card with sufficient balance and mismatching linked mobile number
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_prepaid_card_mismatching_mobile_ref_315() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "315.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 315: DEBIT request using Active Prepaid card with sufficient balance and mismatching linked mobile number
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_retail_debit_card_mismatching_mobile_ref_315() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "315.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 315: DEBIT request using Active Prepaid card with sufficient balance and mismatching linked mobile number
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_active_corporate_debit_card_mismatching_mobile_ref_315() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "315.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 316: DEBIT request using duplicated request id
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_prepaid_card_duplicated_request_id_ref_316() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "316.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response1, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
         response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response1, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 316: DEBIT request using duplicated request id
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_retail_debit_card_duplicated_request_id_ref_316() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "316.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response1, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
         response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response1, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 316: DEBIT request using duplicated request id
@Test(groups = {"phase_4", "regression", "fund_transfer", "Debit"})
public void debit_corporate_debit_card_duplicated_request_id_ref_316() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "316.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee"));
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee"));
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee"));
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount"));
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response1, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
         response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response1, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_expired_prepaid_card_ref_317() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "317.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_expired_retail_debit_card_ref_317() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "317.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_suspended_hot_prepaid_card_ref_318() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "318");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_suspended_warm_prepaid_card_ref_319() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "319");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_terminated_prepaid_card_ref_320() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "320.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_terminated_debit_card_ref_320() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "320.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","cms_down"})
public void debit_transaction_using_active_prepaid_card_cms_down_ref_321() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "321.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","cms_down"})
public void debit_transaction_using_active_retail_debit_card_cms_down_ref_321() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "321.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_active_prepaid_card_missing_payer_name_ref_322() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "322.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_active_retail_debit_card_missing_payer_name_ref_322() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "322.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_active_corporate_debit_card_missing_payer_name_ref_322() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "322.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.remove("payerName");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_active_prepaid_card_additional_fields_ref_323() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "323.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("extraField", "extraValue");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_active_retail_debit_card_additional_fields_ref_323() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "323.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("extraField", "extraValue");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit"})
public void debit_transaction_using_active_corporate_debit_card_additional_fields_ref_323() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "323.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(ref_number);
    requestBody.put("extraField", "extraValue");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/****************************************************************************************************** */
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_using_active_retail_account_with_existing_org_txn_id_ref_75() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "75.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    //double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number,true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_using_active_corporate_account_with_existing_org_txn_id_ref_75() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "75.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    //double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number,true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_using_active_retail_account_psp_fees_gt_0_bank_fees_and_bear_fees_eq_0_ref_76() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "76.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_using_active_corporate_account_psp_fees_gt_0_bank_fees_and_bear_fees_eq_0_ref_76() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "76.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_using_active_retail_account_bank_fees_gt_0_psp_fees_and_bear_fees_eq_0_ref_77() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "77.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_using_active_corporate_account_bank_fees_gt_0_psp_fees_and_bear_fees_eq_0_ref_77() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "77.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_using_active_retail_account_bear_fees_gt_psp_plus_bank_fees_ref_78() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "78.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_using_active_corporate_account_bear_fees_gt_psp_plus_bank_fees_ref_78() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "78.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_account_using_duplicated_request_id_ref_79() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "79.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_account_using_duplicated_request_id_ref_79() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "79.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_account_using_already_reversed_existing_debit_txn_id_ref_80() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "80.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", UUID.randomUUID().toString());
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_account_using_already_reversed_existing_debit_txn_id_ref_80() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "80.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", UUID.randomUUID().toString());
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_account_using_non_existing_original_debit_txn_id_ref_81() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "81");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    requestBody.remove("orgTxnId");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_account_using_existing_original_debit_txn_id_while_core_down_ref_82() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "82.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_account_using_existing_original_debit_txn_id_while_core_down_ref_82() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "82.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_account_using_active_no_credit_account_bear_fees_lt_psp_plus_bank_fees_ref_83() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "83.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    requestBody.remove("creditAccountId");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_account_using_active_no_credit_account_bear_fees_lt_psp_plus_bank_fees_ref_83() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "83.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    requestBody.remove("creditAccountId");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}

/**************************************************************************************************** */
/********************************************************************************************************************************************/
// TC 324: DEBIT REVERSAL request using Active Prepaid card with sufficient balance and existing original transaction id with Zero fees
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_prepaid_card_sufficient_balance_zero_fees_ref_324() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "324.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/******************************************************************************************************* */
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_debit_card_sufficient_balance_zero_fees_ref_324() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "324.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_debit_card_sufficient_balance_zero_fees_ref_324() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "324.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 325: DEBIT REVERSAL request using Active Prepaid card with sufficient balance and existing original transaction id, PSP fees > 0, Bank fees = 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_prepaid_card_psp_fees_gt_0_bank_bear_zero_ref_325() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "325.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_debit_card_psp_fees_gt_0_bank_bear_zero_ref_325() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "325.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_debit_card_psp_fees_gt_0_bank_bear_zero_ref_325() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "325.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 326: DEBIT REVERSAL request using Active Prepaid card with sufficient balance and existing original transaction id, PSP fees = 0, Bank fees > 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_prepaid_card_bank_fees_gt_0_psp_bear_zero_ref_326() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "326.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_debit_card_bank_fees_gt_0_psp_bear_zero_ref_326() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "326.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_debit_card_bank_fees_gt_0_psp_bear_zero_ref_326() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "326.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 327: DEBIT REVERSAL request using Active Prepaid card with sufficient balance and existing original transaction id and Bear fees < (PSP fees + Bank fees)
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_prepaid_card_bear_fees_lt_psp_plus_bank_ref_327() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "327.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_debit_card_bear_fees_lt_psp_plus_bank_ref_327() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "327.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_debit_card_bear_fees_lt_psp_plus_bank_ref_327() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "327.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 328: DEBIT REVERSAL request using duplicated request id
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_prepaid_card_duplicated_request_id_ref_328() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "328.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_debit_card_duplicated_request_id_ref_328() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "328.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_debit_card_duplicated_request_id_ref_328() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "328.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 329: DEBIT REVERSAL request using Already Reversed original debit transaction id
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_prepaid_card_already_reversed_txn_id_ref_329() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "329.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", UUID.randomUUID().toString());
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_debit_card_already_reversed_txn_id_ref_329() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "329.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", UUID.randomUUID().toString());
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_debit_card_already_reversed_txn_id_ref_329() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "329.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        requestBody.put("requestId", UUID.randomUUID().toString());
        requestBody.put("transactionId",UUID.randomUUID().toString());
        response= fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 330: DEBIT REVERSAL request using non-existing original debit transaction id
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_prepaid_card_non_existing_original_txn_id_ref_330() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "330.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    requestBody.remove("orgTxnId");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_retail_debit_card_non_existing_original_txn_id_ref_330() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "330.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    requestBody.remove("orgTxnId");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal"})
public void debit_reversal_corporate_debit_card_non_existing_original_txn_id_ref_330() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "330.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    requestBody.remove("orgTxnId");
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
// TC 331: DEBIT Reversal Request using Active Prepaid card while CMS system is down
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal","cms_down"})
public void debit_reversal_prepaid_card_cms_down_ref_331() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "331.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal","cms_down"})
public void debit_reversal_retail_debit_card_cms_down_ref_331() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "331.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/*******************************************************************************************************/
@Test(groups = {"phase_4", "regression", "fund_transfer","Debit","reversal","cms_down"})
public void debit_reversal_corporate_debit_card_cms_down_ref_331() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "331.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getFundTransferDebitReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
}
