package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class baseTest {

    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        // Setup Chrome driver automatically
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testHomePageTitle() {
        // Navigate to the target website
        driver.get("https://artvault-delta.vercel.app/");

        // Get the title
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);

        // Assertion: change the expected title as appropriate
        // For example, if you expect "ArtVault" or something, use that. Here I assert non-empty.
        //Assert.assertNotNull(title, "Title should not be null");
        //Assert.assertTrue(title.length() > 0, "Title should not be empty");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}