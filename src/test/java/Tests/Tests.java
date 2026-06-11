package Tests;

import org.testng.annotations.Test;

public class Tests extends BaseClass {

    @Test
    public void testone() {

        System.out.println("Calculator Test Running");

        String packageName = driver.getCurrentPackage();

        System.out.println("Current Package: " + packageName);

        System.out.println("Completed Test One");
    }
}