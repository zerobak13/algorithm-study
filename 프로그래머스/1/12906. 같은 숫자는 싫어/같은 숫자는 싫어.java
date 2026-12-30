import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        int[] answer;
        Deque<Integer> s= new ArrayDeque<>();
        s.add(arr[0]);
        for(int i=1;i<arr.length;i++){
            if(!s.peekLast().equals(arr[i])){
                s.addLast(arr[i]);
            }
        }
        int n= s.size();
        answer= new int[n];
        for(int i=0;i<n;i++){
            answer[i]=s.pollFirst();
        }

        return answer;
    }
}