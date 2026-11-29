package utilities;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVUtility {
	
	private String filePath;

    public CSVUtility(String filePath) {
        this.filePath = filePath;
    }

    public String getCellData(int rowNum, int colNum)
            throws IOException {

        BufferedReader br =new BufferedReader(new FileReader(filePath));

        String line;
        int currentRow = 0;

        while ((line = br.readLine()) != null) {

            String[] values = line.split(",");

            if (currentRow == rowNum) {

                br.close();

                if (colNum < values.length)
                    return values[colNum];

                return "";
            }

            currentRow++;
        }

        br.close();

        return "";
    }

    public int getRowCount() throws IOException {

        BufferedReader br =
                new BufferedReader(
                        new FileReader(filePath));

        int count = 0;

        while (br.readLine() != null) {
            count++;
        }

        br.close();
        return count;
    }

}
