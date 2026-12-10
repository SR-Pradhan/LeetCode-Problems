class Solution {
    public int helper(int num){

        if(num < 10) return num;

        int sum = 0;
        while(num > 0){
            int digit = num % 10;
            num /= 10;
            sum += digit;
        }
        return helper(sum);
    }
    public int addDigits(int num) {
        return helper(num);
    }
}