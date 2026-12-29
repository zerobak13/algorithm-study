import java.util.*;
class Solution {
    List<List<Integer>>graph;
    boolean visited[];
    public int solution(int n, int[][] wires) {
        int answer = n;
        
        //그래프 생성
        graph= new ArrayList<>();
        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }
        //정점 연결
        for(int[] x:wires){
            graph.get(x[0]).add(x[1]);
            graph.get(x[1]).add(x[0]);
        }
        for(int[] x :wires){
            int a=x[0];
            int b=x[1];
            visited=new boolean[n+1];
            int temp=dfs(a,a,b);
            
            answer=Math.min(answer,Math.abs(temp-(n-temp)));
            
        }    
        return answer;
    }
    //한쪽으로 끝까지 개수세기
    int dfs(int cur, int a, int b){
        visited[cur]=true;
        int count=1;
        for(int x: graph.get(cur)){
            if((cur==a&&x==b)||(cur==b&&x==a)){
                   continue;
            }
            if(!visited[x]){
                count+=dfs(x,a,b);
            }
        }
        return count;
     }
}