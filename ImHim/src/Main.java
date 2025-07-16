//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[] words = {"horse", "dog", "cat", "mom", "dad", "aneesh", "ananya", "amma", "appa"};
        int longestWord = 0;
        for (String s : words) {
            if (s.length() > longestWord) {
                longestWord = s.length();
            }
        }
        char[][] letters = new char[words.length][longestWord];
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words[i].length(); j++) {
                letters[i][j] = words[i].charAt(j);
            }
        }
        for (int k = 0; k < letters.length; k++) {
            for (int l = 0; l < letters[k].length; l++) {
                System.out.println(letters[k][l]);
            }
        }
    }
}
//Question 2: True