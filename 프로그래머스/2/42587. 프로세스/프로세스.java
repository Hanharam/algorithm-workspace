import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        
        int[] remain = new int[10];
        Deque<Integer> q = new ArrayDeque<>();
        
        for(int num : priorities) remain[num]++;
        
        for(int i = 0; i < priorities.length; i++) q.offerLast(i);
        
        int order = 1;
        while(!q.isEmpty()) {
            int cur = q.pollFirst();
            
            if(canRun(remain, priorities[cur])) {
                if(cur == location) return order;
                order++;
                remain[priorities[cur]]--;
            } else {
                q.offerLast(cur);
            }
        }
        
        
        return answer;
    }
    
    private boolean canRun(int[] remain, int curPriority) {
        for(int i = curPriority + 1; i <= 9; i++) {
            if(remain[i] > 0) return false;
        }
        return true;
    }
}