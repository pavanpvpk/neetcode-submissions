class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
    int[] results = new int[nums.length - k + 1];   // one answer per window
    PriorityQueue<Integer> pq =
        new PriorityQueue<>((a, b) -> Integer.compare(nums[b], nums[a]));

    for (int right = 0; right < nums.length; right++) {
        pq.offer(right);                             // 1. add the new index

        while (pq.peek() < right - k + 1) {          // 2. drop tops that left the window
            pq.poll();
        }

        if (right >= k - 1) {                        // 3. window is full
            results[right - k + 1] = nums[pq.peek()];
        }
    }
    return results;
}
}
