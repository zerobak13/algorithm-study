import java.util.*;
class Solution {
    public int solution(String name) {
        int answer = 0;
        int n = name.length();
        //알파벳
        for(int i=0; i<n;i++){
            int diff_1=name.charAt(i)-'A';
            int diff_2='Z'-name.charAt(i)+1;
            answer+= Math.min(diff_1,diff_2);
        }
        //커서
        int cur=n-1;        
        for(int i=0; i<n;i++){  
            int next = i+1;
            while(n>next && name.charAt(next)=='A'){
                next++;
            }
            int a= (n-next)*2+i;
            int b= i*2+n-next;
            cur=Math.min(cur,Math.min(a,b));
        }
        answer+=cur;
        return answer;
    }
}