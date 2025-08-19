package saas.pages;

import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.RequestOptions;

import saas.base.BaseTest;


public class ChatPage extends BaseTest {
	 private Page chatp;
	 private Properties prop;

	 
	  // Locators
	 	private String dash = "//div[@class='Sidebar_navLinks__wuuTP Sidebar_navLinksmob__Bw7fU']//div[2]//div[1]//div[1]//img[1]";
	    private String chatBTN = ".Sidebar_iconContainer__d0U8b > div > img" ;
	    private String QusInput = "//textarea[@placeholder='Message...']";
	    private String sendBtn = "//div[@class='Dashboard_inputIcons___6W44']//*[name()='svg']";
	    private String selectproject = "(//select[@class='Dashboard_dropdown__Hdbg9'])[1]";
	    private String selectModel = "(//select[@class='Dashboard_dropdown__Hdbg9'])[2]";
	    private String replyMsg = "//div[@class='Dashboard_chatMessagesLight__oEsqK']//div[1]//div[1]//div[1]//div[1]//div[1]";
	    private String Attachbtn = "//*[@class='Dashboard-module__fKIkla__icon Dashboard-module__fKIkla__light ']";
	    private String ClearBtn = "(//*[@class='Dashboard-module__fKIkla__icon Dashboard-module__fKIkla__light'])[9]";
//	    icons
	    private String icon_copy = "//div[@class='Dashboard_usermessageIcons__RkLjr']//*[name()='svg']";
	    private String icon_pay = "//div[@class='Dashboard_usermessageIcons__RkLjr']/div[1]//*[name()='svg']";
	    private String icon_info = "//div[@class='Dashboard_usermessageIcons__RkLjr']//div//div[@class='Dashboard_messageIcons__iULsV']//*[name()='svg']";
	    private String btn_copypay = "//button[normalize-space()='Copy to Clipboard']";
	    private String btn_close = "//button[normalize-space()='Close']";
//	 Logs
//	    private String logSearch = "//input[@class='Logs_search_bar__wjBim form-control']";
	    private String logSearch = "//input[@class='form-control']";
	    private String log = "//div[@class='sc-ddHOmm cUaaJA p-0 m-0']//div[@id='row-0']";
	    
	    
	    
	    
	    
	   // Constructor 
	    public ChatPage(Page chatp, Properties prop) {
	        this.chatp = chatp;
	        this.prop = prop;
	    }
	    
	    

	    // Methods
	    public void openchat() throws InterruptedException {
	    	chatp.waitForSelector(chatBTN);
	    	Thread.sleep(1500);
	    	System.out.println("1");
	    	chatp.click(chatBTN);
	    		System.out.println("chat btn");
//	    	chatp.waitForLoadState(LoadState.NETWORKIDLE);
	    	chatp.waitForSelector(selectproject);
	    	selectRandomOption(chatp, selectproject);
	    		System.out.println("project");
	    	selectRandomOption(chatp, selectModel);
	    		System.out.println("model");
	    	chatp.fill(QusInput, generateQuestion());
	    		System.out.println("quest");

	    		String baseUrl = prop.getProperty("BASE_URL");

		        if (baseUrl == null || baseUrl.isEmpty()) {
		            throw new RuntimeException("BASE_URL is not set or empty in the properties file!");
		        }

		        if (baseUrl.endsWith("/")) {
		            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
		        }

		        String apiEndpoint = baseUrl + "/api/append_message";
		        System.out.println("Final API Endpoint: " + apiEndpoint);

		        Response apiResponse = chatp.waitForResponse(
		        	    response -> response.url().contains("/api/append_message"),
		        	    () -> {
	     		    	chatp.click(sendBtn);   
	     		    	System.out.println("13");
	     		    }
	     		);
	         Locator newMessage = chatp.locator(replyMsg).last();
	         String responseText = newMessage.textContent();
	         if(validateChatResponse(responseText)) {
	        	 System.out.println("Valid response");
	         }else {
	        	 Assert.fail("Invalid Response");
	         }
	         
	    }
	    
	    


