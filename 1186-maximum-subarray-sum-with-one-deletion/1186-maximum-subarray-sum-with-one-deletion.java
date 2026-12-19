class Solution {
    public int maximumSum(int[] arr) {
        int noDel = arr[0];
        int oneDel = Integer.MIN_VALUE;
        int res = arr[0];

        for(int i = 1; i < arr.length; i++){
            int prevNoDel = noDel;
            int prevOneDel = oneDel;

            noDel = Math.max(noDel + arr[i], arr[i]);

            int x;
            if(prevOneDel == Integer.MIN_VALUE){
                x = arr[i];
            }
            else{
                x = prevOneDel + arr[i];
            }
            oneDel = Math.max(x, prevNoDel);

            res = Math.max(res, Math.max(noDel, oneDel));
        }
        return res;
    }
}