package org.automation.base;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.automation.clients.UserApiClient;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public class BaseApiTest {

    protected Playwright playwright;

    protected APIRequestContext requestContext;

    protected UserApiClient userApi;

    @BeforeClass
    public void setUp() {

        playwright = Playwright.create();

        requestContext = playwright.request().newContext(new APIRequest.NewContextOptions().setBaseURL("https://automationexercise.com"));

        userApi = new UserApiClient(requestContext);



    }

    protected int statusCode(String body){

        return JsonPath.read(body,"$.responseCode");
    }

    protected String resMessage(String body,String path){

        return JsonPath.read(body,path);
    }

    @AfterClass
    public void tearDown(){

        if(requestContext!=null){

            requestContext.dispose();
        }

        if(playwright!=null){

            playwright.close();
        }

    }
}
