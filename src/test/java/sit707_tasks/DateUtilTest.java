package sit707_tasks;

import java.util.Random;

import org.junit.Assert;
import org.junit.Test;


/**
 * @author Ahsan Habib
 */
public class DateUtilTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "s225389846";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Trilochan Adhikari";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testMaxJanuary31ShouldIncrementToFebruary1() {
		// January max boundary area: max+1
		DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("january31ShouldIncrementToFebruary1 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(1, date.getDay());
	}
	
	@Test
	public void testMaxJanuary31ShouldDecrementToJanuary30() {
		// January max boundary area: max-1
		DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("january31ShouldDecrementToJanuary30 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(1, date.getMonth());
	}
	
	@Test
	public void testNominalJanuary() {
		int rand_day_1_to_31 = 1 + new Random().nextInt(31);
        DateUtil date = new DateUtil(rand_day_1_to_31, 1, 2024);
        System.out.println("testJanuaryNominal > " + date);
        date.increment();
        System.out.println(date);
	}
	
	/*
	 * Complete below test cases.
	 */
	
	@Test
	public void testMinJanuary1ShouldIncrementToJanuary2() {
	    DateUtil date = new DateUtil(1, 1, 2024);
	    System.out.println("january1ShouldIncrementToJanuary2 > " + date);
	    date.increment();
	    System.out.println(date);
	    Assert.assertEquals(2, date.getDay());
	    Assert.assertEquals(1, date.getMonth());
	    Assert.assertEquals(2024, date.getYear());
	}
	
	@Test
	public void testMinJanuary1ShouldDecrementToDecember31() {
	    DateUtil date = new DateUtil(1, 1, 2024);
	    System.out.println("january1ShouldDecrementToDecember31 > " + date);
	    date.decrement();
	    System.out.println(date);
	    Assert.assertEquals(31, date.getDay());
	    Assert.assertEquals(12, date.getMonth());
	    Assert.assertEquals(2023, date.getYear());
	}
	/*
	 * Write tests for rest months of year 2024.
	 */
	
	@Test
	public void testFebruary29LeapYear() {
	    DateUtil date = new DateUtil(29, 2, 2024);
	    System.out.println("Feb 29 Leap Year > " + date);
	    date.increment();
	    System.out.println(date);
	    Assert.assertEquals(1, date.getDay());
	    Assert.assertEquals(3, date.getMonth());
	}
	
	@Test
	public void testFebruary28NonLeapYearShouldGoToMarch1() {
	    DateUtil date = new DateUtil(28, 2, 2023);
	    System.out.println("February 28 Non-Leap Year > " + date);
	    date.increment();
	    System.out.println(date);
	    Assert.assertEquals(1, date.getDay());
	    Assert.assertEquals(3, date.getMonth());
	    Assert.assertEquals(2023, date.getYear());
	}
	
	@Test
	public void testApril30ShouldGoToMay1() {
	    DateUtil date = new DateUtil(30, 4, 2024);
	    System.out.println("April 30 > " + date);
	    date.increment();
	    System.out.println(date);
	    Assert.assertEquals(1, date.getDay());
	    Assert.assertEquals(5, date.getMonth());
	}
	
	@Test
	public void testMarch31ShouldGoToApril1() {
	    DateUtil date = new DateUtil(31, 3, 2024);
	    System.out.println("March 31 > " + date);
	    date.increment();
	    System.out.println(date);
	    Assert.assertEquals(1, date.getDay());
	    Assert.assertEquals(4, date.getMonth());
	}
	
	@Test
	public void testDay29NormalMonth() {
	    DateUtil date = new DateUtil(29, 1, 2024);
	    date.increment();
	    Assert.assertEquals(30, date.getDay());
	}
	
//	Test code for 3.3D test code
	
	@Test
	public void testIncrement7Days() {
	    DateUtil date = new DateUtil(1, 1, 2024);

	    System.out.println("Before incrementing 7 days: " + date);

	    date.incrementDays(7);

	    System.out.println("After incrementing 7 days: " + date);

	    Assert.assertEquals(8, date.getDay());
	    Assert.assertEquals(1, date.getMonth());
	}

	@Test
	public void testIncrementAcrossMonth() {
	    DateUtil date = new DateUtil(28, 1, 2024);

	    System.out.println("Before increment across month: " + date);

	    date.incrementDays(5);

	    System.out.println("After increment across month: " + date);

	    Assert.assertEquals(2, date.getMonth());
	}

	@Test(expected = RuntimeException.class)
	public void testInvalidNegativeIncrement() {
	    DateUtil date = new DateUtil(1, 1, 2024);

	    System.out.println("Testing invalid negative increment: " + date);

	    date.incrementDays(-1);
	}
}

