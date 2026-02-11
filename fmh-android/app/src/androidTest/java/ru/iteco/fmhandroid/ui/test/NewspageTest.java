package ru.iteco.fmhandroid.ui.test;

import android.view.View;

import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.idling.CountingIdlingResource;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import io.qameta.allure.android.runners.AllureAndroidJUnit4;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.junit4.DisplayName;
import ru.iteco.fmhandroid.ui.AppActivity;
import ru.iteco.fmhandroid.ui.steps.AboutAppStep;
import ru.iteco.fmhandroid.ui.steps.AppHomepageStep;
import ru.iteco.fmhandroid.ui.steps.AuthorizationStep;
import ru.iteco.fmhandroid.ui.steps.EditNewsStep;
import ru.iteco.fmhandroid.ui.steps.FilterNewsStep;
import ru.iteco.fmhandroid.ui.steps.NewspageStep;
import ru.iteco.fmhandroid.ui.steps.QuotespageStep;

@LargeTest
//@RunWith(AndroidJUnit4.class)
@RunWith(AllureAndroidJUnit4.class)

@Epic("Блок 5. Страница 'Новости'. Тестовые сценарии ТС-026 - ТС-031")

public class NewspageTest {
    AppHomepageStep appHomepageStep = new AppHomepageStep();
    AuthorizationStep authorizationStep = new AuthorizationStep();
    NewspageStep newspageStep = new NewspageStep();
    AboutAppStep aboutAppStep = new AboutAppStep();
    QuotespageStep quotespageStep = new QuotespageStep();
    FilterNewsStep filterNewsStep = new FilterNewsStep();
    EditNewsStep editNewsStep = new EditNewsStep();

    @Rule
    public ActivityScenarioRule<AppActivity> activityScenarioRule =
            new ActivityScenarioRule<>(AppActivity.class);
    private View decorView;

    private static final String GLOBAL_RESOURCE_NAME = "GLOBAL";

    @Before
    public void logIn() {
        CountingIdlingResource espressoIdlingResource = new CountingIdlingResource(GLOBAL_RESOURCE_NAME);
        IdlingRegistry.getInstance().register(espressoIdlingResource);
        authorizationStep.loadAuthorizationPage();
        authorizationStep.checkAuthTitleIsDisplayed();
        activityScenarioRule.getScenario().onActivity(activity -> decorView = activity.getWindow().getDecorView());
        IdlingRegistry.getInstance().unregister(espressoIdlingResource);
        authorizationStep.inputLogin(authorizationStep.getValidLogin());
        authorizationStep.inputPassword(authorizationStep.getValidPassword());
        authorizationStep.clickLoginButton();
        appHomepageStep.loadAppHomepagePage();
        appHomepageStep.checkHomePageImage();
        appHomepageStep.openNewsPage();
        newspageStep.openNewspage();
    }

    @After
    public void tearDown() {
        logoutIfLoggedIn();
    }

    private void logoutIfLoggedIn() {
        appHomepageStep.clickUserAccount();
        appHomepageStep.clickLogoutButton();
    }

    @Test
    @DisplayName("ТС-026. Переход на главную страницу приложения через главное меню")
    public void mainMenuElementMainPageTest() {
        newspageStep.openMainPage();
        appHomepageStep.checkHomePageImage();
    }

    @Test
    @DisplayName("ТС-027. Переход на страницу 'О приложении' через главное меню")
    public void mainMenuElementAboutAppTest() {
        newspageStep.openAboutAppPage();
        aboutAppStep.openAboutApp();
    }

    @Test
    @DisplayName("ТС-028. Переход на страницу 'Цитаты' через кнопку на панели управления приложением")
    public void openQuotesTest() {
        newspageStep.clickMissionButton();
        quotespageStep.openQuotespage();
    }

    @Test
    @DisplayName("ТС-029. Переход на страницу 'Новости' через главное меню")
    public void mainMenuElementNewsIsNotActiveTest() {
        newspageStep.openNewspage();
    }

    @Test
    @DisplayName("ТС-030. Работа кнопки 'Фильтр'")
    public void openFilterNewsTest() {
        newspageStep.clickFilterNewsButton();
        filterNewsStep.openFilterNews();
    }

    @Test
    @DisplayName("ТС-031. Работа кнопки 'Редактирование'")
    public void openEditNewsTest() {
        newspageStep.clickEditNewsButton();
        editNewsStep.openEditNews();
    }
}
