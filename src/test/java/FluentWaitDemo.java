import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


import java.time.Duration;
import java.util.function.Function;

public class FluentWaitDemo { //
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        /**
         * ----------------------------------------------------------------------
         * FLUENT WAIT (ГИБКОЕ/СВОБОДНОЕ ЯВНОЕ ОЖИДАНИЕ)
         * ----------------------------------------------------------------------
         * 1. ОБЛАСТЬ ПРИМЕНЕНИЯ: Устанавливается для КОНКРЕТНОГО элемента или состояния.
         * Является наиболее мощным и гибким механизмом ожидания.
         *
         * 2. ПАРАМЕТРИЗАЦИЯ/НАСТРОЙКА:
         * a) Общее время ожидания (withTimeout: 30 сек).
         * b) Интервал опроса (pollingEvery: 5 сек) – как часто проверять условие.
         * c) Игнорируемое исключение (ignoring: NoSuchElementException.class) – позволяет
         * FluentWait продолжать опрос, не падая немедленно, если элемент не найден.
         *
         * 3. ПОВЕДЕНИЕ: Ждет выполнения конкретного условия, обеспечивая ПРОИЗВОДИТЕЛЬНОСТЬ
         * (не ждет максимального таймаута, если элемент доступен раньше).
         */
        Wait<WebDriver> myWait = new FluentWait<WebDriver>(driver) // Создаем объект 'FluentWait' для драйвера.
                .withTimeout(Duration.ofSeconds(30))  // Устанавливаем максимальное время ожидания в 30 секунд.
                .pollingEvery(Duration.ofSeconds(5))  // Устанавливаем интервал опроса.
                .ignoring(NoSuchElementException.class); // Указываем игнорировать исключение.

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); // Переходим на страницу входа.
        driver.manage().window().maximize(); // Разворачиваем окно.

        /**
         * ----------------------------------------------------------------------
         * 4. ПРИМЕНЕНИЕ: Синтаксис условия ожидания
         * ----------------------------------------------------------------------
         * Используем метод '.until()', передавая ему функцию, которая определяет условие.
         * Условие: Элемент должен быть найден.
         */

        // --- Демонстрация: Анонимный Класс (Синтаксис до Java 8) ❌ ---

     //   WebElement txtUserName = myWait.until(new Function<WebDriver, WebElement>() {
     //       public WebElement apply(WebDriver webDriver) {
     //           // FluentWait многократно вызывает этот метод, пока не будет возвращен WebElement.
     //           return driver.findElement(By.xpath("//input[@placeholder='Username']"));
     //       }
     //   });


        // --- Демонстрация: Лямбда-выражение (Синтаксис Java 8+) ✅ (РЕКОМЕНДОВАНО) ---
        // Лямбда-выражение реализует тот же функциональный интерфейс Function<WebDriver, WebElement>
        // и является более чистым и кратким способом.
        WebElement txtUserName = myWait.until(
                d -> d.findElement(By.xpath("//input[@placeholder='Username']"))
        );
        // После того как элемент найден, он присваивается переменной 'txtUserName'.

        txtUserName.sendKeys("Admin"); // Вводим данные.

        // РЕКОМЕНДАЦИЯ: driver.quit() закрывает всю сессию, driver.close() — только текущее окно.
        driver.close();
    }
}