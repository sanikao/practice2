import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        //1
        System.out.println("1.unique integers");
        int[] numbers = {1, 2, 2, 3, 4, 4, 4, 5};
        HashSet<Integer> uniqueNumbers = new HashSet<>();

        for (int n : numbers) {
            uniqueNumbers.add(n);
        }
        System.out.println(uniqueNumbers);
        System.out.println();


        //2
        System.out.println("2.check membership");
        HashSet<String> allowedUsers = new HashSet<>();
        allowedUsers.add("Sanira");
        allowedUsers.add("Sanikao");
        allowedUsers.add("Sanishka");

        System.out.println(isAllowed(allowedUsers, "Sanira"));
        System.out.println(isAllowed(allowedUsers, "Sanikao"));
        System.out.println();


        //3
        System.out.println("3 set size & emptiness");
        HashSet<Integer> numbersSet = new HashSet<>();
        numbersSet.add(10);
        numbersSet.add(20);
        numbersSet.add(30);

        System.out.println("size: " + numbersSet.size());
        numbersSet.clear();
        System.out.println("is empty: " + numbersSet.isEmpty());
        System.out.println();


        //4
        System.out.println("4 remove elements");
        HashSet<String> names = new HashSet<>();
        names.add("Shane");
        names.add("Ilya");
        names.add("Svetlana");
        names.add("Scott");
        names.add("Kip");

        boolean removed = names.remove("Svetlana");
        System.out.println("removed successfully: " + removed);
        System.out.println(names);
        System.out.println();


        //5
        System.out.println("5 bulk add (addAll)");
        HashSet<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);

        HashSet<Integer> set2 = new HashSet<>();
        set2.add(3);
        set2.add(4);
        set2.add(5);

        set1.addAll(set2);
        System.out.println(set1);
        System.out.println();


        //6
        System.out.println("6 bulk remove (removeAll)");
        HashSet<Integer> setA = new HashSet<>();
        setA.add(1);
        setA.add(2);
        setA.add(3);
        setA.add(4);

        HashSet<Integer> setB = new HashSet<>();
        setB.add(3);
        setB.add(4);

        setA.removeAll(setB);
        System.out.println(setA);
        System.out.println();


        //7
        System.out.println("7 retain common (retainAll)");
        HashSet<Integer> setX = new HashSet<>();
        setX.add(1);
        setX.add(2);
        setX.add(3);

        HashSet<Integer> setY = new HashSet<>();
        setY.add(2);
        setY.add(3);
        setY.add(4);

        setX.retainAll(setY);
        System.out.println(setX);
        System.out.println();


        //8
        System.out.println("8 contains all (containsAll)");
        HashSet<Integer> setC = new HashSet<>();
        setC.add(1);
        setC.add(2);
        setC.add(3);

        HashSet<Integer> setD = new HashSet<>();
        setD.add(2);
        setD.add(3);

        if (setC.containsAll(setD)) {
            System.out.println("set C contains all elements of set D");
        } else {
            System.out.println("set C does NOT contain all elements of set D");
        }
        System.out.println();


        //9
        System.out.println("9 deduplicate Words");
        String sentence = "i love puppies and i love kittens";
        String[] words = sentence.split(" ");
        HashSet<String> uniqueWords = new HashSet<>();

        for (String word : words) {
            uniqueWords.add(word);
        }
        System.out.println(uniqueWords);
        System.out.println();


        //10
        System.out.println("10 case insensitive unique words");
        String[] mixedWords = {"Apple", "apple", "APPLE", "Banana", "BANANA"};
        HashSet<String> caseInsensitiveSet = new HashSet<>();

        for (String word : mixedWords) {
            caseInsensitiveSet.add(word.toLowerCase());
        }
        System.out.println(caseInsensitiveSet);
    }

    private static boolean isAllowed(HashSet<String> allowedUsers, String sanikao) {
        return false;
    }

}


