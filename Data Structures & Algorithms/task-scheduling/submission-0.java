class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] charMap = new int[26];

        int max = 0;

        for(char task : tasks) {
            charMap[task - 'A']++;
            max = Math.max(max, charMap[task - 'A']);
        }


        int maxCount = 0;

        for(int c : charMap) {
            if(c == max) {
                maxCount++;
            }
        }

        return Math.max(tasks.length, (max-1)*(n+1)+maxCount);


        
    }
}
