package ru.netology.data;

import com.github.javafaker.Faker;
import lombok.Value;

import java.util.Locale;

public class DataGenerator {
    private DataGenerator() {
    }

    @Value
    public static class UserInfo {
        String login;
        String password;
        String status;
    }

    public static class Registration {
        private Registration() {
        }

        public static UserInfo generateUser(String locale, String status) {
            Faker faker = new Faker(new Locale(locale));
            String login = faker.name().username();
            String password = faker.internet().password();
            return new UserInfo(login, password, status);
        }

        public static UserInfo generateUser(String locale) {
            return generateUser(locale, "active");
        }

        public static String generateWrongPassword() {
            Faker faker = new Faker(new Locale("ru"));
            return faker.internet().password();
        }

        public static String generateWrongLogin() {
            Faker faker = new Faker(new Locale("ru"));
            return faker.name().username();
        }
    }
}