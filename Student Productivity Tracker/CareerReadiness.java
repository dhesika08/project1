public class CareerReadiness {

    public static double calculateScore(double attendance, double studyHours, int projects, int certifications) {
        double score = (attendance * 0.3) + (studyHours * 0.2) + (projects * 10) + (certifications * 5);
        return score;
    }
}