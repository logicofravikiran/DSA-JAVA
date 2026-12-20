package NaivePracticeAgain.Strings;

public class IsStringPrefixOfArray {
    public static void main(String[] args) {

        String str = "iloveleetcode";
        String[] arr = { "apples", "i", "love", "leetcode", "apples" };
        System.out.println(isPrefixString(str, arr));
    }

    private static boolean isPrefixString(String s, String[] words) {
        String[] prefixSum = new String[words.length];

        int index = 0;
        String sum = "";
        for (String word : words) {
            sum += word;
            prefixSum[index] = sum;

            for (int i = 0; i < prefixSum[index].length(); i++) {
                if (s.charAt(i) != prefixSum[index].charAt(i)) {
                    return false;
                }
                if (i == s.length() - 1 && s.charAt(i) == prefixSum[index].charAt(i)) {
                    return true;
                }
            }

            index++;
        }
        return true;
    }
}
