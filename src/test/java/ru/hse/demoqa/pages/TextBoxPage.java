package ru.hse.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.hse.demoqa.base.BasePage;

public class TextBoxPage extends BasePage {

    private final By userName = By.id("userName");
    private final By userEmail = By.id("userEmail");
    private final By currentAddress = By.id("currentAddress");
    private final By permanentAddress = By.id("permanentAddress");
    private final By submitButton = By.id("submit");
    private final By output = By.id("output");
    private final By emailField = By.cssSelector("#userEmail");

    public TextBoxPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
    }

    public void fillForm(String name, String email, String currentAddr, String permanentAddr) {
        sendKeys(userName, name);
        sendKeys(userEmail, email);
        sendKeys(currentAddress, currentAddr);
        sendKeys(permanentAddress, permanentAddr);
        click(submitButton);
    }

    public boolean isOutputDisplayed() {
        try {
            return element(output).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getEmailValidationClass() {
        return driver.findElement(emailField).getAttribute("class");
    }

    public String getOutputText() {
        return element(output).getText();
    }
}