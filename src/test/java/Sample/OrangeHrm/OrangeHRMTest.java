package Sample.OrangeHrm;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import java.time.Duration;

public class OrangeHRMTest {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Step 2: Navigate to PIM
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToPIM();

        // Step 3: Add Employees
        PIMPage pimPage = new PIMPage(driver);
        String[][] employees = {
            {"Ajay", "Rai"},
            {"Sanjay", "Rai"},
            {"Alok", "Tyagi"},
            {"Arun", "Kumar"}
        };

        for (String[] emp : employees) {
            pimPage.addEmployee(emp[0], emp[1]);
            dashboardPage.navigateToPIM(); // Go back to PIM menu to add next
        }

        // Step 4: Verify Employees
        pimPage.goToEmployeeList();
        for (String[] emp : employees) {
            String fullName = emp[0] + " " + emp[1];
            boolean found = pimPage.verifyEmployee(fullName);
            if (!found) {
                System.out.println(fullName + " NOT found!");
            }
        }

        // Step 5: Logout
        dashboardPage.logout();

        driver.quit();
    }
}
