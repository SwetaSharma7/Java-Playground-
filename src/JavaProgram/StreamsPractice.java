package JavaProgram;

import java.util.*;
import java.util.stream.Collectors;

public class StreamsPractice {
    public List<Integer> evenSquares(List<Integer> nums) {
       return nums.stream()
                .filter(n -> n%2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    public long countStartingWith(List<String> words, char ch) {
        return words.stream()
                .filter(s -> s.startsWith(String.valueOf(ch))).count();
    }

    public Optional<Integer> maxValue(List<Integer> nums) {
        return nums.stream()
                .max((a, b) -> Integer.compare(a,b));
    }

    public Map<Character, Long> charFrequency(String a) {
        return a.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()
                ));
    }

    public String joinUpper(List<String> st) {
        return st.stream()
                .map(s -> s.toUpperCase())
                .collect(Collectors.joining(", "));
    }

    public static void main(String[] args) {
        StreamsPractice obj = new StreamsPractice();

        System.out.println(obj.evenSquares(List.of(1, 2, 3, 4, 5, 6)));                         // [4, 16, 36]
        System.out.println(obj.evenSquares(List.of(1, 3, 5)));                                  // []
        System.out.println(obj.countStartingWith(List.of("apple", "avocado", "banana", "Apricot"), 'a')); // 2
        System.out.println(obj.countStartingWith(List.of(), 'a'));                              // 0
        System.out.println(obj.maxValue(List.of(3, 9, 2)));                                     // Optional[9]
        System.out.println(obj.maxValue(List.of()));                                            // Optional.empty
        System.out.println(obj.charFrequency("banana"));                                        // {a=3, b=1, n=2}
        System.out.println(obj.charFrequency(""));                                              // {}
        System.out.println(obj.joinUpper(List.of("ravi", "anu", "meera")));                     // RAVI, ANU, MEERA
        System.out.println(obj.joinUpper(List.of()));                                           //   (empty string)
    }
}
