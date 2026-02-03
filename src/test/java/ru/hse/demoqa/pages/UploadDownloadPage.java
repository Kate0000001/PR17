package ru.hse.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.hse.demoqa.base.BasePage;

public class UploadDownloadPage extends BasePage {

    private final By uploadFileInput = By.id("uploadFile");
    private final By uploadedFilePath = By.id("uploadedFilePath");
    private final By downloadButton = By.id("downloadButton");

    public UploadDownloadPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/upload-download");
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadFileInput).sendKeys(filePath);
    }

    public String getUploadedFilePath() {
        return element(uploadedFilePath).getText();
    }

    public void downloadFile() {
        click(downloadButton);
    }
}