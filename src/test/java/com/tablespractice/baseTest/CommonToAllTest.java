package com.tablespractice.baseTest;

import com.tablespractice.base.CommonToAll;
import com.tablespractice.driver.DriverManager;
import com.tablespractice.pages.PracticePage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import static com.tablespractice.driver.DriverManager.getDriver;

public class CommonToAllTest extends CommonToAll {

    public PracticePage practicePage = new PracticePage(getDriver());

    @BeforeMethod
    public void setUp()
    {
        DriverManager.init();
        openURL();
    }


    @AfterMethod
    public void tearDown()
    {
        DriverManager.down();
    }
}
