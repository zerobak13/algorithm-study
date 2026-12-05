import java.util.*;

class Solution {
    boolean visited[];
    int n;
    Set<Integer> set=new HashSet<>();
    public int solution(String numbers) {
        int answer = 0;
        n=numbers.length();
        visited= new boolean[n];
        dfs(numbers, "");
        for(int x:set){
            if(isPrime(x)){
                answer++;
            }
        }
        return answer;
    }
    
    void dfs(String numbers, String num){
        for(int i=0;i<n;i++){
            if(!num.isEmpty()){
                set.add(Integer.parseInt(num));
            }
            if(!visited[i]){
                visited[i]=true;
                dfs(numbers, num+numbers.charAt(i));
                visited[i]=false;
            }
        }
    }
    
    boolean isPrime(int x){
        if(x<2){
            return false;
        }
        else{
            for(int i=2; i*i<=x; i++){
                if(x%i==0){
                    return false;
                }
            }
            return true;
        }
    }
}