package org.tusharwaraddtsw.pages.pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage_POM {

    WebDriver driver;
    // Create Default Constructor
    public LoginPage_POM(WebDriver driver){
        this.driver = driver;

    }


    // PageLocators
    private By userName = By.id("login-username");
    private By passWord = By.id("login-password");
    private By signInButton = By.id("js-login-btn");
    private By errorMessage = By.id("js-notification-box-msg");


    // PageActions
    public String loginToVWOPageWithInvalidCredentials(String user, String pwd){
        driver.findElement(userName).sendKeys(user);
        driver.findElement(passWord).sendKeys(pwd);
        driver.findElement(signInButton).click();

        // page hold for 3 secs
         try{
             Thread.sleep(3000);
         } catch (InterruptedException e){
             throw new RuntimeException(e);
         }

         // Neagtive Scenario

        String error_message_text = driver.findElement(errorMessage).getText();
         return error_message_text;

    }

    public void loginToVWOPageWithvalidCredentials(String user, String pwd){
        driver.findElement(userName).sendKeys(user);
        driver.findElement(passWord).sendKeys(pwd);
        driver.findElement(signInButton).click();

    }


}
