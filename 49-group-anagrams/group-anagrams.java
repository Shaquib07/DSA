class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,Integer> result=new HashMap<>();
        List<List<String>> sublists= new ArrayList<>();
        int index;
        for(index=0;index<strs.length;index++){
            char [] tempStr=strs[index].toCharArray();
            Arrays.sort(tempStr);
            String sortedString=String.valueOf(tempStr);
            if(!result.containsKey(sortedString)){
                result.put(sortedString,sublists.size());
                sublists.add(new ArrayList<String>());
            } 
            sublists.get(result.get(sortedString)).add(strs[index]);
        }
        return sublists;
    }
}