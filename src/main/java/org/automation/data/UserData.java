package org.automation.data;

import java.util.HashMap;
import java.util.Map;

public class UserData {

    public static Map<String,String> validUser(String email){

        Map<String,String> user=new HashMap<>();

        user.put("name", "Jane Doe");
        user.put("email", email);
        user.put("password", "Test@1234");
        user.put("title", "Mrs");
        user.put("birth_date", "10");
        user.put("birth_month", "May");
        user.put("birth_year", "1990");
        user.put("firstname", "Jane");
        user.put("lastname", "Doe");
        user.put("company", "QA Inc");
        user.put("address1", "123 Test Street");
        user.put("address2", "Suite 4");
        user.put("country", "United States");
        user.put("zipcode", "97006");
        user.put("state", "Oregon");
        user.put("city", "Beaverton");
        user.put("mobile_number", "5035550100");
        return user;
    }

    public static String uniqueEmail(){

        return "testmail.api"+System.nanoTime()+"@example.com";
    }
}
