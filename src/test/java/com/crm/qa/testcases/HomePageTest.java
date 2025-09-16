package com.crm.qa.testcases;

import com.crm.qa.base.Testbase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends Testbase {
    LoginPage loginpage;

    HomePage homePage;
    public HomePageTest()
    {
        super();
    }
    @BeforeMethod
    public void setup()
    {
        initialization();
        loginpage=new LoginPage();
        homePage= loginpage.Login(prop.getProperty("email"),prop.getProperty("password") );

    }

    @Test(priority = 1)
    public void verifyHomePageTitleTest(){
        String title= homePage.verifyHomePageTitle();
        Assert.assertEquals(title,"Cogmento CRM");
    }

    @Test(priority = 2)
    public void VerifyuserNameTest(){

        homePage.verifyUsername();
    }

    @Test(priority = 3)
    public void verifycontactPageTest(){

        homePage.clickonContactLink();
    }


    @Test(priority = 4)
    public void VerifyDealsLinkTest()
    {
        homePage.clickondealsLink();
    }



    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

}
