package ru.hse.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.hse.demoqa.base.BaseTest;
import ru.hse.demoqa.pages.DatePickerPage;

public class DatePickerTest extends BaseTest {

    @Test
    public void testDateSelection() {
        DatePickerPage datePickerPage = new DatePickerPage(driver, wait);
        datePickerPage.open();

        String testDate = "01/01/2024";
        datePickerPage.selectDate(testDate);

        String selectedDate = datePickerPage.getSelectedDate();
        Assert.assertEquals(selectedDate, testDate,
                "Ожидалась другая дата после выбора");
    }

    @Test
    public void testDateTimeSelection() {
        DatePickerPage datePickerPage = new DatePickerPage(driver, wait);
        datePickerPage.open();

        String testDateTime = "January 1, 2024 12:00 AM";
        datePickerPage.selectDateAndTime(testDateTime);

        String selectedDateTime = datePickerPage.getSelectedDateTime();
        Assert.assertTrue(selectedDateTime.contains("January"),
                "Ожидался месяц January в выбранной дате и времени");
    }
}