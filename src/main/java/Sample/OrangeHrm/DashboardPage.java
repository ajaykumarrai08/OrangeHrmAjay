package Sample.OrangeHrm;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DashboardPage {
    WebDriver driver;

    private By pimMenu = By.xpath("//span[text()='PIM']");
    private By profileDropdown = By.xpath("//p[@class='oxd-userdropdown-name']");
    private By logoutLink = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToPIM() {
        Actions actions = new Actions(driver);
        WebElement pimElement = driver.findElement(pimMenu);
        actions.moveToElement(pimElement).click().perform();
    }

    public void logout() {
        driver.findElement(profileDropdown).click();
        driver.findElement(logoutLink).click();
    }
}
