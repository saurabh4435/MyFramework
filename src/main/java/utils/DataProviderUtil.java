package utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtil {

    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() 
    {

        return ExcelUtil.getTestData("Login"); 
    }
}