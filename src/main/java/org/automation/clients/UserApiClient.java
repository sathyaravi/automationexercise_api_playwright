package org.automation.clients;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.FormData;
import com.microsoft.playwright.options.RequestOptions;

import java.util.Map;

public class UserApiClient {

    private final APIRequestContext requestContext;

    public UserApiClient(APIRequestContext requestContext){

        this.requestContext=requestContext;
    }

    private static FormData form(Map<String, String> fields) {
        FormData f = FormData.create();
        fields.forEach(f::set);
        return f;
    }

    public APIResponse createAccount(Map<String,String> user){

        return requestContext.post("/api/createAccount", RequestOptions.create().setForm((form(user))));
    }


    public APIResponse getUserDetailbyEmail(String email){

        return requestContext.get("/api/getUserDetailByEmail",RequestOptions.create().setQueryParam("email",email));

    }


    public APIResponse updateAccount(Map<String, String> user){


        return requestContext.put("/api/updateAccount", RequestOptions.create().setForm(form(user)));
    }

    public APIResponse deleteAccount(String email,String password){

        Map<String,String> data=Map.of("email",email,"password",password);

        return requestContext.delete("/api/deleteAccount", RequestOptions.create().setForm(form(data)));


    }

}
