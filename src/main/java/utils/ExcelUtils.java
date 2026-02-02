package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;

public class ExcelUtils {

    static String path = "src/test/resources/testData/TestData.xlsx";

    public static String getCellData(String sheet, int row, int col) {
        try {
            FileInputStream fis = new FileInputStream(path);
            Workbook wb = new XSSFWorkbook(fis);
            String value = wb.getSheet(sheet).getRow(row).getCell(col).toString();

            wb.close();
            fis.close();

            return value;
        } catch (Exception e) {
            return "";
        }
    }

    public static HostAdventureData getHostAdventureData(int rowNum) {
        HostAdventureData data = new HostAdventureData();

        data.category = ExcelUtils.getCellData("HostAdventureData", rowNum, 0);
        data.difficulty = ExcelUtils.getCellData("HostAdventureData", rowNum, 1);
        data.minGroupSize = ExcelUtils.getCellData("HostAdventureData", rowNum, 2);
        data.maxGroupSize = ExcelUtils.getCellData("HostAdventureData", rowNum, 3);
        data.city = ExcelUtils.getCellData("HostAdventureData", rowNum, 4);
        data.title = ExcelUtils.getCellData("HostAdventureData", rowNum, 5);
        data.summary = ExcelUtils.getCellData("HostAdventureData", rowNum, 6);
        data.included = ExcelUtils.getCellData("HostAdventureData", rowNum, 7);
        data.notIncluded = ExcelUtils.getCellData("HostAdventureData", rowNum, 8);
        data.photo = ExcelUtils.getCellData("HostAdventureData", rowNum, 9);
        data.durationValue = ExcelUtils.getCellData("HostAdventureData", rowNum, 10);
        data.durationType = ExcelUtils.getCellData("HostAdventureData", rowNum, 11);
        data.priceValue = ExcelUtils.getCellData("HostAdventureData", rowNum, 12);
        data.currency = ExcelUtils.getCellData("HostAdventureData", rowNum, 13);
        data.priceType = ExcelUtils.getCellData("HostAdventureData", rowNum, 14);
        data.availability = ExcelUtils.getCellData("HostAdventureData", rowNum, 15);
        data.qualification = ExcelUtils.getCellData("HostAdventureData", rowNum, 16);
        data.additionalInfo = ExcelUtils.getCellData("HostAdventureData", rowNum, 17);
        data.cancellation = ExcelUtils.getCellData("HostAdventureData", rowNum, 18);
        data.meetupLocation = ExcelUtils.getCellData("HostAdventureData", rowNum, 19);
        data.itinerary = ExcelUtils.getCellData("HostAdventureData", rowNum, 20);

        return data;
    }

    public static void writeResult(String testName, String status) {

        String sheetName = "TestResults";

        try {
            FileInputStream fis = new FileInputStream(path);
            Workbook wb = new XSSFWorkbook(fis);
            Sheet sheet = wb.getSheet(sheetName);

            int lastRow = sheet.getLastRowNum();
            boolean isWritten = false;

            for (int i = 1; i <= lastRow; i++) {
                Row row = sheet.getRow(i);

                if (row != null && row.getCell(0) != null) {
                    String existingTest = row.getCell(0).getStringCellValue();

                    if (existingTest.equalsIgnoreCase(testName)) {
                        row.createCell(1).setCellValue(status);
                        isWritten = true;
                        break;
                    }
                }
            }

            if (!isWritten) {
                Row newRow = sheet.createRow(lastRow + 1);
                newRow.createCell(0).setCellValue(testName);
                newRow.createCell(1).setCellValue(status);
            }

            fis.close();

            FileOutputStream fos = new FileOutputStream(path);
            wb.write(fos);

            wb.close();
            fos.close();
        } catch (Exception e) {
            LoggerUtils.error(e.toString());
        }
    }
}
