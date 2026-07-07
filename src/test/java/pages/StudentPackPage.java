package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.switchTo;

public class StudentPackPage {

    //Элемент buyButton
    @FindBy(xpath = "//a[contains(@href,\"buy?item=P:N:ALL:Y\")]")
    private SelenideElement buyButton;

    //Элемент mainLink
    @FindBy(css = "svg[class*='_siteLogo__image']")
    private SelenideElement mainLink;

    //Элемент кнопка learnMore
    @FindBy(xpath = "//button[.//span[text()='Learn more']]")
    private SelenideElement learnMoreButton;

    // Элемент developerRecognition
    @FindBy(xpath = "//a[text()='Developer Recognition']")
    private SelenideElement developerRecognitionLink;

    @FindBy(xpath = "//footer//a[contains(@href,'instagram')]")
    private SelenideElement instFutterLink;

    @FindBy(css = "svg[data-test='down-icon']")
    private SelenideElement productsSelector;

    // Элементы для проверок FAQ
    @FindBy(xpath = "//span[text()='I didn’t find the answer to my question. What should I do?']")
    private SelenideElement faqButton;

    @FindBy(xpath = "//*[contains(.,'No worries! You can find more details')]")
    private SelenideElement faqText;

    // Элементы для проверок поля email
    @FindBy(css = "button[data-test='submit-button']")
    private SelenideElement submitButton;

    @FindBy(xpath = "//span[contains(text(),'This field is required')]")
    private SelenideElement emailRequiredMessage;

    // Элементы для проверок смены языка
    @FindBy(xpath = "//a[contains(@href,'student-pack')]//span[@data-test='button__content']")
    private SelenideElement studentButton;

    @FindBy(xpath = "//header//button[@data-test='language-picker']")
    private SelenideElement changeLanguageButton;

    @FindBy(xpath = "//span[@data-test='list-item' and .//span[text()='Русский']]")
    private SelenideElement russianLanguageLink;

    // Элемент для проверки перехода по ссылке Discord
    @FindBy(xpath = "//a[contains(@href,'discord.com/invite/') and text()='Discord']")
    private SelenideElement discordLink;

    // Элементы для проверки Поиска
    @FindBy(xpath = "//input[@data-test-id='search-input']")
    private SelenideElement searchInput;

    @FindBy(css = "button[data-test='site-header-search-action']")
    private SelenideElement searchIcon;

    @FindBy(css = "span[data-test=\"input__clear-icon\"]")
    private SelenideElement clearIcon;

    @FindBy(xpath = "//button[@data-test='full-search-button']")
    private SelenideElement fullSearchButton;

    // Элементы для проверок кнопки региона в футтере
    @FindBy(xpath = "//button[@data-test='footer-country-button']")
    private SelenideElement footerCountryButton;

    @FindBy(xpath = "//button[@data-test='footer-popup-confirm-country']")
    private SelenideElement popupConfirmButton;

    @FindBy(xpath = "//div[@data-test='select' and .//input[@data-test='search-input']]")
    private SelenideElement popupSearchCountryInput;

    //Метод проверки кликабельности кнопки купить
    public boolean checkBuyButtonIsClickable() {
        return buyButton.isEnabled();
    }

    //Метод проверки перехода на главную страницу
    public void clickMainPageLink() {
        mainLink.click();
    }

    //Метод проверки активности кнопки learnMore
    public boolean checkLearnMoreButtonIsClickable() {
        learnMoreButton.click();
        return learnMoreButton.isEnabled();
    }

    //Метод проверки developer recognition
    public boolean checkDevRecognitionIsDisplayed() {
        return developerRecognitionLink.isDisplayed();
    }

    public void clickDevRecognitionLink() {
        developerRecognitionLink.click();
    }

    public void clickInstagramFutterLink() {
        instFutterLink.click();
    }

    public boolean checkProductsSelectorIsClickable() {
        productsSelector.click();
        return productsSelector.isEnabled();
    }

    // Методы для тестов раздела FAQ
    public boolean checkClickFaqButtonIsClickable() {
        faqButton.click();
        return faqButton.isEnabled();
    }

    public void checkFaqTextContains(String expectedText) {
        faqText.shouldHave(Condition.text(expectedText));
    }

    // Метод для тестов поля email
    public boolean isEmailRequiredMessageDisplayed() {
        submitButton.click();
        return emailRequiredMessage.isDisplayed();
    }

    // Методы для смены языка
    public void changeLanguage() {
        changeLanguageButton.click();
        russianLanguageLink.click();
    }

    public String getStudentButtonText() {
        return studentButton.getText();
    }

    // Метод для перехода по ссылке Discord
    public void shouldRedirectToDiscordPage() {
        discordLink.click();
        switchTo().window(1);
    }

    // Методы для проверки Поиска
    public boolean checkSearchInputIsDisplayed() {
        searchIcon.click();
        return searchInput.isDisplayed();
    }

    public boolean checkClearIconIsClickable() {
        searchIcon.click();
        searchInput.sendKeys("text");
        return clearIcon.isEnabled();
    }

    public void checkSearchInputAfterClearing() {
        searchIcon.click();
        searchInput.sendKeys("text");
        clearIcon.click();
    }

    public boolean checkFullSearchButtonIsVisible() {
        searchIcon.click();
        searchInput.sendKeys("text");
        return fullSearchButton.shouldBe(Condition.visible).isDisplayed();
    }

    public String getSearchInputText() {
        return searchInput.getValue();
    }

    // Методы для проверки кнопки с регионом в футтере
    public boolean checkPopupConfirmButtonIsClickable() {
        footerCountryButton.click();
        return popupConfirmButton.isEnabled();
    }

    public void countryIsNotAppliedWithoutConfirmation() {
        String countryName = "Austria";

        footerCountryButton.click();
        popupSearchCountryInput.sendKeys(countryName);
        popupConfirmButton.click();
    }

    public String getFooterCountryButtonText() {
        return footerCountryButton.getText();
    }

    public void acceptCookies() {
        ElementsCollection cookiesAccept = $$(By.cssSelector("button.ch2-btn-primary"));

        if (cookiesAccept.size() > 0) {
            cookiesAccept.get(0).shouldBe(Condition.enabled, Duration.ofSeconds(5)).click();
        }
    }
}
