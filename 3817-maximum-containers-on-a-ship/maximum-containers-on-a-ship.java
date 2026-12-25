class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        n = n * n;
        int count = 0;
        int weight = 0;
        for(int i = 0;i<n;i++) {
            weight += w;
            count++;
            if(weight==maxWeight) return count;
            if(weight>maxWeight) return count-1;
        }
        return count;
    }
}