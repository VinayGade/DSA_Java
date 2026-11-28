package hashing;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstUnique {

    static int firstUniqChar(String s) {
        int n = s.length();
        int index = -1;
        Map<Character, Integer> visit = new LinkedHashMap<>();

        for(int i=0; i<n; i++){
            char c = s.charAt(i);
            if(visit.containsKey(c)){
                visit.put(c, -1);
            }else{
                visit.put(c, i);
            }
        }

        for(Map.Entry<Character, Integer> entry : visit.entrySet()){
            int idx = entry.getValue();
            if(idx > -1){
                index = idx;
                break;
            }
        }
        return index;
    }

    public static void main(String[] args) {

        String s = "loveleetcode";

        int x = firstUniqChar(s);

        System.out.println(x);
    }
}
