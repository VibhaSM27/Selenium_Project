package selenium.basics;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesExample {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open your local HTML file
        driver.get("file:///C:/Users/Vibha/Downloads/Frames.html");

        // ===============================
        // STEP 1: Switch to Parent Frame
        // ===============================
        driver.switchTo().frame("frame1");

        // ===============================
        // STEP 2: Switch to Nested Frame
        // ===============================
        driver.switchTo().frame(0);

        // ===============================
        // STEP 3: Click Nested Frame Button
        // ===============================
        driver.findElement(By.xpath("//button[.='Click Me (Nested Frame 1)']")).click();

        // Handle first alert
        driver.switchTo().alert().accept();

        // ===============================
        // STEP 4: Go Back to Parent Frame
        // ===============================
        driver.switchTo().parentFrame();

        // ===============================
        // STEP 5: Click Parent Frame Button
        // ===============================
        driver.findElement(By.xpath("//button[.='Click Me (Frame 1)']")).click();

        // Handle second alert
        driver.switchTo().alert().accept();

        // ===============================
        // STEP 6: Go Back to Main Page
        // ===============================
        driver.switchTo().defaultContent();

        // Access main page element
        driver.findElement(By.xpath("//h1[.='Main Page']"));

        System.out.println("Successfully switched back to Main Page");

        Thread.sleep(2000);
        driver.quit();
    }
}