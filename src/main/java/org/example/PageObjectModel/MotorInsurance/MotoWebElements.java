package org.example.PageObjectModel.MotorInsurance;

public class MotoWebElements {
    public static String productXpath = "//a[@href='javascript:void(0);' and contains(text(),'Products')]";
    public static String motorXpath = "(//button[@data-nested-tab='motorInsurance'])[1]";
    public static String bikeInsuranceXpath = "(//p[@class='fontSize16 plans-text' and contains(text(),'Bike Insurance')])[1]";
}
