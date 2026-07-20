/*
 * Class: CMSC203 
 * Instructor:Professor Grinberg
 * Description: Utility class — handles input output of 2D ragged arrays. Reads text from file, then converts
 * text to an array of doubles. Includes static method to write a summary using utility class methods.
 * of the data to an output file.
 * Due: 07/20/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Liam Ghershony
*/




import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Utility class for reading and writing sales data files.
 */

public class SalesFileIO {
	
	private static final int maxR = 10;
	private static final int maxC = 10;
	
	
	/**
	 * Reads sales data from a file into a 2D ragged array.
	 * 
	 * @param fileName text file of sales data
	 * @return 2D ragged array of parsed doubles
	 * @throws FileNotFoundException if input file is not found
	 */
	
	
	public static double[][] readSalesData(File fileName) throws FileNotFoundException {
	    String[][] tempStringArray = new String[maxR][];
	    int rowNum = 0;
	    boolean exceededMaxRows = false;
	    boolean hasBadFormat = false;
	    Scanner scan = new Scanner(fileName);
	    
	    while (scan.hasNextLine()) {
	        String line = scan.nextLine().trim();
	        if (!line.isEmpty()) {
	            if (rowNum >= maxR) {
	                exceededMaxRows = true;
	                // Keep reading through extra lines without adding them
	                continue; 
	            }
	            tempStringArray[rowNum] = line.split("\\s+");
	            rowNum++;
	        }
	    }
	    scan.close();

	    // Check for empty file and print warning
	    if (rowNum == 0) {
	        System.out.println("Warning. File '" + fileName.getName() + "' is empty or contains no valid data rows.");
	    }
	    
	    // Check for excess rows and print warning
	    if (exceededMaxRows) {
	        System.out.println("Warning. File contains more than " + maxR + " rows. Extra rows were ignored.");
	    }

	    double[][] raggedArray = new double[rowNum][];
	    for (int i = 0; i < raggedArray.length; i++) {
	        raggedArray[i] = new double[tempStringArray[i].length];
	        for (int j = 0; j < raggedArray[i].length; j++) {
	            try {
	                raggedArray[i][j] = Double.parseDouble(tempStringArray[i][j]);
	            } catch (NumberFormatException e) {
	                hasBadFormat = true;
	                raggedArray[i][j] = 0.0; // Default 
	            }
	        }
	    }

	    if (hasBadFormat) {
	        System.out.println("Warning. File contains invalid number formats. Array value for entry is defaulted to 0");
	    }

	    return raggedArray;
	}
	
	/**
	 * Writes summary report of sales data to a file.
	 * 
	 * @param filename for output file 
	 * @param raggedArray 2D ragged array of sales data
	 * @throws FileNotFoundException if the output file cannot be made
	 */
	
	public static void writeSummary(String filename, double[][] raggedArray) throws FileNotFoundException {
		PrintWriter out = new PrintWriter(filename);
	    out.println("Total sales: " + String.format("%.2f", SalesDataUtility.getTotal(raggedArray)));
	    out.println("Average sales: " + String.format("%.2f", SalesDataUtility.getAverage(raggedArray)));
	    out.println("Highest sale: " + String.format("%.2f", SalesDataUtility.getHighestInArray(raggedArray)));
	    out.println("Lowest sale: " + String.format("%.2f", SalesDataUtility.getLowestInArray(raggedArray)));
	    out.println("---------------------------------------");
		
	    out.println("Row totals, highest + lowest:");
	    for(int i = 0; i < raggedArray.length; i++) {
	        out.println("Row " + i + " -> Total: " + String.format("%.2f", SalesDataUtility.getRowTotal(raggedArray, i)) 
	            + " | Highest: " + String.format("%.2f", SalesDataUtility.getHighestInRow(raggedArray, i)) 
	            + " | Lowest: " + String.format("%.2f", SalesDataUtility.getLowestInRow(raggedArray, i)));
	    }
		
	    out.println("---------------------------------------");
		
	    // find the length of the longest row
		out.println("Columns totals:");
		int maxColumns = 0;
		for(int i = 0; i < raggedArray.length; i++) {
			if(raggedArray[i].length > maxColumns) {
				maxColumns = raggedArray[i].length;
			}
		}
		
		for(int j = 0; j < maxColumns; j++) {
			out.println("Column " + j + " total: " + String.format("%.2f", SalesDataUtility.getColumnTotal(raggedArray, j)));
		}
			
		
		
		out.close();
				
	}

}
