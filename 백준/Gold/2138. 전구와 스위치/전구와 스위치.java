import java.util.*;
import java.io.*;

public class Main {
    static int N;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        char[] before = br.readLine().toCharArray();
        char[] after = br.readLine().toCharArray();

        int ans = Math.min(solve(before.clone(), after, false),
                           solve(before.clone(), after, true));
        System.out.println(ans == Integer.MAX_VALUE ? -1 : ans);
    }

    static int solve(char[] cur, char[] target, boolean pressFirst) {
        int cnt = 0;
        if (pressFirst) { press(cur, 0); cnt++; }
        for (int i = 1; i < N; i++) {
            if (cur[i - 1] != target[i - 1]) { press(cur, i); cnt++; }
        }
        return Arrays.equals(cur, target) ? cnt : Integer.MAX_VALUE;
    }

    static void press(char[] c, int i) {
        for (int j = i - 1; j <= i + 1; j++) {
            if (j >= 0 && j < N) c[j] = (c[j] == '0') ? '1' : '0';
        }
    }
}