package com.example.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
//import java.io.FileInputStream;
//import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.xml.crypto.Data;

public class ExcelUtils {

    private static Workbook workbook;
    private static Sheet sheet;

    // Load Excel sheet
    public static void loadExcelSheet(String fileName, String sheetName) {
    try (InputStream is = ExcelUtils.class.getClassLoader().getResourceAsStream(fileName)) {
        if (is == null) throw new RuntimeException("Excel file not found in classpath: " + fileName);
        workbook = new XSSFWorkbook(is);
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);
    } catch (Exception e) {
        throw new RuntimeException("Failed to load Excel sheet: " + e.getMessage());
    }
    }

    // Get cell data
    public static String getCellData(int rowNumAfterHeader, String colName) {
        // Get header row (assumed to be the first row, index 0)
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) return "";

        int colNum = -1;
        for (Cell cell : headerRow) {
            DataFormatter formatter = new DataFormatter();
            String cellValue = formatter.formatCellValue(cell);
            if (cellValue.equalsIgnoreCase(colName)) {
                colNum = cell.getColumnIndex();
                break;
            }
        }
        if (colNum == -1) return "";

        // rowNumAfterHeader: 0 means first data row (row index 1)
        Row row = sheet.getRow(rowNumAfterHeader + 1);
        if (row == null) return "";
        Cell cell = row.getCell(colNum);
        FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
        CellValue cellValue = evaluator.evaluate(cell);
       String cellValueStr = "";
if (cellValue != null) {
    switch (cellValue.getCellType()) {
        case STRING:
            cellValueStr = cellValue.getStringValue();
            break;
        case NUMERIC:
            cellValueStr = String.valueOf(cellValue.getNumberValue());
            break;
        case BOOLEAN:
            cellValueStr = String.valueOf(cellValue.getBooleanValue());
            break;
        default:
            cellValueStr = "";
    }
}
        //return cellValueStr;
            return cleanCellValue(cellValueStr);

    }
/*************************************************************************** */
    // Get test data as Object[][]
    public static Object[][] getTestData() {
    int rowCount = sheet.getPhysicalNumberOfRows();
    int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

    List<Object[]> dataList = new ArrayList<>();

    for (int i = 0; i < rowCount; i++) {
        boolean isEmpty = true;
        Object[] rowData = new Object[colCount];
        for (int j = 0; j < colCount; j++) {
            String cellValue = getCellData(i, j);
            rowData[j] = cellValue;
            if (cellValue != null && !cellValue.trim().isEmpty()) {
                isEmpty = false;
            }
        }
        if (!isEmpty) {
            dataList.add(rowData);
        }
    }
    return dataList.toArray(new Object[0][0]);
}

    // Overloaded getCellData to get cell data by column index
    private static String getCellData(int rowNumAfterHeader, int colIndex) {
        Row row = sheet.getRow(rowNumAfterHeader + 1);
        if (row == null) return "";
        Cell cell = row.getCell(colIndex);
        FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
        CellValue cellValue = evaluator.evaluate(cell);
        if (cellValue == null) return "";
        

        return cellValue.formatAsString();
    }

    public static void setFilePath(String filePath) {
        // This method can be used to set the file path if needed
        // Currently, it is not used in this implementation
    }
    public static void setSheetName(String sheetName) {
        // This method can be used to set the sheet name if needed
        // Currently, it is not used in this implementation
        if (sheet != null && workbook != null) {
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet " + sheetName + " not found in the loaded workbook.");
            }
        } else {
            throw new RuntimeException("Workbook is not loaded. Please load the workbook first.");
        }
    }
/***************************************************************************************** */
public static int getRowNumberAfterHeaderBasedOnColumnName(String columnName, String cellValue) {
    // Get header row (assumed to be the first row, index 0)
    Row headerRow = sheet.getRow(0);
    if (headerRow == null) throw new RuntimeException("Header row not found");

    int colNum = -1;
    DataFormatter formatter = new DataFormatter();
    for (Cell cell : headerRow) {
        String cellVal = formatter.formatCellValue(cell);
        if (cellVal.equalsIgnoreCase(columnName)) {
            colNum = cell.getColumnIndex();
            break;
        }
    }
    if (colNum == -1) throw new RuntimeException("Column not found: " + columnName);

    int lastRow = sheet.getLastRowNum();
    for (int i = 1; i <= lastRow; i++) { // Start from 1 (first data row after header)
        Row row = sheet.getRow(i);
        if (row == null) continue;
        Cell cell = row.getCell(colNum);
        if (cell == null) continue;
        String value = formatter.formatCellValue(cell);
        if (value.equals(cellValue)) {
            return i - 1; // Return row number after header (0-based)
        }
    }
    return -1; // Not found
}
 /***************************************************************************************************************** */
// Write to a cell (in memory only)
    public static void setCellData(int rowNumAfterHeader, String colName, String value) {
    if (sheet == null || workbook == null) 
        throw new RuntimeException("Workbook or sheet not loaded.");

    Row headerRow = sheet.getRow(0);
    if (headerRow == null) throw new RuntimeException("Header row not found.");

    int colNum = -1;
    DataFormatter formatter = new DataFormatter();
    for (Cell cell : headerRow) {
        if (formatter.formatCellValue(cell).equalsIgnoreCase(colName)) {
            colNum = cell.getColumnIndex();
            break;
        }
    }
    if (colNum == -1)
        throw new RuntimeException("Column not found: " + colName);

    Row row = sheet.getRow(rowNumAfterHeader + 1);
    if (row == null) row = sheet.createRow(rowNumAfterHeader + 1);

    Cell cell = row.getCell(colNum);
    if (cell == null) cell = row.createCell(colNum);

    cell.setCellValue(value);
    // 🔹 Do NOT close workbook here!
}
/****************************************************************************************** */

    // Save workbook back to file (call once at the end of suite)
    // Save workbook back to file
    public static void saveAndClose() {
        if (workbook != null && (ConfigReader.get("excel_sheet_path")) != null) {
            try (OutputStream os = new FileOutputStream((ConfigReader.get("excel_sheet_path")))) {
                workbook.write(os);
                workbook.close();
                workbook = null;
                sheet = null;
            } catch (Exception e) {
                throw new RuntimeException("Failed to save Excel file: " + e.getMessage(), e);
            }
        } else {
            throw new IllegalStateException("No workbook loaded. Did you call loadExcelSheet()?");
        }
    }

/****************************************************************************************** */
public static void logTestResultToExcel(String sheet_name,int rowNumberAfterHeader, String requestId, String status, String respCode) {
   
    
    ExcelUtils.setCellData(rowNumberAfterHeader, "requestId", requestId);
    ExcelUtils.setCellData(rowNumberAfterHeader, "testStatus", status);
    ExcelUtils.setCellData(rowNumberAfterHeader, "actualRespCode", respCode);
    saveAndClose();
}
// Clean unwanted characters: normal spaces, non-breaking spaces, tabs, etc.
public static String cleanCellValue(String value) {
    if (value == null) return "";
    return value
            .replace("\u00A0", " ")  // replace non-breaking spaces with normal space
            .trim();                 // remove leading and trailing spaces only
}
}
