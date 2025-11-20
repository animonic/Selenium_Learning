import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWaitDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        /**
         * ----------------------------------------------------------------------
         * EXPLICIT WAIT (ЯВНОЕ ОЖИДАНИЕ) - ДЕКЛАРАЦИЯ И ПРИНЦИП
         * ----------------------------------------------------------------------
         * 1. ОБЛАСТЬ ПРИМЕНЕНИЯ:
         * - Устанавливается ОДИН раз (объект myWait).
         * - Применимо ЛОКАЛЬНО: ТОЛЬКО к тому элементу, где явно вызван метод .until().
         * - НЕ применяется автоматически к каждому элементу, как Implicit Wait.
         *
         * 2. ПРИНЦИП: Работает на основе КОНКРЕТНОГО УСЛОВИЯ (ExpectedConditions),
         * что делает его более точным и эффективным.
         *
         * 3. РИСК ИСКЛЮЧЕНИЯ: Если условие НЕ выполнится за 10 секунд,
         * будет выброшено исключение TimeoutException. Исключение выбрасывается
         * точно ПО ОКОНЧАНИИ ЗАДАННОГО ВРЕМЕНИ (Duration.ofSeconds(10)).
         * 4. ОСОБЕННОСТЬ: Использует фиксированный (ненастраиваемый) интервал
         * опроса по умолчанию (обычно 500 мс).
         */

        WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize(); // команда разворачивает веб страницу

        // УСЛОВИЕ 1: Ждем, пока элемент станет ВИДИМЫМ (visibilityOfElementLocated)
        WebElement txtUserName = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
        /**
         * ИДЕНТИФИКАЦИЯ: Идентификация элемента ВКЛЮЧЕНА в явное ожидание.
         * Метод 'until' сам возвращает готовый WebElement,
         * поэтому НЕ НУЖНО писать отдельный driver.findElement().
         */
        txtUserName.sendKeys("Admin");

        // Ждем, пока поле пароля станет ВИДИМЫМ и вводим данные
        WebElement txtPassword = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
        txtPassword.sendKeys("admin123");

        // УСЛОВИЕ 2: Ждем, пока элемент станет КЛИКАБЕЛЬНЫМ (elementToBeClickable)
        WebElement btnLogin = myWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
        btnLogin.click();

        driver.quit();
    }
}