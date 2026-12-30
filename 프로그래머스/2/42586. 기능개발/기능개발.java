import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        
        ArrayList<Integer> list = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        
        for(int i = 0; i < progresses.length; i++) {
            queue.offerLast(i);
        }
        
        while(!queue.isEmpty()) {
            int sum = 0;
            while(!queue.isEmpty() && progresses[queue.peekFirst()] >= 100) {
                queue.pollFirst();
                sum++;
            }
            if(sum > 0) list.add(sum);
            
            if(queue.isEmpty()) break;
            
            int top = queue.peekFirst();
            for(int i = top; i < progresses.length; i++) {
                progresses[i] += speeds[i];
            }
            
        }
        
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}