	    public String getClipboardText() {
	        try {
	            Toolkit toolkit = Toolkit.getDefaultToolkit();
	            Clipboard clipboard = toolkit.getSystemClipboard();
	            return (String) clipboard.getData(DataFlavor.stringFlavor);
	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }    
	    }
	    
	    
	    
	    
	    public void copyInput() throws InterruptedException {
	    	chatp.waitForSelector(chatBTN);
	    	Thread.sleep(1500);
	    	System.out.println("1");
	    	chatp.click(chatBTN);
	    		System.out.println("chat btn");
//	    	chatp.waitForLoadState(LoadState.NETWORKIDLE);
	    	chatp.waitForSelector(selectproject);
	    	selectRandomOption(chatp, selectproject);
	    		System.out.println("project");
	    	selectRandomOption(chatp, selectModel);
	    		System.out.println("model");
	    	chatp.fill(QusInput, generateQuestion());
	    		System.out.println("quest");

	    		String baseUrl = prop.getProperty("BASE_URL");

		        if (baseUrl == null || baseUrl.isEmpty()) {
		            throw new RuntimeException("BASE_URL is not set or empty in the properties file!");
		        }

		        if (baseUrl.endsWith("/")) {
		            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
		        }

		        String apiEndpoint = baseUrl + "/api/append_message";
		        System.out.println("Final API Endpoint: " + apiEndpoint);

		        Response apiResponse = chatp.waitForResponse(
		        	    response -> response.url().contains("/api/append_message"),
		        	    () -> {
	     		    	chatp.click(sendBtn);   
	     		    	System.out.println("13");
	     		    }
	     		);
	         Locator newMessage = chatp.locator(replyMsg).last();
	         String responseText = newMessage.textContent();
	         if(validateChatResponse(responseText)) {
	        	 System.out.println("Valid response");
	        	 Thread.sleep(1000);
	     	    chatp.click(icon_copy);
	     	    String clipboardText = getClipboardText();
	             System.out.println("Clipboard Text: " + clipboardText);
	         }else {
	        	 Assert.fail("Invalid Response");
	         }
	         
	   
	    }
	    
	    
	    
	    
	
	   

	    private String extractUrlFromCurl(String curlCommand) {
	        Pattern pattern = Pattern.compile("curl\\s+-X\\s+POST\\s+\"(https?://[^\"]+)\"");
	        Matcher matcher = pattern.matcher(curlCommand);
	        if (matcher.find()) {
	            return matcher.group(1);
	        } else {
	            System.err.println("❌ Could not extract URL from curl command.");
	            return null;
	        }
	    }

	    
	    private void executeCurlWithPlaywright(String extractedUrl, String question) {
	        if (extractedUrl == null) {
	            System.err.println("URL is null. Aborting request.");
	            return;
	        }

	        try (Playwright playwright = Playwright.create()) {
	            APIRequestContext request = playwright.request().newContext();

	            String formattedQuestion = "context: \\n\\n question: " + question;

	            String jsonBody = """
	                {
	                  "question": "%s",
	                  "org_id": 104,
	                  "Key": "Voice.ai-K6093e77",
	                  "Name": "Voice.ai",
	                  "blob_url": null,
	                  "isStream": false
	                }
	                """.formatted(formattedQuestion);

	            System.out.println("Request Body:\n" + jsonBody);

	            long startTime = System.currentTimeMillis();

	            APIResponse response = request.post(
	                extractedUrl,
	                RequestOptions.create()
	                    .setHeader("Content-Type", "application/json")
	                    .setData(jsonBody)
	                    .setTimeout(60000)
	            );

	            long endTime = System.currentTimeMillis();
	            System.out.println("Request completed in " + (endTime - startTime) + "ms");
	            System.out.println("Status: " + response.status());
	            System.out.println("Response Body: " + response.text());

	        } catch (PlaywrightException e) {
	            System.err.println("❌ PlaywrightException occurred: " + e.getMessage());
	            e.printStackTrace();
	        } catch (Exception ex) {
	            System.err.println("❌ Unexpected Exception: " + ex.getMessage());
	            ex.printStackTrace();
	        }
	    }


	    
	    
	    
	    public void copyCurl() throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
	        chatp.waitForSelector(chatBTN);
	        Thread.sleep(1500);
	        System.out.println("1");

	        chatp.click(chatBTN);
	        System.out.println("chat btn");

//	        chatp.waitForLoadState(LoadState.NETWORKIDLE);
	        chatp.waitForSelector(selectproject);
	    	selectRandomOption(chatp, selectproject);
	    		System.out.println("project");
	    	selectRandomOption(chatp, selectModel);
	    		System.out.println("model");
		        String question = generateQuestion();

	    	chatp.fill(QusInput, question);
	    		System.out.println("quest");
	    		
	    		String baseUrl = prop.getProperty("BASE_URL");

		        if (baseUrl == null || baseUrl.isEmpty()) {
		            throw new RuntimeException("BASE_URL is not set or empty in the properties file!");
		        }

