package pc_05;
/*
 * CC-232 - Semana 10: Set, duplicados y selección de implementación.
 */
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class MapSet1 {
    // TODO(alumno): retornar el primer valor repetido o null si no existe.
    // Complejidad esperada: O(n) usando HashSet.
    static Integer firstDuplicate(int[] values) {
        Set<Integer> vistos = new HashSet<>();
        for(int val : values){
            if(!vistos.add(val)){
                return val;
            }
        }
        return null;
    }

    static Set<Integer> uniqueSorted(int[] values) {
        Set<Integer> limpio = new TreeSet<>();
        for(int val : values){
            limpio.add(val);
        }

        return limpio;
    }

    static String chooseImplementation(boolean needsOrder, boolean needsMinimum) {
        if(needsOrder || needsMinimum){
            return "TreeSet, arbol ordenado";
        }
        return "HashSet, máxima velocidad";
    }

    public static void main(String[] args) {
        int[] values = {7, 2, 9, 4, 2, 8};
        try {
            System.out.println("primer duplicado=" + firstDuplicate(values) + " (esperado: 2)");
            System.out.println("ordenados=" + uniqueSorted(values) + " (esperado: [2, 4, 7, 8, 9])");
            System.out.println(chooseImplementation(false, false));
            System.out.println(chooseImplementation(true, true));
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
    }
}