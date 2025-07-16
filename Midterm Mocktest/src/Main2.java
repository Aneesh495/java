//Question 3:
public class Main2 {
    public static void main(String [] args) {
        int totalLength = 0;
        for (double[] row: probabilities) {
            totalLength += row.length;
        }
        double[] condensedProbabilites = new double[totalLength];
        int index = 0;
        for (double[] row: probabilities) {
            for(double value : row) {
                condesnedProbabilities[index] = value;
                index++;
            }
        }
    }
}
//Question 4: