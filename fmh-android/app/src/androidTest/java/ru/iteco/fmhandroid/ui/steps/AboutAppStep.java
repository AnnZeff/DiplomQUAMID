package ru.iteco.fmhandroid.ui.steps;

import io.qameta.allure.kotlin.Step;
import ru.iteco.fmhandroid.ui.pages.AboutAppPage;

public class AboutAppStep {
    private final AboutAppPage aboutAppPage;
    public AboutAppStep() {this.aboutAppPage = new AboutAppPage(); }

    @Step("Проверка перехода на страницу 'О приложении'")
    public void openAboutApp() { aboutAppPage.getAboutAppPage(); }

    @Step("Проверка перехода на страницу 'Политика конфиденциальности'")
    public void openPrivacyPolicy() { aboutAppPage.clickPrivacyPolicy(); }

    @Step("Проверка перехода на страницу 'Пользовательское соглашение'")
    public void openTermsOfUse() { aboutAppPage.clickTermsOfUse(); }

    @Step("Ссылка на страницу 'Политика конфиденциальности'")
    public String getPrivacyLink() { return aboutAppPage.getPrivacyLink(); }

    @Step("Ссылка на страницу 'Пользовательское соглашение'")
    public String getTermsLink() { return aboutAppPage.getTermsLink(); }

    @Step("Проверка работы кнопки 'Назад'")
    public void clickBackButton() { aboutAppPage.clickBackButton(); }



}
