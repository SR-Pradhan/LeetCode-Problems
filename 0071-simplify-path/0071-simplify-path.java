class Solution {
    public String simplifyPath(String path) {
        String[] parts = path.split("/");
        Stack<String> stk = new Stack<>();
        StringBuilder ans = new StringBuilder();


        for(int i = 0; i < parts.length; i++){
            if(parts[i].equals(".") || parts[i].equals("")) continue;
            else if(parts[i].equals("..")){
                if(!stk.isEmpty()){
                    stk.pop();
                }
            }else{
                stk.push(parts[i]);
            }
        }

        for(String str : stk){
            ans.append("/").append(str);
        }

        return ans.length() == 0 ? "/" : ans.toString();
        
    }
}