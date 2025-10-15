package com.example.dataproviders;

import com.example.utils.ExcelUtils;
import com.example.utils.ConfigReader;

import org.testng.annotations.DataProvider;
//import java.util.List;
public class ExcelDataProvider {

    @DataProvider(name = "transactionData")
    public Object[][] getTransactionData() {
        String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("personal_data_sheet_name");
        ExcelUtils.loadExcelSheet(path, sheet);
        Object[][] list = ExcelUtils.getTestData();
        return list;
    }
    @DataProvider(name = "fundTransferData")
    public Object[][] getFundTransferData() {
        String path = ConfigReader.get("excel_sheet_path");
        String sheet = ConfigReader.get("fund_transfer_sheet_name");
        ExcelUtils.loadExcelSheet(path, sheet);
        Object[][] list = ExcelUtils.getTestData();
        return list;
    }
    

    @DataProvider(name = "miniStatementData")
    public Object[][] getMiniStatementData() {
        String path = ConfigReader.get("excel_sheet_path");
        String sheet = ConfigReader.get("mini_statement_sheet_name");
        ExcelUtils.loadExcelSheet(path, sheet);
        Object[][] list = ExcelUtils.getTestData();
        return list;
    }
/* 
    @DataProvider(name = "onlineReturn")
    public Object[][] check_status() {
        String path = ConfigReader.get("excel_sheet_path");
        String sheet = ConfigReader.get("online_return_sheet_name");

        List<Object[]> list = ExcelUtils.getTestData(path, sheet);
        return list.toArray(new Object[0][0]);
    }
    @DataProvider(name = "Reversal")
    public Object[][] Reversal() {
        String path = ConfigReader.get("excel_sheet_path");
        String sheet = ConfigReader.get("reversal_sheet_name");

        List<Object[]> list = ExcelUtils.getTestData(path, sheet);
        return list.toArray(new Object[0][0]);
    }
    */
}