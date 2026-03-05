package com.qa.testlayer;

import org.testng.annotations.Test;

import com.qa.BaseClass.BaseClass;
import com.qa.pagelayer.LoginPage;

public class Login extends BaseClass
{
	@Test
	 public void login()
	 {
		 
		LoginPage loginPage = new LoginPage(); 
		loginPage.loginToApplication();
	 }
   
}
