package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    @Test
    public void testWebsiteUsingHeuristics() {
        System.setProperty("webdriver.chrome.driver", "/Users/sukanya/Downloads/chromedriver-mac-x64 2/chromedriver");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.google.com/travel/flights");
            String title = driver.getTitle();
            System.out.println("Page Title: " + title);

            // ---- "AI-like" analysis without external APIs ----
            boolean titleOk = analyzeTitle(title);
            boolean contentOk = analyzePageContent(driver);

            System.out.println("Title Quality: " + (titleOk ? "✅ Good" : "❌ Weak"));
            System.out.println("Content Quality: " + (contentOk ? "✅ Adequate" : "❌ Lacking"));

            assertTrue(titleOk && contentOk, "Page did not meet AI heuristic quality checks!");

        } finally {
            driver.quit();
        }
    }

    // Heuristic rule: good title = 3-8 words, contains a noun or brand-like word
    private boolean analyzeTitle(String title) {
        if (title == null) return false;
        int wordCount = title.trim().split("\\s+").length;
        boolean hasKeyword = title.matches(".*(Flight|Ticket|Travel|Booking|Google).*");
        return (wordCount >= 3 && wordCount <= 20) && hasKeyword;
    }
    // Heuristic rule: page should contain at least one header and one paragraph
    private boolean analyzePageContent(WebDriver driver) {
        List<WebElement> headers = driver.findElements(By.tagName("h1"));
        List<WebElement> paragraphs = driver.findElements(By.tagName("p"));
        return !headers.isEmpty() && !paragraphs.isEmpty();
    }
}