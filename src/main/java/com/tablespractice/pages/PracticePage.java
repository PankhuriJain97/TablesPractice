package com.tablespractice.pages;

import com.tablespractice.base.CommonToAll;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.LinkedHashMap;
import java.util.Map;

public class PracticePage extends CommonToAll {

    WebDriver driver;

    public PracticePage(WebDriver driver)
    {
        this.driver = driver;
    }

    private int i;

    private By WebTableSection = By.xpath("//fieldset/legend[text()='Web Table Example']");
    private By Table = By.xpath("//table[@name = 'courses']");
    private By TableHeaders = By.xpath("//table[@name = 'courses']/tbody/tr[1]/th");
    private By Tablerows = By.xpath("//table[@name = 'courses']/tbody/tr");
    //private By TableCells = By.xpath("//table[@name = 'courses']/tbody/tr/td[" + i + "]");


    public boolean isWebTableSectionDisplayed()
    {
        return findElement(WebTableSection).isDisplayed();
    }

    public boolean isTablePresent()
    {
        return findElement(Table).isDisplayed();
    }

    public String get_header_text(int i)
    {
        return findListOfElements(TableHeaders).get(i).getText();
    }

    public int get_number_rows()
    {
        return findListOfElements(Tablerows).size();
    }

    public Map<String, String> getCoursePriceData()
    {
        Map<String,String> coursePricePairs = new LinkedHashMap<>();

        int rows = get_number_rows();

        for(int j = 2; j<=rows; j++)
        {

            String course = findElement(By.xpath("//table[@name='courses']/tbody/tr[" + j + "]/td[2]")).getText();

            String Price = findElement(By.xpath("//table[@name='courses']/tbody/tr[" + j + "]/td[3]")).getText();

            coursePricePairs.put(course,Price);
        }

        return coursePricePairs;
    }

    public Map<String, Integer> getFilteredMap()
    {
        Map<String,String> unFilteredMap = getCoursePriceData();
        Map<String, Integer> FilteredMap = new LinkedHashMap<>();

        unFilteredMap.forEach((course,Price) ->{

            Integer intPrice = Integer.parseInt(Price);

            if(intPrice > 30)
            {
                FilteredMap.put(course,intPrice);
            }
         });

        return FilteredMap;
    }




}
