public class Main2 {
    public static void main (String[] args) {
        double[][] probabilities = {{1, 2, 3, 4, 5}, {5, 4, 3, 2, 1}, {6, 7, 8, 9, 10}};
        int longestArray = 0;
        int arraySizeTotal = 0;
        String cp = "";
        for (double[] i: probabilities) {
            if (i.length != -1) {
                arraySizeTotal += i.length;
            }
            if (i.length > longestArray) {
                longestArray = i.length;
            }
        }
        double[] condensedProbabilities = new double[arraySizeTotal];
        int index = 0;
        for (int i=0; i<probabilities.length; i++) {
            for (int j = 0; j<probabilities[i].length; j++) {
                condensedProbabilities[index] = probabilities[i][j];
                index++;
            }
        }
        for (int k=0; k< condensedProbabilities.length; k++) {
            System.out.print(condensedProbabilities[k] + ", ");
        }
    }
}
//Question 4: True