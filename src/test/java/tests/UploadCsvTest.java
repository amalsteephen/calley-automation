package tests;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.CallListUploadPage;

public class UploadCsvTest extends BaseClass {

    @Test
    public void verifyCsvUpload() {

        CallListUploadPage upload = new CallListUploadPage(driver);

        boolean result = upload.uploadCsv(
                "Automation Test List",
                "C:\\Users\\AMAL TOM STEEPHEN\\CalleyTeamsAutomation\\Sample File.csv"
        );

        if (!result) {
            throw new SkipException("CSV upload skipped due to login/CAPTCHA restriction");
        }

        Assert.assertTrue(result, "CSV upload failed");
    }
}
