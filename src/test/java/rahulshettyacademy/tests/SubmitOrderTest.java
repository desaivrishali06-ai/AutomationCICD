package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3"; 

    @Test(dataProvider="getData",groups= {"Purchase"})
    public void submitOrderTest(HashMap<String,String> input) throws IOException, InterruptedException {

    	

        // Login
        ProductCatalogue productCatalogue =
                landingPage.loginApplication(input.get("email"), input.get("password"));

        // Add product to cart
        productCatalogue.addProductToCart(input.get("product"));

        // Go to cart
        CartPage cartPage = productCatalogue.goToCartPage();

        // Verify product in cart
        Boolean match = cartPage.verifyProductDisplay(input.get("product"));
        Assert.assertTrue(match, "Product not found in cart");

        // Go to checkout
        CheckoutPage checkoutPage = cartPage.goToCheckout();

        // Select country
        checkoutPage.selectCountry("India");

        // Submit order
        ConfirmationPage confirmationPage = checkoutPage.submitOrder();

        // Verify confirmation message
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertEquals(confirmMessage.trim(), "THANKYOU FOR THE ORDER.");
    }
    
   // @Test(dataProvider="getData", groups={"Purchase"})
 
    	
    	//public void OrderHistoryTest(HashMap<String,String> input) throws InterruptedException {
    	// ProductCatalogue productCatalogue =landingPage.loginApplication("desaivrishali06@gmail.com", "Password@1");
    	//OrderPage ordersPage= productCatalogue.goToOrdersPage();
    	//Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));
    

    	  //  ProductCatalogue productCatalogue =
    	    //        landingPage.loginApplication(input.get("email"), input.get("password"));

    	   // OrderPage ordersPage = productCatalogue.goToOrdersPage();

    	   // Assert.assertTrue(ordersPage.verifyOrderDisplay(input.get("product")));
    	//}
    @Test(dependsOnMethods = {"submitOrderTest"})
    public void OrderHistoryTest() throws InterruptedException {
        
        ProductCatalogue productCatalogue =
                landingPage.loginApplication("desaivrishali06@gmail.com", "Password@1");

        OrderPage ordersPage = productCatalogue.goToOrdersPage();

        Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));
    }
    
    
    @DataProvider
    public Object[][] getData() throws IOException{
    	//HashMap<String,String> map=new HashMap<String,String>();
    	//map.put("email", "desaivrishali06@gmail.com");
    	//map.put("password", "Password@1");
    	//map.put("product","ZARA COAT 3");
    	
    	//HashMap<String,String> map1=new HashMap<String,String>();
    	//map1.put("email", "rahulshetty@gmail.com");
    	//map1.put("password", "Iamking@000");
    	//map1.put("product","ADIDAS ORIGINAL");
    	List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir")
                + "\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
    	
    	return new Object[][]{{data.get(0)},{data.get(1)}};
    	
    	
    	
    }
   /* @DataProvider
    public Object[][] getData(){
    	
    	return new Object[][] {{"desaivrishali06@gmail.com", "Password@1","ZARA COAT 3"},{"rahulshetty@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
    	
    }*/
}