		        if (baseUrl.endsWith("/")) {
		            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
		        }

		        String apiEndpoint = baseUrl + "/api/append_message";
		        System.out.println("Final API Endpoint: " + apiEndpoint);

		        Response apiResponse = chatp.waitForResponse(
		        	    response -> response.url().contains("/api/append_message"),
		        	    () -> {
	     		    	chatp.click(sendBtn);   
	     		    	System.out.println("13");
	     		    }
	     		);
	        
	        if (apiResponse != null) {
	            Thread.sleep(1000);
	            chatp.click(icon_pay);
	            System.out.println("Clicked pay icon");

	            chatp.click(btn_copypay);
	            Thread.sleep(1000);

	            String curlCommand = (String) Toolkit.getDefaultToolkit()
	                    .getSystemClipboard().getData(DataFlavor.stringFlavor);
	            System.out.println("Curl command: " + curlCommand);

	            String extractedUrl = extractUrlFromCurl(curlCommand);
	            System.out.println("Extracted URL: " + extractedUrl);

	            executeCurlWithPlaywright(extractedUrl, question);
	        } else {
	            System.err.println("❌ Response not received for append_message API.");
	        }
	    }

	    
	    
	    
	    
	    
	    
	    
//	    public void getLogs() throws InterruptedException {
//		    	chatp.click(chatBTN);
//		    		System.out.println("chat btn");
//		    	chatp.waitForSelector(selectproject);
//		    	selectRandomOption(chatp, selectproject);
//		    		System.out.println("project");
//		    	selectRandomOption(chatp, selectModel);
//		    		System.out.println("model");
//		    		
//			        String question = generateQuestion();
//			    	chatp.fill(QusInput, question);
//		    		System.out.println("quest");
//	            Response apiResponse = chatp.waitForResponse(
//		        		    "https://app-llminsight-api-saas.azurewebsites.net/api/append_message",
////		        		    "https://app-llminsight-saas-uat-api.azurewebsites.net/api/append_message",
//		     		    () -> {
//		     		    	chatp.click(sendBtn);   
//		     		    	try {
//								Thread.sleep(15000);
//							} catch (InterruptedException e) {
//								e.printStackTrace();
//							}
//		     		    }
//		     		);
//
//		         if (apiResponse != null) {
//			            Thread.sleep(15000);
//		        	 System.out.println("Valid response");
//	            chatp.click(dash);
//	            Thread.sleep(15000);
//	            chatp.click(logSearch);
//	            System.out.println("clicked");
//	            Thread.sleep(15000);
//	            chatp.fill(logSearch, question);
//
//	            String logRow = chatp.innerText(log);
//	            System.out.println(logRow);
////	            Assert.assertTrue(logRow.contains(question), "Log validation failed!");
//	        } else {
//	            Assert.fail("Invalid API Response");
//	        }
//	    }

	    
	    
	    public void getLogs() throws InterruptedException {
	        chatp.click(chatBTN);
	        System.out.println("chat btn");

	        chatp.waitForSelector(selectproject);
	        selectRandomOption(chatp, selectproject);
	        System.out.println("project");

	        selectRandomOption(chatp, selectModel);
	        System.out.println("model");

	        String question = generateQuestion();
	        chatp.fill(QusInput, question);
	        System.out.println("quest");

	        String baseUrl = prop.getProperty("BASE_URL");

	        if (baseUrl == null || baseUrl.isEmpty()) {
	            throw new RuntimeException("BASE_URL is not set or empty in the properties file!");
	        }

	        if (baseUrl.endsWith("/")) {
	            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
	        }

	        String apiEndpoint = baseUrl + "/api/append_message";
	        System.out.println("Final API Endpoint: " + apiEndpoint);

	        Response apiResponse = chatp.waitForResponse(
	        	    response -> response.url().contains("/api/append_message"),
	        	    () -> {
	        	        chatp.click(sendBtn);
	        	        try {
	        	            Thread.sleep(55000);
	        	        } catch (InterruptedException e) {
	        	            e.printStackTrace();
	        	        }
	        	    }
	        	);


	        if (apiResponse != null) {
	            Thread.sleep(15000);
	            System.out.println("Valid response received");

	            chatp.click(dash);
	            Thread.sleep(6000);
	            chatp.click(logSearch);
	            Thread.sleep(1500);
	            
	            chatp.fill(logSearch, question);

	            String logRow = chatp.innerText(log);
	            System.out.println("Log Entry: " + logRow);
	        } else {
	            Assert.fail("Invalid API Response");
	        }
	    }

	    
	    


}

