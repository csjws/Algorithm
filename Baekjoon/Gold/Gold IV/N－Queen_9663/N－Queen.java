import java.io.*;
import java.util.*;


public class Main {
	
	static int n,result;
	static int[] q;
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		
		n = Integer.parseInt(br.readLine());
		
		// queen[1] = 3 이라면 1행은 3열에 퀸이 놓여있다라는 뜻
		q = new int[n];
		
		result = 0;
		
		dfs(0);
		
		sb.append(result);
		System.out.println(sb);
	}

	static void dfs(int row) {
		if(row == n) {
			result ++;
			return;
		}
		
		for(int col =0; col<n; col++) {
			// 같은 열, 대각선이 없다면 현재 행에 저장
			if(check(row, col)) {
				q[row] = col;
				dfs(row+1);
			}
		}
	}
	
	static boolean check(int row, int col) {
		for(int i=0; i<row; i++) {
			// 같은 열에 퀸이 있는지 확인
			if(q[i]==col) {
				return false;
			}
			
			// 같은 대각선에 퀸이 있는지 확인
			if(Math.abs(row-i) == Math.abs(col - q[i])) {
				return false;
			}
		}
		
		return true;
	}
}
