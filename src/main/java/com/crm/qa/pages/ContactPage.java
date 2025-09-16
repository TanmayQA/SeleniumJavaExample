package com.crm.qa.pages;

import com.crm.qa.base.Testbase;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class ContactPage extends Testbase {

    @FindBy(xpath = "//div[@class='ui header item mb5 light-black']//span[text()='Contacts']")
   // @CacheLookup
    WebElement ContactLabel;

    @FindBy(xpath= "//input[@name='first_name']")
    WebElement firstname;

    @FindBy(xpath = "//input[@name='last_name']")
    WebElement lastname;

    @FindBy(xpath = "//button[@class='ui linkedin button']")
    WebElement savebtn;

    public ContactPage(){
        PageFactory.initElements(driver,this);
    }


    public Boolean verifyContactlabel()
    {
        return ContactLabel.isDisplayed();
    }

    public void SelectContacts(String name)
    {

        WebElement Selectcontact = driver.findElement(By.xpath("//a[text()='"+name+"']/parent::td/preceding-sibling::td//div[@class='ui fitted read-only checkbox']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", Selectcontact);


    }
    public void createNewContact(String ftname, String ltName)
    {
        firstname.sendKeys(ftname);
        lastname.sendKeys(ltName);
        savebtn.click();
    }


}
