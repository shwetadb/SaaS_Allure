package saas.pages;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;
import saas.base.BaseTest;
import org.testng.Assert;
 
import java.awt.Desktop;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;



public class ModelCostingPage extends BaseTest {

	private Page cModel;
	 
    // Locators
//	private String userIcon = "div:nth-child(2) > .Sidebar_iconContainer__d0U8b > div > img";
	private String expandViewButton = "//div[@class='Costing_rightContainer__Tlj7D']//img[@alt='Up Arrow']";
//	private String searchInput = "//input[@class='Costing_search_bar__AjFlx form-control']";
	private String searchInput = "//input[@placeholder='Search']";
	private String noRecordsMessage = "//div[contains(text(),'There are no records to display')]";
	private String dateFromPicker = "//div[@class='Costing_headingContainer__v3c6k']//div[1]//div[1]//input[1]";
	private String dateToPicker = "//input[contains(@class,'Costing_dateInput__gS85D react-datepicker-ignore-onclickoutside')]";
	private String applyButton = "//button[normalize-space()='Apply']";
	private String filterByModelDropdown = "select[class*='Costing_selectName']";
	private String downloadInvoiceIcons = "//img[@title='Download Invoice']";
	private String downloadIcon = "//img[@alt='Download Icon']";
	private String tableHeaderCells = "div.rdt_TableHeadRow div.rdt_TableCol";
	private String tableBodyRows = "div.rdt_TableBody > div.rdt_TableRow";
	private String tableCell = "div.rdt_TableCell";
	private String refreshButton = "//div[@class='Costing_rightContainer__Tlj7D']//img[@title='Refresh']";
// mine
	 private String dashboard = "//div[@class='Sidebar_navLinks__wuuTP Sidebar_navLinksmob__Bw7fU']//div[2]//div[1]//div[1]//img[1]";
	 private String Expand = "(//img[@alt='Up Arrow'])[4]";

    
    
    
    public ModelCostingPage(Page cModel) {
        this.cModel = cModel;
    }
    
    
    
//    public String getUserIcon() {
//        return userIcon;
//    }
    
    
    public void refreshView() {
    	cModel.click(refreshButton);
    	cModel.waitForLoadState(LoadState.NETWORKIDLE);
		cModel.waitForTimeout(2000); // Wait for the view to refresh
	}
 
    
    void expandView() {
        cModel.click(expandViewButton);
        cModel.waitForTimeout(2000); 
        cModel.waitForLoadState(LoadState.NETWORKIDLE);
    }
 
    
//    public void searchAndValidateModel(String term) {
//    	cModel.click(userIcon);
//        expandView();
//        cModel.waitForTimeout(5000);
//        cModel.fill(searchInput, term);
//
//        boolean matchFound = cModel.locator(tableBodyRows).all().stream()
//                .anyMatch(row -> row.innerText().toLowerCase().contains(term.toLowerCase()));
//        fetchTableData();
//         Assert.assertTrue(matchFound, "Search term not found in the table: " + term);
//    }
 
