package pc_05;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class MainSet1 {
    static Integer firstDuplicate(int[] values){
        Set<Integer> cet = new HashSet<>();
        for(int val: values){
            if(!cet.add(val)){
                return val;
            }
        }
        return null;
    }

    static Set<Integer> orden(int[] values){
        Set<Integer> limpio = new TreeSet<>();
        for(int val: values){
            limpio.add(val);
        }

        return limpio;
    }

    static String chooseImplementation(boolean orden, boolean minimo){
        if(orden || minimo){
            return "TreeSet, arbol odenado";
        }
        return "HashSet, maxima velocidad";
    }
}
