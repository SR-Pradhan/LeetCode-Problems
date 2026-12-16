class Solution {
    public boolean isPalindrome(String s) {

        String str = s.trim().toLowerCase();
  
        int n = str.length();

        int left = 0;
        int right = n - 1;

        boolean isPalindrom = true;

        while(left <= right){
            char ch1 = str.charAt(left);
            char ch2 = str.charAt(right);

            if(!Character.isLetterOrDigit(ch1)){
                left++;
                continue;
            }

            if(!Character.isLetterOrDigit(ch2)){
                right--;
                continue;
            }

            if(ch1 != ch2){
                isPalindrom = false;
                break;
            }
            left++;
            right--;
        }

        return isPalindrom;
    }
}