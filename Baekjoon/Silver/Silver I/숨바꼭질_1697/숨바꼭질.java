import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int result = Integer.MAX_VALUE;

        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[]{n,0});

        boolean[] visited = new boolean[100001];

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int idx = cur[0];
            int cnt = cur[1];

            if(idx ==k){
                result = cnt;
                break;
            }

            int[] next = {idx-1, idx +1, idx*2};

            for(int nx : next){

                if(nx<0||nx>=100001) continue;

                if (visited[nx]) continue;

                visited[nx] = true;
                q.offer(new int[]{nx, cnt + 1});
            }
        }

        System.out.println(result);

    }


}
