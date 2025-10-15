package helpers;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.junit.Assert.assertThat;

//import static io.restassured.RestAssured.given;

import java.io.FileInputStream;

//import static io.restassured.RestAssured.put;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
//import java.util.UUID;

import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.databind.node.ArrayNode;
//import com.fasterxml.jackson.databind.node.ObjectNode;

import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import com.example.base.BaseTest;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellReference;
import org.testng.Assert;
import org.testng.Reporter;

public class accountHistoryHelper extends BaseTest {
    //static String sheet_name="account_history";
    static String sheet_name;
    public static void set_sheet_name(String Sheet_name) {
        sheet_name = Sheet_name;
        }
    
    public static Map<String, Object> getAccountHistoryRequestBodyUsingExcel(int rowNumberAfterHeader) {
        setup();
        //ExcelUtils.loadExcelSheet("mytestdata.xlsx", sheet_name);   

        Map<String, Object> requestBody = new HashMap<>();

      // requestBody.put("settlementCycleId", ExcelUtils.getCellData(rowNumberAfterHeader, "settlementCycleId").toString());
        requestBody.put("requestId", requestId);
        if(environment.equalsIgnoreCase("TESTING")) 
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("timestamp", timestamp);
        requestBody.put("rrn", "020416001046");
        requestBody.put("settlementCycleId",helper.generatesettlementCycleId()); 
        requestBody.put("requestType",ExcelUtils.getCellData(rowNumberAfterHeader, "requestType").toString()); 
        requestBody.put("accountType", ExcelUtils.getCellData(rowNumberAfterHeader, "accountType").toString());
        requestBody.put("accountId", ExcelUtils.getCellData(rowNumberAfterHeader, "accountId").toString());
        requestBody.put("mobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "mobileNumber").toString()); 
        requestBody.put("lastTransactions", ExcelUtils.getCellData(rowNumberAfterHeader, "lastTransactions").toString());
        requestBody.put("pspFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "pspFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("bankFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "bankFee").toString());
            put("curr", "EGP");
        }});
        requestBody.put("bearFee", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "bearFee").toString());
            put("curr", "EGP");
        }});
        
        requestBody.put("interChange", new HashMap<String, Object>() {{
            put("value", ExcelUtils.getCellData(rowNumberAfterHeader, "interChangeValue").toString());
            put("curr", "EGP");
            put("action", ExcelUtils.getCellData(rowNumberAfterHeader, "interChangeAction").toString());
        }});

        
        return requestBody;
    }
/******************************************** */

