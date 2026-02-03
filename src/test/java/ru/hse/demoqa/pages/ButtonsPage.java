package ru.hse.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.hse.demoqa.base.BasePage;

public class ButtonsPage extends BasePage {

    private final By doubleClickBtn = By.id("doubleClickBtn");
    private final By rightClickBtn = By.id("rightClickBtn");
    private final By clickMeBtn = By.xpath("//button[text()='Click Me']");
    private final By doubleClickMessage = By.id("doubleClickMessage");
    private final By rightClickMessage = By.id("rightClickMessage");
    private final By dynamicClickMessage = By.id("dynamicClickMessage");

    public ButtonsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/buttons");
    }

    public void performDoubleClick() {
        WebElement button = element(doubleClickBtn);
        new Actions(driver).doubleClick(button).perform();
    }

    public void performRightClick() {
        WebElement button = element(rightClickBtn);
        new Actions(driver).contextClick(button).perform();
    }

    public void performClickMe() {
        click(clickMeBtn);
    }

    public boolean isDoubleClickMessageDisplayed() {
        try {
            return element(doubleClickMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRightClickMessageDisplayed() {
        try {
            return element(rightClickMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDynamicClickMessageDisplayed() {
        try {
            return element(dynamicClickMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}