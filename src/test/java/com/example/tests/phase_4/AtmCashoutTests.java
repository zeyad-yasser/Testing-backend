package com.example.tests.phase_4;

//import static io.restassured.RestAssured.given;
//import static io.restassured.RestAssured.put;

//import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

//import java.util.UUID;
import helpers.*;

//import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.example.base.BaseTest;
import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;

//import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AtmCashoutTests extends BaseTest{
    @BeforeClass
    public void setUp() {
       String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("atm_cashout_sheet_name");
        ExcelUtils.loadExcelSheet(path, sheet);
                fundTransferHelper.set_sheet_name(ConfigReader.get("atm_cashout_sheet_name")); 

    }
    /********************************************************************************************************************************************/
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_sufficient_balance_zero_fees_TC_84() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","84.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_corporate_account_with_sufficient_balance_zero_fees_TC_84() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","84.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_sufficient_balance_psp_fees_gt_zero_bank_fees_eq_zero_bear_fees_eq_zero_TC_85() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","85");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_sufficient_balance_psp_fees_eq_zero_bank_fees_gt_zero_bear_fees_eq_zero_TC_86() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","86");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_sufficient_balance_psp_fees_eq_zero_bank_fees_eq_zero_bear_fees_gt_zero_TC_87() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","87");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_sufficient_balance_bear_fees_gt_psp_fees_plus_bank_fees_TC_88() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","88");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_sufficient_balance_bear_fees_lt_psp_fees_plus_bank_fees_TC_89() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","89");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_no_balance_zero_fees_TC_90() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","90");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_no_balance_bear_fees_lt_bank_fees_plus_psp_fees_TC_91() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","91");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_sufficient_balance_mismatching_linked_mobile_number_TC_92() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","92");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_not_supported_TC_93() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","93");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_duplicated_request_id_TC_94() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","94");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout","core_down"})
    public void atmcashout_using_active_retail_account_while_core_system_down_TC_95() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","95");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_missing_mandated_payer_name_TC_96() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","96");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_no_debit_retail_account_bear_fees_lt_bank_fees_plus_psp_fees_TC_97() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","97");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
        Response response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        response =fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number,org_balance,exp_name);
    }*/
