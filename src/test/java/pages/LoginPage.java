package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import java.net.URL;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    // поля нашего макета
    private final SelenideElement loginInput = $("[name='login_user']");
    private final SelenideElement passwordInput = $("[name='login_pass']");
    private final SelenideElement submitButton = $(".login_form_btn");

    // для проверок в тестах
    private final SelenideElement errorMessage = $(".login_error_msg");
    private final SelenideElement userProfileLink = $(".user_profile_name");

    public void openMainPage() {
        // загрузка локального HTML-файла из ресурсов проекта
        URL resource = getClass().getClassLoader().getResource("login.html");
        if (resource == null) {
            throw new IllegalArgumentException("Файл login.html не найден в папке src/test/resources!");
        }
        open(resource.toExternalForm());
    }

    public void loginWithCredentials(String login, String password) {
        // Ждем, пока форма станет доступна на экране
        loginInput.shouldBe(Condition.visible);

        // заполняем поля и отправляем форму
        loginInput.clear();
        loginInput.setValue(login);

        passwordInput.clear();
        passwordInput.setValue(password);

        submitButton.click();
    }

    public SelenideElement getErrorMessage() { return errorMessage; }
    public SelenideElement getUserProfileLink() { return userProfileLink; }
}