package com.tablespractice.tests;

import com.tablespractice.pages.PracticePage;
import org.testng.annotations.Test;

import static com.tablespractice.driver.DriverManager.getDriver;

public class TC_002 {

    private PracticePage practicePage = new PracticePage(getDriver());

    @Test(dependsOnGroups = "TC1", description = "")
    public void verify()
}
