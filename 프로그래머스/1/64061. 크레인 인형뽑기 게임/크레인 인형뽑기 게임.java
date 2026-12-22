import java.util.*;

class Solution {
    public int solution(int[][] board, int[] moves) {
        int answer = 0;
        
        Deque<Integer> stack = new ArrayDeque<>();
        
        for(int idx : moves) {
            int type = pick(board, idx, board.length);
            if(type == 0) continue;
            
            if(stack.isEmpty() || stack.peekLast() != type) stack.addLast(type);
            else if(stack.peekLast() == type) {
                answer += 2;
                stack.pollLast();
            }
        }
        
        return answer;
    }
    
    public int pick(int[][] board, int idx, int n) {
        int answer = 0;
        for(int i = 0; i < n; i++) {
            if(board[i][idx - 1] != 0) {
                answer = board[i][idx - 1];
                board[i][idx - 1] = 0;
                return answer;
            }
        }
        return 0;
    }
}