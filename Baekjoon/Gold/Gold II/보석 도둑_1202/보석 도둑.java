import java.util.*;
import java.io.*;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = null;
		
		st = new StringTokenizer(br.readLine(), " ");
		int n = Integer.parseInt(st.nextToken());
		int k = Integer.parseInt(st.nextToken());
		
		int[][] list = new int[n][2];
		
		for(int i=0; i<n; i++) {
			st = new StringTokenizer(br.readLine(), " ");
			int m = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());
			
			list[i][0] = m;
			list[i][1] = v;
		}
		
		Arrays.sort(list,(a, b) -> Integer.compare(a[0], b[0]));
		
		List<Integer> bag = new ArrayList<>();
		
		for(int i=0; i<k; i++) {
			int c = Integer.parseInt(br.readLine());
			
			bag.add(c);
		}
		
		Collections.sort(bag);
		
		
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		
		long sum = 0;
        int idx = 0;

        for (int i = 0; i < k; i++) {

            // 현재 가방에 담을 수 있는 보석
            while (idx < n && list[idx][0] <= bag.get(i)) {
                pq.offer(list[idx][1]);
                idx++;
            }

            if (!pq.isEmpty()) {
                sum += pq.poll();
            }
        }

        System.out.println(sum);
		
	}
	

}
