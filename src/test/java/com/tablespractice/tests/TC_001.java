package com.tablespractice.tests;

import com.tablespractice.baseTest.CommonToAllTest;
import com.tablespractice.pages.PracticePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.tablespractice.driver.DriverManager.getDriver;

public class TC_001 extends CommonToAllTest {


    private PracticePage practicePage = new PracticePage(getDriver());

    @Test(description = "Verify WebTable Example Section is visible", groups = "TC1")
    public void verify_visibility_of_section()
    {
        Assert.assertTrue(practicePage.isWebTableSectionDisplayed());
    }

    @Test(description = "Verify Table is visible under the section", groups = "TC1")
    public void verify_visibility_of_Table()
    {
        Assert.assertTrue(practicePage.isTablePresent());
    }

    @Test(description = "Verify table headers")
    public void verify_headers()
    {
        Assert.assertEquals(practicePage.get_header_text(0),"Instructor");
        Assert.assertEquals(practicePage.get_header_text(1),"Course");
        Assert.assertEquals(practicePage.get_header_text(2),"Price");
    }
}
