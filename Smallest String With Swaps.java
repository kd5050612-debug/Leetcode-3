class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];

        for(int i = 0; i < n; i++){
            parent[i] = i;
        }
        for(List<Integer> pair: pairs){
            union(parent, pair.get(0), pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            int root = find(parent, i);
            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        StringBuilder result = new StringBuilder();

        for(int i = 0; i < n; i++){
            int root = find(parent, i);
            result.append(map.get(root).poll());
        }

        return result.toString();
    }
    private int find(int[] parent, int x){
        if(parent[x] != x){
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
    private void union(int[] parent, int a, int b){
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if(rootA != rootB){
            parent[rootA] = rootB;
        }
    }
}
