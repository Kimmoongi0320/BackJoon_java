import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        while(t-- > 0){
            int n = Integer.parseInt(br.readLine());

            int[][] positions = new int[n+1][2];

            StringTokenizer st=  new StringTokenizer(br.readLine());
            int startX = Integer.parseInt(st.nextToken());
            int startY = Integer.parseInt(st.nextToken());

            for(int i = 0; i < n+1; i++){
                st = new StringTokenizer(br.readLine());
                positions[i][0] = Integer.parseInt(st.nextToken());
                positions[i][1] = Integer.parseInt(st.nextToken());
            }

            boolean[] visited = new boolean[n+1];

            Queue<int[]> queue =new ArrayDeque<>();
            queue.add(new int[]{startX, startY});

            while(!queue.isEmpty()){
                int[] cur =  queue.poll();
                int x  = cur[0];
                int y = cur[1];

                for(int i = 0; i < n+1; i++){
                    if(!visited[i]){
                        int[] pos = positions[i];

                        int dist = Math.abs(x - pos[0]) + Math.abs(y - pos[1]);
                        if(dist <= 1000){
                            visited[i] = true;
                            queue.add(new int[]{pos[0], pos[1]});
                        }
                    }
                }
            }

            String answer = visited[n] ? "happy" : "sad";
            System.out.println(answer);
        }

    }


}