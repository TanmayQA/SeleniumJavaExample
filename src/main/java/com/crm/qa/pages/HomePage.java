package com.crm.qa.pages;

import com.crm.qa.base.Testbase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends Testbase {

    @FindBy(xpath = "//b[text()='test']")
    WebElement userName;

    @FindBy(xpath = "//a[@href='/contacts']")
    WebElement contactsLink;

    @FindBy(xpath = "//a[@href='/deals']")
    WebElement dealsLinks;

    @FindBy(xpath="//a[@href='/contacts']/following-sibling::button[@class='ui mini basic icon button']")
    WebElement newContact;
    public HomePage(){
        PageFactory.initElements(driver,this);
    }

    public String verifyHomePageTitle()
    {
         return driver.getTitle();
    }

    public Boolean verifyUsername()
    {
        return userName.isDisplayed() ;
    }

    public ContactPage clickonContactLink()
    {
        contactsLink.click();
        return new ContactPage();
    }
    public DealPage clickondealsLink()
    {
        dealsLinks.click();
        return new DealPage();
    }

    public void clickOnNewContactLink()
    {
        Actions actions= new Actions(driver);
        actions.moveToElement(contactsLink).build().perform();
        newContact.click();


    }



}