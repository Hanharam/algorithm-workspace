import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int[] answer = {};
        
        HashMap<String, Integer> mapper = new HashMap<>(); // 이름 -> 인덱스 번호
        
        for(int i = 0; i < id_list.length; i++) {
            mapper.put(id_list[i], i);
        }
        
        HashSet<Integer>[] set = new HashSet[id_list.length];   // 누굴 신고했는지 기록
        int[] count = new int[id_list.length];  // 신고당한 횟수
        int[] mail = new int[id_list.length]; // 메일 몇 건 받을지 저장
        
        for(int i = 0; i < id_list.length; i++) {
            set[i] = new HashSet<Integer>();
        }
        
        // 신고 기록
        for(String str : report) {
            StringTokenizer st = new StringTokenizer(str);
            int reportId = mapper.get(st.nextToken());
            int reportedId = mapper.get(st.nextToken());
            
            if(set[reportId].contains(reportedId)) continue;    // 이미 신고한 기록이 있으면 제외
            
            count[reportedId]++;
            set[reportId].add(reportedId);
        }
        
        // 2건 이상 조회
        for(int i = 0; i < id_list.length; i++) {   
            if(count[i] >= k) {
                for(int j = 0; j < id_list.length; j++) { // 2건 이상이면 신고자 메일 추가
                    if(set[j].contains(i)) mail[j]++;
                }
            }
        }
        
        return mail;
    }
}