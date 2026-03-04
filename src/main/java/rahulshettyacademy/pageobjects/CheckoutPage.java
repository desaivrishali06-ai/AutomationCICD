package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".action__submit")
    WebElement submit;

    @FindBy(css = "[placeholder='Select Country']")
    WebElement country;

    @FindBy(css = ".ta-item")
    List<WebElement> countryOptions;

    By results = By.cssSelector(".ta-results");
    By spinner = By.cssSelector(".ng-animating");

    public void selectCountry(String countryName) {

        Actions actions = new Actions(driver);
        actions.sendKeys(country, countryName).build().perform();

        waitForElementToAppear(results);

        for (WebElement option : countryOptions) {
            if (option.getText().equalsIgnoreCase(countryName)) {
                option.click();
                break;
            }
        }

        waitForElementToDisappear(spinner);
    }

    public ConfirmationPage submitOrder() {

        waitForElementToDisappear(spinner);
        waitForElementToBeClickable(submit);

        // Scroll to button (important)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);

        // Safe click using JS (final protection)
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);

        return new ConfirmationPage(driver);
    }
}