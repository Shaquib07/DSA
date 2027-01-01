class Solution {
    public int firstUniqChar(String s) {
        Optional<Map.Entry<Character,Long>> ans=s.chars()
        .mapToObj(ch->(char)ch)
        .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(m->m.getValue()==1).findFirst();

        if(ans.isPresent())
          return s.indexOf(ans.get().getKey());

        return -1;
    }
}