package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    private Workbook workbook;
    private Sheet sheet;

    public ExcelReader(String filePath, String sheetName) {

        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);

            // Load sheet safely
            sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                System.out.println("Sheet not found! Using first sheet instead.");
                sheet = workbook.getSheetAt(0);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getCellData(int row, int column) {

        if (sheet == null) {
            return "";
        }

        Row rowData = sheet.getRow(row);
        if (rowData == null) {
            return "";
        }

        Cell cell = rowData.getCell(column);
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue();

            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue());
                }

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                return cell.getCellFormula();

            default:
                return "";
        }
    }
}