package ru.hse.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.hse.demoqa.base.BaseTest;
import ru.hse.demoqa.pages.TextBoxPage;

public class TextBoxTest extends BaseTest {

    @Test
    public void testSubmitValidData() {
        TextBoxPage textBoxPage = new TextBoxPage(driver, wait);
        textBoxPage.open();

        textBoxPage.fillForm(
                "Иван Иванов",
                "ivan@example.com",
                "ул. Ленина, д. 10",
                "ул. Пушкина, д. 20"
        );

        Assert.assertTrue(textBoxPage.isOutputDisplayed(),
                "Ожидалось появление блока вывода после отправки формы");

        String outputText = textBoxPage.getOutputText();
        Assert.assertTrue(outputText.contains("Иван Иванов"),
                "Ожидалось имя в выводе");
        Assert.assertTrue(outputText.contains("ivan@example.com"),
                "Ожидался email в выводе");
    }

    @Test
    public void testInvalidEmailHighlight() {
        TextBoxPage textBoxPage = new TextBoxPage(driver, wait);
        textBoxPage.open();

        textBoxPage.fillForm(
                "Иван Иванов",
                "invalid-email",
                "ул. Ленина, д. 10",
                "ул. Пушкина, д. 20"
        );

        String cssClass = textBoxPage.getEmailValidationClass();
        Assert.assertTrue(cssClass.contains("field-error") || cssClass.contains("error"),
                "Ожидалось визуальное указание на невалидный email");
    }
}