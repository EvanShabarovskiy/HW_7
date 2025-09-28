package org.example.tests;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.LoginPage;
import org.example.utils.JsUtils;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;

public class LoginTest {
    private static WebDriver driver;
    private static LoginPage loginPage;

    @BeforeAll
    public static void setUp() {
        System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "error");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://www.greencity.cx.ua/#/greenCity");
        driver.manage().window().setSize(new Dimension(1264, 798));
    }

    @BeforeEach
    public void initPageElements() {
        JsUtils jsUtils = new JsUtils(driver);
        loginPage = new LoginPage(driver);
        jsUtils.clearBrowserData(driver);
    }

    @Test
    public void closeFormBtn(){
        loginPage.openLoginForm();
        loginPage.closeLoginForm();
    }

    @Test
    public void verifyTitle() {
        assertThat(loginPage.getPageTitle(), is("GreenCity — Формуй екологічні звички сьогодні"));
    }

    @Test
    public void verifyStaticElements() {
        loginPage.openLoginForm();
        loginPage.checkStaticElements();
        loginPage.closeLoginForm();
    }

    @ParameterizedTest
    @CsvSource({
            "samplestest@greencity.com",
            "anotheruser@greencity.com"
    })
    public void checkEmailInput(String email) {
        loginPage.openLoginForm();
        loginPage.fillEmail(email);
        assertThat(loginPage.getEmailValue(), is(email));
        loginPage.closeLoginForm();
    }

    @ParameterizedTest
    @CsvSource({
            "weyt3$Guew^",
            "anotherpassword"
    })
    public void checkPasswordInput(String password) {
        loginPage.openLoginForm();
        loginPage.fillPassword(password);
        assertThat(loginPage.getPasswordValue(), is(password));
        loginPage.closeLoginForm();
    }

    @ParameterizedTest
    @CsvSource({
            "'samplestesgreencity.com', 'Перевірте, чи правильно вказано вашу адресу електронної пошти'",
            "'', 'Введіть пошту.'"
    })
    public void emailIsNotValid(String email, String message) {
        loginPage.openLoginForm();
        loginPage.fillEmail(email);
        loginPage.blurEmailTrigger();
        assertThat(loginPage.getEmailError(), is(message));
        assertThat(loginPage.isSubmitBtnActive(), is(true));
        loginPage.closeLoginForm();
    }

    @ParameterizedTest
    @CsvSource({
            "'passwordmorethenthwentysymbols', 'Пароль не може містити більше 20 символів.'",
            "'', Це поле є обов'язковим",
            "'shortps', 'Пароль повинен мати від 8 до 20 символів без пробілів, містити хоча б один символ латинського алфавіту верхнього (A-Z) та нижнього регістру (a-z), число (0-9) та спеціальний символ (~`!@#$%^&*()+=_-{}[]|:;”’?/<>,.)'"
    })
    public void passwordIsNotValid(String pass, String message) {
        loginPage.openLoginForm();
        loginPage.fillPassword(pass);
        loginPage.blurPasswordTrigger();
        assertThat(loginPage.getPasswordError(), is(message));
        assertThat(loginPage.isSubmitBtnActive(), is(true));
        loginPage.closeLoginForm();
    }
    @ParameterizedTest
    @CsvSource({
            "someemailone@gmail.com, passwordone",
            "someemailtwo@gmail.com, passwordtwo",
            "someemailthree@gmail.com, passwordthree"
    })
    public void incorrectDataError(String email, String pass){
        loginPage.openLoginForm();
        loginPage.fillEmail(email);
        loginPage.fillPassword(pass);
        loginPage.blurEmailTrigger();
        loginPage.blurPasswordTrigger();
        loginPage.clickSubmit();
        assertThat(loginPage.getGeneralError(), is("Введено невірний email або пароль"));
        loginPage.closeLoginForm();
    }

    @Test
    public void checkForgotPassBtn(){
        loginPage.openLoginForm();
        loginPage.openForgotPassword();
        assertThat(loginPage.isForgotPassWindow(), is(true));
        loginPage.closeLoginForm();
    }

    @Test
    public void testShowHidePassBtn(){
        loginPage.openLoginForm();
        loginPage.fillPassword("somepassword");
        assertThat(loginPage.getPasswordType(), is("password"));
        assertThat(loginPage.getPassAltValue(), is("show-hide-password"));

        loginPage.clickShowHideBtn();
        assertThat(loginPage.getPasswordType(), is("text"));
        assertThat(loginPage.getPassAltValue(), is("hide password"));

        loginPage.clickShowHideBtn();
        assertThat(loginPage.getPasswordType(), is("password"));
        assertThat(loginPage.getPassAltValue(), is("show password"));
        loginPage.closeLoginForm();
    }

    @Test
    public void loginWithGoogleTest() {
        loginPage.openLoginForm();
        loginPage.clickGoogleSignIn();
        loginPage.switchToNewWindow();
        assertThat(loginPage.getCurrentUrl(), containsString("accounts.google.com"));
        loginPage.closeCurrentWindow();
        loginPage.switchBackToMainWindow();
        loginPage.closeLoginForm();
    }

    @Test
    public void signUpBtnTest(){
        loginPage.openLoginForm();
        loginPage.clickSignUp();
        assertThat(loginPage.isSignUpWindowVisible(), is(true));
        loginPage.closeLoginForm();
    }

    @ParameterizedTest
    @CsvSource({
            "testtestovich611@gmail.com, !Testtestovich611!",
    })
    public void loginWithValidData(String email, String password) {
        loginPage.openLoginForm();
        loginPage.loginAs(email, password);
        assertThat(loginPage.isLoggedIn(), is(true));
        loginPage.signOut();
    }

    @AfterAll
    public static void tearDown() {
        driver.quit();
    }
}