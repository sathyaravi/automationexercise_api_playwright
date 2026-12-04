package org.automation.tests;

import com.microsoft.playwright.APIResponse;
import io.qameta.allure.Allure;
import org.automation.base.BaseApiTest;
import org.automation.data.UserData;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;

public class IdempotencyTest extends BaseApiTest {

    private String email;

    private Map<String,String> user;




    private void attach(String name,APIResponse response){

        Allure.addAttachment(name,"application/json",response.text());
    }

    @BeforeMethod
    public void createUser(){
        email= UserData.uniqueEmail();

        user=UserData.validUser(email);

        Assert.assertEquals(statusCode(userApi.createAccount(user).text()),201,"Set up failed");
    }





    @Test(description = "Same POST twice: Second call is Rejected!!")
    public void duplicatePostIsRejected(){

        APIResponse second= userApi.createAccount(user);

        attach("Duplicate account",second);

        Assert.assertEquals(statusCode(second.text()), 400, "Duplicate email should be rejected");
        Assert.assertEquals(resMessage(second.text(), "$.message"), "Email already exists!");

    }

    @Test(description = "Two POSTs with different emails create two separate accounts")
    public void eachPostCreatesNewResource() {
        String email2 = UserData.uniqueEmail();
        Map<String, String> user2 = UserData.validUser(email2);

        Assert.assertEquals(statusCode(userApi.createAccount(user2).text()), 201);


        try {
            Assert.assertEquals(statusCode(userApi.getUserDetailbyEmail(email).text()), 200);

            Assert.assertEquals(statusCode(userApi.getUserDetailbyEmail(email2).text()), 200);
        } finally {
            userApi.deleteAccount(email2, user2.get("password"));   // clean up the extra account
        }
    }

    @Test
    public void verifyPutIsIdempotent(){

       user.put("firstname","Brown");

       userApi.updateAccount(user);

       String firstUpdate=userApi.getUserDetailbyEmail(email).text();

       userApi.updateAccount(user);

       String secondUpdate=userApi.getUserDetailbyEmail(email).text();

       Assert.assertEquals(resMessage(firstUpdate,"$.user.first_name"),"Brown");

       Assert.assertEquals(secondUpdate,firstUpdate,"Second update changed the state");


    }


    @Test
    public void verifyDeleteIsIdempotent(){

       APIResponse response1=userApi.deleteAccount(email, user.get("password"));

       String getAfterFirstDelete=userApi.getUserDetailbyEmail(email).text();


       APIResponse response2=userApi.deleteAccount(email,user.get("password"));

       attach("Delete account fails second time",response2);

       String getAfterSecondDelete=userApi.getUserDetailbyEmail(email).text();

       Assert.assertEquals(statusCode(response1.text()), 200);

       Assert.assertEquals(resMessage(getAfterFirstDelete,"$.message"),"Account not found with this email, try another email!");

       Assert.assertEquals(statusCode(response2.text()),404,"Second delete should report account not found!!");

        Assert.assertEquals(resMessage(getAfterSecondDelete,"$.message"),"Account not found with this email, try another email!");


    }

    @AfterMethod(alwaysRun=true)

    public void cleanUp() {
        if (email != null && user != null) {
            userApi.deleteAccount(email, user.get("password"));
        }
    }
}
