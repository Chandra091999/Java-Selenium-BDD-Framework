
package utils;

import java.io.InputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {

    public static Object[][] getTestData(
            String filePath, String sheetName) {

        try (InputStream input = ExcelUtils.class
                .getResourceAsStream(filePath)) {

            if (input == null) {
                throw new IllegalArgumentException(
                        "Excel file not found: " + filePath);
            }

            try (Workbook workbook = WorkbookFactory.create(input)) {

                Sheet sheet = workbook.getSheet(sheetName);

                if (sheet == null) {
                    throw new IllegalArgumentException(
                            "Sheet not found: " + sheetName);
                }

                Row header = sheet.getRow(0);

                if (header == null) {
                    throw new IllegalStateException(
                            "Excel header is missing");
                }

                int rowCount = sheet.getLastRowNum();
                int columnCount = header.getLastCellNum();

                Object[][] data = new Object[rowCount][columnCount];

                DataFormatter formatter = new DataFormatter();

                for (int i = 1; i <= rowCount; i++) {

                    Row row = sheet.getRow(i);

                    for (int j = 0; j < columnCount; j++) {

                        Cell cell = row == null ? null : row.getCell(j);

                        data[i - 1][j] = cell == null
                                ? ""
                                : formatter.formatCellValue(cell);
                    }
                }

                return data;
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to read Excel file: " + filePath, e);
        }
    }
}
