package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // First Dress Product
    @FindBy(xpath = "(//a[contains(text(),'View Product')])[1]")
    public WebElement firstDress;

    // Review Fields
    @FindBy(id = "name")
    public WebElement nameTextbox;

    @FindBy(id = "email")
    public WebElement emailTextbox;

    @FindBy(id = "review")
    public WebElement reviewTextbox;

    @FindBy(id = "button-review")
    public WebElement submitReviewBtn;

    @FindBy(xpath = "//span[contains(text(),'Thank you for your review')]")
    public WebElement successMsg;
    
    
}
