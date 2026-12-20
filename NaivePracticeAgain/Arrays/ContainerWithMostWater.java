package NaivePracticeAgain.Arrays;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        System.out.println(maxArea(height));
    }

    private static int maxArea(int[] height) {
        Map<Map<Integer, Integer>, Integer> map = new LinkedHashMap<>();

        int maxArea = Integer.MIN_VALUE, area = 0;

        for (int i = 0; i < height.length; i++) {
            int start = height[i];
            for (int j = i + 1; j < height.length; j++) {
                area = (j - i) * (Math.min(start, height[j]));
                maxArea = Math.max(maxArea, area);
            }
        }
        return maxArea;
    }
}
