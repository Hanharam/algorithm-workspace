class Solution {
    public int[] solution(int[] answers) {
        
        int[] p1 = new int[]{1, 2, 3, 4, 5};
        int[] p2 = new int[]{2, 1, 2, 3, 2, 4, 2, 5};
        int[] p3 = new int[]{3, 3, 1, 1, 2, 2, 4, 4, 5, 5};
        
        int[] score = new int[3];
        
        for(int i = 0; i < answers.length; i++) {
            if(answers[i] == p1[i % p1.length]) score[0]++;
            if(answers[i] == p2[i % p2.length]) score[1]++;
            if(answers[i] == p3[i % p3.length]) score[2]++;
        }
        
        int max = 0;
        int maxNum = 0;
        for(int i = 0; i < 3; i++) {            
            if(max < score[i]) {
                maxNum = 1;
                max = score[i];
            }
            else if(max == score[i]) maxNum++;
        }
        
        int[] answer = new int[maxNum];
        
        int cnt = 0;
        for(int i = 0; i < 3; i++) {
            if(max == score[i]) {
                answer[cnt++] = i + 1;
            }
        }
        return answer;
    }
}