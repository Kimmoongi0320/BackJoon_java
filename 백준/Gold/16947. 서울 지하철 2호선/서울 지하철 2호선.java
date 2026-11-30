import java.io.*;
import java.util.*;

public class Main {
    static List<List<Integer>> edges = new ArrayList<>();
    static int n;
    static boolean[] isCircle,visited;
    static int dist;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        for(int i= 0; i <= n; i++){
            edges.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());

            edges.get(from).add(to);
            edges.get(to).add(from);
        }

        isCircle = new boolean[n+1];

        for(int i = 1; i< n+1; i++){
            visited = new boolean[n+1];
            isCircle[i] = getCircle(i,i,i);
        }
        int[] dists = new int[n+1];
        for(int i = 1; i< n+1; i++){
            if(isCircle[i]){
                dists[i] = 0;
                continue;
            }
            dist = -1;
            visited = new boolean[n+1];
            visited[i] = true;

            getDist(i,0);
            dists[i] = dist;
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 1; i< n+1; i++){
            sb.append(dists[i]).append(" ");
        }

        System.out.println(sb.toString());
    }

    static void getDist(int cur,int distance){
        if(isCircle[cur]){
            dist = distance;
            return;
        }

        for(int next : edges.get(cur)){
            if(!visited[next]){
                visited[next] = true;
                getDist(next,distance+1);
            }
        }

    }

    static boolean getCircle(int start,int cur, int before){
        if(start == cur && cur != before) return true;

        for(int next: edges.get(cur)){
            if(!visited[next] && next != before){
                visited[next] = true;
                if(getCircle(start,next,cur))return true;
            }
        }
        return false;
    }

}