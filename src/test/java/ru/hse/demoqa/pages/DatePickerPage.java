package ru.hse.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.hse.demoqa.base.BasePage;

public class DatePickerPage extends BasePage {

    private final By datePickerInput = By.id("datePickerMonthYearInput");
    private final By dateAndTimePickerInput = By.id("dateAndTimePickerInput");
    private final By monthSelect = By.className("react-datepicker__month-select");
    private final By yearSelect = By.className("react-datepicker__year-select");
    private final By daySelector = By.cssSelector(".react-datepicker__day:not(.react-datepicker__day--outside-month)");

    public DatePickerPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/date-picker");
    }

    public void selectDate(String date) {
        // Очищаем поле и вводим дату
        WebElement dateInput = element(datePickerInput);
        dateInput.sendKeys(Keys.CONTROL + "a");
        dateInput.sendKeys(Keys.DELETE);
        dateInput.sendKeys(date);
        dateInput.sendKeys(Keys.ENTER);
    }

    public String getSelectedDate() {
        return element(datePickerInput).getAttribute("value");
    }

    public void selectDateAndTime(String dateTime) {
        WebElement dateTimeInput = element(dateAndTimePickerInput);
        dateTimeInput.sendKeys(Keys.CONTROL + "a");
        dateTimeInput.sendKeys(Keys.DELETE);
        dateTimeInput.sendKeys(dateTime);
        dateTimeInput.sendKeys(Keys.ENTER);
    }

    public String getSelectedDateTime() {
        return element(dateAndTimePickerInput).getAttribute("value");
    }
}