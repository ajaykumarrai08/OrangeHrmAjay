package Sample.OrangeHrm;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PIMPage {
    WebDriver driver;
    WebDriverWait wait;

    private By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
    private By firstNameField = By.name("firstName");
    private By lastNameField = By.name("lastName");
    private By saveBtn = By.xpath("//button[@type='submit']");
    private By employeeListBtn = By.xpath("//a[text()='Employee List']");
    private By searchNameField = By.xpath("//label[text()='Employee Name']/../following-sibling::div//input");
    private By searchBtn = By.xpath("//button[@type='submit']");
    private By tableRows = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void addEmployee(String firstName, String lastName) {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(saveBtn).click();
    }

    public void goToEmployeeList() {
        wait.until(ExpectedConditions.elementToBeClickable(employeeListBtn)).click();
    }

    public boolean verifyEmployee(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchNameField)).sendKeys(name);
        driver.findElement(searchBtn).click();

        List<WebElement> rows = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(tableRows));
        for (WebElement row : rows) {
            if (row.getText().contains(name)) {
                System.out.println(name + " - Name Verified");
                return true;
            }
        }
        return false;
    }
}
