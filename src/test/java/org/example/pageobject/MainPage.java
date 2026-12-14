package org.example.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;
    //Локатор "Вопросы о важном"
    private final By faq = By.className("Home_FourPart__1uthg");
    //Локатор вопросов
    private final By questions = By.xpath(".//*[starts-with(@id, 'accordion__heading-')]");
    //Локатор текста
    private final By answers = By.xpath(".//*[starts-with(@id, 'accordion__panel-')]");
    // Локатор верхней кнопки «Заказать»
    private final By orderButtonHeader = By.cssSelector("button.Button_Button__ra12g");
    // Локатор нижней кнопки «Заказать» (в блоке страницы)
    private final By orderButtonMiddle = By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void scrollToFaq() {
        WebElement faqElement = driver.findElement(faq);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView();", faqElement);
    }

    public void clickQuestion(int index) {
        WebElement question = driver.findElements(questions).get(index);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(question));
        question.click();
    }

    public String getAnswer(int index) {
        WebElement answer = driver.findElements(answers).get(index);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(answer));
        return answer.getText();
    }

    public void clickOrderButtonInHeader() {
        driver.findElement(orderButtonHeader).click();
    }

    public void clickOrderButtonInMiddle() {
        WebElement faqElement = driver.findElement(faq);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView();", faqElement);
        WebElement button = driver.findElement(orderButtonMiddle);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(button));
        button.click();
    }
}
