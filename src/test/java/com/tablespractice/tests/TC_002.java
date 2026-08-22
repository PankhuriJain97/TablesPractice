package com.tablespractice.tests;

import com.tablespractice.baseTest.CommonToAllTest;
import com.tablespractice.pages.PracticePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static com.tablespractice.driver.DriverManager.getDriver;

public class TC_002 extends CommonToAllTest {

    @Test(description = "verify non-empty course name and numeric price", dependsOnGroups = "TC1", groups = "TC2")
    public void verify_course_price()
    {
        Map<String, String> coursePriceMap = practicePage.getCoursePriceData();

        Assert.assertFalse(coursePriceMap.isEmpty(),"no content found");

        coursePriceMap.forEach((course, price) -> {
            Assert.assertFalse(course.isEmpty(), "course name is empty");

            Assert.assertTrue(price.matches("\\d+"),"price is not numeric for course = " + course);
        });
    }

    @Test(description = "verify course price pairs are equal to non-header rows"
            ,dependsOnGroups = "TC1", groups = "TC2")
    public void verify_number()
    {
        Map<String, String> coursePriceMap = practicePage.getCoursePriceData();
        Assert.assertEquals(coursePriceMap.size(),practicePage.get_number_rows() - 1);
    }


}
