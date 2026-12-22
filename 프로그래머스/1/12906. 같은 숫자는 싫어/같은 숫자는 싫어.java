import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        
        Deque<Integer> dq = new ArrayDeque<>();
        
        for(int num : arr) {
            if(dq.isEmpty() || dq.peekLast() != num) dq.addLast(num);
        }
        
        int[] answer = new int[dq.size()];
        int i = 0;
        while(!dq.isEmpty()) {
            answer[i++] = dq.pollFirst();
        }
        return answer;
    }
}