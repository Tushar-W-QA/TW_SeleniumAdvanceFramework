package org.tusharwaraddtsw.base;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.tusharwaraddtsw.driver.DriverManager.getDriver;

public class CommonToAllPage {

    public void clickElement(By by){
        getDriver().findElement(by).click();
    }

    public void clickElement(WebElement by){
        by.click();
    }

    public void enterInput(By by, String key){
        getDriver().findElement(by).sendKeys(key);
    }

    public void getText(By by) {
        getDriver().findElement(by).getText();
    }

    public WebElement presenceOfElement(By elementLocation){
        return new WebDriverWait( getDriver(), Duration.ofSeconds(30)).until(ExpectedConditions.visibilityOfElementLocated(elementLocation));
    }


    public WebElement vibilityOfElement(By elementLocation){
        return new WebDriverWait( getDriver(), Duration.ofSeconds(30)).until(ExpectedConditions.visibilityOfElementLocated(elementLocation));
    }

    public WebElement getElement(By key){
        return getDriver().findElement(key);
    }
}
