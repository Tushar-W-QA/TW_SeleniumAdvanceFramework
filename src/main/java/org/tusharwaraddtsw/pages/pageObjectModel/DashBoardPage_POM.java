package org.tusharwaraddtsw.pages.pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.tusharwaraddtsw.base.CommonToAllPage;

public class DashBoardPage_POM extends CommonToAllPage {

    WebDriver driver;

    public DashBoardPage_POM(WebDriver driver) {
        this.driver = driver;
    }


    // Locators
    By userNameDashBoard = By.cssSelector("[data-qa=\"lufexuloga\"]");


    // Actions

    public String userNameLogIn() {
        vibilityOfElement(userNameDashBoard);
        return getElement(userNameDashBoard).getText();
    }

}
