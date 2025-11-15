package com.hybrid.pages;

import com.hybrid.constant.DateFormatConstant;
import com.hybrid.model.testautomationpractice.CpuInformationDto;
import com.hybrid.reports.ReportLogger;
import com.hybrid.utils.TestDateUtil;
import com.hybrid.utils.WebDriverUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import static com.hybrid.constant.GeneralConstant.FLAG_TRUE;

public class TestAutomationPracticePage {

    private WebDriverUtil webDriverUtil;

    public TestAutomationPracticePage(WebDriver driver, int webDriverWaitInSec) {
        webDriverUtil = new WebDriverUtil(driver, webDriverWaitInSec);
    }

    private By txtPageHeader = By.xpath("//h1[contains(normalize-space(text()),'Automation Testing Practice')]");
    private By inputStartDate = By.xpath("//label[contains(text(),'Select a Date Range')]/following-sibling::div/input[@placeholder='Start Date']");
    private By inputEndDate = By.xpath("//label[contains(text(),'Select a Date Range')]/following-sibling::div/input[@placeholder='End Date']");
    private By btnSumit = By.xpath("//label[contains(text(),'Select a Date Range')]/following-sibling::div/button[text()='Submit']");
    private By txtDayRange = By.xpath("//div[contains(text(),'You selected a range of')]");
    private By txtDynamicTableHeaders = By.xpath("//h2[text()='Dynamic Web Table']/following-sibling::div/descendant::table/descendant::th");
    private By txtDynamicTableRows = By.xpath("//h2[text()='Dynamic Web Table']/following-sibling::div/descendant::table/descendant::td/parent::tr");

    public void navigateToLandingPage(String url) {
        webDriverUtil.navigateToUrl(url);
        webDriverUtil.waitForElementVisibility(txtPageHeader);
        ReportLogger.verify("Navigate to Test Automation Practice Page", FLAG_TRUE, !webDriverUtil.getElements(txtPageHeader).isEmpty(), FLAG_TRUE);
    }

    public void enterDataAndVerifyDifference(String startDate, String endDate) {
        webDriverUtil.scrollToElement(inputStartDate);
        webDriverUtil.clearByKey(inputStartDate);
        webDriverUtil.type(inputStartDate, startDate.replace("-", ""));
        webDriverUtil.clearByKey(inputEndDate);
        webDriverUtil.type(inputEndDate, endDate.replace("-", ""));
        webDriverUtil.click(btnSumit);
        webDriverUtil.waitForElementVisibility(txtDayRange);
        long difference = TestDateUtil.differenceInDays(startDate, endDate, DateFormatConstant.DATE_DD_MM_YYYY_DASH);
        ReportLogger.verify("Range in days is visible on screen", FLAG_TRUE, !webDriverUtil.getElements(txtDayRange).isEmpty(), FLAG_TRUE);
        ReportLogger.verify("Difference in Days are Same", FLAG_TRUE, webDriverUtil.getElement(txtDayRange).getText().contains("" + difference));
    }

    public void getCpuInformationDynamicTable() {
        webDriverUtil.waitForElementVisibility(txtDynamicTableHeaders);
        webDriverUtil.scrollToElement(txtDynamicTableHeaders);
        ReportLogger.verify("CPU information available", FLAG_TRUE, !webDriverUtil.getElements(txtDynamicTableHeaders).isEmpty(), FLAG_TRUE);
        List<CpuInformationDto> cpuInformationLi = getCpuInformation();

        if (cpuInformationLi != null && !cpuInformationLi.isEmpty()) {

            StringBuilder html = new StringBuilder();
            html.append("<html>\n<head><title>System Stats</title></head>\n<body>\n");
            html.append("<table border='1' style='border-collapse:collapse;'>\n");
            html.append("<tr>")
                    .append("<th>Name</th>")
                    .append("<th>Disk Speed (Mb/Sec)</th>")
                    .append("<th>Network Speed (Mbps)</th>")
                    .append("<th>Memory (Mb)</th>")
                    .append("<th>CPU (%)</th>")
                    .append("</tr>\n");


            cpuInformationLi.sort((info1, info2) -> {
                return info2.getName().compareTo(info1.getName());
            });

            String value = "";
            for (CpuInformationDto cpuInformationDto : cpuInformationLi) {
                value = value + cpuInformationDto.toString();
            }

            ReportLogger.logInfo("Sorting cpu data by name in descending order", html + value + "</table>\n</body>\n</html>");

            cpuInformationLi.sort((info1, info2) -> Double.compare(info2.getNetworkSpeedInMbps(), (info1.getNetworkSpeedInMbps())));

            value = "";
            for (CpuInformationDto cpuInformationDto : cpuInformationLi) {
                value = value + cpuInformationDto.toString();
            }
            ReportLogger.logInfo("Sorting cpu data by Network Speed in descending order", html.toString() + value + "</table>\n</body>\n</html>");
        }

    }

    private List<CpuInformationDto> getCpuInformation() {

        List<CpuInformationDto> cpuLi = new ArrayList<>(webDriverUtil.getElements(txtDynamicTableRows).size());
        List<String> headerLi = webDriverUtil.getListOfTextOfElements(txtDynamicTableHeaders);

        for (int i = 0; i < headerLi.size(); i++) {
            By txtDynamicTableData = By.xpath("//h2[text()='Dynamic Web Table']/following-sibling::div/descendant::table/descendant::tr/td[" + (i + 1) + "]");
            List<String> informationLi = webDriverUtil.getListOfTextOfElements(txtDynamicTableData);
            cpuLi = setValueForCpuInformation(informationLi, cpuLi, headerLi.get(i), i);
        }


        return cpuLi;
    }

    private List<CpuInformationDto> setValueForCpuInformation(List<String> informationLi, List<CpuInformationDto> cpuInformationLi, String headerName, int seqNum) {
        int count = 0;
        if (seqNum == 0)
            cpuInformationLi = new LinkedList<>();

        while (count < informationLi.size()) {
            CpuInformationDto cpuInformationDto = null;
            if (seqNum == 0)
                cpuInformationDto = new CpuInformationDto();
            else
                cpuInformationDto = cpuInformationLi.get(count);

            if (headerName.toLowerCase().contains("name")) {
                cpuInformationDto.setName(informationLi.get(count));
            } else if (headerName.toLowerCase().contains("disk")) {
                cpuInformationDto.setDiskSpeedMbPerSec(Double.parseDouble(informationLi.get(count).replace("MB/s", "").trim()));
            } else if (headerName.toLowerCase().contains("network")) {
                cpuInformationDto.setNetworkSpeedInMbps(Double.parseDouble(informationLi.get(count).replace("Mbps", "").trim()));
            } else if (headerName.toLowerCase().contains("memory")) {
                cpuInformationDto.setMemoryInMb(Double.parseDouble(informationLi.get(count).replace("MB", "").trim()));
            } else {
                cpuInformationDto.setCpuPercent(Double.parseDouble(informationLi.get(count).replace("%", "").trim()));
            }
            if (seqNum == 0)
                cpuInformationLi.add(cpuInformationDto);
            else
                cpuInformationLi.set(count, cpuInformationDto);
            count++;
        }
        return cpuInformationLi;
    }


}
