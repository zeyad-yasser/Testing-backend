package helpers;

//import java.io.ObjectInputFilter.Config;
import java.util.Map;

import com.example.utils.ExcelUtils;

public class atmCashoutHelper {
    public static String sheet_name = "atm_cashout";

    public static void set_sheet_name(String Sheet_name) {
        sheet_name = Sheet_name;
    }
    public static Map<String, Object> getAtmCashoutRequestBodyUsingExcel(int rowNumberAfterHeader) {
        Map<String, Object> requestBody = fundTransferHelper.getFundTransferRequestBodyUsingExcel(rowNumberAfterHeader);
        requestBody.put("txnType", "ATMCASHOUT");
        requestBody.put("atmID", null);
        requestBody.put("atmLocation", null);
        return requestBody;
    }
}
