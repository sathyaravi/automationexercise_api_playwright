package org.automation.tests;

import com.microsoft.playwright.APIResponse;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.automation.base.BaseApiTest;
import org.automation.clients.UserApiClient;

import com.jayway.jsonpath.JsonPath;
import org.automation.data.UserData;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;


@Epic("Account API")

@Feature("Account Life Cycle")
public class AccountAPITests extends BaseApiTest {
    private String email;

    private Map<String,String> user;

    private boolean deleted =  false;

    private int statusCode(String body){

        return JsonPath.read(body,"$.responseCode");
    }

    private String resMessage(String body,String path){

        return JsonPath.read(body,path);
    }


    private void attach(String name, APIResponse apiResponse){

        Allure.addAttachment(name,"application/json",apiResponse.text());
    }

    @Test

    @Description("Create Account with unique email")

    public void createAccount(){

        email = UserData.uniqueEmail();

        user = UserData.validUser(email);

        //create

        APIResponse response = userApi.createAccount(user);

        attach("Create Response",response);

        Assert.assertEquals(statusCode(response.text()),201);

        Assert.assertEquals(resMessage(response.text(),"$.message"),"User created!");

    }

    @Test(dependsOnMethods = "createAccount")

    @Description("Get the account detail by email after creating account ")

    public void getAccountAfterCreate(){

        APIResponse getResponse= userApi.getUserDetailbyEmail(email);

        attach("Get Account",getResponse);

        Assert.assertEquals(getResponse.status(),200);



    }

    @Test(dependsOnMethods = "getAccountAfterCreate")

    @Description("Update the first name")

    public void updateAccount(){

        user.put("firstname","johnny");
        APIResponse updateResponse = userApi.updateAccount(user);
        attach("Update Response",updateResponse);
        Assert.assertEquals(statusCode(updateResponse.text()),200);


    }


    @Test(dependsOnMethods = "updateAccount")

    @Description("Get the account details and verify the updated details")

    public  void getAccountAfterUpdate(){

        APIResponse getafterupdate= userApi.getUserDetailbyEmail(email);

        attach("Updated Account details",getafterupdate);

        System.out.println(getafterupdate.text());

        Assert.assertEquals(resMessage(getafterupdate.text(),"$.user.first_name"),"johnny");
    }


    @Test(dependsOnMethods = "getAccountAfterUpdate")
    @Description("Delete the account")
    public void deleteAccount() {
        APIResponse deleteresponse = userApi.deleteAccount(email, user.get("password"));
        attach("Delete response", deleteresponse);

        Assert.assertEquals(statusCode(deleteresponse.text()), 200);
        Assert.assertTrue(deleteresponse.text().contains("Account deleted!"));
        deleted = true;
    }

//    @Test
//    public void testUserLifeCycle(){
//
//        email = UserData.uniqueEmail();
//
//        user = UserData.validUser(email);
//
//        //create
//
//        APIResponse response = userApi.createAccount(user);
//
//        String responseBody= response.text();
//
//        int responseCode = JsonPath.read(responseBody,"$.responseCode");
//
//        Assert.assertEquals(responseCode,201);
//
//        Assert.assertEquals(JsonPath.read(responseBody,"$.message"),"User created!");
//
//        //get
//
//        APIResponse getResponse= userApi.getUserDetailbyEmail(email);
//
//        System.out.println(getResponse.status());
//
//        Assert.assertEquals(getResponse.status(),200);
//
//        //update
//
//        user.put("firstname","johnny");
//        APIResponse updateResponse = userApi.updateAccount(user);
//
//        System.out.println(updateResponse.text());
//        Assert.assertEquals(updateResponse.status(),200);
//
//        //get after update
//
//        APIResponse getafterupdate= userApi.getUserDetailbyEmail(email);
//        System.out.println(getafterupdate.text());
//
//        //delete
//
//        APIResponse deleteResponse= userApi.deleteAccount(email,user.get("password"));
//
//        Assert.assertEquals(deleteResponse.status(),200);
//
//        System.out.println(deleteResponse.text());
//
//        Assert.assertTrue(deleteResponse.text().contains("Account deleted!"));
//
//    }
}
