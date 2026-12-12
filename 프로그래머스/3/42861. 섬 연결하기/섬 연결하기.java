import java.util.*;
class Solution {
    int []parents;
    public int solution(int n, int[][] costs) {
        int answer = 0;
        parents = new int [n];
        //처음엔 자기자신이 대장
        for(int i=0;i<n;i++){
            parents[i]=i;
        }
        //음수가 나오면 앞에 있는 a를 양수가 나오면 뒤에 있는 b를 먼저 둠
        Arrays.sort(costs, (a,b)->a[2]-b[2]);
        
        for(int[]c:costs){
            int x=find(c[0]);
            int y=find(c[1]);
            if(x!=y){
                parents[x]=y;
                answer+=c[2];
            }
        }
        return answer;
    }
    //대장 찾고 재귀나오면서 다 세팅함 
    int find(int v){
        if(parents[v]!=v){
            parents[v]=find(parents[v]);
        }
        return parents[v];
    }
}
