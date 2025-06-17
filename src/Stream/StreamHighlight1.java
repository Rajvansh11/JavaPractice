//package Stream;
//
//import java.util.Arrays;
//import java.util.Comparator;
//import java.util.List;
//import java.util.stream.Collectors;
//
//public class StreamHighlight1 {
//    public static void main(String[] args) {
//
//
//    }
//
//    public static String findTheLongestString()
//    {
//        List<String> strings = Arrays.asList("cat", "elephant", "tiger", "lion");
//        strings.stream().map(s->)
//    }
//
//
////unable to do!!
//    public static List<Integer> sortIntegerListInDescOrder() {
//        List<Integer> numbers = Arrays.asList(5, 1, 8, 2, 3);
//
//        return null;
//    }
//
//    public static List<String> findNamesStartingWithA() {
//        List<String> names = Arrays.asList("Alice", "Bob", "Angela", "Tom", "Andrew");
//        List<String> namesStartingWithA = names.stream()
//                .filter(s -> s.charAt(0) == 'A')
//                .toList();
//        System.out.println("names starting with A -> " + namesStartingWithA);
//        return namesStartingWithA;
//    }
//
//    public static List<String> convertWordsToUppercase() {
//        List<String> words = Arrays.asList("apple", "banana", "cherry");
//        List<String> upperCaseWords = words.stream()
//                .map(s -> s.toUpperCase()).toList();
//        System.out.println("upper case words -> " + upperCaseWords);
//        return upperCaseWords;
//    }
//
//    public static List<Integer> findEvenNumbersInList() {
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        List<Integer> evenNos = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
//        System.out.println("even nos in the list are -> " + evenNos);
//        return evenNos;
//    }
//
//
//    public static String convertTheFirstTwoCharactersOfWordToUpperCase() {
//        String s = "hello my name is priyank who are you";
//        String ans = Arrays.stream(s.split(" "))
//                .map(str ->
//                        String.valueOf(str.charAt(0)).toUpperCase()
//                                + String.valueOf(str.charAt(1)).toUpperCase()
//                                + str.substring(2) + " "
//                )
//                .collect(Collectors.joining());
//        System.out.println("string after capitalizing first two characters -> " + ans);
//        return ans;
//    }
//}