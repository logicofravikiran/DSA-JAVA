package NaivePracticeAgain.Strings;

public class ReverseString {
    public static void main(String[] args) {
        String str = "asdfg";
        System.out.println(reversedString(str));
    }

    private static String reversedString(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }
}
