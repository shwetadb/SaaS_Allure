package saas.base;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.Random;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.options.LoadState;

import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import saas.factory.BrowserFactory;
import saas.pages.LoginPage;
import saas.tests.SaaS01_RegistrationTest;
import saas.utils.AllurePDFReportListener;
import org.testng.Reporter;



@Listeners(AllurePDFReportListener.class)
public class BaseTest {

	    private final BrowserFactory browserFactory = new BrowserFactory();
	    protected Properties properties = browserFactory.initializeConfigProperties();
	    protected Page page;
	    protected LoginPage login;
	    private String browserName;
	    private BrowserContext context;
	    private Browser browser;
	    protected List<String> stepLogs = new ArrayList<>();
	    
	    @BeforeMethod
	    @Parameters({"browserName", "headless"})
	    public void setUp(@Optional("chrome") String browserName, @Optional("false") String headless, Method method) {
	        this.browserName = browserName;
	        boolean isHeadless = Boolean.parseBoolean(headless);
	        stepLogs = new ArrayList<>();
	        Playwright playwright = Playwright.create();

	        switch (browserName.toLowerCase()) {
	            case "chromium":
	                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(isHeadless).setArgs(Arrays.asList("--start-maximized")));
	                break;
	            case "chrome":
	                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(isHeadless).setArgs(Arrays.asList("--start-maximized")));
	                break;
	            case "firefox":
	                browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(isHeadless));
	                break;
	            case "webkit":
	                browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(isHeadless));
	                break;
	            default:
	                throw new IllegalArgumentException("Invalid browser name: " + browserName);
	        }

	        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
	        context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));
	        page = context.newPage();

//	        page.navigate(properties.getProperty("BASE_URL").trim());
//	        	        login = new LoginPage(page);

	     // Check the test class of the running method
	        Class<?> testClass = method.getDeclaringClass();

	        if (SaaS01_RegistrationTest.class.isAssignableFrom(testClass)) {
	            page.navigate(properties.getProperty("REGISTRATION_URL").trim());
	            page.waitForLoadState(LoadState.NETWORKIDLE);
	        } else {
	            page.navigate(properties.getProperty("BASE_URL").trim());
	            login = new LoginPage(page);
	        }

	    }

	    @AfterMethod
	    public void tearDown(ITestResult result) throws IOException {
	        LocalDateTime now = LocalDateTime.now();
	        String timestamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
	        String testName = result.getName() + "_" + browserName + "_" + timestamp;

	        Path screenshotDir = Paths.get("target/screenshots");
	        Path traceDir = Paths.get("target/traces");
	        Files.createDirectories(screenshotDir);
	        Files.createDirectories(traceDir);
            Path tracePath = traceDir.resolve(testName + ".zip");

	        if (result.getStatus() == ITestResult.FAILURE) {
	            Path screenshotPath = screenshotDir.resolve(testName + ".png");

	            page.screenshot(new Page.ScreenshotOptions().setPath(screenshotPath));
	            attachScreenshotToAllure(testName, screenshotPath);

	            context.tracing().stop(new Tracing.StopOptions().setPath(tracePath));
	            attachTraceToAllure(testName, tracePath);
	        } else {
	            context.tracing().stop(new Tracing.StopOptions().setPath(tracePath));
	        }

	        context.close();
	        browser.close();
	    }
	    
	    
	    
	    @Attachment(value = "{testName} - Screenshot", type = "image/png")
	    private byte[] attachScreenshotToAllure(String testName, Path screenshotPath) throws IOException {
	        return Files.readAllBytes(screenshotPath);
	    }

	    @Attachment(value = "{testName} - Playwright Trace", type = "application/zip")
	    private byte[] attachTraceToAllure(String testName, Path tracePath) throws IOException {
	        return Files.readAllBytes(tracePath);
	    }

		@Step("{0}")
		public void logStep(String message) {
			System.out.println(message);
			stepLogs.add(message);

			// also attach steps to TestNG result for PDF
			ITestResult result = org.testng.Reporter.getCurrentTestResult();
			if (result != null) {
				result.setAttribute("steps", stepLogs);
			}
		}
	    
