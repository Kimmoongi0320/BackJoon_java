import java.io.*;
import java.util.*;

public class Main {
    static int n,m;
    static int[][] board;
    static List<int[]> virus = new ArrayList<>();
    static int[] checked;
    static boolean[][] visited;
    static int answer = Integer.MAX_VALUE;
    static int[][] moves = {{0,1},{0,-1},{1,0},{-1,0}};
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=  new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new int[n][n];

        for(int i=0;i<n;i++){
            st= new StringTokenizer(br.readLine());
            for(int j=0;j<n;j++){
                int cur = Integer.parseInt(st.nextToken());
                board[i][j] = cur;

                if(cur == 2){
                    virus.add(new int[] {i,j});
                }
            }
        }

        checked = new int[m];
        comb(0,0);

        if(answer == Integer.MAX_VALUE){
            System.out.println("-1");
        }else System.out.println(answer);

    }

    static void comb(int start, int depth){
        if(depth == m){
            dfs();
            return;
        }

        for(int i= start; i < virus.size(); i++){
            checked[depth] = i;
            comb(i+1, depth+1);

        }
    }

    static void dfs(){
        visited = new boolean[n][n];
        Queue<int[]> queue = new ArrayDeque<>();

        for(int idx : checked){
            int[] pos = virus.get(idx);
            visited[pos[0]][pos[1]] = true;
            queue.add(new int[]{pos[0], pos[1],0});
        }

        int total = 0;
        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            int x =  cur[0];
            int y = cur[1];
            int time = cur[2];

            if(board[x][y] == 0){
                total = time;
            }
            for(int[] move: moves){
                int nx = x+move[0];
                int ny = y+move[1];

                if(inRange(nx,ny) && !visited[nx][ny] && board[nx][ny] != 1){
                    visited[nx][ny] = true;
                    queue.add(new int[] {nx,ny,time+1});
                }
            }
        }

        boolean possible = true;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(!visited[i][j] && board[i][j] == 0){
                    possible = false;
                    break;
                }
            }
        }

        if(possible){
            answer = Integer.min(answer,total);
        }
    }

    static boolean inRange(int x, int y){
        if(x < 0 || y < 0 || x >= n || y >= n) return false;
        return true;
    }


}