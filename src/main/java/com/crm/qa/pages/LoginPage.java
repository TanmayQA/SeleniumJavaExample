package com.crm.qa.pages;

import com.crm.qa.base.Testbase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends Testbase {

    //Page Factory or Object repository

    @FindBy(name = "email")
    WebElement email;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(xpath = "//div[text()='Login']")
    WebElement loginbtn;

    @FindBy(xpath = "//a[text()='Sign Up']")
    WebElement SignupBtn;

    // Intializing the page objects
    public LoginPage() {
        PageFactory.initElements(driver, this);
    }


    public String validateLoginTitlepage() {
        return driver.getTitle();
    }

    public HomePage Login(String email_id, String pwd) {
        email.sendKeys(email_id);
        password.sendKeys(pwd);
        loginbtn.click();
        return new HomePage();
    }
}
