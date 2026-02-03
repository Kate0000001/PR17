package ru.hse.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.hse.demoqa.base.BaseTest;
import ru.hse.demoqa.pages.ButtonsPage;

public class ButtonsTest extends BaseTest {

    @Test
    public void testDoubleClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver, wait);
        buttonsPage.open();

        buttonsPage.performDoubleClick();

        Assert.assertTrue(buttonsPage.isDoubleClickMessageDisplayed(),
                "Ожидалось сообщение после двойного клика");
    }

    @Test
    public void testRightClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver, wait);
        buttonsPage.open();

        buttonsPage.performRightClick();

        Assert.assertTrue(buttonsPage.isRightClickMessageDisplayed(),
                "Ожидалось сообщение после правого клика");
    }

    @Test
    public void testDynamicClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver, wait);
        buttonsPage.open();

        buttonsPage.performClickMe();

        Assert.assertTrue(buttonsPage.isDynamicClickMessageDisplayed(),
                "Ожидалось сообщение после клика по 'Click Me'");
    }
}