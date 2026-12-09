package InputFormating;

import java.io.*;

public class BRinput {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // String[] arr = br.readLine().trim().split("\\s+");
        br.close();
    }
}
