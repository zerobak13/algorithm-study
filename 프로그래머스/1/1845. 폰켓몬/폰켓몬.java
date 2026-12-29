import java.util.*;
class Solution {
    public int solution(int[] nums) {
        int answer = 0;
        Set<Integer> s=new HashSet<>();
        for(int num: nums){
            s.add(num);
        }
        int n=nums.length;
        if(n/2<s.size()){//length없음
            answer=n/2;
        }
        else{
            answer=s.size();
        }
        
        return answer;
    }
}