public class Basic02_LeapYear {
    static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        int year = 2024;
        System.out.println(year + (isLeapYear(year) ? " is" : " is not") + " a leap year");
    }
}