package org.example.GenericFunctions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class GenericMethod {
    protected WebDriver driver;
    protected Actions act;
    JavascriptExecutor js;


    public GenericMethod(WebDriver driver){
        this.driver = driver;
        act = new Actions(driver);   //initialize actions with driver
        js = (JavascriptExecutor) driver;
    }

    public boolean mouseHover(WebElement element){
        try {
            act.moveToElement(element).perform();
            return true;

        } catch (Exception e) {
            System.out.println("Exception in mousehover" + e.getMessage());
            return false;
        }
    }

    public String getApplicationUrl(String url){
        System.out.println("driver----->" + driver);
        driver.get(url);
        driver.manage().window().maximize();
        return  url;
    }

    public void scrollIntoView(WebElement element) {
       // log.info("scroll till web element");
        js.executeScript("arguments[0].scrollIntoView()", element);
    }
}
