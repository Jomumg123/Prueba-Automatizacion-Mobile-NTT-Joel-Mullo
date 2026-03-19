package com.nttdata.driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import net.thucydides.core.webdriver.DriverSource;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class SauceMobileDriver implements DriverSource {
    private final EnvironmentVariables env = SystemEnvironmentVariables.createEnvironmentVariables();

    @Override
    public WebDriver newDriver() {
        String deviceName = prop("appium.deviceName", null);
        String platformVersion = prop("appium.platformVersion", null);
        String app = prop("appium.app", null);
        String hub = prop("appium.hub", "http://127.0.0.1:4723/");

        try {
            return buildLocalAndroid(hub, deviceName, platformVersion, app);
        } catch (MalformedURLException e) {
            throw new RuntimeException("URL inválida: " + hub, e);
        }
    }

    private WebDriver buildLocalAndroid(String hub,
                                        String deviceName,
                                        String platformVersion,
                                        String app) throws MalformedURLException {

        UiAutomator2Options opts = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(deviceName)
                .setPlatformVersion(platformVersion);

        if (app != null && !app.isBlank()) {
            opts.setApp(app);
        }

        String appPackage = prop("appium.appPackage", "com.saucelabs.mydemoapp.android");
        String appActivity = prop("appium.appActivity", "com.saucelabs.mydemoapp.android.view.activities.SplashActivity");
        opts.setAppPackage(appPackage);
        opts.setAppActivity(appActivity);

        opts.amend("appium:autoGrantPermissions", true);
        opts.amend("appium:newCommandTimeout", 400);
        opts.amend("appium:waitForIdleTimeout", 3);

        return new AndroidDriver(new URL(hub), opts);
    }

    private String prop(String key, String def) {
        String fromSystem = System.getProperty(key);
        if (fromSystem != null && !fromSystem.isBlank()) {
            return fromSystem;
        } else {
            String fromSerenity = env.getProperty(key);
            if (fromSerenity != null && !fromSerenity.isBlank()) {
                return fromSerenity;
            }
        }
        return def;
    }

    @Override
    public boolean takesScreenshots() {
        return true;
    }
}
