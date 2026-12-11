class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        for (int i : stones) {
            maxHeap.offer(i);
        }

        while (maxHeap.size() > 1) {
            Integer heaviest = maxHeap.poll();
            Integer secondHeaviest = maxHeap.poll();
            if (heaviest > secondHeaviest) {
                maxHeap.add(heaviest - secondHeaviest);
            }
        }

        return (maxHeap.size() == 0) ? 0 : maxHeap.peek();
    }
}
