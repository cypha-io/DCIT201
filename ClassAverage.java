public class ClassAverage {
    
    public double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2;
    }
    
    public double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3;
    }
    
    public double calculateClassAverage(double[] scores) {
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        return sum / scores.length;
    }
    
    public static void main(String[] args) {
        ClassAverage calculator = new ClassAverage();
        
        double avg1 = calculator.calculateClassAverage(85.0, 90.0);
        System.out.println("Average of 2 scores: " + avg1);
        
        double avg2 = calculator.calculateClassAverage(85.0, 90.0, 78.0);
        System.out.println("Average of 3 scores: " + avg2);
        
        double[] scores = {85.0, 90.0, 78.0, 92.0, 88.0};
        double avg3 = calculator.calculateClassAverage(scores);
        System.out.println("Average of array: " + avg3);
    }
}
