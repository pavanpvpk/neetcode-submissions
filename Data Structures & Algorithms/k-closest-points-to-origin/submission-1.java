class Solution {
    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((p0,p1) -> Integer.compare(dist(p1), dist(p0)));

        for(int[] point : points) {
            pq.offer(point);
            if(pq.size() > k) {
                pq.poll();
            }
        }

        int[][] result = new int[k][];

        for(int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }

        return result;
    }


    private int dist(int[] p) {
        return p[0]*p[0] + p[1]*p[1];
    }
}
