/*
 * Class: CMSC203 
 * Instructor:Professor Grinberg
 * Description: Class implements Utility and IO class methods for 
 * gathering data from file and outputting summary report.
 * Due: 07/20/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Liam Ghershony
*/


import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class SalesDriver {

	public static void main(String[] args) {
		
		Scanner keyboard = new Scanner(System.in);
        System.out.println("----Store Sales Data Driver----");
        System.out.print("Enter the input data file name (for example - salesdata.txt) ");
        
        String fileInput = keyboard.nextLine().trim();
        File salesFile = new File(fileInput);
        System.out.println("Reading data file...");
        
        if(!salesFile.exists()) {
        	System.out.println("Error locating " + fileInput + " please make sure file is placed in the correct directory.");
        	keyboard.close();
        	return;
        }
        
        try {
        	
        	// Implementing IO and utility methods
        	
        	double[][] data = SalesFileIO.readSalesData(salesFile);
        	
        	System.out.print("Enter the output data file name to write to (for example - salesreport.txt) ");
            String fileOutput = keyboard.nextLine().trim();
            System.out.println("Writing report to file...");
            SalesFileIO.writeSummary(fileOutput, data);
            System.out.println("\nSummary successfully written to: " + fileOutput);
        } 
        catch(FileNotFoundException e){
        	System.out.println("Error processing file: " + e.getMessage());
        }
        catch(NumberFormatException e) {
        	System.out.println("Bad number format in sales data file. Please make sure the file contains only numbers.");
        }
        finally {
        	
        	keyboard.close();
        	
        }


	}

}
