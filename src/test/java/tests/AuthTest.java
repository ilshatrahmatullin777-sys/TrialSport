package tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;

public class AuthTest {

    private final LoginPage loginPage = new LoginPage();

    @BeforeAll
    public static void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 5000;

        // Оставляем браузер открытым, чтобы успеть рассмотреть результат
        Configuration.holdBrowserOpen = true;
    }

    @Test
    @DisplayName("Позитивный тест: Успешная авторизация")
    public void testSuccessfulLogin() {
        loginPage.openMainPage();

        // Вводим правильные данные тестового пользователя, под которые настроен наш login.html
        loginPage.loginWithCredentials("oee_k@bk.ru", "4CG4rhzp");

        // Проверяем, что после отправки формы на экране появился ЛК
        loginPage.getUserProfileLink()
                .shouldBe(Condition.visible)
                .shouldHave(Condition.text("Мой кабинет"));
    }

    @Test
    @DisplayName("Негативный тест: Авторизация с неверным паролем")
    public void testLoginWithInvalidPassword() {
        loginPage.openMainPage();

        // неверный пароль
        loginPage.loginWithCredentials("oee_k@bk.ru", "5CG4rhzp");

        // Проверяем, что после отправки формы на экране появилась красная ошибка
        loginPage.getErrorMessage()
                .shouldBe(Condition.visible)
                .shouldHave(Condition.text("Неверный логин или пароль"));
    }
}