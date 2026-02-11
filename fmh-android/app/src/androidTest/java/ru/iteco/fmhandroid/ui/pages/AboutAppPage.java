package ru.iteco.fmhandroid.ui.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.Matchers.allOf;

import androidx.test.espresso.ViewInteraction;

import ru.iteco.fmhandroid.R;

public class AboutAppPage {
    public ViewInteraction aboutApp;
    public ViewInteraction privacyPolicy;
    public ViewInteraction termsOfUse;
    public ViewInteraction backButton;

    private static final String ABOUT_TEXT = "Версия:";
    private static final String PRIVACY_LINK = "https://vhospice.org/#/privacy-policy";
    private static final String TERMS_LINK = "https://vhospice.org/#/terms-of-use";


    public AboutAppPage() {
        aboutApp = onView(allOf(withId(R.id.about_version_title_text_view), withText(ABOUT_TEXT)));
        privacyPolicy = onView(allOf(withId(R.id.about_privacy_policy_value_text_view), withText(PRIVACY_LINK)));
        termsOfUse = onView(allOf(withId(R.id.about_terms_of_use_value_text_view), withText(TERMS_LINK)));
        backButton = onView(withId(R.id.about_back_image_button));
    }

    public void clickPrivacyPolicy() { privacyPolicy.perform(click()); }
    public void clickTermsOfUse() { termsOfUse.perform(click()); }
    public void getAboutAppPage() { aboutApp.check(matches(isDisplayed())); }
    public void clickBackButton() { backButton.perform(click()); }
    public String getPrivacyLink() { return PRIVACY_LINK; }
    public String getTermsLink() { return TERMS_LINK; }
}
