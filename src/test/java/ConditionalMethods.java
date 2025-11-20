import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * ======================================================================
 * УСЛОВНЫЕ МЕТОДЫ (CONDITIONAL METHODS) - МИНИ-ЛЕКЦИЯ
 * ======================================================================
 * Эти методы используются для проверки ТЕКУЩЕГО СОСТОЯНИЯ элемента
 * на веб-странице. Они всегда возвращают булево значение (boolean: true/false).
 *
 * 📘 ОСНОВНЫЕ МЕТОДЫ:
 *
 * 1. element.isDisplayed():
 * - Назначение: Проверяет, ВИДИМ ли элемент для пользователя на странице.
 * - Возвращаемый тип: boolean.
 *
 * 2. element.isEnabled():
 * - Назначение: Проверяет, АКТИВЕН (доступен для ввода/клика) ли элемент.
 * - Возвращаемый тип: boolean.
 *
 * 3. element.isSelected():
 * - Назначение: Проверяет, ВЫБРАН (установлен) ли элемент (только для
 * переключателей/радиокнопок - radio buttons, и флажков - checkboxes).
 * - Возвращаемый тип: boolean.
 *
 * 💡 Использование:
 * Эти методы являются основой для написания надежных УСЛОВНЫХ ПРОВЕРОК
 * (например, if-else), гарантирующих, что мы взаимодействуем с элементом
 * только в нужном состоянии.
 * ======================================================================
 */
public class ConditionalMethods {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver(); // Инициализация драйвера.
        driver.get("https://demo.nopcommerce.com/register"); // Навигация на страницу регистрации.
        driver.manage().window().maximize(); // Разворачиваем окно.

   /*     // ======================================================================
        // 1. isDisplayed() - Проверяет ВИДИМОСТЬ элемента
        // ======================================================================

        // Находим логотип (элемент, который всегда должен быть виден).
        WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));

        // Проверка 1: Получаем и выводим статус видимости через объект WebElement.
        System.out.println("Dispayed status of logo: " + logo.isDisplayed());

        // Проверка 2: Получаем статус видимости в одной строке (менее читабельный, но допустимый вариант).
        boolean status = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
        System.out.println("Status displayed: " + status);

        // ======================================================================
        // 2. isEnabled() - Проверяет АКТИВНОСТЬ элемента
        // ======================================================================

        // Находим поле "FirstName".
        // Проверяем, доступно ли оно для ввода.
        boolean statusField = driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
        System.out.println("Enable status of FirstName field: " + statusField);
        // Ожидаемый результат: true (поле должно быть активно).

        // ======================================================================
        // 3. isSelected() - Проверяет СОСТОЯНИЕ выбора (Radio Button/Checkbox)
        // ======================================================================

        // Находим радиокнопки для пола.
        WebElement male_rButton = driver.findElement(By.xpath("//input[@id='gender-male']"));
        WebElement female_rButton = driver.findElement(By.xpath("//input[@id='gender-female']"));

        System.out.println("Before selection..................");
        // Выводим начальное состояние (ожидается false для обоих, если не выбрано по умолчанию).
        System.out.println("Select male status: " + male_rButton.isSelected());
        System.out.println("Select female status: " + female_rButton.isSelected());

        System.out.println("After selecting female..................");
        female_rButton.click(); // Кликаем на "Female".

        // Проверяем новое состояние (ожидается false для Male, true для Female).
        System.out.println("Select male status: " + male_rButton.isSelected());
        System.out.println("Select female status: " + female_rButton.isSelected());

        System.out.println("After selecting male..................");
        male_rButton.click(); // Кликаем на "Male".

        // Проверяем новое состояние (ожидается true для Male, false для Female).
        System.out.println("Select male status: " + male_rButton.isSelected());
        System.out.println("Select female status: " + female_rButton.isSelected());

        // ======================================================================
        // 4. isSelected() - Применение для Checkbox (Флажок)
     */   // ======================================================================

        // Находим флажок подписки на рассылку.
        WebElement newsLetterStatus = driver.findElement(By.xpath("//input[@id='NewsLetterSubscriptions_0__IsActive']"));

        System.out.println("Before selection..................");
        // Проверяем начальное состояние флажка.
        System.out.println("News letter check status: " + newsLetterStatus.isSelected());

        newsLetterStatus.click(); // Кликаем, чтобы изменить состояние.

        System.out.println("After selection...................");
        // Проверяем новое состояние (должно быть противоположным).
        System.out.println("News letter check status: " + newsLetterStatus.isSelected());

        driver.quit(); // Завершаем сессию.


    }
}