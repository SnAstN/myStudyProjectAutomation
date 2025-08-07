package Tests;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class TestWithoutAuthorizations extends TestBase{

    private static Stream<LanguageData> languageProvider() {
        return Stream.of(
                new LanguageData("Українська", "Зареєструватися", "Пароль"),
                new LanguageData("Русский", "Зарегистрироваться", "Пароль"),
                new LanguageData("English", "Register", "Password"),
                new LanguageData("Беларуская", "Зарэгістравацца", "Пароль"),
                new LanguageData("ქართული", "რეგისტრირება", "პაროლი"),
                new LanguageData("Татар теле", "Теркәлү", "Серсүз"),
                new LanguageData("Қазақ тілі", "Тіркелу", "Құпия сөз"),
                new LanguageData("Հայերեն", "Գրանցվել", "Գաղտնաբառ"),
                new LanguageData("O'zbek tili", "Ro‘yxatdan o‘tish", "Parol"),
                new LanguageData("Română (MD)", "Înregistrează-te", "Parolă"),
                new LanguageData("Azərbaycan dili", "Qeydiyyatdan keç", "Şifrə"),
                new LanguageData("Türkçe", "Kaydol", "Parola")
        );
    }


    @DisplayName("Проверка работоспособность функции смены языка")
    @ParameterizedTest(name = "Проверка смены языка на {0}")
    @MethodSource("languageProvider")
    public void testChangeLanguage(LanguageData languageData) {

        String currentRegisterText = authorizationPage.getRegisterButtonText();
        if (currentRegisterText.equals(languageData.getRegisterText())) {
            System.out.println("Язык " + languageData.getLanguageName() + " уже выбран");
            return;
        }

        authorizationPage.changeLanguage(languageData.getLanguageName());

        String newRegisterText = authorizationPage.getRegisterButtonText();
        String newPasswordText = authorizationPage.getPasswordLabelText();


        Assertions.assertEquals(languageData.getRegisterText(), newRegisterText,
                "Неверный текст кнопки регистрации для языка " + languageData.getLanguageName());
        Assertions.assertEquals(languageData.getPasswordText(), newPasswordText,
                "Неверный текст метки пароля для языка " + languageData.getLanguageName());
    }


    public static class LanguageData {
        private final String languageName;
        private final String registerText;
        private final String passwordText;

        public LanguageData(String languageName, String registerText, String passwordText) {
            this.languageName = languageName;
            this.registerText = registerText;
            this.passwordText = passwordText;
        }

        public String getLanguageName() {
            return languageName;
        }

        public String getRegisterText() {
            return registerText;
        }

        public String getPasswordText() {
            return passwordText;
        }

        @Override
        public String toString() {
            return languageName;
        }
    }
}

