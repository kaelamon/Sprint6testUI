package org.example.test;

import org.example.pageobject.MainPage;
import org.example.pageobject.OrderPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateOrderTest {

    private WebDriver driver;
    private final String customerName = "Иван";
    private final String customerSurname = "Петров";
    private final String customerAddress = "ул. Тверская, д. 7";
    private final String customerStation = "Черкизовская";
    private final String customerPhone = "+79991234567";
    private final String date = LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")); //Я загуглил как сделать сегодняшнюю дату
    private final String period = "сутки";
    private final String colour = "black";
    private final String comment = "Тест";

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://qa-scooter.education-services.ru/");
    }

    @Test
    public void createOrderFromHeaderTest(){
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOrderButtonInHeader();
        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillCustomerData(
                customerName,
                customerSurname,
                customerAddress,
                customerStation,
                customerPhone
        );
        orderPage.clickNextButton();
        orderPage.fillRentData(
                date,
                period,
                colour,
                comment
        );
        orderPage.clickOrderButton();
        orderPage.confirmOrder();
        assertTrue(orderPage.isOrderSuccessDisplayed(), "Окно успешного оформления заказа не отобразилось");
    }

    @Test
    public void createOrderFromMiddleTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOrderButtonInMiddle();
        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillCustomerData(
                customerName,
                customerSurname,
                customerAddress,
                customerStation,
                customerPhone
        );
        orderPage.clickNextButton();
        orderPage.fillRentData(
                date,
                period,
                colour,
                comment
        );
        orderPage.clickOrderButton();
        orderPage.confirmOrder();
        assertTrue(orderPage.isOrderSuccessDisplayed(), "Окно успешного оформления заказа не отобразилось");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
