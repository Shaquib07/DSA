class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
          return false;

        // Map<Character,Integer> sfreq= new HashMap<>();
        // Map<Character,Integer> tfreq= new HashMap<>();
        // for(int i=0;i<s.length();i++){
        //     char schar=s.charAt(i);
        //     char tchar=t.charAt(i);
        //     sfreq.put(schar,sfreq.getOrDefault(schar,0)+1);
        //     tfreq.put(tchar,tfreq.getOrDefault(tchar,0)+1);
        // }  

        // for(Map.Entry<Character,Integer> entry: sfreq.entrySet()){
        //     if(!entry.getValue().equals(tfreq.get(entry.getKey())))
        //       return false;
        // }
        // return true;


        int [] alphabet = new int [26];
        for(int i=0;i<s.length();i++){
            alphabet[s.charAt(i)-'a']++;
        }
        for(int i=0;i<t.length();i++){
            alphabet[t.charAt(i)-'a']--;
        }

        for(int i: alphabet){
            if(i!=0)
             return false;
        }
        return true;
    }
}