import java.util.HashMap;
import java.util.Map;

public class FrequencyOfElements {
    public static void printFrequencies(int[] arr) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int i : arr) {
            freqMap.put(i, freqMap.getOrDefault(i, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            System.out.println("Element: " + entry.getKey() + " Frequency: " + entry.getValue());
        }
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3, 4};
        printFrequencies(arr);
    }
}

