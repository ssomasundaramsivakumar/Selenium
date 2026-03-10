package org.cmpny.Utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;


public class ReadExcel {
    public static String[][] getExcelData(String fileName) {

        //String fileLocation = "./data/TC001.xlsx";
        XSSFWorkbook wbook = null;
        try {
            wbook = new XSSFWorkbook("./data/"+fileName+".xlsx");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        XSSFSheet sheet = wbook.getSheetAt(0);
        int lrow= sheet.getLastRowNum();
        int lro1= sheet.getPhysicalNumberOfRows();
        System.out.println("w/o header" + lrow);
        System.out.println("with header" + lro1);

        short lcol=sheet.getRow(0).getLastCellNum();
        System.out.println("column: " +lcol);
        String[][] data = new String[lrow][lcol];
        for(int i=1; i<lro1; i++) {
            XSSFRow row = sheet.getRow(i);

            for (int j = 0; j < lcol; j++) {
                XSSFCell cell = row.getCell(j);
                DataFormatter dft = new DataFormatter();
                String value=dft.formatCellValue(cell);
                //String value = cell.getStringCellValue();
                //System.out.println(value);
                data[i-1][j] = value;

            }
        }
        try {
            wbook.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return data;
    }

}
