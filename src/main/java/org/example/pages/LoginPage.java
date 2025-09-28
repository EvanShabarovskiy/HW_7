package org.example.pages;

import org.example.utils.JsUtils;
import org.example.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.Set;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;
    private final JsUtils jsUtils;

    private final By closeFormBtn = By.cssSelector(".close-modal-window");
    private final By signInButton = By.cssSelector(".ubs-header-sing-in-img");
    private final By welcomeText = By.cssSelector(".container h1");
    private final By signInDetailsText = By.cssSelector(".container h2");
    private final By emailLabel = By.cssSelector("form > label[for='email']");
    private final By emailInput = By.id("email");
    private final By passwordLabel = By.cssSelector("form > label[for='password']");
    private final By passwordInput = By.id("password");
    private final By showHidePassBtn = By.cssSelector(".image-show-hide-password");
    private final By forgotPassLink = By.cssSelector(".forgot-wrapper a");
    private final By checkIsForgotPassWindow = By.cssSelector(".restore-password-container h1");
    private final By googleSignInBtn = By.cssSelector(".google-sign-in");
    private final By signInSubmitButton = By.cssSelector(".greenStyle");
    private final By errorPassword = By.cssSelector("#pass-err-msg div");
    private final By errorEmail = By.cssSelector("#email-err-msg div");
    private final By dontHaveAccText = By.cssSelector(".missing-account p");
    private final By signUpBtn = By.cssSelector(".missing-account p a");
    private final By leftSidePicture = By.cssSelector(".main-picture");
    private final By logInWindow = By.cssSelector(".main");
    private final By generalError = By.cssSelector(".alert-general-error");
    private final By isLoggedIn = By.cssSelector(".user-name");
    private final By isSignUpWindow = By.cssSelector(".title-text");
    private final By signOutBtn = By.cssSelector(".dropdown-list > :last-child a");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.jsUtils = new JsUtils(driver);
    }

    public void openLoginForm() {
        //waitUtils.waitForElementToBeClickable(signInButton);
        waitUtils.clickWhenReady(driver.findElement(signInButton));
    }

    public void signOut() {
        waitUtils.clickWhenReady(driver.findElement(isLoggedIn));
        waitUtils.clickWhenReady(driver.findElement(signOutBtn));
    }

    public void closeLoginForm() {
        waitUtils.clickWhenReady(driver.findElement(closeFormBtn));
        waitUtils.waitForInvisibility(driver.findElement(logInWindow));
    }

    public void fillEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void fillPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void blurEmailTrigger() {
        jsUtils.blur(driver.findElement(emailInput));
    }

    public void blurPasswordTrigger() {
        jsUtils.blur(driver.findElement(passwordInput));
    }

    public void clickSubmit() { waitUtils.clickWhenReady(driver.findElement(signInSubmitButton)); }

    public void clickShowHideBtn() {
        waitUtils.clickWhenReady(driver.findElement(showHidePassBtn));
    }

    public String getEmailError() {
        return driver.findElement(errorEmail).getText();
    }

    public String getPasswordError() {
        return driver.findElement(errorPassword).getText();
    }

    public String getGeneralError() {
        waitUtils.waitForVisibility(driver.findElement(generalError));
        return driver.findElement(generalError).getText();
    }

    public boolean isLoggedIn() {
        waitUtils.waitForVisibility(driver.findElement(isLoggedIn));
        return driver.findElement(isLoggedIn).isDisplayed();
    }

    public boolean isForgotPassWindow() {
        return driver.findElement(checkIsForgotPassWindow).isDisplayed();
    }

    public String getPasswordType() {
        return driver.findElement(passwordInput).getAttribute("type");
    }

    public String getPassAltValue() {
        return driver.findElement(showHidePassBtn).getAttribute("alt");
    }

    public String getEmailValue() {
        return driver.findElement(emailInput).getAttribute("value");
    }

    public String getPasswordValue(){
        return driver.findElement(passwordInput).getAttribute("value");
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isSubmitBtnActive() {
        return driver.findElement(signInSubmitButton).getAttribute("disabled") != null;
    }

    public void loginAs(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        blurEmailTrigger();
        blurPasswordTrigger();
        clickSubmit();
    }

    public void openForgotPassword() {
        waitUtils.clickWhenReady(driver.findElement(forgotPassLink));
    }

    public void clickGoogleSignIn() {
        waitUtils.clickWhenReady(driver.findElement(googleSignInBtn));
    }

    public void switchToNewWindow() {
        String mainWindow = driver.getWindowHandle();
        WaitUtils.waitForNumberOfWindowsToBe(driver, 2);

        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                return;
            }
        }
    }

    public void switchBackToMainWindow() {
        String mainWindow = driver.getWindowHandles().iterator().next();
        driver.switchTo().window(mainWindow);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void closeCurrentWindow() {
        driver.close();
    }

    public void moveToElement(By locator) {
        WebElement element = driver.findElement(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public void clickSignUp() {
        moveToElement(signUpBtn);
        waitUtils.clickWhenReady(driver.findElement(signUpBtn));
    }

    public boolean isSignUpWindowVisible() {
        return driver.findElement(isSignUpWindow).isDisplayed();
    }

    public boolean isElementVisible(By locator) {
        return driver.findElement(locator).isDisplayed();
    }

    public String getText(By locator) {
        return driver.findElement(locator).getText();
    }

    public void checkStaticElements() {
        assert isElementVisible(leftSidePicture);
        assert isElementVisible(signInButton);
        assert isElementVisible(googleSignInBtn);
        assert getText(welcomeText).equals("З поверненням!");
        assert getText(signInDetailsText).equals("Будь ласка, внесіть свої дані для входу.");
        assert getText(emailLabel).equals("Електронна пошта");
        assert getText(passwordLabel).equals("Пароль");
        assert getText(dontHaveAccText).equals("Досі немає аккаунту?\nЗареєструватися");
        assert getText(forgotPassLink).equals("Забули пароль?");
        assert getText(signUpBtn).equals("Зареєструватися");
    }
}