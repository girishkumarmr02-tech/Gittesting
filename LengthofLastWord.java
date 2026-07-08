


package javaProgram;

public class LengthofLastWord {
    public static void main(String[] args) {

        String S = " Hello Worlddfsdfsdf  ";
        System.out.println("s = " + S);

        S = S.trim();
        System.out.println(S);

        int count = 0;
        char[] inputArray = S.toCharArray();

        for (int i = inputArray.length - 1; i >= 0; i--) {
            if (inputArray[i] != ' ') {
                count++;
            } else {
                break; // stop at first space after last word
            }
        }

        System.out.println("LastWord = " + count); // always print
    }
}