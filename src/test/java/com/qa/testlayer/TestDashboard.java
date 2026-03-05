package com.qa.testlayer;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.qa.BaseClass.BaseClass;
import com.qa.pagelayer.Dashboard;



@Listeners(utils.TestListeners.class)  
public class TestDashboard extends BaseClass
{
	//@Test
    public void verifydashboardafterlogin_TC_01()
    {
    	
		Dashboard dashboard = new Dashboard(driver);
		String actualname = dashboard.dashboardname().getText();
		String expectedname = "Dashboard";
		
		Assert.assertEquals(actualname, expectedname);
	}
	
	//@Test
	public void verifydashboardpanel_TC_02()
	{
		Dashboard dashboard = new Dashboard(driver);
		Assert.assertTrue(dashboard.dashboardpanel().isDisplayed());
		
	}
	@Test
	public void verifyusername_TC_03()
	{
		Dashboard dashboard = new Dashboard(driver);
		String expectedUsername = "manda user";
		String actualusername=dashboard.verifyusername().getText();
		Assert.assertEquals(actualusername, expectedUsername, "Username is matching");
	}
	
	
	
}
