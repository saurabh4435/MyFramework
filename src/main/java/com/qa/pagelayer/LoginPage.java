package com.qa.pagelayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.BaseClass.BaseClass;

public class LoginPage extends BaseClass {

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    // Locators (WORKING)

    @FindBy(name = "username")
    private WebElement username;
    public WebElement enterusername()
    {
		return username;
    	
    	
    }

    @FindBy(name = "password")
    private WebElement password;
    public WebElement enterpassword()
    {
		return password;
    	
    	
    }

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginBtn;
    public WebElement clicklogin()
    {
		return loginBtn;
    	
     }
    //----loginerrormsg
    @FindBy(xpath = "//p[text()=\"Invalid credentials\"]")
    private WebElement loginerrormsg;
    public WebElement loginerrormsg()
    {
		return loginerrormsg;
    	
    }
    
    
    
    

    public void loginToApplication() {

        username.sendKeys(prop.getProperty("username"));
        password.sendKeys(prop.getProperty("password"));
        loginBtn.click();
    }
}