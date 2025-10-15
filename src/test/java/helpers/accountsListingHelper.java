package helpers;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static org.hamcrest.Matchers.equalTo;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellReference;
import org.testng.Assert;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.nullValue;
import static org.junit.Assert.assertThat;

import com.example.base.BaseTest;
import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class accountsListingHelper extends BaseTest{
    static String sheet_name;
    public static void set_sheet_name(String Sheet_name) {
        sheet_name = Sheet_name;
        }
   
    
/****************************************************************************************************************** */
    public static Map<String,Object> getAccountsListingRequestBodyUsingExcel(int rowNumberAfterHeader,boolean authorizationStatus_testing){
        Map<String,Object> map= authenticationHelper.getAuthenticationInfoUsingExcel(authorizationStatus_testing,rowNumberAfterHeader);
        setup();
        Map<String,Object> requestBody = new HashMap<>();
        requestBody.put("requestId", requestId);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRef(true));
        requestBody.put("timestamp", timestamp);
        requestBody.put("customerType", ExcelUtils.getCellData(rowNumberAfterHeader, "customerType"));
        requestBody.put("customerReference",ExcelUtils.getCellData(rowNumberAfterHeader, "customerReference"));
        requestBody.put("settlementCycleId", "2510201012A");
        requestBody.put("mobileNumber", ExcelUtils.getCellData(rowNumberAfterHeader, "mobileNumber"));
        requestBody.put("authenticationApprovalToken", map.get("authenticationApprovalToken"));
        requestBody.put("authenticationRequestId", map.get("authenticationRequestId"));
        return requestBody;
    }
/****************************************************************************************************************** */
    public static Response sendAccountsListingRequestUsingBody(Map<String,Object> requestBody) {
        Response response = 
            given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/accounts")
        .then()
            .statusCode(200)
            .extract().response();
            return response;
    }

/****************************************************************************************************************** */
    public static void validateAccountsListingResponse(Response response, int rowNumberAfterHeader) {
        String actualRespCode = response.jsonPath().getString("respCode");
        String expectedRespCode = ExcelUtils.getCellData( rowNumberAfterHeader, "respCode").toString();
        Assert.assertEquals(actualRespCode, expectedRespCode);
        if (actualRespCode.equals("00000")) {
            Assert.assertEquals(response.jsonPath().getString("customerReference"), ExcelUtils.getCellData(rowNumberAfterHeader, "customerReference"));
            Assert.assertEquals(response.jsonPath().getString("customerIdType"), ExcelUtils.getCellData(rowNumberAfterHeader, "customerIdType"));
            Assert.assertEquals(response.jsonPath().getString("customerIdValue"), ExcelUtils.getCellData(rowNumberAfterHeader, "customerIdValue"));
            List<Map<String, Object>> accountList = response.jsonPath().getList("accountList.ac");

    
    // 2. Get expected size from Excel
    int expectedSize = Integer.parseInt(ExcelUtils.getCellData(rowNumberAfterHeader, "expNumOfAccounts"));
    // 3. Assert size

        assertThat("Accounts list size mismatch1!", accountList.size(), equalTo(expectedSize));

    List<Map<String, Object>> expectedList = null;
    try {
        expectedList = getAccountsListFromRow(ConfigReader.get("excel_sheet_path"),sheet_name,rowNumberAfterHeader,"I", expectedSize );
    
    } catch (Exception e) {
        throw new RuntimeException("Failed to get expected history list from Excel", e);
    }
    if (ConfigReader.get("Environment").equals("STAGING")) 
    Assert.assertTrue(areAccountsEqual(expectedList, accountList),"Accounts list content mismatch!");
        }
    } 
/******************************************************************************************** */
public static List<Map<String, Object>> getAccountsListFromRow(
        String filePath,
        String sheetName,
        int rowNumAfterHeader,   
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

    String[] keys = {"type", "subType", "accountId", "name","authType","authPINLen"};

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
public static boolean areAccountsEqual(List<Map<String, Object>> expected, List<Map<String, Object>> actual) {
        if (expected.size() != actual.size()) return false;

        for (int i = 0; i < expected.size(); i++) {
            Map<String, Object> expectedMap = new HashMap<>(expected.get(i));
            Map<String, Object> actualMap = new HashMap<>(actual.get(i));

          /*  expectedMap.remove("fullDesc");
            actualMap.remove("fullDesc");
            expectedMap.remove("action");
            actualMap.remove("action");*/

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
