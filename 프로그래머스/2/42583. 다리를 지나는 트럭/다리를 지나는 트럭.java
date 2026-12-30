import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        int answer = 0;
        
        Deque<Integer> q = new ArrayDeque<>();
        Deque<Integer> leave = new ArrayDeque<>();
        Deque<Integer> qWeight = new ArrayDeque<>();

        
        for(int cur : truck_weights) {
            q.offerLast(cur);
        }
        
        int sumWeight = 0;
        int time = 0;
        while(!q.isEmpty() || !leave.isEmpty()) {
            
            // 태우기
            while(!q.isEmpty() && sumWeight + q.peekFirst() <= weight) {
                int cur = q.pollFirst();
                leave.offerLast(time + bridge_length);
                sumWeight+= cur;
                qWeight.offerLast(cur);
                time++;
            }
                        
            // 내리기
            while(!leave.isEmpty()) {
                if(leave.peekFirst() <= time) {
                    leave.pollFirst();
                    sumWeight -= qWeight.pollFirst();
                    break;
                }
                time++;
            }
        }
        
        return time + 1;
    }
}

