package com.ucsc.automation.tests;

import com.ucsc.automation.pages.BasePage;
import com.ucsc.automation.utils.CapabilityOptions;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BaseTest {

    protected static AppiumDriver driver;

    @BeforeTest
    public void init(){
        driver = new AndroidDriver(CapabilityOptions.getAndroidCapabilities());
        BasePage basePage = new BasePage(driver);
        PageFactory.initElements(driver, new AppiumFieldDecorator((SearchContext) basePage));

    }

    @Test
    public void login(){
        System.out.println("");
    }
}
