public class AttendanceWarning {

    public static void checkAttendance(double attendancePercentage) {

        if(attendancePercentage < 75) {
            System.out.println("Warning! Attendance below 75%");
            double needed = 75 - attendancePercentage;
            System.out.println("Need to improve by " + needed + "%");
        }
        else {
            System.out.println("Attendance Safe");
        }
    }
}