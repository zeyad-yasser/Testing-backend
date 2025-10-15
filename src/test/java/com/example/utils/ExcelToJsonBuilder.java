package com.example.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.FileInputStream;

public class ExcelToJsonBuilder {

    public static ObjectNode getJsonFromRow(String filePath,String sheet_name, int rowNum, String startCol) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode jsonObject = mapper.createObjectNode();

        FileInputStream fis = new FileInputStream(new File(filePath));
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheet(sheet_name);

        Row headerRow = sheet.getRow(0);     // Get headers from first row
        Row dataRow = sheet.getRow(rowNum);  // Get the desired row by number

        if (headerRow == null || dataRow == null) {
            workbook.close();
            throw new Exception("Header or Data row is missing.");
        }

        for (int col = columnLetterToIndex(startCol); ; col++) {
            Cell headerCell = headerRow.getCell(col);
            Cell dataCell = dataRow.getCell(col);

            if (headerCell == null || headerCell.getCellType() == CellType.BLANK) break;
            if (dataCell == null || dataCell.getCellType() == CellType.BLANK) break;

            String key = headerCell.getStringCellValue().trim();

            switch (dataCell.getCellType()) {
                case STRING:
                    jsonObject.put(key, dataCell.getStringCellValue());
                    break;
                case NUMERIC:
                    jsonObject.put(key, dataCell.getNumericCellValue());
                    break;
                case BOOLEAN:
                    jsonObject.put(key, dataCell.getBooleanCellValue());
                    break;
                default:
                    jsonObject.put(key, dataCell.toString());
            }
        }

        workbook.close();
        fis.close();
        return jsonObject;
    }
/*********************************************************************************** */
    private static int columnLetterToIndex(String column) {
    column = column.toUpperCase();
    int length = column.length();
    int index = 0;

    for (int i = 0; i < length; i++) {
        index *= 26;
        index += column.charAt(i) - 'A' + 1;
    }

    return index - 1; // 0-based index
    }
}
  

