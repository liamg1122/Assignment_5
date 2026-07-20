/*
 * Class: CMSC203 
 * Instructor:
 * Description: Unit test class to test all static methods in SalesDataUtility
 *              using known 2D ragged arrays.
 * Due: MM/DD/YYYY
 * Platform/compiler: Eclipse / Java SE
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
 * Print your Name here: __________
 */

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;


public class SalesDataStudentTest {

    private static final double tolerance = 0.001;

    private double[][] data1;
    private double[][] data2;


    @Before
    public void setUp() throws Exception {

        data1 = new double[][] {
            {100.50, 200.75, 150.00},
            {80.00, 90.00},
            {220.10, 130.50, 300.00, 50.25}
        };

        data2 = new double[][] {
            {10.0, 20.0},
            {5.0, 15.0, 25.0},
            {30.0}
        };
    }

    @After
    public void tearDown() throws Exception {
        data1 = null;
        data2 = null;
    }


    @Test
    public void testGetTotal() {
        assertEquals(1322.10, SalesDataUtility.getTotal(data1), tolerance);
        
        assertEquals(105.0, SalesDataUtility.getTotal(data2), tolerance);
    }


    @Test
    public void testGetAverage() {
        assertEquals(146.90, SalesDataUtility.getAverage(data1), tolerance);
        
        assertEquals(17.5, SalesDataUtility.getAverage(data2), tolerance);
    }


    @Test
    public void testGetRowTotal() {
        assertEquals(451.25, SalesDataUtility.getRowTotal(data1, 0), tolerance);
        
        assertEquals(170.00, SalesDataUtility.getRowTotal(data1, 1), tolerance);

        assertEquals(700.85, SalesDataUtility.getRowTotal(data1, 2), tolerance);
    }

 
    @Test
    public void testGetColumnTotal() {
        assertEquals(400.60, SalesDataUtility.getColumnTotal(data1, 0), tolerance);

        assertEquals(421.25, SalesDataUtility.getColumnTotal(data1, 1), tolerance);

        assertEquals(450.00, SalesDataUtility.getColumnTotal(data1, 2), tolerance);

        assertEquals(50.25, SalesDataUtility.getColumnTotal(data1, 3), tolerance);
    }


    @Test
    public void testGetHighestInRow() {
        assertEquals(200.75, SalesDataUtility.getHighestInRow(data1, 0), tolerance);

        assertEquals(300.00, SalesDataUtility.getHighestInRow(data1, 2), tolerance);
    }

    @Test
    public void testGetLowestInRow() {
        assertEquals(100.50, SalesDataUtility.getLowestInRow(data1, 0), tolerance);

        assertEquals(50.25, SalesDataUtility.getLowestInRow(data1, 2), tolerance);
    }


    @Test
    public void testGetHighestInArray() {
        assertEquals(300.00, SalesDataUtility.getHighestInArray(data1), tolerance);

        assertEquals(30.0, SalesDataUtility.getHighestInArray(data2), tolerance);
    }

  
    @Test
    public void testGetLowestInArray() {
        assertEquals(50.25, SalesDataUtility.getLowestInArray(data1), tolerance);

        assertEquals(5.0, SalesDataUtility.getLowestInArray(data2), tolerance);
    }
}