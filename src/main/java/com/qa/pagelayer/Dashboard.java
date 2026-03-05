package com.qa.pagelayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.BaseClass.BaseClass;

public class Dashboard extends BaseClass
{
   public Dashboard (WebDriver driver)
   {
	   this.driver = driver;
	   PageFactory.initElements(driver, this);   
   }
   
   //-----dashboard name
   @FindBy(xpath="//h6[text()=\"Dashboard\"]")
   private WebElement dashboard;
   public WebElement dashboardname()
   {
	   return dashboard ;
   }
   
   //----dashboard panel
   @FindBy(xpath="//nav[contains(@class,\"oxd-navb\")]")
   private WebElement dashboardpanel ;
   public WebElement dashboardpanel()
   {
	return dashboard;
   }
   
   //----username
   @FindBy(xpath="//p[contains(@class,\"oxd-userdropdown-name\")]")
   private WebElement username ;
   public WebElement verifyusername()
   {
	return username;
	   
   }
   
   
   
   
   
   
   
}
