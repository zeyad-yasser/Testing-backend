package com.example.tests.phase_1;


import io.restassured.response.Response;

// Change this import
import org.testng.annotations.*;
import static org.hamcrest.Matchers.equalTo;

import com.example.base.BaseTest;
//import com.example.base.BaseTest;
import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;

import helpers.accountNameInquiryHelper;



import java.util.HashMap;
import java.util.Map;


public class AccountNameInquiryTests extends BaseTest{

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        ExcelUtils.loadExcelSheet(ConfigReader.get("excel_file_name"), "name_inquiry");
    }
   
    
   
/**********************************************************************/  
@Test(groups = {"phase_1", "regression","account_name","smoke"})
    public void using_active_retail_Account_number_ref_163()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","163");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_corporate_Account_number_ref_165() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","165");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_retail_IBAN_ref_164() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","164");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_corporate_IBAN_ref_166() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","166");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);

    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
    public void using_closed_retail_Account_number_ref_167()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","167.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name"})
    public void using_closed_corporate_Account_number_ref_167() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","167.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
    public void using_blocked_retail_Account_number_ref_168()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","168.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name"})
    public void using_blocked_corporate_Account_number_ref_168() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","168.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","blocked"})
    public void using_no_debit_retail_Account_number_ref_169()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","169.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name","blocked"})
    public void using_no_debit_corporate_Account_number_ref_169() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","169.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","blocked"})
    public void using_no_credit_retail_Account_number_ref_170()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","170.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name","blocked"})
    public void using_no_credit_corporate_Account_number_ref_170() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","170.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
    public void using_retail_Account_with_duplicated_request_id_ref_171()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","171.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name"})
    public void using_corporate_Account_with_duplicated_request_id_ref_171()  {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","171.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_retail_Account_number_with_additional_fields_ref_172()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","172.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        requestBody.put("additionalKey1", "additionalValue1");
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_corporate_Account_number_with_additional_fields_ref_172()  {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","172.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        requestBody.put("additionalKey1", "additionalValue1");
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_retail_Account_number_with_invalid_account_type_ref_173()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","173.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_corporate_Account_number_with_invalid_account_type_ref_173()  {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","173.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
        accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_retail_Account_number_with_mismatching_linked_mobile_number_ref_174()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","174.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
    public void using_active_corporate_Account_number_with_mismatching_linked_mobile_number_ref_174()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","174.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","core_down"})
    public void using_active_retail_Account_number_while_core_system_is_down_ref_175()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","175.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","core_down"})
    public void using_active_corporate_Account_number_while_core_system_is_down_ref_175()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","175.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
        Response response =accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
       accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_prepaid_card_ref_404()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "404");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_retail_debit_card_ref_414()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "414.1");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_corporate_debit_card_ref_414()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "414.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_retail_credit_card_ref_414()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "414.3");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    String respCode=ExcelUtils.getCellData( ref_number,"respCode");
    if((environment.equals("STAGING"))&&(respCode.equals("00000"))){
            response.then().body("creditCardDueAmount", equalTo(ExcelUtils.getCellData( ref_number,"creditCardDueAmount")));
            response.then().body("creditCardMinAmount", equalTo(ExcelUtils.getCellData( ref_number,"creditCardMinAmount")));
    }
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_corporate_credit_card_ref_414()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "414.4");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    String respCode=ExcelUtils.getCellData( ref_number,"respCode");
    if((environment.equals("STAGING"))&&(respCode.equals("00000"))){
            response.then().body("creditCardDueAmount", equalTo(ExcelUtils.getCellData( ref_number,"creditCardDueAmount")));
            response.then().body("creditCardMinAmount", equalTo(ExcelUtils.getCellData( ref_number,"creditCardMinAmount")));
    }
    
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_expired_prepaid_card_ref_405()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "405.1");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_expired_retail_debit_card_ref_405()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "405.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_expired_corporate_debit_card_ref_405()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "405.3");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_expired_retail_credit_card_ref_405()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "405.4");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_expired_corporate_credit_card_ref_405()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "405.5");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_suspended_hot_prepaid_card_ref_406()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "406");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}