//	    @Step("{0}")
//	    protected void logStep(String message) {
//	        final String BOLD = "\033[1m";
//	        final String RESET = "\033[0m";
//
//	        if (message.startsWith("MODEL: ")) {
//	            System.out.println("--------------------------------------------------\n\n"
//	                + BOLD + message.replace("✔ ", "").replace("⚠ ", "").replace("❌ ", "") + RESET);
//	        } else if (message.startsWith("Question: ")) {
//	            System.out.println(BOLD + message.replace("✔ ", "").replace("⚠ ", "").replace("❌ ", "").replace("-", "") + RESET);
//	        }else if (message.startsWith("Response: ")) {
//	            System.out.println(BOLD + message + RESET);
//	        }else if (message.startsWith("Log details: ")) {
//	            System.out.println(BOLD + message + RESET);
//	        } else {
//	            System.out.println(message);
//	        }
//
//	        stepLogs.add(message);
//
//	        ITestResult result = Reporter.getCurrentTestResult();
//	        if (result != null) {
//	            result.setAttribute("steps", stepLogs);
//	        }
//	    }



	 // === Utility Methods ===

	    public static String selectRandomOption(Page page, String dropdownSelector) {
	        Locator dropdown = page.locator(dropdownSelector);
	        List<String> options = dropdown.locator("option").allInnerTexts();
	        if (options.size() <= 1) throw new RuntimeException("Dropdown has no valid options.");
	        int randomIndex = new Random().nextInt(options.size() - 1) + 1;
	        dropdown.selectOption(new String[]{options.get(randomIndex)});
	        return dropdown.locator("option:checked").innerText();
	    }

	    public boolean validateChatResponse(String response) {
	        if (response == null || response.trim().isEmpty()) return false;
	        List<String> errorPhrases = Arrays.asList("error occurred", "unable to process", "sorry", "failed", "undefined", "null", "NaN");
	        return errorPhrases.stream().noneMatch(response.toLowerCase()::contains);
	    }

	    public static void selectOptionByText(Page page, String dropdownSelector, String optionText) throws InterruptedException {
	        Locator dropdown = page.locator(dropdownSelector);
	        dropdown.click();
	        Thread.sleep(1000);
	        if (!dropdown.locator("option").allInnerTexts().contains(optionText))
	            throw new RuntimeException("Option not found");
	        dropdown.selectOption(new String[]{optionText});
	    }

	    public static String selectRandomOptionwithoutdisabled(Page page, String dropdownSelector) {
	        Locator dropdown = page.locator(dropdownSelector);
	        List<Locator> validOptions = dropdown.locator("option:not(:disabled):not(:first-child)").all();
	        if (validOptions.isEmpty()) throw new RuntimeException("No valid options available.");
	        String selectedValue = validOptions.get(new Random().nextInt(validOptions.size())).getAttribute("value");
	        dropdown.selectOption(selectedValue);
	        return dropdown.locator("option:checked").innerText();
	    }
	    
	    // Generate a random programming-related question
//	    public static String generateQuestion() {
//	        String[] subjects = {
//	            "Python", "Java", "C++", "JavaScript", "SQL", "Data Structures",
//	            "Algorithms", "Operating Systems", "Networking", "Web Development"
//	        };
//
//	        String[] questionTypes = {
//	            "What is", "Explain", "How does", "What are the advantages of",
//	            "What is the difference between", "Describe", "Why is"
//	        };
//
//	        String[] concepts = {
//	        	    "object-oriented programming", "recursion", "garbage collection",
//	        	    "REST APIs", "memory management", "multi-threading", "hash functions",
//	        	    "database indexing", "functional programming", "event-driven programming",
//	        	    "asynchronous processing", "data encryption", "polymorphism",
//	        	    "inheritance", "dynamic typing vs static typing",
//	        	    "compilers vs interpreters", "microservices architecture",
//	        	    "SQL joins", "sorting algorithms", "authentication vs authorization",
//	        	    
//	        	    // Additional concepts
//	        	    "data structures", "binary trees", "linked lists", "hash tables",
//	        	    "pointers", "exception handling", "design patterns",
//	        	    "unit testing", "test-driven development", "code refactoring",
//	        	    "version control (e.g., Git)", "agile methodology", "continuous integration/continuous deployment (CI/CD)",
//	        	    "big O notation", "greedy algorithms", "dynamic programming",
//	        	    "dependency injection", "API rate limiting", "middleware",
//	        	    "software development lifecycle (SDLC)", "websockets",
//	        	    "DOM manipulation", "closures", "lambda expressions",
//	        	    "streams in Java", "heap vs stack", "deadlock and race conditions",
//	        	    "observer pattern", "message queues", "load balancing",
//	        	    "caching mechanisms", "HTTP methods", "JSON vs XML",
//	        	    "OAuth2", "JWT tokens", "containers (Docker)", "virtual machines",
//	        	    "cloud computing (e.g., AWS, Azure)", "serverless architecture",
//	        	    "event sourcing", "CQRS", "blockchain basics",
//	        	    "graph databases", "NoSQL vs SQL", "binary search",
//	        	    "memory leaks", "static code analysis", "debugging techniques"
//	        	};
	    
	    
	    
//	        public static String generateQuestion() {
//	            String[] subjects = {
//	                "Science", "History", "Geography", "Math", "Sports", "Movies", "Technology", "Animals", "Music", "General Knowledge"
//	            };
//
//	            String[] questionTypes = {
//	                "What is", "Who is", "Where is", "When did", "Define", "Name", "Give an example of", "Why is"
//	            };
//
//	            String[] concepts = {
//	                "the solar system", "World War II", "Mount Everest", "pi", "Olympic Games",
//	                "Titanic movie", "Internet", "Elephant", "Classical music", "Photosynthesis",
//	                "Democracy", "Amazon River", "Bitcoin", "Shakespeare", "Gravity",
//	                "Jazz music", "Great Wall of China", "Eiffel Tower", "Internet of Things", "DNA"
//	            };

	    public static String generateQuestion() {
	        String[] subjects = {
	            "General Knowledge", "Science", "History", "Geography", "Math", "Sports"
	        };

	        String[] questionTypes = {
	            "What is", "Who is", "Where is", "When did", "Name"
	        };

	        String[] concepts = {
	            "the capital of India", "the largest planet", "the smallest prime number",
	            "the inventor of the telephone", "the first man on the moon",
	            "the national animal of India", "the fastest land animal",
	            "the highest mountain", "the longest river", "the father of computers",
	            "the currency of Japan", "the chemical symbol of water",
	            "the speed of light", "the square root of 64", "the founder of Microsoft"
	        };

	        
	        Random random = new Random();
	        return questionTypes[random.nextInt(questionTypes.length)] + " " +
	                concepts[random.nextInt(concepts.length)] + " in " +
	                subjects[random.nextInt(subjects.length)] + "?";
	    }
}
