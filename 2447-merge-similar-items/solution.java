class Solution {
    public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        Map<Integer, Integer> map = new TreeMap<>();
        
        // 1. Put all elements from items1 into the map
        for (int[] item : items1) {
            int value = item[0];
            int weight = item[1];
            map.put(value, weight);
        }
        
        // 2. Put elements from items2. If the value already exists, ADD the weights together.
        for (int[] item : items2) {
            int value = item[0];
            int weight = item[1];
            
            // getOrDefault returns the current weight if present, or 0 if it's a new value
            map.put(value, map.getOrDefault(value, 0) + weight);
        }
        List<List<Integer>> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            result.add(Arrays.asList(entry.getKey(), entry.getValue()));
        }
        
        return result;
    }
}
