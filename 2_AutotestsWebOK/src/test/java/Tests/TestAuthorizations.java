package Tests;

import Pages.HomePage;
import ValueObject.Credentials;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Map;


public class TestAuthorizations extends TestBase{

    public final static String userNameValid = "technopol63";
    public final static String passwordValid = "technopolisPassword";
    private static final Credentials VALID_CREDENTIALS =
            new Credentials (userNameValid , passwordValid );


    private static final Credentials INVALID_CREDENTIALS_PASSWORD_NULL =
            new Credentials (userNameValid, null);

    private static final Credentials INVALID_CREDENTIALS_LOGIN_NULL =
            new Credentials(null, passwordValid);

    private static final Credentials INVALID_CREDENTIALS_LOGIN_PASSWORD_NULL =
            new Credentials(null, null);

    Map<String, String> passwordPromptTexts = Map.ofEntries(
            Map.entry("Українська", "Введіть пароль"),
            Map.entry("English", "Enter password"),
            Map.entry("Казак тілі", "Құпия сөзді енгізіңіз"),
            Map.entry("O’zbek till", "Parolni kiriting"),
            Map.entry("Azarbaycan dili", "Parol daxil edin"),
            Map.entry("Türkçe", "Şifre girin"),
            Map.entry("Русский", "Введите пароль"),
            Map.entry("Беларуская", "Увядзіце пароль"),
            Map.entry("Татар теле", "Серле сүзне кертегез"),
            Map.entry("Єшкіргій", "Керү сүзен кертегез"),
            Map.entry("Română (MD)", "Introduceți parola"),
            Map.entry("Română (RO)", "Introduceți parola")
    );


    Map<String, String> loginPromptTexts = Map.ofEntries(
            Map.entry("Українська", "Введіть логін"),
            Map.entry("English", "Enter login"),
            Map.entry("Казак тілі", "Логинді енгізіңіз"),
            Map.entry("O’zbek till", "Loginni kiriting"),
            Map.entry("Azarbaycan dili", "Login daxil edin"),
            Map.entry("Türkçe", "Kullanıcı adı girin"),
            Map.entry("Русский", "Введите логин"),
            Map.entry("Беларуская", "Увядзіце лагін"),
            Map.entry("Татар теле", "Логин кертегез"),
            Map.entry("Єшкіргій", "Керү исемен кертегез"),
            Map.entry("Română (MD)", "Introduceți loginul"),
            Map.entry("Română (RO)", "Introduceți loginul")
    );


    @Tag("Login Page")
    @Tag("Positive test")
    @DisplayName("Вход в систему в существующий аккаунт")
    @Test
    public void testAuthorizationWithLoginAndPasswordValid () {
        authorizationPage
                .setLogin(VALID_CREDENTIALS.getLOGIN())
                .setPassword(VALID_CREDENTIALS.getPASSWORD())
                .clickEnterButton();

        HomePage homePage = new HomePage();
        homePage.checkPage();
        Assertions.assertTrue(homePage
                .isMenuDisplayed(), "Меню должно отображаться после авторизации");
    }


    @Tag("Login Page")
    @Tag("Negative test")
    @DisplayName("Попытка входа в систему, пользователь не заполнил поле пароля")
    @Test
    public void testAuthorizationWithLoginInvalid() {
        IllegalStateException exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            authorizationPage
                    .setLogin(INVALID_CREDENTIALS_PASSWORD_NULL.getLOGIN())
                    .setPassword(INVALID_CREDENTIALS_PASSWORD_NULL.getPASSWORD())
                    .clickEnterButton();
        });

        boolean foundMatch = false;
        String errorMessage = exception.getMessage();

        for (Map.Entry<String, String> entry : passwordPromptTexts.entrySet()) {
            if (errorMessage.contains(entry.getValue())) {
                System.out.println("Найдено соответствие password для языка " +
                        entry.getKey() + ": " + entry.getValue());
                foundMatch = true;
                break;
            }
        }

        Assertions.assertTrue(foundMatch,
                "Сообщение об ошибке не содержит ожидаемую фразу о пароле ни на одном из поддерживаемых языков. " +
                        "Полученное сообщение: " + errorMessage);
    }



    @Tag("Login Page")
    @Tag("Negative test")
    @DisplayName("Попытка входа в систему, пользователь не заполнил поле логина")
    @Test
    public void testAuthorizationWithPasswordInvalid() {
        IllegalStateException exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            authorizationPage
                    .setLogin(INVALID_CREDENTIALS_LOGIN_NULL.getLOGIN())
                    .setPassword(INVALID_CREDENTIALS_LOGIN_NULL.getPASSWORD())
                    .clickEnterButton();
        });

        boolean foundMatch = false;
        String errorMessage = exception.getMessage();

        for (Map.Entry<String, String> entry : loginPromptTexts.entrySet()) {
            if (errorMessage.contains(entry.getValue())) {
                System.out.println("Найдено соответствие login для языка " +
                        entry.getKey() + ": " + entry.getValue());
                foundMatch = true;
                break;
            }
        }

        Assertions.assertTrue(foundMatch,
                "Сообщение об ошибке не содержит ожидаемую фразу о логине ни на одном из поддерживаемых языков. " +
                        "Полученное сообщение: " + errorMessage);
    }


    @Tag("Login Page")
    @Tag("Negative test")
    @DisplayName("Попытка входа в систему, пользователь не заполнил поле логина и пароля")
    @Test
    public void testAuthorizationWithoutPasswordAndPasswordInvalid() {
        IllegalStateException exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            authorizationPage
                    .setLogin(INVALID_CREDENTIALS_LOGIN_PASSWORD_NULL.getLOGIN())
                    .setPassword(INVALID_CREDENTIALS_LOGIN_PASSWORD_NULL.getPASSWORD())
                    .clickEnterButton();
        });

        boolean foundMatch = false;
        String errorMessage = exception.getMessage();

        for (Map.Entry<String, String> entry : loginPromptTexts.entrySet()) {
            if (errorMessage.contains(entry.getValue())) {
                System.out.println("Найдено соответствие login для языка " +
                        entry.getKey() + ": " + entry.getValue());
                foundMatch = true;
                break;
            }
        }

        Assertions.assertTrue(foundMatch,
                "Сообщение об ошибке не содержит ожидаемую фразу о логине ни на одном из поддерживаемых языков. " +
                        "Полученное сообщение: " + errorMessage);
    }

}
