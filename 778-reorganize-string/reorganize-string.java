class Solution {
    public String reorganizeString(String s) {

        // Keep a count of all the character in the array
        Map<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c,0)+1);
        }

        int maxFreq=0;
        char maxChar=' ';

        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxChar = entry.getKey(); // Optional: keeps track of the key
            }
        } 

        // If maxFreq is greater than s.length+`1 / 2 return empty as not possible; 
        if((s.length()+1)/2 < maxFreq ) return "";

        char[] res = new char[s.length()];

        int idx = 0;

        for (int i = 0; i < maxFreq; i++) {
            res[idx] = maxChar;
            idx += 2;
        }

        map.remove(maxChar);
        
        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            char c = entry.getKey();
            int v = entry.getValue();

            for( int freq = 0; freq<v;freq++){
                if(idx>= res.length)  idx = 1;

                res[idx] = c;
                idx +=2;
            } 
            
        }
        return new String(res);
        
    }
}