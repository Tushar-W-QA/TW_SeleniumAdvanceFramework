package org.tusharwaraddtsw.tests.sampleTestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class testSelenium {

    @Test
    public  void test_VWO_Login() {

        WebDriver driver = new EdgeDriver();
        driver.get("https://app.vwo.com");
        driver.quit();


    }
}
