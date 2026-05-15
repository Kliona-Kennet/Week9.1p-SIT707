package sit707_week9;

import org.junit.Assert;
import org.junit.Test;

public class AttendanceCheckerTest {

    @Test
    public void testCalculatePercentage() {

        AttendanceChecker checker = new AttendanceChecker();

        Assert.assertEquals(80.0,
                checker.calculatePercentage(8, 10), 0.01);
    }

    @Test
    public void testEligibleStudent() {

        AttendanceChecker checker = new AttendanceChecker();

        Assert.assertEquals("Eligible",
                checker.checkEligibility(15, 20));
    }

    @Test
    public void testNotEligibleStudent() {

        AttendanceChecker checker = new AttendanceChecker();

        Assert.assertEquals("Not Eligible",
                checker.checkEligibility(10, 20));
    }

    @Test
    public void testExactlySeventyFivePercent() {

        AttendanceChecker checker = new AttendanceChecker();

        Assert.assertEquals("Eligible",
                checker.checkEligibility(15, 20));
    }

    @Test
    public void testNegativeAttendedClasses() {

        AttendanceChecker checker = new AttendanceChecker();

        Assert.assertEquals("Invalid Input",
                checker.checkEligibility(-1, 20));
    }

    @Test
    public void testZeroTotalClasses() {

        AttendanceChecker checker = new AttendanceChecker();

        Assert.assertEquals("Invalid Input",
                checker.checkEligibility(5, 0));
    }

    @Test
    public void testAttendedMoreThanTotal() {

        AttendanceChecker checker = new AttendanceChecker();

        Assert.assertEquals("Invalid Input",
                checker.checkEligibility(25, 20));
    }
}