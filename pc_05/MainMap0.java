package pc_05;

import java.util.LinkedHashMap;
import java.util.Map;

public class MainMap0 {
    static Map<String, Integer> frequencies(String[] words){
        Map<String, Integer> map = new LinkedHashMap<>();
        for(String word : words){
            if(map.get(word) == null){
                map.put(word, 1);
            }else{
                map.put(word, map.get(word) + 1);
            }
        }

        return map;
    }

    static String mostFrequent(Map<String, Integer> frequencies){
        String best=null;
        int bestCount = -1;
        for(Map.Entry<String, Integer> entry : frequencies.entrySet()){
            if(entry.getValue() > bestCount){
                bestCount = entry.getValue();
                best = entry.getKey();
            }
        }

        return best;
    }

    public static void main(String[] args) {
        String[] words = {"sol", "luna", "sol", "luna"};
        Map<String, Integer> cadena = frequencies(words);
        String best = mostFrequent(cadena);
        System.out.println(cadena);
        System.out.println(best);
    }

}
