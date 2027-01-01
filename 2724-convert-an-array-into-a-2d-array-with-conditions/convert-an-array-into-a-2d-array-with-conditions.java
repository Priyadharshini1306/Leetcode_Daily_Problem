class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i:nums) {
            map.put(i,map.getOrDefault(i,0)+1);
        }
        List<List<Integer>> ans = new ArrayList<>();
        while(!map.isEmpty()) {
            List<Integer> l = new ArrayList<>();
            for(int i:map.keySet()) {
                l.add(i);
                map.put(i,map.get(i)-1);
            }
            Iterator<Integer> it = map.keySet().iterator();

            while(it.hasNext()) {
                int key = it.next();

                if(map.get(key) == 0) {
                    it.remove();
                }
            }
            ans.add(l);
        }
        return ans;
    }
}