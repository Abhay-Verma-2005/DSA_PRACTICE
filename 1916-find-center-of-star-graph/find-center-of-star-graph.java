class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<HashSet<Integer>> graph= new ArrayList<>();
        int n=edges.length+1;
        int[] in= new int[n];
        for(int[] ele:edges){
            in[ele[0]-1]++;
            in[ele[1]-1]++;
        }
        for(int i=0;i<n;i++){
            if(in[i]==n-1){
                return i+1;
            }
        }
        return -1;
    }
}