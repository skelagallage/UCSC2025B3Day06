package com.ucsc.automation.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage{

    @AndroidFindBy(accessibility = "Login")
    private WebElement loginMenuItem;

    public HomePage(AppiumDriver driver) {
        super(driver);
    }

    public void clickOnLogin(){
        loginMenuItem.click();
    }
}
