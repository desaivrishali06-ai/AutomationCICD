package rahulshettyacademy.tests;
import rahulshettyacademy.TestComponents.Retry;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws IOException, InterruptedException {

		String productName = "ZARA COAT 3";

		// Login
		ProductCatalogue productCatalogue = landingPage.loginApplication("desaivrishali06@gmail.com", "Passw@1");
		Assert.assertEquals("Incorrect email password.",landingPage.getErrorMessage());

	}
	
	  @Test
	    public void productErrorValidation() throws IOException, InterruptedException {

	        String productName = "ZARA COAT 3";
	        ProductCatalogue productCatalogue =
	                landingPage.loginApplication("rahulshetty@gmail.com", "Iamking@000");
	        productCatalogue.addProductToCart(productName);

	        CartPage cartPage = productCatalogue.goToCartPage();
	        Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
	        Assert.assertFalse(match);

	    }
}