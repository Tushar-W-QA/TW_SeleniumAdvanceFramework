package org.tusharwaraddtsw.tests.vwoLogin;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.assertj.core.api.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
import org.tusharwaraddtsw.base.CommonToAllTest;
import org.tusharwaraddtsw.driver.DriverManager;
import org.tusharwaraddtsw.pages.pageObjectModel.DashBoardPage_POM;
import org.tusharwaraddtsw.pages.pageObjectModel.LoginPage_POM;
import org.tusharwaraddtsw.utils.PropertiesReader;

import java.io.IOException;

import static org.assertj.core.api.Assertions.*;

public class testVWOLogin_POM extends CommonToAllTest {


    @Owner("Tushar Warad")
    @Description("Verify the VWO login functionality with invalid credential")
    @Test
    public void negativeTC_vwoLogin () throws IOException {


        LoginPage_POM loginPagePom = new LoginPage_POM(DriverManager.getDriver());
        String error_msg = loginPagePom.loginToVWOPageWithInvalidCredentials(PropertiesReader.readKey("invalid_username"),PropertiesReader.readKey("invalid_password"));

        assertThat(error_msg).isNotBlank().isNotNull().isNotEmpty();
        assertThat(error_msg).isEqualTo(PropertiesReader.readKey("error_message"));

    }

    @Owner("Tushar Warad")
    @Description("Verify the VWO login functionality with valid credential")
    @Test
    public void positiveTC_vwoLogin () throws IOException {


        LoginPage_POM loginPagePom = new LoginPage_POM(DriverManager.getDriver());
        loginPagePom.loginToVWOPageWithValidCredentials(PropertiesReader.readKey("username"),PropertiesReader.readKey("password"));


        DashBoardPage_POM dashBoardPagePom = new DashBoardPage_POM(DriverManager.getDriver());
        String userNameLoggedIn = dashBoardPagePom.userNameLogIn();

        assertThat(userNameLoggedIn).isNotBlank().isNotNull().isNotEmpty();
        assertThat(userNameLoggedIn).isEqualTo(PropertiesReader.readKey("expected_username"));



    }



}
