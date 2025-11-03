package com.ucsc.automation.utils;

import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.File;

public class CapabilityOptions {

    public static UiAutomator2Options getAndroidCapabilities(){
        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
        uiAutomator2Options.setPlatformName("Android");
        uiAutomator2Options.setPlatformVersion("13");
        uiAutomator2Options.setAutomationName("UIAutomator2");
        uiAutomator2Options.setDeviceName("emulator-5554");
        uiAutomator2Options.setAppPackage("com.wdiodemoapp");
        uiAutomator2Options.setAppActivity(".MainActivity");
        File file = new File(CapabilityOptions.class.getClassLoader().
                getResource("android.wdio.native.app.v1.0.8.apk").getFile());
        uiAutomator2Options.setApp(file.getAbsolutePath());
        return uiAutomator2Options;
    }
}
