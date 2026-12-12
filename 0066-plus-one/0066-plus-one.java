class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int cr = 1;
        for(int i=n-1;i>=0;i--){
            int sum = digits[i] + cr;
             digits[i] = sum % 10;
             cr = sum / 10;
             if(cr == 0){
                return digits;
             }
        }
        int res[] = new int [n+1];
        res[0] = 1;
        return res;
    }
}