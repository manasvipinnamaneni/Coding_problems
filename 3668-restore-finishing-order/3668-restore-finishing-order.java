class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int f = friends.length;
        int k = 0;
        int[] res = new int[f];
        for(int i = 0; i < order.length; i++) {
            for(int j = 0; j < f; j++) {
                if(order[i] == friends[j]) {
                    res[k++] = order[i];
                    break;
                }
            }
        }
        return res;
    }
}