public static void validateHistoryList(int rownumberafterHeader, Response response,double expectedBalance) {
       
    
    String actualRespCode = response.jsonPath().getString("respCode");
        // Allure.addAttachment("Response", response.getBody().asString());
            String status="PASS";
    int actualStatusCode = response.getStatusCode();
    try{
// First validate status code
        Assert.assertEquals(actualStatusCode, 200, "Unexpected HTTP status code");     Assert.assertEquals(actualRespCode, ExcelUtils.getCellData(rownumberafterHeader, "respCode"));

        if (actualRespCode.equals("00000")) {
            
    List<Map<String, Object>> historyList = response.jsonPath().getList("history");
    
    // 2. Get expected size from Excel
    int expectedSize = Integer.parseInt(ExcelUtils.getCellData(rownumberafterHeader, "expectedTransactions").toString().trim());
    // 3. Assert size
    int originalSize = Integer.parseInt(ExcelUtils.getCellData(rownumberafterHeader, "lastTransactions").toString().trim());

assertThat("History list size mismatch1!",historyList.size(), lessThanOrEqualTo(originalSize));

    List<Map<String, Object>> expectedHistory = null;
    try {
        expectedHistory = getHistoryListFromRow(ConfigReader.get("excel_sheet_path"),sheet_name,rownumberafterHeader,"Q", expectedSize );
    
    } catch (Exception e) {
        throw new RuntimeException("Failed to get expected history list from Excel", e);
    }
        // 5. Assert each element is identical
                Assert.assertEquals(Double.parseDouble(response.jsonPath().getString("balance")),expectedBalance);
    if (ConfigReader.get("Environment").equals("STAGING")) 
    Assert.assertTrue(areHistoriesEqual(expectedHistory, historyList),"History list content mismatch!");
    }
}
     catch (AssertionError e) {
        status = "FAIL";
        Reporter.log("❌ Assertion failed: " + e.getMessage(), true);
        throw e; // still fail the test
    } finally {
        

        String prettyResponse = response.getBody().asPrettyString();

        Reporter.log("============== Test Execution Log ==============\n", true);
        Reporter.log("🟨 Response Body:\n" + prettyResponse+"\n", true);
        Reporter.log("Test Status: " + "\n", true);
        if(status.equals("PASS")) {
        Reporter.log("🟩  Test PASSED "+  "\n", true);
        } else {
        Reporter.log("❌  Test FAILED "+  "\n", true);
        }
        Reporter.log("===============================================", true);
    }                   
    
    
}
/************************************************************************************ */
public static void validateReversal(Response response, int rownumberafterHeader,double expected_balance) {
    String actualRespCode = response.jsonPath().getString("respCode");
    String expectedRespCode = ExcelUtils.getCellData( rownumberafterHeader, "respCode").toString();
    String environment=ConfigReader.get("Environment");
    String status="PASS";
    int actualStatusCode = response.getStatusCode();
    try{    
    // First validate status code
        Assert.assertEquals(actualStatusCode, 200, "Unexpected HTTP status code");
    Assert.assertEquals(actualRespCode, expectedRespCode);

        if (actualRespCode.equals("00000")) {
            if(environment.equals("STAGING")) {
                Assert.assertEquals(response.jsonPath().getString("balance"), String.valueOf(expected_balance));
            } else {
                //Assert.assertEquals(response.jsonPath().getString("balance"), String.valueOf(expected_balance));
            }
            response.then().body("balanceCurr", equalTo("EGP"));
        }
    } catch (AssertionError e) {
        status = "FAIL";
        Reporter.log("❌ Assertion failed: " + e.getMessage(), true);
        throw e; // still fail the test
    } finally {
        

        String prettyResponse = response.getBody().asPrettyString();

        Reporter.log("============== Test Execution Log ==============\n", true);
        Reporter.log("🟨 Response Body:\n" + prettyResponse+"\n", true);
        Reporter.log("Test Status: " + "\n", true);
        if(status.equals("PASS")) {
        Reporter.log("🟩  Test PASSED "+  "\n", true);
        } else {
        Reporter.log("❌  Test FAILED "+  "\n", true);
        }
        Reporter.log("===============================================", true);
    }
}
/******************************************************************************** */
public static Response sendAccountHistoryRequestUsingBody(Map<String, Object> requestBody) {
        Reporter.log("🟦 Request Body:\n" + requestBody.toString()+"\n", true);
    Response response = 
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
            .post("/accounthistory")
            .then()
            .extract().response();

        return response;
}
/********************************************************* */
public static void validateBalinqResponse(Response response, int rownumberafterHeader,double expected_balance) {
    String actualRespCode = response.jsonPath().getString("respCode");
    String expectedRespCode = ExcelUtils.getCellData( rownumberafterHeader, "respCode").toString();
    //String environment=ConfigReader.get("Environment");
    String status="PASS";
        int actualStatusCode = response.getStatusCode();
    try{
        // First validate status code
        Assert.assertEquals(actualStatusCode, 200, "Unexpected HTTP status code");
        Assert.assertEquals(actualRespCode, expectedRespCode);

        if (actualRespCode.equals("00000")) {
            if(environment.equals("TESTING")) {
                Assert.assertEquals(Double.parseDouble(response.jsonPath().getString("balance")), expected_balance);                            
            } else {
                Assert.assertEquals(Double.parseDouble(response.jsonPath().getString("balance")),expected_balance);
            }
            response.then().body("balanceCurr", equalTo("EGP"));
        }
    } catch (AssertionError e) {
        status = "FAIL";
        Reporter.log("❌ Assertion failed: " + e.getMessage(), true);
        throw e; // still fail the test
    } finally {
        

        String prettyResponse = response.getBody().asPrettyString();

        Reporter.log("============== Test Execution Log ==============\n", true);
        Reporter.log("🟨 Response Body:\n" + prettyResponse+"\n", true);
        Reporter.log("Test Status: " + "\n", true);
        if(status.equals("PASS")) {
        Reporter.log("🟩  Test PASSED "+  "\n", true);
        } else {
        Reporter.log("❌  Test FAILED "+  "\n", true);
        }
        Reporter.log("===============================================", true);
    }
}
/********************************************************* */
public static void validateReversalResponse(Response response, int rownumberafterHeader,double expected_balance) {
    String actualRespCode = response.jsonPath().getString("respCode");
    String expectedRespCode = ExcelUtils.getCellData( rownumberafterHeader, "respCode").toString();
    String environment=ConfigReader.get("Environment");
    String status="PASS";
        int actualStatusCode = response.getStatusCode();
    try{    
    // First validate status code
        Assert.assertEquals(actualStatusCode, 200, "Unexpected HTTP status code");
    Assert.assertEquals(actualRespCode, expectedRespCode);

        if (actualRespCode.equals("00000")) {
            if(environment.equals("STAGING")) {
                Assert.assertEquals(Double.parseDouble(response.jsonPath().getString("balance")), expected_balance);
            } else {
                Assert.assertEquals(Double.parseDouble(response.jsonPath().getString("balance")), expected_balance);
            }
            response.then().body("balanceCurr", equalTo("EGP"));
        }
    } catch (AssertionError e) {
        status = "FAIL";
        Reporter.log("❌ Assertion failed: " + e.getMessage(), true);
        throw e; // still fail the test
    } finally {
        

        String prettyResponse = response.getBody().asPrettyString();

        Reporter.log("============== Test Execution Log ==============\n", true);
        Reporter.log("🟨 Response Body:\n" + prettyResponse+"\n", true);
        Reporter.log("Test Status: " + "\n", true);
        if(status.equals("PASS")) {
        Reporter.log("🟩  Test PASSED "+  "\n", true);
        } else {
        Reporter.log("❌  Test FAILED "+  "\n", true);
        }
        Reporter.log("===============================================", true);
    }
}
/********************************************************* */
public static List<Map<String, Object>> getHistoryListFromRow(
        String filePath,
        String sheetName,
        int rowNumAfterHeader,   // 0 means first data row after header
        String startColName,
        int numElements
) throws Exception {
    List<Map<String, Object>> list = new java.util.ArrayList<>();

    FileInputStream fis = new FileInputStream(filePath);
    Workbook workbook = WorkbookFactory.create(fis);
    Sheet sheet = workbook.getSheet(sheetName);

    // Add +1 to skip header row
    Row dataRow = sheet.getRow(rowNumAfterHeader + 1);

    int startColIdx = CellReference.convertColStringToIndex(startColName);

    String[] keys = {"amount", "action", "date", "desc", "fullDesc"};

    for (int i = 0; i < numElements; i++) {
        Map<String, Object> obj = new java.util.HashMap<>();
        for (int k = 0; k < keys.length; k++) {
            int colIdx = startColIdx + i * keys.length + k;
            Cell cell = dataRow.getCell(colIdx);
            String key = keys[k];
            if (cell != null) {
                switch (cell.getCellType()) {
                    case STRING:
                        obj.put(key, cell.getStringCellValue().trim());
                        break;
                    /*case NUMERIC:
                        obj.put(key, cell.getNumericCellValue());
                        break;*/
                    case BOOLEAN:
                        obj.put(key, cell.getBooleanCellValue());
                        break;
                    default:
                        obj.put(key, cell.toString().trim());
                }
            } else {
                obj.put(key, null);
            }
        }
        list.add(obj);
    }

    workbook.close();
    fis.close();
    return list;
}
/************************************************************************************** */
public static boolean areHistoriesEqual(List<Map<String, Object>> expected, List<Map<String, Object>> actual) {
        if (expected.size() != actual.size()) return false;

        for (int i = 0; i < expected.size(); i++) {
            Map<String, Object> expectedMap = new HashMap<>(expected.get(i));
            Map<String, Object> actualMap = new HashMap<>(actual.get(i));

            expectedMap.remove("fullDesc");
            actualMap.remove("fullDesc");
            expectedMap.remove("action");
            actualMap.remove("action");

            if (!expectedMap.equals(actualMap)) {
                System.out.println("Mismatch at index " + i + ":");
                System.out.println("Expected: " + expectedMap);
                System.out.println("Actual  : " + actualMap);
                return false;
            }
        }

        return true;
    }

}
