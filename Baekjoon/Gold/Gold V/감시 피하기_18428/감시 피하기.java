import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class Main {

    static int n;
    static String[][] list;
    static boolean result;

    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        n = Integer.parseInt(br.readLine());

        list = new String[n][n];


        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine()," ");
            for(int j=0; j<n; j++){
                list[i][j] = st.nextToken();
            }
        }

        result = false;

        dfs(0);

        if(result){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }


    }

    static void dfs(int cnt){
        if(cnt ==3){
            if(check()){
                result = true;
            }
            return;
        }

        for(int i=0; i<n; i++){
            for(int j = 0; j<n ;j++){
                if(list[i][j].equals("X")){
                    list[i][j] = "O";

                    dfs(cnt+1);

                    list[i][j] = "X";

                }
            }
        }
    }

    static boolean check(){
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(list[i][j].equals("T")){

                    for(int d = 0; d<4; d++){
                        int x = i;
                        int y = j;

                        while(true){
                            x += dx[d];
                            y += dy[d];

                            if(x < 0 || x >= n || y < 0 || y >= n) break;

                            if(list[x][y].equals("O")) break;


                            if(list[x][y].equals("S")) return false;

                        }
                    }
                }

            }
        }
        return true;
    }
}
