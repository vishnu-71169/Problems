class Solution {
    public int findCenter(int[][] edges) {
        int star = 0;
        int dummy1 = edges[0][0];
        int dummy2 = edges[0][1];
        if(dummy1 == edges[1][1] || dummy1 == edges[1][0]) return dummy1;
        else return dummy2;
    }
}