/************************************************************************************************************/
  
@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_suspended_warm_prepaid_card_ref_407()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "407");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}

/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_terminated_prepaid_card_ref_408()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "408.1");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_terminated_retail_debit_card_ref_408()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "408.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_terminated_corporate_debit_card_ref_408()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "408.3");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_duplicated_request_id_prepaid_card_ref_409()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "409.1");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response1 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    Response response2 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response2);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_duplicated_request_id_retail_debit_card_ref_409()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "409.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response1 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    Response response2 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response2);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_duplicated_request_id_corporate_debit_card_ref_409()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "409.3");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response1 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    Response response2 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response2);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_duplicated_request_id_retail_credit_card_ref_409()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "409.4");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response1 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    Response response2 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response2);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_duplicated_request_id_corporate_credit_card_ref_409()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "409.5");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response1 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    Response response2 = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response2);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","blocked"})
public void using_invalid_card_type_prepaid_card_ref_410()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "410");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    requestBody.put("accountType", "INVALID");
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_invalid_card_type_retail_debit_card_ref_410()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "410.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    requestBody.put("accountType", "INVALID");
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_invalid_card_type_corporate_debit_card_ref_410()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "410.3");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    requestBody.put("accountType", "INVALID");
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_prepaid_card_with_additional_parameters_ref_411()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "411.1");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_retail_debit_card_with_additional_parameters_ref_411()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "411.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_corporate_debit_card_with_additional_parameters_ref_411()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "411.3");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_retail_credit_card_with_additional_parameters_ref_411()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "411.4");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    String respCode=ExcelUtils.getCellData( ref_number,"respCode");
    if((environment.equals("STAGING"))&&(respCode.equals("00000"))){
            response.then().body("creditCardDueAmount", equalTo(ExcelUtils.getCellData( ref_number,"creditCardDueAmount")));
            response.then().body("creditCardMinAmount", equalTo(ExcelUtils.getCellData( ref_number,"creditCardMinAmount")));
    }
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_name"})
public void using_active_corporate_credit_card_with_additional_parameters_ref_411()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "411.5");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
    String respCode=ExcelUtils.getCellData( ref_number,"respCode");
    if((environment.equals("STAGING"))&&(respCode.equals("00000"))){
            response.then().body("creditCardDueAmount", equalTo(ExcelUtils.getCellData( ref_number,"creditCardDueAmount")));
            response.then().body("creditCardMinAmount", equalTo(ExcelUtils.getCellData( ref_number,"creditCardMinAmount")));
    }
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_invalid_card_number_prepaid_card_ref_412()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "412");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_invalid_card_number_retail_debit_card_ref_412()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "412.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/************************************************************************************************************
@Test(groups = {"phase_1", "regression", "account_name"})
public void using_invalid_card_number_corporate_debit_card_ref_412()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "412.3");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","cms_down"})
public void using_active_prepaid_card_while_cms_down_ref_413()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "413");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}

/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","cms_down"})
public void using_active_retail_debit_card_while_cms_down_ref_415()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "415.1");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/
@Test(groups = {"phase_1", "regression", "account_name","cms_down"})
public void using_active_corporate_debit_card_while_cms_down_ref_415()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "415.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","cms_down"})
public void using_active_retail_credit_card_while_cms_down_ref_415()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "415.3");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/
@Test(groups = {"phase_1", "regression", "account_name","cms_down"})
public void using_active_corporate_credit_card_while_cms_down_ref_415()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "415.4");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_name","core_down"})
public void using_active_retail_debit_card_while_core_down_ref_416()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "416.1");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/
@Test(groups = {"phase_1", "regression", "account_name","core_down"})
public void using_active_corporate_debit_card_while_core_down_ref_416()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "416.2");
    Map<String, Object> requestBody = accountNameInquiryHelper.getAccountNameInquiryRequestBody(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));    
    Response response = accountNameInquiryHelper.sendAccountNameInquiryRequestUsingBody(requestBody);
    accountNameInquiryHelper.validateAccountNameInquiryResponse(ref_number, response);
}
/**********************************************************************/   
}