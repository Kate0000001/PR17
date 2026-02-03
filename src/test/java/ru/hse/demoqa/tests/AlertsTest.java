package ru.hse.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.hse.demoqa.base.BaseTest;
import ru.hse.demoqa.pages.AlertsPage;

public class AlertsTest extends BaseTest {

    @Test
    public void testSimpleAlert() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);
        alertsPage.open();

        alertsPage.clickAlertButton();
        alertsPage.acceptAlert();

        Assert.assertTrue(driver.getCurrentUrl().contains("alerts"),
                "Ожидалось, что после алерта останемся на странице alerts");
    }

    @Test
    public void testConfirmAlertAccept() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);
        alertsPage.open();

        alertsPage.clickConfirmButton();
        alertsPage.acceptAlert();

        String resultText = alertsPage.getConfirmResultText();
        Assert.assertTrue(resultText.contains("Ok"),
                "Ожидалось 'Ok' в результате подтверждения алерта");
    }

    @Test
    public void testPromptAlert() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);
        alertsPage.open();

        alertsPage.clickPromptButton();
        alertsPage.sendKeysToPrompt("Test User");

        String resultText = alertsPage.getPromptResultText();
        Assert.assertTrue(resultText.contains("Test User"),
                "Ожидалось введенное имя в результате prompt алерта");
    }
}