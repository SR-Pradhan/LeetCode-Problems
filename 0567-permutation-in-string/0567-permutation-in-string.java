class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        
        int[] freq1 = new int[26];

        if(n > m) return false;

        for(int i = 0 ; i < n; i++){
            freq1[s1.charAt(i) - 'a']++;
        }

        for(int k = 0; k <= m - n; k++){
            int[] freq2 = new int[26];
            for(int l = k; l < k + n; l++){
              freq2[s2.charAt(l) - 'a']++;   
            }
            if(Arrays.equals(freq1, freq2)) return true;
        }

        return false;

        // int left = 0;
        // int right = 0;

        // for(int i = 0; i < n; i++){
        //     freq[s1.charAt(i) - 'a']++;
        // }

        // while(right < m){
        //     freq[s2.charAt(right) - 'a']--;

        //     if((right - left + 1) > n){
        //        freq[s2.charAt(left) - 'a']++;
        //        left++;
        //     }

        //     if((right - left + 1) == n){
        //         boolean check = true;
        //         for(int i = 0; i < 26; i++){
        //             if(freq[i] != 0){
        //                 check =  false;
        //                 break;
        //             } 
        //         }
        //         if(check) return true;
        //     }
        //     right++;
        // }
        // return false;
    }
}