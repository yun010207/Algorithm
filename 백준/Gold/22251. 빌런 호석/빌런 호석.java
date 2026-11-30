import java.util.*;
import java.io.*;

public class Main {
    static int[] nums = new int[10];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());

        for (int i = 0; i < 10; i++) nums[i] = numToFlag(i);
        
        //X를 flag(LED)로 변환
        long xFlag = toFlag(X, K);
        int cnt = 0;
        for (int t = 1; t <= N; t++) {
        	
        	//X의 flag와 현재숫자의 flag 비트 차이가 P이하이면 카운트 증가
            if (Long.bitCount(xFlag ^ toFlag(t, K)) <= P) cnt++;
        }
        
        //X제외한 카운트 수
        System.out.println(cnt - 1);
    }

    public static long toFlag(int X, int K) {
        long flag = 0;
        for (int i = 0; i < K; i++) {
            flag |= (long) nums[X % 10] << (i * 7);
            X /= 10;
        }
        return flag;
    }

    //LED를 Flag변수로 표현
	public static int numToFlag(int x) {
		int num = 0;
		if(x == 0) {
			num = num | 1 << 0;
			num = num | 1 << 1;
			num = num | 1 << 2;
			num = num | 1 << 4;
			num = num | 1 << 5;
			num = num | 1 << 6;
			return num;
		}
		else if(x == 1) {
			num = num | 1 << 2;
			num = num | 1 << 5;
			
			return num;
		}
		else if(x == 2) {
			num = num | 1 << 0;
			num = num | 1 << 2;
			num = num | 1 << 3;
			num = num | 1 << 4;
			num = num | 1 << 6;
			
			return num;
		}	
		else if(x == 3) {
			num = num | 1 << 0;
			num = num | 1 << 2;
			num = num | 1 << 3;
			num = num | 1 << 5;
			num = num | 1 << 6;
			
			return num;
		}
		else if(x == 4) {
			num = num | 1 << 1;
			num = num | 1 << 2;
			num = num | 1 << 3;
			num = num | 1 << 5;
			
			return num;
		}
		else if(x == 5) {
			num = num | 1 << 0;
			num = num | 1 << 1;
			num = num | 1 << 3;
			num = num | 1 << 5;
			num = num | 1 << 6;
			
			return num;
		}
		else if(x == 6) {
			num = num | 1 << 0;
			num = num | 1 << 1;
			num = num | 1 << 3;
			num = num | 1 << 4;
			num = num | 1 << 5;
			num = num | 1 << 6;
			
			return num;
		}

		else if(x == 7) {
			num = num | 1 << 0;
			num = num | 1 << 2;
			num = num | 1 << 5;
			
			return num;
		}
		else if(x == 8) {
			num = num | 1 << 0;
			num = num | 1 << 1;
			num = num | 1 << 2;
			num = num | 1 << 3;
			num = num | 1 << 4;
			num = num | 1 << 5;
			num = num | 1 << 6;
			
			return num;
		}
		else {
			num = num | 1 << 0;
			num = num | 1 << 1;
			num = num | 1 << 2;
			num = num | 1 << 3;
			num = num | 1 << 5;
			num = num | 1 << 6;
			
			return num;
		}
	}
}