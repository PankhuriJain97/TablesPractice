package com.tablespractice.base;

import com.tablespractice.utils.PropertiesReader;

import static com.tablespractice.driver.DriverManager.getDriver;

public class CommonToAll {
    public void openURL()
    {
        getDriver().get(PropertiesReader.readKey("url"));
    }
}
