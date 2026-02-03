package ru.hse.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.hse.demoqa.base.BasePage;

public class WindowsPage extends BasePage {

    private final By newTabButton = By.id("tabButton");
    private final By newWindowButton = By.id("windowButton");
    private final By newWindowMessageButton = By.id("messageWindowButton");
    private final By sampleHeading = By.id("sampleHeading");

    public WindowsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/browser-windows");
    }

    public void openNewTab() {
        click(newTabButton);
    }

    public void switchToNewTab() {
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    public void closeCurrentTabAndSwitchBack(String originalWindow) {
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    public String getSampleHeadingText() {
        return element(sampleHeading).getText();
    }

    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }
}