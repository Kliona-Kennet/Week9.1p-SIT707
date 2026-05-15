package sit707_week9;

public class AttendanceChecker {

    public double calculatePercentage(int attendedClasses, int totalClasses) {

        if (attendedClasses < 0 || totalClasses <= 0 || attendedClasses > totalClasses) {
            return -1;
        }

        return (attendedClasses * 100.0) / totalClasses;
    }

    public String checkEligibility(int attendedClasses, int totalClasses) {

        double percentage = calculatePercentage(attendedClasses, totalClasses);

        if (percentage == -1) {
            return "Invalid Input";
        }

        if (percentage >= 75) {
            return "Eligible";
        } else {
            return "Not Eligible";
        }
    }
}