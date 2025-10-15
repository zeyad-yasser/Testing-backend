package com.example.tests.phase_1;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.*;

import com.example.utils.ConfigReader;
import com.example.utils.ExcelUtils;
import com.example.utils.helper;

import helpers.accountDataInquiryHelper;

import com.example.base.BaseTest;

import io.restassured.response.Response;

public class AccountDataInquiryTests extends BaseTest {
    @BeforeClass(alwaysRun = true)
    public void setUp() {
       String path = ConfigReader.get("excel_file_name");
        String sheet = ConfigReader.get("data_inquiry_sheet_name");
        ExcelUtils.loadExcelSheet(path, sheet);
    }

/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_retail_Account_number_ref_176()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","176");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_corporate_Account_number_ref_178() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","178");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_retail_IBAN_ref_177() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","177");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_corporate_IBAN_ref_179() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","179");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);

    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","blocked"})
    public void using_closed_retail_Account_number_ref_180()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","180.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data","blocked"})
    public void using_closed_corporate_Account_number_ref_180() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","180.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
        
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","blocked"})
    public void using_blocked_retail_Account_number_ref_181()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","181.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data","blocked"})
    public void using_blocked_corporate_Account_number_ref_181() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","181.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","blocked"})
    public void using_no_debit_retail_Account_number_ref_182()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","182.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data","blocked"})
    public void using_no_debit_corporate_Account_number_ref_182() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","182.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","blocked"})
    public void using_no_credit_retail_Account_number_ref_183()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","183.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data","blocked"})
    public void using_no_credit_corporate_Account_number_ref_183() {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","183.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
    public void using_retail_Account_with_duplicated_request_id_ref_184()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","184.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data"})
    public void using_corporate_Account_with_duplicated_request_id_ref_184()  {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","184.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_retail_Account_number_with_additional_fields_ref_185()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","185.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        requestBody.put("additionalKey1", "additionalValue1");
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_corporate_Account_number_with_additional_fields_ref_185()  {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","185.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        requestBody.put("additionalKey1", "additionalValue1");
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_retail_Account_number_with_invalid_account_type_ref_186()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","186.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/********************************************************************* */
    @Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_corporate_Account_number_with_invalid_account_type_ref_186()  {
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","186.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
        accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_retail_Account_number_with_mismatching_linked_mobile_number_ref_188()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","188.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
    public void using_active_corporate_Account_number_with_mismatching_linked_mobile_number_ref_188()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","188.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","core_down"})
    public void using_active_retail_Account_number_while_core_system_is_down_ref_187()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","187.1");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","core_down"})
    public void using_active_corporate_Account_number_while_core_system_is_down_ref_187()  {
        
        int ref_number=ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF","187.2");
        Map<String, Object> requestBody = new HashMap<>();
        requestBody=accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
        Response response =accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
       accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
    }
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_prepaid_card_ref_417()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "417");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_retail_debit_card_ref_427()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "427.1");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_corporate_debit_card_ref_427()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "427.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_retail_credit_card_ref_427()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "427.3");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_corporate_credit_card_ref_427()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "427.4");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_expired_prepaid_card_ref_418()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "418.1");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_expired_retail_debit_card_ref_418()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "418.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_expired_corporate_debit_card_ref_418()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "418.3");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_expired_retail_credit_card_ref_418()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "418.4");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_expired_corporate_credit_card_ref_418()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "418.5");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_suspended_hot_prepaid_card_ref_419()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "419");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}

/************************************************************************************************************/
  
@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_suspended_warm_prepaid_card_ref_420()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "420");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}

/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_terminated_prepaid_card_ref_421()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "421.1");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_terminated_retail_debit_card_ref_421()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "421.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_terminated_corporate_debit_card_ref_421()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "421.3");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_duplicated_request_id_prepaid_card_ref_422()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "422.1");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response1 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    Response response2 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response2);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_duplicated_request_id_retail_debit_card_ref_422()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "422.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response1 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    Response response2 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response2);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_duplicated_request_id_corporate_debit_card_ref_422()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "422.3");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response1 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    Response response2 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response2);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_duplicated_request_id_retail_credit_card_ref_422()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "422.4");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response1 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    Response response2 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response2);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_duplicated_request_id_corporate_credit_card_ref_422()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "422.5");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response1 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    Response response2 = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response2);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","blocked"})
public void using_invalid_card_type_prepaid_card_ref_423()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "423");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    requestBody.put("accountType", "INVALID");
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_invalid_card_type_retail_debit_card_ref_423()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "423.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    requestBody.put("accountType", "INVALID");
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_invalid_card_type_corporate_debit_card_ref_423()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "423.3");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    requestBody.put("accountType", "INVALID");
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_prepaid_card_with_additional_parameters_ref_424()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "424.1");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_retail_debit_card_with_additional_parameters_ref_424()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "424.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_corporate_debit_card_with_additional_parameters_ref_424()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "424.3");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_retail_credit_card_with_additional_parameters_ref_424()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "424.4");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************/

@Test(groups = {"phase_1", "regression", "account_data"})
public void using_active_corporate_credit_card_with_additional_parameters_ref_424()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "424.5");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    requestBody.put("additionalField", "additionalValue");
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_invalid_card_number_prepaid_card_ref_425()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "425");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_invalid_card_number_retail_debit_card_ref_425()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "425.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/************************************************************************************************************
@Test(groups = {"phase_1", "regression", "account_data"})
public void using_invalid_card_number_corporate_debit_card_ref_425()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "425.3");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/  


@Test(groups = {"phase_1", "regression", "account_data","cms_down"})
public void using_active_prepaid_card_while_cms_down_ref_426()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "426");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}

/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","cms_down"})
public void using_active_retail_debit_card_while_cms_down_ref_428()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "428.1");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/
@Test(groups = {"phase_1", "regression", "account_data","cms_down"})
public void using_active_corporate_debit_card_while_cms_down_ref_428()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "428.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","cms_down"})
public void using_active_retail_credit_card_while_cms_down_ref_428()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "428.3");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/
@Test(groups = {"phase_1", "regression", "account_data","cms_down"})
public void using_active_corporate_credit_card_while_cms_down_ref_428()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "428.4");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true)); 
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/  
@Test(groups = {"phase_1", "regression", "account_data","core_down"})
public void using_active_retail_debit_card_while_core_down_ref_429()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "429.1");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
    if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
/**********************************************************************/
@Test(groups = {"phase_1", "regression", "account_data","core_down"})
public void using_active_corporate_debit_card_while_core_down_ref_429()  {
    int ref_number = ExcelUtils.getRowNumberAfterHeaderBasedOnColumnName("TC_REF", "429.2");
    Map<String, Object> requestBody = accountDataInquiryHelper.getAccountDataInquiryRequestBodyUsingExcel(ref_number);
        if(environment.equalsIgnoreCase("TESTING"))
        requestBody.put("requestId", helper.generateTxRefWhileDown(true));    
    Response response = accountDataInquiryHelper.sendAccountDataInquiryRequestUsingBody(requestBody);
    accountDataInquiryHelper.validateAccountDataInquiryResponse(ref_number, response);
}
}
