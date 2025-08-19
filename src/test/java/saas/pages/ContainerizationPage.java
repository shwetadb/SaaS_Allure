package saas.pages;

import java.awt.AWTException;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import com.microsoft.playwright.options.WaitForSelectorState;

import saas.base.BaseTest;


public class ContainerizationPage  extends BaseTest {
	 private Page cont;
	
	// Locators
	 private String dash = "//div[@class='Sidebar_navLinks__wuuTP Sidebar_navLinksmob__Bw7fU']//div[2]//div[1]//div[1]//img[1]";
	 private String Expand = "(//img[@alt='Up Arrow'])[3]";
	 private String tab_cont = "//button[normalize-space()='Containerization']";
//	 private String icon_test = "//div[@id='row-0']//div[@id='']//div//img[@title='Test Containerization']";
//	 private String icon_pay = "//div[@id='row-0']//div[@id='']//div//img[@title='Copy Payload']";
	 private String drop_proj = "//select[@class='form-select']";
	 private String quest = "//input[@placeholder='Type your question here...']";
	 private String btn_test = "//button[normalize-space()='Test API']";
//	 private String drop_lang = "//button[@id='language-dropdown']";
//	 private String btn_copy = "//button[normalize-space()='Copy']";
	 private String close = "//button[@aria-label='Close']";
	 private String row = "//div[starts-with(@id, 'row-')]";
//	 private String search = "//input[@placeholder='Search']";
	 private String ans = "//label[normalize-space()='Answer']";
	 private String actAns = "//label[normalize-space()='Answer']/following-sibling::*[1]";
	 private String modelName = "//div[@class='modal-title h4']";
	 private String lang = "//button[@id='language-dropdown']";
	 private String btn_copyPayload = "//button[normalize-space()='Copy']";
//	 private String btn_closeTest = "//button[@aria-label='Close']";
//	 Logs
	 	private String logSearch = "//input[@class='form-control']";
	    private String log = "//div[@class='sc-ddHOmm cUaaJA p-0 m-0']//div[@id='row-0']";
	    private String btn_ok = "//button[normalize-space()='OK']";
	    private String btn_close = "//button[@aria-label='Close']";
	 	 
	
	
    
   // Constructor 
    public ContainerizationPage(Page cont) {
        this.cont = cont;
    }
    
    
    
    
    
//    
//    public void testContainer() throws InterruptedException {
//    	Thread.sleep(15000);
//        cont.click(dash);
//        cont.click(Expand);
//        Thread.sleep(3000);
//        cont.click(tab_cont);
//
//        try {
//            cont.waitForSelector(row);
//            Locator dropdownItems = cont.locator(row);
//            int itemCount = dropdownItems.count();
//
//            for (int i = 0; i < itemCount; i++) {
//                String icon_test = "//div[@id='row-" + i + "']//div//img[@title='Test Containerization']";
//                cont.click(icon_test);
//
//                String model = cont.innerText(modelName);
////                System.out.println(model);
//                logStep("MODEL: " + model);
//
//                Locator validOptions = cont.locator("//select[@class=\"form-select\"]/option[@value!='']");
//                int validOptionCount = validOptions.count();
//
//                if (validOptionCount > 0) {
//                    selectRandomOption(cont, drop_proj);
//
//                    String question = generateQuestion();
//                    cont.fill(quest, question);
////                    System.out.println(question);
//                    logStep("Question: " + question);
//
//                    cont.click(btn_test);
//                    Thread.sleep(12000);
//                    if (cont.isVisible("//div[@id='swal2-html-container']")) {
//                        System.out.println("Alert detected: Skipping this test");
//                        logStep("⚠ STEP: Alert detected - Skipping");
//                        cont.click(btn_ok);
//                        cont.click(btn_close);
//                        continue; // skip to next container
//                    } else {
//                    cont.waitForSelector(ans);
//                    Thread.sleep(12000);
//                    String answer = cont.innerText(actAns);
////                    System.out.println(answer);
//                    logStep("Response: " + answer);
//                    
//                    cont.click(close);
//                    cont.click(dash);
//                    Thread.sleep(2000);
//                    cont.click(logSearch);
//                    Thread.sleep(3000);
//                    cont.fill(logSearch, question);
//
//                    String logRow = cont.innerText(log);
////                    System.out.println(logRow);
//                    logStep("Log details: " + logRow);
//                    logStep("----------------------------------------------------------------------------------------------------\n\n");
//                    
//                    cont.click(Expand);
//                    Thread.sleep(7000);
//                    cont.click(tab_cont);
//                    }
//                } else {
//                    System.out.println("Only placeholder option present. Skipping this container.");
//                    logStep("⚠ STEP: No valid project options - skipping container");
//                    cont.click(close);
//                    
//                }
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            Assert.fail("Exception during container testing: " + e.getMessage());
//        }
//    }
//

