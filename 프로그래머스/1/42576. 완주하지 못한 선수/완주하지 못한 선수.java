import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        HashMap<String, Integer> m = new HashMap<>();
        
        for(String name : participant) {
            m.put(name, m.getOrDefault(name, 0) + 1);
        }
        
        for(String name : completion) {
            int amount = m.getOrDefault(name, 0);
            
            if(amount == 1) {
                m.remove(name);
            }
            else {
                m.put(name, amount - 1);
            }
        }
        
        for(String name : participant) {
            if(m.containsKey(name)) answer = name;
        }
        
        return answer;
    }
}