class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> hashset= new HashSet<>();
        int i, maxLen = 0, n=s.length();
        for(String word : wordDict){
            maxLen= Math.max(maxLen,word.length());
            hashset.add(word);
        }
        boolean [] bool = new boolean[n+1];
        bool[0]=true;
        for(i=1;i<=n;i++){
            for(int j=i-1;j>=Math.max(0,i-maxLen); j--){
                if(bool[j] && hashset.contains(s.substring(j,i))){
                    bool[i]=true;
                    break;
                }
            }
        }
        return bool[n];
    }
}