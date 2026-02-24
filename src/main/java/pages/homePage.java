package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePage {

    WebDriver driver;

    public homePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'Signup / Login')]")
    public WebElement loginSignupLink;
    
    @FindBy(xpath = "//div[@class='left-sidebar']//a[@href='#Women']")
    public WebElement womenCategory;

    @FindBy(xpath = "//div[@id='Women']//a[contains(text(),'Dress')]")
    public WebElement dressLink;
 // First product add to cart on dress list page
    @FindBy(xpath = "(//a[contains(text(),'Add to cart')])[1]")
    public WebElement firstAddToCartBtn;

    // View Cart popup link
    @FindBy(xpath = "//u[contains(text(),'View Cart')]")
    public WebElement viewCartLink;

 // Continue Shopping inside modal
    @FindBy(xpath = "//div[@id='cartModal']//button[contains(text(),'Continue Shopping')]")
    public WebElement continueShoppingBtn;

    // First View Product
    @FindBy(xpath = "(//a[contains(text(),'View Product')])[1]")
    public WebElement firstViewProductBtn;
    
 // Header Products Menu
    @FindBy(xpath = "//a[contains(text(),'Products')]")
    public WebElement productsHeaderLink;

    // Search Textbox
    @FindBy(id = "search_product")
    public WebElement searchTextbox;

    // Search Button
    @FindBy(id = "submit_search")
    public WebElement searchButton;


}







