class Solution {
    public int firstUniqChar(String s) {
        /*Stream API Sol
        Optional<Map.Entry<Character,Long>> ans=s.chars()
        .mapToObj(ch->(char)ch)
        .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(m->m.getValue()==1).findFirst();

        if(ans.isPresent())
          return s.indexOf(ans.get().getKey());

        return -1;*/

        int [] alpha= new int[26];
        int i,n=s.length();
        for(i=0;i<n;i++){
            alpha[s.charAt(i)-'a']++;
        }

        for(i=0;i<n;i++){
            if(alpha[s.charAt(i)-'a']==1)
            return i;
        }
        return -1;
    }
}