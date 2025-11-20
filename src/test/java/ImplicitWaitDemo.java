import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ImplicitWaitDemo {
    public static void main(String[] args) throws InterruptedException {

        /**
         * ----------------------------------------------------------------------
         * IMPLICIT WAIT (НЕЯВНОЕ ОЖИДАНИЕ)
         * ----------------------------------------------------------------------
         * 1. ОБЛАСТЬ ПРИМЕНЕНИЯ:
         * - Устанавливается ОДИН раз (сразу после создания экземпляра драйвера).
         * - Применимо ГЛОБАЛЬНО ко ВСЕМ последующим командам driver.findElement()
         * и driver.findElements() в течение всей сессии.
         *
         * 2. ПОВЕДЕНИЕ:
         * - Не ждет максимального таймаута (здесь 5 сек), если элемент доступен
         * раньше (например, через 2 сек), что обеспечивает хорошую ПРОИЗВОДИТЕЛЬНОСТЬ.
         * - Действует до закрытия драйвера (driver.quit()).
         *
         * 3. РИСКИ/НЕДОСТАТКИ:
         * - Если элемент не появится в течение установленного времени (5 сек),
         * будет выброшено исключение NoSuchElementException.
         * - ПРИЧИНА NoSuchElementException: Проблема скорости (СИНХРОНИЗАЦИЯ).
         * Локатор верен, но элемент не успел загрузиться/отобразиться в DOM.
         */
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize(); // команда разворачивает веб страницу

        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        driver.quit();
    }
}