package com.tablespractice.base;

import com.tablespractice.utils.PropertiesReader;
import com.tablespractice.utils.WaitHelpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static com.tablespractice.driver.DriverManager.getDriver;

public class CommonToAll {
    public void openURL()
    {
        getDriver().get(PropertiesReader.readKey("url"));
    }

    public WebElement findElement(By by)
    {
        WaitHelpers.checkVisibility(getDriver(),by);
        return getDriver().findElement(by);
    }

    public List<WebElement> findListOfElements(By by)
    {
        WaitHelpers.checkVisibility(getDriver(),by);
        return getDriver().findElements(by);
    }
}
