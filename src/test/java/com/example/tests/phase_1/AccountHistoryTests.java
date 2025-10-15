package com.example.tests;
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
    public String environment;
        @BeforeClass(alwaysRun = true)
    public void setUp() {
       String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("mini_statement_sheet_name");
        ExcelUtils.loadExcelSheet(path, sheet);
        environment=ConfigReader.get("Environment");
    }
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_active_Retail_Account_number_ref_22() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","22.1");
    double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
    double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_active_corporate_Account_number_ref_22() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","22.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
        double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_active_prepaid_Account_number_ref_23() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","23");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
        double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_active_Retail_Account_with_wrong_mobile_number_ref_24() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","24.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
        double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_active_corporate_Account_with_wrong_mobile_number_ref_24() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","24.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
        double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_active_prepaid_Account_with_wrong_mobile_number_ref_25() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","25");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "CARD"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
        double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_closed_Retail_Account_number_ref_26() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","26.1");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
        double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_closed_corporate_Account_number_ref_26() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","26.2");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
        double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}
/********************************************************************************************************************************************/
    @Test(groups = {"first_50", "regression", "account_history","ministatement"})
    public void using_closed_prepaid_Account_number_ref_27() throws Exception {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","27");
        double org_balance = Double.parseDouble(accountDataInquiryHelper.get_account_balance(ExcelUtils.getCellData(ref_number, "accountId").toString(), "ACCOUNT"));
        double pspFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "pspFee").toString().trim());
        double bankFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bankFee").toString().trim());
        double bearFee = Double.parseDouble(ExcelUtils.getCellData(ref_number, "bearFee").toString().trim());
        double expectedBalance = org_balance - pspFee - bankFee + bearFee;
        Map<String, Object> requestBody = accountHistoryHelper.getAccountHistoryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));   
        System.out.println("request body  in row number "+(ref_number+2)+" is : "+requestBody.toString());
        Response response =accountHistoryHelper.sendAccountHistoryRequestUsingBody(requestBody);
        //System.out.println("response is "+response.asPrettyString());
        accountHistoryHelper.validateHistoryList(ref_number, response, expectedBalance);     
}


}