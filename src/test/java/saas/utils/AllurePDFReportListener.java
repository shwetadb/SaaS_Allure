//package saas.utils;
//
//import java.io.File;
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//
//import com.itextpdf.kernel.pdf.PdfDocument;
//import com.itextpdf.kernel.pdf.PdfWriter;
//import com.itextpdf.layout.Document;
//import com.itextpdf.layout.element.Paragraph;
//import com.itextpdf.layout.element.ListItem;
//
//
//
//public class AllurePDFReportListener implements ITestListener {
//
////	@Override
////	public void onFinish(ITestContext context) {
////	    String pdfPath = "target/Allure/AllureTestReport.pdf";
////	    File pdfFile = new File(pdfPath);
////	    pdfFile.getParentFile().mkdirs(); // ensure directories exist
////
////	    try (PdfWriter writer = new PdfWriter(pdfPath);
////	         PdfDocument pdfDoc = new PdfDocument(writer);
////	         Document document = new Document(pdfDoc)) {
////
////	        document.add(new Paragraph("📄 Allure PDF Test Report")
////	                .setFontSize(18));
////	        document.add(new Paragraph("Suite: " + context.getName()));
////
////	        for (ITestResult result : context.getPassedTests().getAllResults()) {
////	            writeTestResult(document, result, "✅ PASSED");
////	        }
////	        for (ITestResult result : context.getFailedTests().getAllResults()) {
////	            writeTestResult(document, result, "❌ FAILED");
////	        }
////	        for (ITestResult result : context.getSkippedTests().getAllResults()) {
////	            writeTestResult(document, result, "⚠ SKIPPED");
////	        }
////
////	        document.add(new Paragraph("\nReport generated at: " + java.time.LocalDateTime.now()));
////
////	    } catch (Exception e) {
////	        e.printStackTrace();
////	    }
////
////	    System.out.println("📌 Allure PDF report generated at: " + pdfPath);
////	}
//	@Override
//	public void onFinish(ITestContext context) {
//	    LocalDateTime now = LocalDateTime.now();
//	    String timestamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
//
//	    String pdfDir = "target/Allure";
//	    new File(pdfDir).mkdirs(); // ensure directory exists
//
//	    String pdfPath = pdfDir + "/AllureReport_" + timestamp + ".pdf";
//
//	    try (PdfWriter writer = new PdfWriter(pdfPath);
//	         PdfDocument pdfDoc = new PdfDocument(writer);
//	         Document document = new Document(pdfDoc)) {
//
//	        document.add(new Paragraph("📄 Allure PDF Test Report")
//	                .setFontSize(18));
//	        document.add(new Paragraph("Suite: " + context.getName()));
//	        document.add(new Paragraph(" ")); // spacing
//
//	        for (ITestResult result : context.getPassedTests().getAllResults()) {
//	            writeTestResult(document, result, "✅ PASSED");
//	        }
//	        for (ITestResult result : context.getFailedTests().getAllResults()) {
//	            writeTestResult(document, result, "❌ FAILED");
//	        }
//	        for (ITestResult result : context.getSkippedTests().getAllResults()) {
//	            writeTestResult(document, result, "⚠ SKIPPED");
//	        }
//
//	        document.add(new Paragraph("\nReport generated at: " + now));
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//
//	    System.out.println("📌 Allure PDF report generated at: " + pdfPath);
//	}
//
////	private void writeTestResult(Document document, ITestResult result, String status) {
////	    document.add(new Paragraph(status + " - " + result.getMethod().getMethodName())
////	            .setFontSize(12));
////	    if (result.getThrowable() != null) {
////	        document.add(new Paragraph("   ❗ Error: " + result.getThrowable().getMessage())
////	                .setFontSize(10));
////	    }
////	}
//
//	
//    private void writeTestResult(Document document, ITestResult result, String status) throws IOException {
//        document.add(new Paragraph("\nTest: " + result.getMethod().getMethodName() + " - " + status));
//
//        // Steps collected from your BaseTest.logStep()
//        Object stepsObj = result.getAttribute("steps");
//        if (stepsObj instanceof java.util.List<?>) {
//            java.util.List<String> steps = (java.util.List<String>) stepsObj;
//            com.itextpdf.layout.element.List stepList = new com.itextpdf.layout.element.List();
//            for (String step : steps) {
//                stepList.add(new ListItem(step));
//            }
//            document.add(stepList);
//        }
//
//
//
//        // Attach screenshot if present
//        String screenshotPath = "target/" + result.getMethod().getMethodName() + ".png";
//        File screenshotFile = new File(screenshotPath);
//        if (screenshotFile.exists()) {
//            document.add(new Paragraph("📸 Screenshot saved at: " + screenshotPath));
//        }
//    }
//
//}


