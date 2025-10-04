package org.example.PageObjectModel.MotorInsurance;

import org.example.GenericFunctions.GenericMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MotoClaim extends GenericMethod {
   //private WebDriver driver;
    private WebDriverWait wait;

   public MotoClaim(WebDriver driver){
       super(driver);
       //this.driver = driver;
      wait = new WebDriverWait(driver, Duration.ofSeconds(30));
   }

   public void motoProduInsurance(){
      WebElement productEle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(MotoWebElements.productXpath)));
      productEle.click();
      WebElement motorEle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(MotoWebElements.motorXpath)));
      mouseHover(motorEle);
      motorEle.click();
   }

   public String colorVfy(){
      String actualColor = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(MotoWebElements.bikeInsuranceXpath))).getCssValue("color");
      System.out.println("color is " + actualColor);

      String hexColor = Color.fromString(actualColor).asHex();   //converting to hexa color
      System.out.println("hexColor" + hexColor);

      String expectedColor = "#dc3545";
      return Color.fromString(actualColor).asHex();


   }
}
