package com.crm.qa.testcases;

import com.crm.qa.base.Testbase;
import com.crm.qa.pages.ContactPage;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.util.TestUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ContactPageTest extends Testbase {
    LoginPage loginpage;

    HomePage homePage;



    ContactPage contactPage;
    public ContactPageTest()
    {
        super();
    }
    @BeforeMethod
    public void setup()
    {
        initialization();
        loginpage=new LoginPage();
        contactPage = new ContactPage();
        homePage= loginpage.Login(prop.getProperty("email"),prop.getProperty("password"));
        contactPage=homePage.clickonContactLink();

    }

    @Test(priority = 1)
    public void verifyContactLabel()
    {
        Assert.assertTrue(contactPage.verifyContactlabel());
    }

    @Test(priority = 2)
    public void selectSingleContactTest() {
        contactPage.SelectContacts("test  2");

    }

    @Test(priority = 3)
    public void selectMultipleContactTest() {
        contactPage.SelectContacts("test  2");
        contactPage.SelectContacts("test NA user");

    }

    @DataProvider
    public Object[][] getCrmTestData(){

        Object data[][]= TestUtil.getTestData();

        return data;

    }

    @Test(priority = 4, dataProvider = "getCrmTestData")
    public void ValidateCreateNewContact(String Firstname, String Lastname)
    {
        homePage.clickOnNewContactLink();
       // contactPage.createNewContact("test user","2");
        contactPage.createNewContact(Firstname,Lastname);
    }

    @AfterMethod
    public void teardown()
    {
        driver.quit();
    }
}
