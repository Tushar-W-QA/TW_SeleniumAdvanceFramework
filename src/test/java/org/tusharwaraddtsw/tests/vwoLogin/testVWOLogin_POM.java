package org.tusharwaraddtsw.tests.vwoLogin;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.assertj.core.api.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
import org.tusharwaraddtsw.pages.pageObjectModel.LoginPage_POM;
import static org.assertj.core.api.Assertions.*;

public class testVWOLogin_POM {


    @Owner("Tushar Warad")
    @Description("Verify the VWO login functionality with invalid credential")
    @Test
    public void negativeTC_vwoLogin () {

        WebDriver driver = new EdgeDriver();
        driver.get("https://app.vwo.com/#/login");

        LoginPage_POM loginPagePom = new LoginPage_POM(driver);
        String error_msg = loginPagePom.loginToVWOPageWithInvalidCredentials("test123@gmail.com","Test@123");

        assertThat(error_msg).isNotBlank().isNotNull().isNotEmpty();
        assertThat(error_msg).isEqualTo("Your email, password, IP address or location did not match");

        driver.quit();
    }



}
