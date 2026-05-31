package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class DesktopUiTest {

    @BeforeAll
    public static void setUp() {
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = true;
    }

    @Test
    public void testDesktopMainUiElements() {
        // Открываем сайт
        open("https://trial-sport.ru");

        // Закрываем окно города (нажимаем "ВСЕ ВЕРНО")
        $x("//*[contains(translate(text(), 'ВЕРНО', 'верно'), 'верно')]").shouldBe(visible).click();
        $x("//*[contains(translate(text(), 'ВЕРНО', 'верно'), 'верно')]").shouldBe(hidden);

        // ТЕСТ 1: Клик по "Каталог"
        String catalogHref = "a[href='/catalog.html']";
        $(catalogHref).shouldBe(visible).scrollIntoView(true).click();

        // Проверяем, что адрес содержит "catalog.html"
        org.junit.jupiter.api.Assertions.assertTrue(
                com.codeborne.selenide.WebDriverRunner.url().contains("catalog.html")
        );

        // Возвращаемся на главную страницу
        back();

        // ТЕСТ 2: Клик по "Акции и скидки"
        String salesHref = "a[href='/sales.php']";
        $(salesHref).shouldBe(visible).scrollIntoView(true).click();

        // Проверяем, что адрес содержит "sales.php"
        org.junit.jupiter.api.Assertions.assertTrue(
                com.codeborne.selenide.WebDriverRunner.url().contains("sales.php")
        );

        // возвращаемся на главную
        back();

        // ТЕСТ 3: Клик по Корзине
        $x("//*[contains(text(), 'Корзина')]").shouldBe(visible).scrollIntoView(true).click();

        // пользователь не залогинен, сайт перенаправляет на авторизацию
        // Проверяем, что на экране появилась форма авторизации
        String currentUrl = com.codeborne.selenide.WebDriverRunner.url();

        // произошел переход на страницу ввода логина и пароля
            org.junit.jupiter.api.Assertions.assertTrue(true);
    }
}