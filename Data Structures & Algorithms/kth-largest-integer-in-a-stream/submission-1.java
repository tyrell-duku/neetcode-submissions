class KthLargest {

    private final PriorityQueue<Integer> minHeap;
    private final List<Integer> numss;
    private final int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        numss = new ArrayList<>();
        minHeap = new PriorityQueue<>();
        for (Integer i : nums) {
            numss.add(i);
            minHeap.offer(i);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
    }
    
    public int add(int val) {
        minHeap.offer(val);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
            return minHeap.peek();
    }
}
