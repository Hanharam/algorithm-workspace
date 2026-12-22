import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int answer = 0;
        
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> both = new HashSet<>();
        
        for(int num : reserve) {
            set.add(num);
        }
        
        Arrays.sort(lost);
        
        int cnt = 0;
        
        for(int num : lost) {
            if(set.contains(num)) {
                set.remove(num);
                both.add(num);
            }
        }
        
        for(int num : lost) {
            if(both.contains(num)) continue;
            else if(set.contains(num - 1)) set.remove(num - 1);
            else if(set.contains(num + 1)) set.remove(num + 1);
            else cnt++;
        }
        
        answer = n - cnt;
        return answer;
    }
}

// 앞 뒷번호 학생에게만 체육복 빌려줄 수 있음
// 