/********************************************************************************************************************************************/
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_dormant_account_TC_98() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","98");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_restricted_blocked_account_TC_99() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","99");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_closed_account_TC_100() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","100");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_corporate_account_with_bear_fees_lt_psp_fees_plus_bank_fees_TC_101() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","101");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
    @Test(groups = {"phase_2", "regression", "atmcashout"})
    public void atmcashout_using_active_retail_account_with_sufficient_balance_zero_fees_invalid_gl_account_number_TC_102() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","102");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
        String exp_name= ExcelUtils.getCellData(ref_number, "payerName").toString();
        double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
        double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
        double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
        double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
        double exp_balance=org_balance - (psp_fees + bank_fees - bear_fees + amount);
        Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_sufficient_balance_zero_fees_TC_332() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "332.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_sufficient_balance_zero_fees_TC_332() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "332.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_sufficient_balance_zero_fees_TC_332() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "332.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_psp_fees_gt_0_bank_bear_zero_TC_333() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "333.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_psp_fees_gt_0_bank_bear_zero_TC_333() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "333.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_psp_fees_gt_0_bank_bear_zero_TC_333() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "333.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_bank_fees_gt_0_psp_bear_zero_TC_334() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "334.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_bank_fees_gt_0_psp_bear_zero_TC_334() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "334.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_bank_fees_gt_0_psp_bear_zero_TC_334() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "334.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_bear_fees_gt_0_psp_bank_zero_TC_335() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "335.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_bear_fees_gt_0_psp_bank_zero_TC_335() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "335.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_bear_fees_gt_0_psp_bank_zero_TC_335() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "335.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_bear_fees_gt_psp_plus_bank_TC_336() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "336.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_bear_fees_gt_psp_plus_bank_TC_336() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "336.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_bear_fees_gt_psp_plus_bank_TC_336() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "336.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_bear_fees_lt_psp_plus_bank_TC_337() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "337.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_bear_fees_lt_psp_plus_bank_TC_337() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "337.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_bear_fees_lt_psp_plus_bank_TC_337() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "337.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_no_balance_zero_fees_TC_338() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "338.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_no_balance_zero_fees_TC_338() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "338.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(false));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_no_balance_zero_fees_TC_338() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "338.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_bear_fees_lt_psp_plus_bank_invalid_gl_TC_339() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "339.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_bear_fees_lt_psp_plus_bank_invalid_gl_TC_339() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "339.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_bear_fees_lt_psp_plus_bank_invalid_gl_TC_339() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "339.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_prepaid_missing_gl_account_TC_340() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "340.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
    requestBody.remove("creditPoolAccount");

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_retail_debit_card_missing_gl_account_TC_340() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "340.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
    requestBody.remove("creditPoolAccount");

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_corporate_debit_card_missing_gl_account_TC_340() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "340.");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
    requestBody.remove("creditPoolAccount");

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_mismatching_mobile_TC_341() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "341.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_mismatching_mobile_TC_341() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "341.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_mismatching_mobile_TC_341() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "341.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_prepaid_duplicated_request_id_TC_342() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "342.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_retail_debit_card_duplicated_request_id_TC_342() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "342.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_corporate_debit_card_duplicated_request_id_TC_342() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "342.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRef(true));
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, org_balance, exp_name);
    } else {
        Response response1 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        Response response2 = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response2, ref_number, exp_balance, exp_name);
    }
}
/********************************************************************************************************************************************/
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_expired_prepaid_card_TC_343() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "343.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_expired_debit_card_TC_343() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "343.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_suspended_hot_prepaid_card_TC_344() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "344");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_suspended_warm_prepaid_card_TC_345() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "345");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_terminated_prepaid_card_TC_346() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "346");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_cms_down_TC_347() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "347.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_cms_down_TC_347() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "347.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_cms_down_TC_347() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "347.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);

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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_missing_payer_name_TC_348() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "348.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_missing_payer_name_TC_348() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "348.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_missing_payer_name_TC_348() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "348.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_prepaid_card_additional_fields_TC_349() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "349.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_retail_debit_card_additional_fields_TC_349() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "349.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
@Test(groups = {"phase_4", "regression", "atmcashout"})
public void atmcashout_active_corporate_debit_card_additional_fields_TC_349() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "349.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    double psp_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString());
    double bank_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString());
    double bear_fees = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString());
    double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    double exp_balance = org_balance - (psp_fees + bank_fees - bear_fees + amount);
    Map<String, Object> requestBody = atmCashoutHelper.getAtmCashoutRequestBodyUsingExcel(ref_number);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_using_active_retail_account_with_existing_org_txn_id_ref_103() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "103.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    //double amount = Double.parseDouble(ExcelUtils.getCellData(ref_number, "amount").toString());
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_using_active_corporate_account_with_existing_org_txn_id_ref_103() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "103.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_using_active_retail_account_psp_fees_gt_0_bank_fees_and_bear_fees_eq_0_ref_104() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "104.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_using_active_corporate_account_psp_fees_gt_0_bank_fees_and_bear_fees_eq_0_ref_104() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "104.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_using_active_retail_account_bank_fees_gt_0_psp_fees_and_bear_fees_eq_0_ref_105() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "105.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_using_active_corporate_account_bank_fees_gt_0_psp_fees_and_bear_fees_eq_0_ref_105() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "105.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_using_active_retail_account_bear_fees_gt_psp_plus_bank_fees_ref_106() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "106.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_using_active_corporate_account_bear_fees_gt_psp_plus_bank_fees_ref_106() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "106.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_account_using_duplicated_request_id_ref_107() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "107.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_account_using_duplicated_request_id_ref_107() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "107.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_account_using_already_reversed_existing_debit_txn_id_ref_108() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "108.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_account_using_already_reversed_existing_debit_txn_id_ref_108() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "108.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_account_using_non_existing_original_debit_txn_id_ref_109() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "109");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal","core_down"})
public void atmcashout_reversal_retail_account_using_existing_original_debit_txn_id_while_core_down_ref_110() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "110.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal","core_down"})
public void atmcashout_reversal_corporate_account_using_existing_original_debit_txn_id_while_core_down_ref_110() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "110.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_account_using_active_no_credit_account_bear_fees_lt_psp_plus_bank_fees_ref_111() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "111.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_account_using_active_no_credit_account_bear_fees_lt_psp_plus_bank_fees_ref_111() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "111.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId").toString(), "ACCOUNT"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName").toString();
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number,true);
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
// TC 350: DEBIT REVERSAL request using Active Prepaid card with sufficient balance and existing original transaction id with Zero fees
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_prepaid_card_sufficient_balance_zero_fees_ref_350() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "350.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_debit_card_sufficient_balance_zero_fees_ref_350() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "350.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_debit_card_sufficient_balance_zero_fees_ref_350() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "350.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
// TC 351: DEBIT REVERSAL request using Active Prepaid card with sufficient balance and existing original transaction id, PSP fees > 0, Bank fees = 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_prepaid_card_psp_fees_gt_0_bank_bear_zero_ref_351() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "351.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_debit_card_psp_fees_gt_0_bank_bear_zero_ref_351() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "351.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_debit_card_psp_fees_gt_0_bank_bear_zero_ref_351() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "351.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
// TC 352: DEBIT REVERSAL request using Active Prepaid card with sufficient balance and existing original transaction id, PSP fees = 0, Bank fees > 0 and Bear fees = 0
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_prepaid_card_bank_fees_gt_0_psp_bear_zero_ref_352() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "352.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_debit_card_bank_fees_gt_0_psp_bear_zero_ref_352() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "352.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_debit_card_bank_fees_gt_0_psp_bear_zero_ref_352() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "352.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
// TC 353: DEBIT REVERSAL request using Active Prepaid card with sufficient balance and existing original transaction id and Bear fees < (PSP fees + Bank fees)
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_prepaid_card_bear_fees_lt_psp_plus_bank_ref_353() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "353.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_debit_card_bear_fees_lt_psp_plus_bank_ref_353() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "353.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_debit_card_bear_fees_lt_psp_plus_bank_ref_353() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "353.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
// TC 354: DEBIT REVERSAL request using duplicated request id
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_prepaid_card_duplicated_request_id_ref_354() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "354.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_debit_card_duplicated_request_id_ref_354() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "354.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_debit_card_duplicated_request_id_ref_354() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "354.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
// TC 355: DEBIT REVERSAL request using Already Reversed original debit transaction id
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_prepaid_card_already_reversed_txn_id_ref_355() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "355.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_debit_card_already_reversed_txn_id_ref_355() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "355.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_debit_card_already_reversed_txn_id_ref_355() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "355.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
// TC 356: DEBIT REVERSAL request using non-existing original debit transaction id
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_prepaid_card_non_existing_original_txn_id_ref_356() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "356.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_retail_debit_card_non_existing_original_txn_id_ref_356() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "356.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","reversal"})
public void atmcashout_reversal_corporate_debit_card_non_existing_original_txn_id_ref_356() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "356.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
// TC 357: DEBIT Reversal Request using Active Prepaid card while CMS system is down
@Test(groups = {"phase_4", "regression", "atmcashout","core_down"})
public void atmcashout_reversal_prepaid_card_core_down_ref_357() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "357.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","core_down"})
public void atmcashout_reversal_retail_debit_card_core_down_ref_357() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "357.2");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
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
@Test(groups = {"phase_4", "regression", "atmcashout","core_down"})
public void atmcashout_reversal_corporate_debit_card_core_down_ref_357() {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "357.3");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "debitAccountId"), "CARD"));
    String exp_name = ExcelUtils.getCellData(ref_number, "payerName");
    Map<String, Object> requestBody = reversalHelper.getAtmCashoutReversalRequestBodyUsingExcel(ref_number, true);
    if(environment.equalsIgnoreCase("TESTING")){
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    } else {
        Response response = fundTransferHelper.sendFundTransferRequestUsingBody(requestBody);
        fundTransferHelper.validateFundTransferResponse(response, ref_number, org_balance, exp_name);
    }
}
}
