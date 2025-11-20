import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * ======================================================================
 * МЕТОДЫ ОЖИДАНИЯ: Thread.sleep() - МИНИ-ЛЕКЦИЯ
 * ======================================================================
 * 🛑 КАТЕГОРИЯ: СТАТИЧЕСКОЕ, НЕАДАПТИВНОЕ ОЖИДАНИЕ
 *
 * 📘 НАЗНАЧЕНИЕ:
 * Принудительная остановка текущего потока Java на фиксированное время.
 *
 * ⚠️ ГЛАВНЫЙ НЕДОСТАТОК (Неадаптивность):
 * В отличие от ожиданий Selenium (Implicit/Explicit Wait), Thread.sleep()
 * НЕ проверяет состояние элемента или страницы. Он ВСЕГДА ждет указанное
 * время, что приводит к:
 * 1. Потере ПРОИЗВОДИТЕЛЬНОСТИ (если элемент готов рано).
 * 2. Низкой НАДЕЖНОСТИ (если элемент не готов вовремя).
 *
 * 🚫 ВЫВОД:
 * Использование Thread.sleep() в автоматизированных тестах является
 * АНТИПАТТЕРНОМ, так как нарушает синхронизацию и делает тесты хрупкими.
 * ======================================================================
 */
public class SleepCommand {

    public static void main(String[] args) throws InterruptedException { // Метод main. 'throws InterruptedException'
        // требуется, так как 'Thread.sleep()' может быть прерван.

        WebDriver driver = new ChromeDriver(); // Инициализация драйвера Chrome.

        // 1. Навигация
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize(); // Разворачиваем окно.

        // 2. Статическое Ожидание
       // Thread.sleep(3000); // Принудительно приостанавливаем поток Java на 3000 мс.
        // В течение этого времени Selenium бездействует.

        // 3. Взаимодействие
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        // Если элемент не загрузился за 3 секунды, здесь будет выброшено исключение NoSuchElementException.

        // 4. Завершение
        driver.quit(); // Закрываем все окна и завершаем сессию.
    }
}