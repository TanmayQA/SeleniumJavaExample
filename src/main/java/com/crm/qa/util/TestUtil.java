package com.crm.qa.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import static com.crm.qa.base.Testbase.driver;

public class TestUtil {

    public static long  Page_Load_TimeOut= 20;
    public static long  Implicit_Wait= 10;

    public static void takeScreenshotAtEndOfTest() {
    }


    public void switchToFrame()
    {
        driver.switchTo().frame("mainpanel");
    }
    private static final String FILE_PATH = "/Users/tanmay.sharma/IdeaProjects/Selenium_E2E_Framework/src/main/java/com/crm/qa/testdata/Free_Crm_Test_data.xlsx";
    private static final String SHEET_NAME = "Contacts";

    public static Object[][] getTestData() {
        Object[][] data = null;

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(SHEET_NAME);
            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getLastCellNum();

            data = new Object[rowCount - 1][colCount];

            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    data[i - 1][j] = getCellValue(cell);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }

    private static Object getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC:
                return DateUtil.isCellDateFormatted(cell)
                        ? cell.getDateCellValue()
                        : cell.getNumericCellValue();
            case BOOLEAN: return cell.getBooleanCellValue();
            case FORMULA: return cell.getCellFormula();
            case BLANK: return "";
            default: return "";
        }
    }
}
