class Solution {
    char[]words= {'A', 'E', 'I', 'O', 'U'};
    int result;
    int count=-1;
    public int solution(String word) {
        int answer = 0;
        dfs("", word);
        answer=result;
        return answer;
    }
    
    void dfs(String cur, String word){
        if(cur.length() > 5){
            return;
        }
        count++;
        if(cur.equals(word)){
            result=count;
            return;
        }
        
        for(char x: words){
            dfs(cur+x, word);
        }
    }
    
}