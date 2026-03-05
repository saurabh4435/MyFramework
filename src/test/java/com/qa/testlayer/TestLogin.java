package com.qa.testlayer;

import org.testng.annotations.Test;

import com.qa.BaseClass.BaseClass;
import com.qa.pagelayer.Dashboard;
import com.qa.pagelayer.LoginPage;
import org.testng.annotations.Listeners;
import junit.framework.Assert;


//@Listeners(utils.TestListeners.class)
public class TestLogin extends BaseClass { 

    @Test(dataProvider = "loginData",
          dataProviderClass = utils.DataProviderUtil.class
          , groups = {"smoke,regression"})
    public void verifyLogin(String username , String password ,String expectedResult) 
    {
       LoginPage loginPage = new LoginPage();
       loginPage.enterusername().sendKeys(username);
       loginPage.enterpassword().sendKeys(password);
       loginPage.clicklogin().click();
       
       if (expectedResult.equalsIgnoreCase("SUCCESS")) 
       {
		   Dashboard dashboard = new Dashboard(driver);
		   Assert.assertTrue(dashboard.dashboardpanel().isDisplayed());
	   }
      else 
      {
    	  String actualerrormsg = loginPage.loginerrormsg().getText();
    	  System.out.println(actualerrormsg);
    	  Assert.assertEquals(expectedResult, actualerrormsg);  
      }
    }
    
    @Test
    public void TC_01()
    {
    	
    	 System.out.println("added");
    	
    }
    
    
    
    
}