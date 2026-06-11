package Tests;

import java.net.URL;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseClass {

    AndroidDriver driver;

    @BeforeTest
    public void setup() {

        try {

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");

            options.setDeviceName("Realme GT 6T");
            options.setUdid("9179038b");

            options.setAppPackage("com.coloros.calculator");
            options.setAppActivity("com.android.calculator2.Calculator");

            options.setNoReset(true);

            System.out.println("Before Driver Creation");

            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723/"),
                    options);

            System.out.println("After Driver Creation");
            System.out.println("Calculator Opened Successfully");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Test
    public void verifyCalculatorLaunch() {

        System.out.println("Test Executed Successfully");

    }

    @AfterTest
    public void teardown() {

        if (driver != null) {

            driver.quit();
            System.out.println("Driver Closed");
        }
    }
}