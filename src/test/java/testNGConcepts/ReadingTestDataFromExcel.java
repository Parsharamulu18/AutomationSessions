package testNGConcepts;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadingTestDataFromExcel {
	@Test
	public void readingData() throws IOException
	{
		File f=new File("C://Eclipse_Automation//SeleniumLearning//testdatasheet.xlsx");
		FileInputStream fis=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sheet=wb.getSheet("testdata");
		int rowcount=sheet.getPhysicalNumberOfRows();
		int coloumncount=sheet.getRow(0).getPhysicalNumberOfCells();
		System.out.println("no of rows" +rowcount);
		System.out.println("no of coloumns:" +coloumncount);
		
		Object[][] obj=new Object[rowcount-1][coloumncount];
		for(int i=1; i<rowcount; i++)
		{
			for(int j=0; j<coloumncount; j++)
			{
				obj[i-1][j]=sheet.getRow(i).getCell(j);
				System.out.print(obj[i-1][j]);
			}
			System.out.println();
		}
	}

}