package saas.utils;


import com.itextpdf.layout.element.Text;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.LineSeparator;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.kernel.pdf.canvas.draw.SolidLine;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AllurePDFReportListener implements ITestListener {

    @Override
    public void onFinish(ITestContext context) {
        LocalDateTime now = LocalDateTime.now();
        String timestamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String pdfDir = "target/Allure";
        new File(pdfDir).mkdirs();
        String pdfPath = pdfDir + "/AllureReport_" + timestamp + ".pdf";

        try (PdfWriter writer = new PdfWriter(pdfPath);
             PdfDocument pdfDoc = new PdfDocument(writer);
             Document document = new Document(pdfDoc)) {

            PdfFont regularFont = PdfFontFactory.createFont();
            PdfFont boldFont = PdfFontFactory.createFont(com.itextpdf.io.font.constants.StandardFonts.HELVETICA_BOLD);

            document.add(new Paragraph("📄 Allure PDF Test Report").setFont(boldFont).setFontSize(18));
            document.add(new Paragraph("Suite: " + context.getName()).setFont(regularFont));
            document.add(new Paragraph(" "));

            for (ITestResult result : context.getPassedTests().getAllResults()) {
                writeTestResult(document, result, "✅ PASSED", regularFont, boldFont);
            }
            for (ITestResult result : context.getFailedTests().getAllResults()) {
                writeTestResult(document, result, "❌ FAILED", regularFont, boldFont);
            }
            for (ITestResult result : context.getSkippedTests().getAllResults()) {
                writeTestResult(document, result, "⚠ SKIPPED", regularFont, boldFont);
            }

            document.add(new Paragraph("\nReport generated at: " + now).setFont(regularFont));

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("📌 Allure PDF report generated at: " + pdfPath);
    }

    private void writeTestResult(Document document, ITestResult result, String status, PdfFont regularFont, PdfFont boldFont) {
        // horizontal line + two blank lines
        addLine(document, "", regularFont, boldFont);
        addLine(document, "", regularFont, boldFont);
        document.add(new LineSeparator(new SolidLine()));

        // Test title
        addLine(document, "Test: " + result.getMethod().getMethodName() + " - " + status, regularFont, boldFont);

        // Steps
        List<String> steps = (List<String>) result.getAttribute("steps");
        if (steps != null) {
            for (String step : steps) {
                addStepWithBoldWord(document, step, regularFont, boldFont);
            }
        }

        // Screenshot
        String screenshotPath = "target/" + result.getMethod().getMethodName() + ".png";
        File screenshotFile = new File(screenshotPath);
        if (screenshotFile.exists()) {
            addLine(document, "📸 Screenshot saved at: " + screenshotPath, regularFont, boldFont);
        }
    }

    // Highlight first keyword in the line in bold
    private void addStepWithBoldWord(Document document, String step, PdfFont regularFont, PdfFont boldFont) {
        Paragraph paragraph = new Paragraph();

        // Words to bold
        String[] boldKeywords = {"MODEL:", "STEP:", "Question:", "Log details:", "Response: "};

        boolean matched = false;
        for (String keyword : boldKeywords) {
            if (step.startsWith(keyword)) {
                // Bold the keyword only
                Text boldText = new Text(keyword).setFont(boldFont);
                paragraph.add(boldText);

                // Add remaining text in normal font
                String remaining = step.substring(keyword.length());
                paragraph.add(new Text(remaining).setFont(regularFont));
                matched = true;
                break;
            }
        }

        if (!matched) {
            paragraph.add(new Text(step).setFont(regularFont));
        }

        try {
            document.add(paragraph);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addLine(Document document, String text, PdfFont regularFont, PdfFont boldFont) {
        Paragraph p = new Paragraph(text).setFont(regularFont);
        try {
            document.add(p);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
