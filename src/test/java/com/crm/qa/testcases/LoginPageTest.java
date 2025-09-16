package com.crm.qa.testcases;

import com.crm.qa.base.Testbase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTest extends Testbase {

    LoginPage loginpage;

    HomePage homePage;
    public LoginPageTest()
    {
        super();
    }
    @BeforeMethod
    public void setUp()
    {
        initialization();
         loginpage=new LoginPage();
    }

    @Test(priority=1)
    public void loginPageTitleTest()
    {
        String title= loginpage.validateLoginTitlepage();
        Assert.assertEquals(title,"Cogmento CRM");
    }

    @Test(priority=2)
    public void loginTest()
    {
        homePage = loginpage.Login(prop.getProperty("email"),prop.getProperty("password"));

    }
    @AfterMethod
    public void tearDown()
    {
        driver.quit();
    }






}
