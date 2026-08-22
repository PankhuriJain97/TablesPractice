package com.tablespractice.tests;

import com.tablespractice.baseTest.CommonToAllTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class TC_003 extends CommonToAllTest {

    @Test(description = "verify all the courses have price > 30", dependsOnGroups = "TC2")
    public void verify_filtered_list()
    {
        Map<String,Integer> filteredMap = practicePage.getFilteredMap();

        filteredMap.forEach((course,price) ->{

            Assert.assertTrue(price>30, "Price is less than or equal to 30 for course = " + course);
        });
    }

    @Test(description = "verify number of returned items matches count of rows with price > 30", dependsOnGroups = "TC2")
    public void verify_count()
    {
        Map<String,Integer> filteredMap = practicePage.getFilteredMap();
        Assert.assertEquals(filteredMap.size(), 1);
    }
}
