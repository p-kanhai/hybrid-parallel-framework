package com.hybrid.test.web.testautomationpractice;

import com.hybrid.base.DriverFactory;
import com.hybrid.model.config.web.WebConfigDto;
import com.hybrid.model.config.web.WebEnvDto;
import com.hybrid.pages.TestAutomationPracticePage;
import com.hybrid.test.base.BaseTest;
import com.hybrid.utils.DataProviderUtil;
import com.hybrid.utils.YamlWebReaderUtil;
import org.testng.annotations.Test;

import java.util.Map;

import static com.hybrid.constant.WebAppConstant.HIGHER;

public class TestDatePickerFunctionsOfTestAutomationPracticeApp extends BaseTest {

    private TestAutomationPracticePage testAutomationPracticePage;
    private WebConfigDto webConfig;

    @Test(priority = 1, groups = {"WebSanity", "WebRegression"})
    public void initializeTestAutomationPracticeApp() {
        webConfig = YamlWebReaderUtil.getWebConfig();
        testAutomationPracticePage = new TestAutomationPracticePage(DriverFactory.getDriver(), HIGHER);

    }

    @Test(priority = 2, groups = {"WebSanity", "WebRegression"}, dataProvider = "webTestData", dataProviderClass = DataProviderUtil.class)
    public void verifyNavigationToLandingPage(Map<Object, Object> data) {
        WebEnvDto webEnvDto = webConfig.getApplications().get("automationPracticeApp").get("prod");
        testAutomationPracticePage.navigateToLandingPage(webEnvDto.getUrl());
    }

    @Test(priority = 3, groups = {"WebSanity", "WebRegression"}, dataProvider = "webTestData", dataProviderClass = DataProviderUtil.class)
    public void verifyDateRangeInsertionInDatePicker(Map<Object, Object> data) {
        String description = (String) data.get("Description");
        String prmStartDate = (String) data.get("prmStartDate");
        String prmEndDate = (String) data.get("prmEndDate");
        testAutomationPracticePage.enterDataAndVerifyDifference(prmStartDate, prmEndDate);
    }
}
