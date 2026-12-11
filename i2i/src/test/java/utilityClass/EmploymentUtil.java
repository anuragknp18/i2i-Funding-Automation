
package utilityClass;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;

public class EmploymentUtil {

    private static final Path FILE_PATH = Paths.get(
        "src", "test", "resources", "EmploymentDetails.xlsx"
    );

    // Fetch first PENDING record
    public static Map<String, String> getNextRecord() throws IOException {

        Map<String, String> data = new HashMap<>();
        DataFormatter formatter = new DataFormatter();

        try (FileInputStream fis =
                 new FileInputStream(FILE_PATH.toFile());
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0);

            Map<String, Integer> columns = new HashMap<>();

            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                String header = formatter.formatCellValue(
                    headerRow.getCell(i)
                ).trim();

                columns.put(header.toLowerCase(), i);
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String status = formatter.formatCellValue(
                    row.getCell(columns.get("status"))
                ).trim();

                if (status.isEmpty() ||
                    status.equalsIgnoreCase("PENDING")) {

                    data.put("BusinessName", getCellValue(row, columns, "businessname", formatter));
                    data.put("Website", getCellValue(row, columns, "website", formatter));
                    data.put("TAN", getCellValue(row, columns, "tan", formatter));
                    data.put("Email", getCellValue(row, columns, "email", formatter));
                    data.put("PAN", getCellValue(row, columns, "pan", formatter));
                    data.put("Address", getCellValue(row, columns, "address", formatter));
                    data.put("Pincode", getCellValue(row, columns, "pincode", formatter));
                    data.put("STDCode", getCellValue(row, columns, "stdcode", formatter));
                    data.put("PhoneNo", getCellValue(row, columns, "phoneno", formatter));

                    // Excel row number (1-based)
                    data.put("ExcelRow", String.valueOf(i + 1));

                    return data;
                }
            }
        }

        throw new IllegalStateException("No PENDING records found!");
    }

    private static String getCellValue(
            Row row,
            Map<String, Integer> columns,
            String columnName,
            DataFormatter formatter) {

        Integer index = columns.get(columnName);

        if (index == null || row.getCell(index) == null) {
            return "";
        }

        return formatter.formatCellValue(row.getCell(index)).trim();
    }

    // Update status after successful submission
    public static void updateStatus(
            int excelRowNumber, String status) throws IOException {

        try (FileInputStream fis =
                 new FileInputStream(FILE_PATH.toFile());
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0);

            DataFormatter formatter = new DataFormatter();
            int statusColumn = -1;

            for (int i = 0; i < headerRow.getLastCellNum(); i++) {

                String header = formatter.formatCellValue(
                    headerRow.getCell(i)
                ).trim();

                if (header.equalsIgnoreCase("Status")) {
                    statusColumn = i;
                    break;
                }
            }

            if (statusColumn == -1) {
                throw new IllegalStateException("Status column not found!");
            }

            Row row = sheet.getRow(excelRowNumber - 1);

            if (row == null) {
                throw new IllegalArgumentException("Invalid Excel row!");
            }

            Cell cell = row.getCell(statusColumn);

            if (cell == null) {
                cell = row.createCell(statusColumn);
            }

            cell.setCellValue(status);

            try (FileOutputStream fos =
                     new FileOutputStream(FILE_PATH.toFile())) {

                workbook.write(fos);
            }
        }
    }
}
