package pages;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.InputStream;
import java.net.URL;

public class PdfPage {

    private WebDriver driver;
    private String pdfUrl = "https://www.att.com/idpassets/images/support/wireless/Device-Protection-Consumer-NY-Only.pdf";

    public PdfPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPdfPage() {
        driver.get(pdfUrl);
    }

    public String readPageText(int pageNumber) throws Exception {
        URL url = new URL(pdfUrl);
        InputStream input = url.openStream();
        PDDocument document = PDDocument.load(input);

        PDFTextStripper stripper = new PDFTextStripper();
        stripper.setStartPage(pageNumber);
        stripper.setEndPage(pageNumber);

        String text = stripper.getText(document);

        document.close();
        input.close();

        return text;
    }
}
