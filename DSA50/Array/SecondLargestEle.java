package DSA50.Array;

public class SecondLargestEle {
    public static void main(String[] args) {
        int[] arr = { -10 };
        System.out.println(secondLargest(arr));
    }

    private static int secondLargest(int[] arr) {
        if (arr.length < 2) {
            return -1;
        }

        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int ele = arr[i];
            if (ele > max) {
                second = max;
                max = ele;
            } else if (ele < max) {
                if (ele > second) {
                    second = ele;
                }
            }
        }
        if (second != Integer.MIN_VALUE) {
            return second;
        }
        return -1;
    }
}
