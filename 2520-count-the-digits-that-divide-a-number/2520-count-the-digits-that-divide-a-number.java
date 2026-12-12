class Solution {
    public int countDigits(int num) {
        int count = 0;

        int org = num;

        while(num > 0){
            int digit = num % 10;
            num /= 10;

            if(org % digit == 0) count++;
        }
        return count;
    }
}