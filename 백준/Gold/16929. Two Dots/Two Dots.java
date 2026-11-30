import java.io.*;
import java.util.*;

public class Main {
    static int n,m;
    static char[][] board;
    static boolean[][] visited;
    static int[][] moves = {{0,1},{0,-1},{1,0},{-1,0}};
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new char[n][m];
        for(int i= 0; i < n; i++){
            String s = br.readLine();
            for(int j = 0; j < m; j++){
                board[i][j] = s.charAt(j);
            }
        }

        visited = new boolean[n][m];

        boolean possible = false;
        for(int i= 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(!visited[i][j]){
                    char start = board[i][j];
                    visited [i][j] = true;
                    if(dfs(i,j,-1,-1,start)){
                        possible = true;
                        break;
                    }
                }

            }
            if(possible) break;
        }

        String answer = possible ? "Yes" : "No";

        System.out.print(answer);

    }

    static boolean dfs(int x,int y,int beforeX, int beforeY,char c){

        for(int[] move: moves){
            int nx = x+move[0];
            int ny = y+move[1];

            if(inRange(nx,ny) && visited[nx][ny] && board[nx][ny] == c && (nx != beforeX || ny != beforeY)) return true;
            else if(inRange(nx,ny) && !visited[nx][ny] && board[nx][ny] == c){
                visited[nx][ny] = true;
                if(dfs(nx,ny,x,y,c)) return true;
            }
        }
        return false;
    }

    static boolean inRange(int x, int y){
        if(x < 0 || y < 0 || x >= n || y >= m) return false;
        return true;
    }






}