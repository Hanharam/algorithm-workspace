import java.util.*;

class Solution {
    
    class Truck {
        int weight, endTime;
        
        public Truck(int weight, int endTime) {
            this.weight = weight;
            this.endTime = endTime;
        }
    }
    
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        Deque<Truck> bridge = new ArrayDeque<>();
        
        int idx = 0;
        int sumWeight = 0;
        int time = 0;
        while(idx < truck_weights.length || !bridge.isEmpty()) {
            
            while(idx < truck_weights.length && sumWeight + truck_weights[idx] <= weight) {
                bridge.offerLast(new Truck(truck_weights[idx], time + bridge_length));
                sumWeight += truck_weights[idx];
                time++;
                idx++;
            }
            
            Truck out = bridge.pollFirst();
            time = Math.max(time, out.endTime);
            sumWeight -= out.weight;
        }
        
        return time + 1;
    }
}

