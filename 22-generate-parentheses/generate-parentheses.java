class Solution {
    public void createParenthesis(int n,int open,int close,String str,List<String> ans){
        if(str.length()==2*n){
            ans.add(str);
            return;
        }
        if(open<n){
            createParenthesis(n,open+1,close,str+"(",ans);
        }
        if(close<open){
            createParenthesis(n,open,close+1,str+")",ans);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans =new ArrayList<>();
        createParenthesis(n,0,0,"",ans);
        return ans;
    }
}