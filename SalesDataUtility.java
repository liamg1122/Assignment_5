/*
 * Class: CMSC203 
 * Instructor:Professor Grinberg
 * Description: Includes static methods meant for handling operations that compute
 * pertinent elements of our 2D array, such as totaling rows and columns, finding the total
 * average, and finding extremes.
 * Due: 07/20/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Liam Ghershony
*/


/**
 * Utility class for processing 2D data arrays.
 */

public class SalesDataUtility {
	
	
	/**
	 * Calculates total of all array values.
	 * 
	 * @param input 2D array of sales data
	 * @return sum of all values in array
	 */
	
	public static double getTotal(double[][] input) {
		double total = 0;
		for(double[] row: input) {
			for(double val: row) {
				total += val;
			}
		}
		
		return total;
	}
	
	/**
	 * Calculates average of all array values.
	 * 
	 * @param input 2D array of sales data
	 * @return average 
	 */
	
	public static double getAverage(double[][] input) {
		double total = 0;
		int count = 0;
		for(double[] row: input) {
			for(double val: row) {
				total += val;
				count++;
			
			}
		}
		
		if(count == 0) {
			return 0;
		}
		
		return total/count;
		
		
	}
	
	
	/**
	 * Calculates total of a certain row.
	 * 
	 * @param input 2D array of sales data
	 * @param row row index
	 * @return sum of that row
	 */
	
	
	public static double getRowTotal(double[][] input, int row) {
		double total = 0;
		if(row >= 0 && row< input.length) {
		for(double val: input[row]) {
			total += val;
		}}
		
		return total;
		
	}
	
	/**
	 * Calculates total of a certain column.
	 * 
	 * @param input 2D array of sales data
	 * @param col column index
	 * @return sum of that column
	 */
	
	
	public static double getColumnTotal(double[][] input, int col) {
	double total = 0;
	for(double[] row : input) {
		if(col >= 0 && col < row.length) {
			total += row[col];
			}
		}
	
	return total;
		
	}
	
	/**
	 * Finds highest value in a row.
	 * 
	 * @param input 2D array of sales data
	 * @param row row index
	 * @return highest value in that row
	 */
	
	public static double getHighestInRow(double[][] input, int row) {
		double highest = Double.NEGATIVE_INFINITY;
		if(row >= 0 && row < input.length && input[row].length > 0) {
			highest = input[row][0];
			for(double val: input[row]) {
				if(val > highest) {
					highest = val;
				}
			}
		}
		return highest;
		
	}
	
	/**
	 * Finds lowest value in a row.
	 * 
	 * @param input 2D array of sales data
	 * @param row row index
	 * @return lowest value in that row
	 */
	

	public static double getLowestInRow(double[][] input, int row) {
		
		double lowest = Double.POSITIVE_INFINITY;
		if(row >= 0 && row < input.length && input[row].length>0) {
			lowest = input[row][0];
			for(double val: input[row]) {
				if (val < lowest) {
					lowest = val;
				}
			}
		}
		
		return lowest;
	}
	
	/**
	 * Finds highest value in the array.
	 * 
	 * @param input 2D array of sales data
	 * @return highest value in the array
	 */
	
	public static double getHighestInArray(double[][] input) {
		if(input == null || input.length == 0) {
			return Double.NEGATIVE_INFINITY;
		}
		
		double highest = Double.NEGATIVE_INFINITY;
		for(int i = 0; i<input.length; i++) {
			
			if(input[i] == null) {continue;}
			
			for(int j = 0; j< input[i].length; j++) {
				if(input[i][j]>highest) {
					highest = input[i][j];
				}
			}
		}
		
		return highest;
	}
	
	/**
	 * Finds lowest value in the array.
	 * 
	 * @param input 2D array of sales data
	 * @return lowest value in the array
	 */
	
	public static double getLowestInArray(double[][] input) {
		
		if(input == null || input.length == 0) {
			return Double.POSITIVE_INFINITY;
		}
		
		double lowest = Double.POSITIVE_INFINITY;
		for (int i = 0; i< input.length; i++) {
			
			if(input[i] == null) {continue;}
			for(int j = 0; j< input[i].length; j++) {
				if(input[i][j] < lowest) {
					lowest = input[i][j];
				}
			}
		}
		
		return lowest;
	}

}
