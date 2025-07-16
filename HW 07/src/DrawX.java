/**
 * A class that generates a 2-D char array representing an 'X'
 *
 * <p>Purdue University -- CS18000 -- Fall 2022</p>
 *
 * @author Purdue CS
 * @version August 22, 2022
 */
public class DrawX {

    private int size;

    public DrawX(int size) {
        this.size = size;
    }

    public char[][] generateArray() {

        char[][] xArray = new char[size][size];
        for (int i = 0; i < xArray.length; i++)
        {
            for (int j = 0; j < xArray[i].length; j++)
            {
                if (i == j)
                {
                    xArray[i][j] = '*';
                }
                if (i+j == xArray[i].length - 1)
                {
                    xArray[i][j] = '*';
                }
            }
        }
        for (int i = 0; i < xArray.length; i++) {
            for (int j = 0; j < xArray[i].length; j++) {
                if (xArray[i][j] != '*')
                {
                    xArray[i][j] = ' ';
                }
            }
        }
        return xArray;
    }
}