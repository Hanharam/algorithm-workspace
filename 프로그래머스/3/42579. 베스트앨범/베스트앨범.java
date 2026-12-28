import java.util.*;

class Music implements Comparable<Music>{
    int genre, play, id;
    
    public Music(int genre, int play, int id) {
        this.genre = genre;
        this.play = play;
        this.id = id;
    }
    
    @Override
    public int compareTo(Music m) {
        if(this.genre != m.genre) return m.genre - this.genre;
        else if(this.play != m.play) return m.play - this.play;
        else return this.id - m.id;
    }
}

class Solution {
    public int[] solution(String[] genres, int[] plays) {        
        Map<String, Integer> genreCnt = new HashMap<>();
        Map<String, Integer> genreLimit = new HashMap<>();
                
        for(int i = 0; i < genres.length; i++) {
            genreCnt.put(genres[i], genreCnt.getOrDefault(genres[i], 0) + plays[i]);
            genreLimit.put(genres[i], genreLimit.getOrDefault(genres[i], 0) + 1);
        }
        
        int sum = 0;
        for(int num : genreLimit.values()) {
            sum += Math.min(2, num);
        }
        
        int[] answer = new int[sum];
        ArrayList<Music> arr = new ArrayList<>();
        
        for(int i = 0; i < genres.length; i++) {
            int genre = genreCnt.get(genres[i]);
            
            arr.add(new Music(genre, plays[i], i));
        }
        
        Collections.sort(arr);
        
        int limit = 0;
        int previous = 0;
        int cnt = 0;
        for(int i = 0; i < genres.length; i++) {
            if(cnt == genreCnt.size() * 2) break;
            
            Music m = arr.get(i);
            
            if(m.genre == previous) {
                if(limit < Math.min(2, genreLimit.get(genres[m.id]))) {
                    limit++;
                    answer[cnt++] = m.id;
                }
                else continue;
            } else {
                limit = 1;
                previous = m.genre;
                answer[cnt++] = m.id;
            }
            
        }
        
        
        return answer;
    }
}

// 장르별 베스트 두 곡
// 속한 노래가 많이 재생된 장르
// 장르 내에서 많이 재생된 노래
// 장르 내에서 재생 횟수가 같은 노래 고유번호가 낮은 노래 먼저