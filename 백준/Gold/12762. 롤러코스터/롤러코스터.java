import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st= new StringTokenizer(br.readLine());
        int[] heights = new int[n];

        for(int i=0;i<n;i++){
            heights[i]=Integer.parseInt(st.nextToken());
        }

        int[] down =  new int[n];
        int[] up =  new int[n];
        Arrays.fill(down,1);
        Arrays.fill(up,1);


        for(int i = 1; i < n; i++){
            for(int j = 0; j < i; j++){
                if(heights[i]<heights[j]){
                    down[i] = Math.max(down[i],down[j]+1);
                }
            }
        }
        for(int i = n-2; i >= 0; i--){
            for(int j = n-1; j > i; j--){
                if(heights[i]<heights[j]){
                    up[i] = Math.max(up[i],up[j]+1);
                }
            }
        }

        int answer = -1;

        for(int i = 0; i < n; i++){
            if(down[i] != 1){
                answer = Math.max(answer,up[i]+down[i]);
            }
        }
        if(answer == -1){
            System.out.println("1");
            return;
        }
        System.out.println(answer-1);

    }
}