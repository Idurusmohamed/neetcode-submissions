class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;

        // 1.count occurences of each number
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);

        }

        // 2. buckets[f] stores all numbers with frequency f
        List <Integer>[] buckets = new List[n + 1];
        for (int i = 0; i <= n; i++) {
            buckets[i] = new ArrayList<>();
        }
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            buckets[freq].add(num);
        }

        // 3. Collect top k elements starting from the highest Frequency
        int[] result = new int[k];
        int idx = 0;
        for (int freq = n; freq >= 1 && idx < k; freq--) {
            for (int num : buckets[freq]) {
                result[idx++] = num;
                if(idx == k) {
                    break;
                }
            }
        }

    return result; 

    }

    
}
