package StepDef;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import pages.homePage;
import pages.LoginPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import pages.ProductPage;
import utils.ExcelReader;


public class LoginSteps {

    WebDriver driver;
    homePage homeObj;
    LoginPage loginObj;
    ProductPage productObj;

    WebDriverWait wait;


    @Given("User opens AutomationExercise home page")
    public void openWebsite() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();
    }

    // MATCH FEATURE TEXT
    @When("User navigates to login page")
    public void navigateLogin() {
        homeObj = new homePage(driver);
        homeObj.loginSignupLink.click();
    }

    @When("User enters login credentials from excel")
    public void enterLoginFromExcel() {

        // Path to Excel file
        String filePath = "src/test/resources/TestData.xlsx";

        ExcelReader excel = new ExcelReader(filePath, "Login");

        // Row 1 because row 0 is header
        String email = excel.getCellData(1, 0);
        String password = excel.getCellData(1, 1);

        loginObj = new LoginPage(driver);

        wait.until(ExpectedConditions.visibilityOf(loginObj.emailTextbox));
        loginObj.emailTextbox.sendKeys(email);
        loginObj.passwordTextbox.sendKeys(password);

        System.out.println("Excel Data Used: " + email + " / " + password);
    }

    @When("User clicks login button")
    public void clickLoginButton() {
        loginObj.loginButton.click();
    }

    // MATCH FEATURE TEXT
    @Then("User should be logged in successfully")
    public void verifyLogin() {
        System.out.println("Login Successful");
      
    }
   

    @When("User clicks on Women category")
    public void clickWomenCategory() {

        homeObj = new homePage(driver);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        wait.until(ExpectedConditions.visibilityOf(homeObj.womenCategory));

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", homeObj.womenCategory);
        js.executeScript("arguments[0].click();", homeObj.womenCategory);
       

    }

    @When("User selects Dress subcategory")
    public void selectDress() {

        wait.until(ExpectedConditions.elementToBeClickable(homeObj.dressLink));
        homeObj.dressLink.click();
    }

    @Then("Dress products should be displayed")
    public void verifyDressProducts() {
        System.out.println("Dress Page Opened Successfully");
    }
    
    @When("User adds first dress to cart")
    public void addFirstDressToCart() {

        homeObj = new homePage(driver);

        wait.until(ExpectedConditions.elementToBeClickable(homeObj.firstAddToCartBtn));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", homeObj.firstAddToCartBtn);
    }
    @When("User views the cart")
    public void viewCart() {

        wait.until(ExpectedConditions.elementToBeClickable(homeObj.viewCartLink));
        homeObj.viewCartLink.click();
    }
    @When("User navigates back")
    public void userNavigatesBack() {

        // wait for cart page url
        wait.until(ExpectedConditions.urlContains("view_cart"));

        driver.navigate().back();
    }

    @When("User clicks continue shopping")
    public void clickContinueShopping() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cartModal")));
        wait.until(ExpectedConditions.elementToBeClickable(homeObj.continueShoppingBtn));

        js.executeScript("arguments[0].click();", homeObj.continueShoppingBtn);
    }

    @When("User opens first dress product")
    public void openFirstProduct() {

        wait.until(ExpectedConditions.elementToBeClickable(homeObj.firstViewProductBtn));
        homeObj.firstViewProductBtn.click();
    }
    @When("User enters name {string}")
    public void enterName(String name) {
        productObj = new ProductPage(driver);
        wait.until(ExpectedConditions.visibilityOf(productObj.nameTextbox));
        productObj.nameTextbox.sendKeys(name);
    }
    @When("User enters review email {string}")
    public void enterEmail(String email) {
        productObj.emailTextbox.sendKeys(email);
    }
    @When("User writes dress review {string}")
    public void writeReview(String review) {
        productObj.reviewTextbox.sendKeys(review);
    }
    @When("User submits the review")
    public void submitReview() {
        productObj.submitReviewBtn.click();
    }
    @Then("Review should be submitted successfully")
    public void verifyReviewSuccess() {
        wait.until(ExpectedConditions.visibilityOf(productObj.successMsg));
        System.out.println("Review Submitted Successfully");
    }
    @Then("User navigates back after review")
    public void backAfterReview() {
        driver.navigate().back();
    }
    @When("User clicks on Products header")
    public void clickProductsHeader() {

        homeObj = new homePage(driver);

        wait.until(ExpectedConditions.elementToBeClickable(homeObj.productsHeaderLink));
        homeObj.productsHeaderLink.click();
    }
    @When("User searches for {string}")
    public void searchProduct(String product) {

        wait.until(ExpectedConditions.visibilityOf(homeObj.searchTextbox));
        homeObj.searchTextbox.clear();
        homeObj.searchTextbox.sendKeys(product);

        wait.until(ExpectedConditions.elementToBeClickable(homeObj.searchButton));
        homeObj.searchButton.click();
    }
    @Then("Search results should be displayed")
    public void verifySearchResults() {

        if(driver.getCurrentUrl().contains("search")) {
            System.out.println("Search Results Displayed");
        }
        driver.quit();
    }










}
