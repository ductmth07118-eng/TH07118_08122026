package phan3;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VitimexTest {

    static WebDriver driver;
    static WebDriverWait wait;

    static String sdt = "0987" + (System.currentTimeMillis() % 1000000);

    @BeforeAll
    public static void setUp() {
        ChromeOptions options = new ChromeOptions();
        if (System.getenv("CI") != null) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    @Order(1)
    public void testDangKy() {
        driver.get("https://vitimex.com.vn/account/login");

        WebElement oNhapSdt = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Nhập số điện thoại']"))
        );
        oNhapSdt.clear();
        oNhapSdt.sendKeys(sdt);

        WebElement nutTiepTuc = driver.findElement(By.xpath("//input[@placeholder='Nhập số điện thoại']/following::button[1]"));
        nutTiepTuc.click();

        WebElement manHinhOtp = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'SMS') or contains(text(), 'Đổi số')]"))
        );
        assertTrue(manHinhOtp.isDisplayed());
    }

    @Test
    @Order(2)
    public void testDangNhap() {
        driver.get("https://vitimex.com.vn/account/login");

        WebElement oNhapSdt = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Nhập số điện thoại']"))
        );
        oNhapSdt.clear();
        oNhapSdt.sendKeys(sdt);

        WebElement nutTiepTuc = driver.findElement(By.xpath("//input[@placeholder='Nhập số điện thoại']/following::button[1]"));
        nutTiepTuc.click();

        WebElement manHinhOtp = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'SMS') or contains(text(), 'Đổi số')]"))
        );
        assertTrue(manHinhOtp.isDisplayed());
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}