
//Question 1:
public class Main {
    public static void main(String[] args) {
        int maxLen = 0;
        for (String word: words) {
            if (word.length() > maxLen) {
                maxLen word.length();
            }
        }
        char[][] letters = new char [words.length][maxLen];
        for (int i = 0; i < words.length;) {
            for(int j = 0; j < maxLen; j++) {
                if (j < words[i].length()) {
                    letters[i][j] = words[i].charAt(j);
                } else {
                    letters [i][j] = '\0';
                }
            }
        }
    }
}
// Question 2: True
// Question 3:
