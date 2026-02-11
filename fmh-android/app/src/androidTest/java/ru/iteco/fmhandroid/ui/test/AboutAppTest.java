package ru.iteco.fmhandroid.ui.test;

import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasAction;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasData;

import android.content.Intent;
import android.view.View;

import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.idling.CountingIdlingResource;
import androidx.test.espresso.intent.Intents;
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
import ru.iteco.fmhandroid.ui.steps.NewspageStep;
import ru.iteco.fmhandroid.ui.steps.QuotespageStep;

@LargeTest
//@RunWith(AndroidJUnit4.class)
@RunWith(AllureAndroidJUnit4.class)

@Epic("Блок 3. Страница информации о приложении. Тестовые сценарии ТС-019 - ТС-021")


public class AboutAppTest {
    AppHomepageStep appHomepageStep = new AppHomepageStep();
    AuthorizationStep authorizationStep = new AuthorizationStep();

    AboutAppStep aboutAppStep = new AboutAppStep();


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
    @DisplayName("ТС-019. Работа ссылки 'Политика конфиденциальности'")
    public void privacyPolicyLinkTest() {
        appHomepageStep.openAboutAppPage();
        aboutAppStep.openAboutApp();
        Intents.init();
        aboutAppStep.openPrivacyPolicy();
        intended(hasData(aboutAppStep.getPrivacyLink()));
        intended(hasAction(Intent.ACTION_VIEW));
        Intents.release();
    }

    @Test
    @DisplayName("ТС-020. Работа ссылки 'Пользовательское соглашение'")
    public void termsOfUseLinkTest() {
        appHomepageStep.openAboutAppPage();
        aboutAppStep.openAboutApp();
        Intents.init();
        aboutAppStep.openTermsOfUse();
        intended(hasData(aboutAppStep.getTermsLink()));
        intended(hasAction(Intent.ACTION_VIEW));
        Intents.release();
    }

    @Test
    @DisplayName("ТС-021. Работа кнопки 'Назад'")
    public void backButtonWorkedTest() {
        appHomepageStep.openAboutAppPage();
        aboutAppStep.openAboutApp();
        aboutAppStep.clickBackButton();
        appHomepageStep.checkHomePageImage();
    }
}
