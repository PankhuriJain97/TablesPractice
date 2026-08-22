package com.tablespractice.pages;

import com.tablespractice.base.CommonToAll;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PracticePage extends CommonToAll {

    WebDriver driver;

    public PracticePage(WebDriver driver)
    {
        this.driver = driver;
    }

    private By WebTableSection = By.xpath("//fieldset/legend[text()='Web Table Example']");
    private By Table = By.xpath("//table[@name = 'courses']");
    private By TableHeaders = By.xpath("//table[@name = 'courses']/tbody/tr[1]/th");



    public boolean isWebTableSectionDisplayed()
    {
        openURL();
        return findElement(WebTableSection).isDisplayed();
    }

    public boolean isTablePresent()
    {
        openURL();
        return findElement(Table).isDisplayed();
    }

    public String get_header_text(int i)
    {
        openURL();
        return findListOfElements(TableHeaders).get(i).getText();
    }
}
