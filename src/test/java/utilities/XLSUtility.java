package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.DataFormatter;

public class XLSUtility {
	
	FileInputStream fis;
    HSSFWorkbook workbook;
    HSSFSheet sheet;
    HSSFRow row;
    HSSFCell cell;

    String filePath;

    public XLSUtility(String filePath) {
        this.filePath = filePath;
    }

    public int getRowCount(String sheetName)
            throws IOException {

        fis = new FileInputStream(filePath);

        workbook = new HSSFWorkbook(fis);

        sheet = workbook.getSheet(sheetName);

        int rows = sheet.getLastRowNum();

        workbook.close();
        fis.close();

        return rows;
    }

    public int getCellCount(String sheetName,
                            int rownum)
            throws IOException {

        fis = new FileInputStream(filePath);

        workbook = new HSSFWorkbook(fis);

        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);

        int cols = row.getLastCellNum();

        workbook.close();
        fis.close();

        return cols;
    }

    public String getCellData(String sheetName,
                              int rownum,
                              int colnum)
            throws IOException {

        fis = new FileInputStream(filePath);

        workbook = new HSSFWorkbook(fis);

        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);

        cell = row.getCell(colnum);

        DataFormatter formatter =
                new DataFormatter();

        String value =
                formatter.formatCellValue(cell);

        workbook.close();
        fis.close();

        return value;
    }

}
