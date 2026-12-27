package ru.netology.test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.api.ApiHelper;
import ru.netology.data.DataGenerator;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class LoginTest {

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = false;
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    void shouldLoginWithValidUser() {
        DataGenerator.UserInfo user = DataGenerator.Registration.generateUser("ru");
        ApiHelper.createUser(user);

        open("http://localhost:9999");

        $("[data-test-id='login'] input").setValue(user.getLogin());
        $("[data-test-id='password'] input").setValue(user.getPassword());
        $("[data-test-id='action-login']").click();

        $("h2").shouldBe(visible).shouldHave(text("Личный кабинет"));
    }

    @Test
    void shouldNotLoginWithWrongPassword() {
        DataGenerator.UserInfo user = DataGenerator.Registration.generateUser("ru");
        ApiHelper.createUser(user);

        open("http://localhost:9999");

        $("[data-test-id='login'] input").setValue(user.getLogin());
        $("[data-test-id='password'] input").setValue("wrong-password");
        $("[data-test-id='action-login']").click();

        $("[data-test-id='error-notification']")
                .shouldBe(visible)
                .shouldHave(text("Ошибка! Неверно указан логин или пароль"));
    }

    @Test
    void shouldNotLoginWithWrongLogin() {
        DataGenerator.UserInfo user = DataGenerator.Registration.generateUser("ru");
        ApiHelper.createUser(user);

        open("http://localhost:9999");

        $("[data-test-id='login'] input").setValue("wrong-login");
        $("[data-test-id='password'] input").setValue(user.getPassword());
        $("[data-test-id='action-login']").click();

        $("[data-test-id='error-notification']")
                .shouldBe(visible)
                .shouldHave(text("Ошибка! Неверно указан логин или пароль"));
    }

    @Test
    void shouldNotLoginWithBlockedUser() {
        DataGenerator.UserInfo user = DataGenerator.Registration.generateUser("ru", "blocked");
        ApiHelper.createUser(user);

        open("http://localhost:9999");

        $("[data-test-id='login'] input").setValue(user.getLogin());
        $("[data-test-id='password'] input").setValue(user.getPassword());
        $("[data-test-id='action-login']").click();

        $("[data-test-id='error-notification']")
                .shouldBe(visible)
                .shouldHave(text("Ошибка! Пользователь заблокирован"));
    }

    @Test
    void shouldNotLoginWithNonExistentUser() {
        DataGenerator.UserInfo user = DataGenerator.Registration.generateUser("ru");

        open("http://localhost:9999");

        $("[data-test-id='login'] input").setValue(user.getLogin());
        $("[data-test-id='password'] input").setValue(user.getPassword());
        $("[data-test-id='action-login']").click();

        $("[data-test-id='error-notification']")
                .shouldBe(visible)
                .shouldHave(text("Ошибка! Неверно указан логин или пароль"));
    }
}