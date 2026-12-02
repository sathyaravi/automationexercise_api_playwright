package org.automation.base;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.automation.clients.UserApiClient;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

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
