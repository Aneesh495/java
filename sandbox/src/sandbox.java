public class sandbox {
    public static void main (String[] args) {
        int[][] array1 = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };
        for (int i = 0; i<array1.length; i++) {
            for (int k = 0; k < array1[i].length; k++) {
                if (i != 4 || k != 4) {
                    System.out.println(array1[i][k] + ",");
                }
                else {
                    System.out.println(array1[i][k] + "\n");
                }
            }
        }
    }
}
