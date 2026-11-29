import java.io.*;
import java.util.*;

public class Main {
    static int n,m;
    static boolean[][] possible;
    static boolean[][] visited;
    static char[][] board;
    static int answer =0;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=  new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new char[n][m];
        possible = new boolean[n][m];

        for(int i=0;i<n;i++){
            String s = br.readLine();
            for(int j=0;j<m;j++){
                board[i][j] = s.charAt(j);
            }
        }

        visited = new boolean[n][m];
        for(int i= 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(!visited[i][j]){
                    visited[i][j] = true;
                    dfs(i,j);
                }
                
            }
        }

        System.out.print(answer);


    }
    static boolean dfs(int x, int y){

        if(finish(x,y) || possible[x][y]) {
            return true;
        }

        char cur = board[x][y];
        int nx,ny;
        if(cur == 'D'){
            nx = x+1;
            ny = y;
        }else if(cur == 'U'){
            nx = x-1;
            ny = y;
        }else if(cur == 'R'){
            nx = x;
            ny = y+1;
        }else {
            nx = x;
            ny = y-1;
        }
        if(finish(nx,ny)){
            possible[x][y] = true;
            answer++;
            return true;
        }

        if(!visited[nx][ny]) {
            visited[nx][ny] = true;
            dfs(nx,ny);
        }

        if(possible[nx][ny]){
            possible[x][y] = true;
            answer++;
            return true;
        }
        return false;
    }
    static boolean finish(int x, int y){
        if(x < 0 || y < 0 || x >= n || y >= m) return true;
        return false;
    }





}