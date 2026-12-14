package org.example.pageobject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private final WebDriver driver;
    //Локатор "Имя"
    private final By nameInput = By.xpath("//input[@placeholder='* Имя']");
    //Локатор "Фамилия"
    private final By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    //Локатор "Адрес"
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    //Локатор "Станция метро"
    private final By metroStationInput = By.xpath("//input[@placeholder='* Станция метро']");
    //Локатор "Телефон"
    private final By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    //Локатор кнопки Далее
    private final By nextButton = By.xpath("//button[contains(@class, 'Button_Middle__1CSJM')]");
    //Локатор "Календаря"
    private final By calendarInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    //Локатор "Срока аренды"
    private final By rentalPeriod = By.className("Dropdown-placeholder");
    //Локатор чекбокса "Черный"
    private final By checkBoxBlack = By.id("black");
    //Локатор чекбокса "Серый"
    private final By checkBoxGrey = By.id("grey");
    //Локатор комментарий для курьера
    private final By commentForCourier = By.xpath("//input[@placeholder='Комментарий для курьера']");
    //Локатор кнопки "Заказать"
    private final By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons__1xGrp')]//button[contains(@class, 'Button_Middle__1CSJM') and normalize-space(text())='Заказать']");
    //Локатор кнопки Да в окне подтверждения
    private final By confirmOrderButton = By.xpath(
            "//div[contains(@class, 'Order_Modal')]//button[contains(@class, 'Button_Middle__1CSJM') and normalize-space(text())='Да']"
    );
    //Локатор заголовка окна успешного оформления заказа
    private final By orderSuccessHeader = By.xpath("//div[contains(@class, 'Order_ModalHeader__3FDaJ') and contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    public void enterSurname(String surname) {
        driver.findElement(surnameInput).sendKeys(surname);
    }

    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void selectMetroStation(String stationName) {
        WebElement input = driver.findElement(metroStationInput);
        input.click();
        input.sendKeys(stationName);

        By stationSelect = By.xpath(
                "//div[contains(@class, 'select-search__select')]//*[text()='" + stationName + "']"
        );
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(stationSelect))
                .click();
    }

    public void fillCustomerData(String name, String surname, String address, String stationName, String phone) {
        enterName(name);
        enterSurname(surname);
        enterAddress(address);
        selectMetroStation(stationName);
        enterPhone(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public void setDateInCalendar(String date) {
        driver.findElement(calendarInput).sendKeys(date);
        driver.findElement(calendarInput).sendKeys(Keys.ENTER);
    }

    public void setRentalPeriod(String period) {
        driver.findElement(rentalPeriod).click();

        By periodOption = By.xpath(
                "//div[@class='Dropdown-option' and normalize-space(text())='" + period + "']"
        );

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(periodOption))
                .click();
    }

    public void setCheckBox(String colour) {
        if (colour == null) {
            return;
        }
        switch (colour.toLowerCase()) {
            case "black":
                driver.findElement(checkBoxBlack).click();
                break;
            case "grey":
                driver.findElement(checkBoxGrey).click();
                break;
            default:
                throw new IllegalArgumentException("Неизвестный цвет самоката: " + colour);
        }
    }

    public void setCommentForCourier(String comment) {
        driver.findElement(commentForCourier).sendKeys(comment);
    }

    public void fillRentData(String date, String period, String colour, String comment) {
        setDateInCalendar(date);
        setRentalPeriod(period);
        setCheckBox(colour);
        setCommentForCourier(comment);
    }

    public void clickOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(orderButton))
                .click();
    }

    public void confirmOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(confirmOrderButton))
                .click();
    }

    public boolean isOrderSuccessDisplayed() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(orderSuccessHeader))
                    .isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
