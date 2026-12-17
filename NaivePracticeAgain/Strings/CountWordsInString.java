package NaivePracticeAgain.Strings;

public class CountWordsInString {
    public static void main(String[] args) {
        String str = "I am Ravikiran Shinde";
        System.out.println(countWords(str));
    }

    private static int countWords(String str) {
        str = str.trim();
        String[] arr = str.split(" ");
        return arr.length;
    }
}