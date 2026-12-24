package NaivePracticeAgain.Greedy;

import java.io.*;
import java.util.Arrays;

public class InputOutput {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        int d = Integer.parseInt(br.readLine().trim());

        int[] lo = new int[n];
        String los = br.readLine().trim();
        String[] terms = los.split(" ");
        for (int i = 0; i < lo.length; i++) {
            lo[i] = Integer.parseInt(terms[i].trim());
        }
        System.out.println(Arrays.toString(lo));
    }
}
