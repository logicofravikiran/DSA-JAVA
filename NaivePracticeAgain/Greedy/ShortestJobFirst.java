package NaivePracticeAgain.Greedy;

import java.util.Arrays;

public class ShortestJobFirst {
    public static void main(String[] args) {
        int[] time = { 1, 2, 3, 4, 7 };
        System.out.println(avgWaitingTime(time));
    }

    @SuppressWarnings("unused")
    private static int avgWaitingTime(int[] time) {
        Arrays.sort(time);
        int waitingTime = 0, totalWaitingTime = 0;

        for (int i = 0; i <= time.length - 1; i++) {
            waitingTime += totalWaitingTime;
            totalWaitingTime += time[i];
        }

        return totalWaitingTime / time.length;
    }
}