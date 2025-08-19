package saas.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.testng.Assert;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.SelectOption;

import saas.base.BaseTest;

public class VerifyCostPage extends BaseTest{
    private final Page page;
 
    // === Dashboard Locators ===
    private String dashboardIcon = "div:nth-child(2) > .Sidebar_iconContainer__d0U8b > div > img";
 
    // === Costing Page Locators ===
    private String costingExpandBtn = "//div[@class='Costing_rightContainer__Tlj7D']//img[@alt='Up Arrow']";
    private String costingRefresh = "//img[@title='Refresh']";
    private String costingModelDropdown = "select[class*='Costing_selectName']";
    private String costingTableBody = "div.rdt_TableBody > div.rdt_TableRow";
    private String costingTableCell = "div.rdt_TableCell";
 
    // === Chat Locators ===
    private String chatIcon = "//img[@src='/images/chatIcon.svg']";
    private String projectRadio = "//input[@value='Project']";
    private String projectDropdown = "(//select)[1]";
    private String modelDropdown = "(//select)[2]";
    private String messageInput = "//textarea";
    private String sendButton = "//div[@class='Dashboard_inputIcons___6W44']//*[name()='svg']";
    private String chatReply = "div[class='Dashboard_messageText__MPjg1 Dashboard_messageTextLight__gjA_D'] p";
 
    // === Logs Locators ===
    private String logsExpandBtn = "//div[@class='Logs_filtersContainer__Y62Ts']//img[@alt='Up Arrow']";
//    private String logsSearchInput = "//input[@class='Logs_search_bar__wjBim form-control']";
    private String logsSearchInput = "//input[@placeholder='Search']";
    private String logsTableBody = "div.rdt_TableBody > div.rdt_TableRow";
    private String logsTableCell = "div.rdt_TableCell";
    private String btn_ok = "//button[normalize-space()='OK']";
    
 
    public VerifyCostPage(Page page) {
        this.page = page;
    }
 
    
    
    
    // === Main Method: Auto iterate models from dropdown ===
    public void verifyCostUpdateForAllDropdownModels(String projectName) {
        goToDashboard();
        expandCostingView();
 
        List<String> models = page.locator(costingModelDropdown + " option").allInnerTexts().stream()
                .map(String::trim)
                .filter(opt -> !opt.equalsIgnoreCase("All Models"))
                .collect(Collectors.toList());
 
        Assert.assertFalse(models.isEmpty(), "❌ No models found in dropdown.");
 
        verifyCostUpdateForModels(models, projectName);
    }
 
    
    // === Existing Logic ===
    public void verifyCostUpdateForModels(List<String> models, String projectName) {
//        goToDashboard();
//        expandCostingView();
 
        for (String model : models) {
            System.out.println("\n===== 🚀 Verifying Cost for Model: " + model + " =====");
 
            selectCostingModelFilter(model);
            double oldUsage = getModelUsageFromCosting(model);
            System.out.printf("📊 Old Usage for '%s': $%.5f\n", model, oldUsage);
 
            String question = generateQuestion(); //*************************************************************************************************
            askChatQuestion(projectName, model, question);
 
            double logCost = getCostFromLogs(question);
            System.out.printf("🧾 Log Cost from logs: $%.5f\n", logCost);
 
            goToDashboard();
            expandCostingView();
            refreshCostingPage();
 
            selectCostingModelFilter(model);
            double newUsage = getModelUsageFromCosting(model);
            double expected = roundTo5Decimals(oldUsage + logCost);
            double actual = roundTo5Decimals(newUsage);
 
            System.out.println("Expected Usage (Old + Log): $" + expected);
            System.out.println("Actual New Usage (from table): $" + actual);
 
            Assert.assertEquals(actual, expected, "❌ Usage mismatch! Expected: $" + expected + ", Found: $" + actual);
            System.out.println("Verified successfully for: " + model);
        }
    }
 
    // === Utility Methods ===
 
