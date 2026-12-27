class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int count = requests[0];
        for(int i = 1;i<requests.length;i++) {
            count += Math.abs(requests[i-1]-requests[i]);
        }
        return count;
    }
}