    public void testContainer() throws InterruptedException {
        Thread.sleep(15000);
        cont.click(dash);
        cont.click(Expand);
        Thread.sleep(3000);
        cont.click(tab_cont);

        try {
            cont.waitForSelector(row);
            Locator dropdownItems = cont.locator(row);
            int itemCount = dropdownItems.count();

            for (int i = 0; i < itemCount; i++) {
                String icon_test = "//div[@id='row-" + i + "']//div//img[@title='Test Containerization']";
                cont.click(icon_test);

                String model = cont.innerText(modelName);
                logStep("MODEL: " + model);

                Locator validOptions = cont.locator("//select[@class=\"form-select\"]/option[@value!='']");
                int validOptionCount = validOptions.count();

                if (validOptionCount > 0) {
                    // Select random project
                    selectRandomOption(cont, drop_proj);

                    // Generate random question
                    String question = generateQuestion();
                    cont.fill(quest, question);
                    logStep("Question: " + question);

                    // Click Test
                    cont.click(btn_test);
                    Thread.sleep(12000);

                    if (cont.isVisible("//div[@id='swal2-html-container']")) {
                        // Alert Handling
                        String alertMessage = cont.innerText("//div[@id='swal2-html-container']");
                        String[] apiUrls = {
                            "https://ca-agent5.gentleground-e0c12699.eastus.azurecontainerapps.io/prod_subagent5",
                            "https://ca-agent6.gentleground-e0c12699.eastus.azurecontainerapps.io/prod_subagent6",
                            "https://ca-agent7.gentleground-e0c12699.eastus.azurecontainerapps.io/prod_subagent7",
                            "https://ca-agent8.gentleground-e0c12699.eastus.azurecontainerapps.io/prod_subagent8"
                        };

                        for (String url : apiUrls) {
                            String apiResponse = getApiResponse(url);

                            if (apiResponse.contains("API usage limit exceeded for this project.")) {
                                System.out.println("API Limit Error Response: " + apiResponse);
                                logStep("❌ API Limit Error Response: " + apiResponse);
                            } else {
                                System.out.println("Alert detected: " + alertMessage + " | API Response: " + apiResponse);
                                logStep("⚠ STEP: Alert detected - " + alertMessage + " | API Response: " + apiResponse);
                            }
                        }

                        // Close alert and continue to next container
                        cont.click(btn_ok);
                        cont.click(btn_close);
                        continue;
                    } else {
                        // No Alert → Wait for answer
                        cont.waitForSelector(ans);
                        Thread.sleep(12000);
                        String answer = cont.innerText(actAns);
                        logStep("Response: " + answer);

                        // Navigate logs
                        cont.click(close);
                        cont.click(dash);
                        Thread.sleep(2000);
                        cont.click(logSearch);
                        Thread.sleep(3000);
                        cont.fill(logSearch, question);

                        String logRow = cont.innerText(log);
                        logStep("Log details: " + logRow);
                        logStep("----------------------------------------------------------------------------------------------------\n\n");

                        cont.click(Expand);
                        Thread.sleep(7000);
                        cont.click(tab_cont);
                    }
                } else {
                    // No valid project options
                    System.out.println("Only placeholder option present. Skipping this container.");
                    logStep("⚠ STEP: No valid project options - skipping container");
                    cont.click(close);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Exception during container testing: " + e.getMessage());
        }
    }


    
    
    

    
    public void copyPayloadAndExecuteCurl() throws InterruptedException, AWTException, IOException, HeadlessException, UnsupportedFlavorException {
        cont.click(dash);
        System.out.println("Clicked dash");

        cont.click(Expand);
        Thread.sleep(3000); // Ideally use waitForSelector instead of Thread.sleep
        System.out.println("Clicked expand");

        cont.click(tab_cont);
        System.out.println("Clicked tab container");

        cont.waitForSelector(row);
        Locator dropdownItems = cont.locator(row);
        int itemCount = dropdownItems.count();

        for (int i = 0; i < itemCount; i++) {
            String icon_pay = "//div[@id='row-" + i + "']//div//img[@title='Copy Payload']";
            cont.click(icon_pay);
            System.out.println("Clicked copy payload for row: " + i);

            Locator validOptions = cont.locator("//select[@class='form-select']/option[@value!='']");
            int validOptionCount = validOptions.count();

            if (validOptionCount > 0) {
                cont.click(drop_proj);  // dropdown for projects
//                System.out.println("Opened project dropdown");

                selectRandomOption(cont, drop_proj);
//                System.out.println("Selected random project");

                cont.click(lang);
                cont.waitForSelector("//div[@class='dropdown-menu show']", 
                    new Page.WaitForSelectorOptions().setTimeout(60000));
//                System.out.println("Language dropdown expanded");

                copyLang();
            } 
//            cont.click(close);
            System.out.println("Closed container row: " + i);
        }
    }

    
    
    private void copyLang() throws HeadlessException, UnsupportedFlavorException, IOException {
        Locator language = cont.locator("//div[@class='dropdown-menu show']//a");

        int item = language.count();
        	for (int j = 0; j < item; j++) {
        		Locator dpItem = language.nth(j);
     
        		dpItem.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(60000));
        		String langValue = dpItem.evaluate("el => el.innerText").toString();
                dpItem.click(new Locator.ClickOptions().setForce(true));
                
                    cont.click(btn_copyPayload);
              
                    String curlCommand = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                    System.out.println(" \n\n" +  "📌📌 Copied curl (" + j + " - " + langValue + "):");
//                    System.out.println("📌📌 Copied curl (" + j + " - " + langValue + "): " + curlCommand);


                    String response = executeCurlWithPlaywright(curlCommand);
                    
                    cont.click(lang);
        }
        cont.click(close);
        System.out.println("6: Test closed");
    }
    
    
    
    private String executeCurlWithPlaywright(String curlCommand) {
        if (curlCommand == null) {
            System.err.println("Curl command is null. Aborting request.");
            return null;
        }

        // Unescape if needed
        curlCommand = curlCommand.replace("\\\"", "\"");

        try (Playwright playwright = Playwright.create()) {
            APIRequestContext request = playwright.request().newContext();

            String url = extractUrlFromCurl(curlCommand);
            String name = extractFieldFromCurl(curlCommand, "Name");
            String modelApiKey = extractFieldFromCurl(curlCommand, "modelApiKey");
            String userIdStr = extractUserIdFromCurl(curlCommand);
            String userId = userIdStr.isEmpty() ? "12345" : userIdStr;
            int orgId = extractOrgIdFromCurl(curlCommand);
            String question = generateQuestion();

            System.out.println("Generated Question: " + question);

            String jsonBody = """
                {
                  "question": "%s",
                  "org_id": %d,
                  "Name": "%s",
                  "isStream": false,
                  "modelApiKey": "%s",
                  "user_id": "%s"
                }
                """.formatted(question, orgId, name, modelApiKey, userId);

//            System.out.println("Request Body:\n" + jsonBody);

            APIResponse response = null;
            int retries = 3;

            for (int attempt = 1; attempt <= retries; attempt++) {
                long startTime = System.currentTimeMillis();

                response = request.post(
                    url,
                    RequestOptions.create()
                        .setHeader("Content-Type", "application/json")
                        .setData(jsonBody)
                        .setTimeout(60000)
                );

                long endTime = System.currentTimeMillis();
//                System.out.println("Attempt " + attempt + " - Completed in " + (endTime - startTime) + "ms");

                if (response.ok()) {
                    System.out.println("✅ Status: " + response.status());
                    System.out.println("Response Body: " + response.text());
                    break;
                } else {
                    System.err.println("❌ Failed with Status: " + response.status());
                    if (attempt == retries) {
                        System.err.println("❌ Max retries reached.");
                    }
                }
            }

            return question;

        } catch (Exception ex) {
            System.err.println("❌ Exception occurred: " + ex.getMessage());
            ex.printStackTrace();
            return null;
        }
    }

    
    
    
    

    private String extractUrlFromCurl(String curlCommand) {
//        System.out.println("curlCommand received:\n" + curlCommand);

        Pattern pattern = Pattern.compile("(https?://[^\"]+)");
        Matcher matcher = pattern.matcher(curlCommand);

        if (matcher.find()) {
            String extractedUrl = matcher.group(1);
            System.out.println("Extracted URL: " + extractedUrl);
            return extractedUrl;
        } else {
            System.err.println("Failed to extract URL from curlCommand.");
            return null;
        }
    }


    private String extractFieldFromCurl(String curlCommand, String fieldName) {
        Pattern pattern = Pattern.compile("\"" + fieldName + "\"\\s*:\\s*\"(.*?)\"");
        Matcher matcher = pattern.matcher(curlCommand);
        return matcher.find() ? matcher.group(1) : "";
    }

    private int extractOrgIdFromCurl(String curlCommand) {
        Pattern pattern = Pattern.compile("\"org_id\"\\s*:\\s*(\\d+)");
        Matcher matcher = pattern.matcher(curlCommand);
        return matcher.find() ? Integer.parseInt(matcher.group(1)) : 0;
    }

    private String extractUserIdFromCurl(String curlCommand) {
        Pattern pattern = Pattern.compile("\"user_id\"\\s*:\\s*\"(.*?)\"");
        Matcher matcher = pattern.matcher(curlCommand);
        return matcher.find() ? matcher.group(1) : "";
    }

    
    
    public String getApiResponse(String apiUrl) {
        try (Playwright playwright = Playwright.create()) {
            APIRequestContext request = playwright.request().newContext();
            APIResponse response = request.get(apiUrl);
            if (response.ok()) {
                return response.text();
            } else {
                return "Error: " + response.status() + " - " + response.statusText();
            }
        } catch (Exception e) {
            return "Exception while calling API: " + e.getMessage();
        }
    }

}

    

