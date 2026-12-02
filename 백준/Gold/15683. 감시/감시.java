import java.util.*;
import java.io.*;

public class Main {
	static int N, M;
	static int[][] grid;
	static ArrayList<int[]> cctv;
    //상우하좌 0123
	static int[] dr = {-1, 0, 1, 0};
	static int[] dc = {0, 1, 0, -1};
	
	static int minSize;
	
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        minSize = Integer.MAX_VALUE;
        
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        
        grid = new int[N][M];
        
        cctv = new ArrayList<>();
        
        for(int i = 0; i < N; i++) {
        	st = new StringTokenizer(br.readLine());
        	for(int j = 0; j < M; j++) {
        		grid[i][j] = Integer.parseInt(st.nextToken());
        		if(grid[i][j] >= 1 && grid[i][j] <= 5) cctv.add(new int[] {i, j});
        	}
        }
        
        dfs(0);
        
        System.out.println(minSize);
    }
    
    
    public static void dfs(int depth) {
    	
    	
    	if(depth == cctv.size()) {
    		minSize = Math.min(minSize, getHiddenSize());
    		return;
    	}
    	
    	int i = cctv.get(depth)[0];
    	int j = cctv.get(depth)[1];
    	int num = grid[i][j];
    	
    	if(num == 1) {
    		for(int d = 0; d < 4; d++) {
    			fill(d, i, j, -1);
    			dfs(depth + 1);
    			fill(d, i, j, 1);
        	}
    	}
    	else if(num == 2) {
    		for(int d = 0; d < 2; d++) {
    			fill(d, i, j, -1);
    			fill(d + 2, i, j, -1);
    			dfs(depth + 1);
    			fill(d, i, j, 1);
    			fill(d + 2, i, j, 1);
    		}
    	}
    	else if(num == 3) {
    		for(int d = 0; d < 4; d++) {
    			for(int k = 0; k < 2; k++) {
        			fill((d + k) % 4, i, j, -1);
    			}
    			dfs(depth + 1);
    			for(int k = 0; k < 2; k++) {
        			fill((d + k) % 4, i, j, 1);
    			}
    		}
    	}
    	else if(num == 4) {
    		for(int d = 0; d < 4; d++) {
    			for(int k = 0; k < 3; k++) {
        			fill((d + k) % 4, i, j, -1);
    			}
    			dfs(depth + 1);
    			for(int k = 0; k < 3; k++) {
        			fill((d + k) % 4, i, j, 1);
    			}
    		}
    	}
    	else {
			for(int d = 0; d < 4; d++) {
    			fill(d, i, j, -1);
			}
			dfs(depth + 1);
			for(int d = 0; d < 4; d++) {
    			fill(d, i, j, 1);
			}
    	}
    }
    
    //가려진 곳 크기 리턴
    public static int getHiddenSize() {
    	int size = 0;
    	for(int i = 0; i < N; i++) {
    		for(int j = 0; j < M; j++) {
    			if(grid[i][j] == 0) size++;
    		}
    	}
    	
    	return size;
    }
    
    //d방향으로 num을 더함
    public static void fill(int d, int i, int j, int num) {
    	while(true) {
    		i += dr[d];
    		j += dc[d];
    		
    		if(i < 0 || i > N - 1 || j < 0 || j > M - 1) return;
    		if(grid[i][j] == 6) return;
    		if(grid[i][j] > 0) continue;
    		
    		grid[i][j] += num;
    	}
    }
}