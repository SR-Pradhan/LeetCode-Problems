class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       
        HashMap<String, List<String>> map = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();

         int n = strs.length;

        for(int i = 0; i < n; i++){
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);

            String key = new String(arr);

            if(!map.containsKey(key)){
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(strs[i]);
        }

        for(List<String> value : map.values()){
            ans.add(value);

        }
        return ans; 
    }
}