    public void searchAndValidateModel(String term) throws InterruptedException {
    	cModel.click(dashboard);
        cModel.click(Expand);
        Thread.sleep(5000);
        cModel.fill(searchInput, term);

        boolean matchFound = cModel.locator(tableBodyRows).all().stream()
                .anyMatch(row -> row.innerText().toLowerCase().contains(term.toLowerCase()));
        fetchTableData();
         Assert.assertTrue(matchFound, "Search term not found in the table: " + term);
    }
    
    
    public void searchAndValidateNoRecords(String term) throws InterruptedException {
    	cModel.click(dashboard);
        cModel.click(Expand);
        Thread.sleep(5000);
        cModel.fill(searchInput, term);
        cModel.waitForTimeout(5000);
        Assert.assertTrue(cModel.isVisible(noRecordsMessage), "Expected 'No Records' message is not visible.");
        System.out.println(cModel.textContent(noRecordsMessage));
    }
 
    
    public void applyDateFilterAndValidate(String from, String to) throws InterruptedException {
    	cModel.click(dashboard);
        Thread.sleep(5000);

        cModel.click(Expand);
        Thread.sleep(5000);
 
        cModel.fill(dateFromPicker, from);
        cModel.keyboard().press("Tab"); // Move to the next input
        cModel.fill(dateToPicker, to);
        cModel.click(applyButton);
        cModel.waitForTimeout(5000);
 
        if (cModel.isVisible(noRecordsMessage)) {
            System.out.println("ℹ️ No records found after applying date filter: " + from + " to " + to);
            System.out.println(cModel.textContent(noRecordsMessage));
        } else {
            System.out.println("✅ Records found for the applied date range: " + from + " to " + to);
            fetchTableData();
        }
    }
 
 
    public void applyRandomModelFilterAndValidate() throws InterruptedException {
    	cModel.click(dashboard);
        cModel.click(Expand);
        Thread.sleep(5000);
 
        var options = cModel.locator(filterByModelDropdown + " option").allInnerTexts();
        Assert.assertTrue(options.size() > 1, "No model options to filter.");
 
        int randomIndex = ThreadLocalRandom.current().nextInt(1, options.size()); // skip index 0
        String selected = options.get(randomIndex).trim();
 
        cModel.selectOption(filterByModelDropdown, new SelectOption().setLabel(selected));
        cModel.waitForTimeout(3000);
 
        fetchTableData();
 
        boolean match = cModel.locator(tableBodyRows).all().stream()
            .anyMatch(row -> row.innerText().toLowerCase().contains(selected.toLowerCase()));
 
        Assert.assertTrue(match, "Filtered model not found: " + selected);
    }
 
 
    public void downloadRandomInvoice() throws InterruptedException {
    	cModel.click(dashboard);
        cModel.click(Expand);
        Thread.sleep(5000);
 
        var icons = cModel.locator(downloadInvoiceIcons).all();
        Assert.assertFalse(icons.isEmpty(), "❌ No invoice icons found.");
 
        // Pick random icon and generate unique XPath for that row
        int index = ThreadLocalRandom.current().nextInt(icons.size());
        Locator icon = icons.get(index);
        String xpath = icon.evaluate("el => el.getAttribute('xpath')") == null
            ? "(" + downloadInvoiceIcons + ")[" + (index + 1) + "]"
            : icon.getAttribute("xpath");
 
        handleDownload(xpath, "model", "invoice");
    }
    
    
    public void downloadLogs() throws InterruptedException {
    	cModel.click(dashboard);
        cModel.click(Expand);
        Thread.sleep(5000);
        handleDownload(downloadIcon, "models_costing", "logs");
    }
 
    
    private void handleDownload(String buttonLocator, String expectedKeyword, String label) {
        try {
            Download download = cModel.waitForDownload(() -> cModel.click(buttonLocator));
            String fileName = download.suggestedFilename();
 
            Assert.assertTrue(fileName.toLowerCase().contains(expectedKeyword.toLowerCase()),
                    label + " file name does not contain expected keyword. Found: " + fileName);
 
            Path path = Paths.get("C:/Users/SSTINDIA/Downloads/" + fileName);
            download.saveAs(path);
 
            Assert.assertTrue(Files.exists(path), label + " file does not exist.");
            Assert.assertTrue(Files.size(path) > 0, label + " file is empty.");
 
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(path.toFile());
            }
        } catch (Exception e) {
            Assert.fail(label + " download failed: " + e.getMessage());
        }
    }
 
    
    private void fetchTableData() {
        if (cModel.isVisible(noRecordsMessage)) {
            System.out.println(cModel.textContent(noRecordsMessage));
            return;
        }
 
        List<String> headers = cModel.locator(tableHeaderCells).allInnerTexts();
        List<Locator> rows = cModel.locator(tableBodyRows).all();
 
        System.out.println("\nFetched Table Data:");
        headers.forEach(header -> System.out.printf("| %-20s", header.replace("\n", " ")));
        System.out.println("|");
 
        for (Locator row : rows) {
            List<String> cells = row.locator(tableCell).allInnerTexts();
            cells.forEach(cell -> System.out.printf("| %-20s", cell));
            System.out.println("|");
        }
        System.out.println("Total records: " + rows.size());
    }
    
    
//    public void refreshAndSearchModel(String modelName, boolean alreadyOnDashboard) {
//        if (!alreadyOnDashboard) {
//            cModel.click(userIcon);
//        }
//        expandView();
//        refreshView();
//        cModel.waitForTimeout(3000);
//        searchAndValidateModel(modelName);
//    }
 
    
    public double getModelUsage(String modelName) {
        var rows = cModel.locator("div.rdt_TableBody > div.rdt_TableRow");
        int count = rows.count();
 
        for (int i = 0; i < count; i++) {
            Locator row = rows.nth(i);
            String name = row.locator("div.rdt_TableCell").first().textContent().trim();
 
            if (name.equalsIgnoreCase(modelName)) {
                String usageText = row.locator("div.rdt_TableCell").nth(2).textContent().replace("$", "").trim();
                return Double.parseDouble(usageText);
            }
        }
 
        throw new RuntimeException("❌ Usage not found for model: " + modelName);
    }
 
 
}
