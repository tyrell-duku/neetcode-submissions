class Solution {

    private static final Point ORIGIN = new Point(0,0);

    public record Point(int x, int y) {
        public double distanceFromPoint(Point p2) {
            return Math.sqrt(Math.pow(x - p2.x(), 2) + Math.pow((y - p2.y()), 2));
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        int[][] answer = new int[k][2];
        PriorityQueue<Point> maxHeap = new PriorityQueue<>((a,b) -> Double.compare(b.distanceFromPoint(ORIGIN), a.distanceFromPoint(ORIGIN)));
        for (int[] ps : points) {
            Point p = new Point(ps[0], ps[1]);
            maxHeap.offer(p);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        for (int i = 0; i < k; i++) {
            if (!maxHeap.isEmpty()) {
                Point p = maxHeap.poll();
                answer[i] = new int[]{p.x(), p.y()};
            }
        }
        return answer;
    }
}