    private void goToDashboard() {
        page.click(dashboardIcon);
        page.waitForTimeout(1500);
    }
 
    private void expandCostingView() {
        page.click(costingExpandBtn);
        page.waitForTimeout(1500);
    }
 
    private void refreshCostingPage() {
        page.click(costingRefresh);
        page.waitForTimeout(2000);
    }
 
    private void selectCostingModelFilter(String model) {
        Locator dropdown = page.locator(costingModelDropdown);
        dropdown.selectOption(new SelectOption().setLabel(model));
        page.waitForTimeout(2000);
    }
 
    private double getModelUsageFromCosting(String model) {
        List<Locator> rows = page.locator(costingTableBody).all();
        for (Locator row : rows) {
            String name = row.locator(costingTableCell).nth(0).textContent().trim();
            if (name.equalsIgnoreCase(model)) {
                String usageText = row.locator(costingTableCell).nth(2).textContent().replace("$", "").trim();
                return Double.parseDouble(usageText);
            }
        }
        throw new RuntimeException("❌ Model not found in costing table: " + model);
    }
 
//    private void askChatQuestion(String project, String model, String question) {
//        System.out.println("Asking: " + question);
// 
//        page.click(chatIcon);
//        page.waitForSelector(projectRadio);
//        page.click(projectRadio);
//        page.selectOption(projectDropdown, project);
//        page.selectOption(modelDropdown, model);
// 
//        page.fill(messageInput, question);
// 
//        Response response = page.waitForResponse(
//                r -> r.url().contains("/api/append_message") && r.status() == 200,
//                () -> page.click(sendButton)
//        );
// 
//        page.waitForTimeout(80000); // wait for response
// 
//        String reply = page.locator(chatReply).last().textContent().trim();
//        System.out.println("Reply: " + reply);
// 
//        Assert.assertFalse(reply.isEmpty(), "❌ Empty reply from chat");
//        
//    }
 
    
    private void askChatQuestion(String project, String model, String question) {
        System.out.println("Asking: " + question);

        page.click(chatIcon);
        page.waitForSelector(projectRadio);
        page.click(projectRadio);
        page.selectOption(projectDropdown, project);
        page.selectOption(modelDropdown, model);
        page.fill(messageInput, question);

        // Send the message and wait for response
        Response response = page.waitForResponse(
            r -> r.url().contains("/api/append_message") && r.status() == 200,
            () -> page.click(sendButton)
        );

        // Check for alert presence (without exception if not found)
        boolean alertVisible = false;
        try {
            page.waitForSelector("//div[@role='dialog']", new Page.WaitForSelectorOptions().setTimeout(3000));
            alertVisible = page.isVisible("//div[@id='swal2-html-container']");
        } catch (Exception e) {
            // Alert not shown within timeout — do nothing
        }

        if (alertVisible) {
            System.out.println("⚠️ Alert detected after sending: changing the model");
            page.click(btn_ok);
            return;
        }

        // Get the last reply from the chat
        String reply = page.locator(chatReply).last().textContent().trim();
        System.out.println("Reply: " + reply);

        Assert.assertFalse(reply.isEmpty(), "❌ Empty reply from chat");
    }


    
    
    private double getCostFromLogs(String question) {
        goToDashboard();
        page.click(logsExpandBtn);
        page.waitForTimeout(5000);
 
        page.fill(logsSearchInput, question);
        page.waitForTimeout(5000);
 
        List<Locator> rows = page.locator(logsTableBody).all();
        for (Locator row : rows) {
            String prompt = row.locator(logsTableCell).nth(2).textContent().trim();//*************************************************
            if (prompt.equalsIgnoreCase(question)) {
                String costText = row.locator(logsTableCell).nth(8).textContent().replace("$", "").trim(); //*************************************************
                return Double.parseDouble(costText);
            }
        }
 
        throw new RuntimeException("❌ Cost not found in logs for question: " + question);
    }
 
    private double roundTo5Decimals(double value) {
        return Math.round(value * 100000.0) / 100000.0;
    }
}




