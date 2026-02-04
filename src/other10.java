import java.util.ArrayDeque;

public class other10 {
    public static void main(String[] args) {

        //11
        System.out.println("11 basic offer/peek/poll");
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("peek: " + queue.peek());

        while (!queue.isEmpty()) {
            System.out.println("poll: " + queue.poll());
        }
        System.out.println();


        //12
        System.out.println("12 stack behavior");
        ArrayDeque<String> stack = new ArrayDeque<>();

        stack.push("first");
        stack.push("second");
        stack.push("third");

        while (!stack.isEmpty()) {
            System.out.println("pop:" + stack.pop());
        }
        System.out.println();


        //13
        System.out.println("13 add first/last");
        ArrayDeque<Integer> deque1 = new ArrayDeque<>();

        deque1.addFirst(2);
        deque1.addFirst(1);
        deque1.addLast(3);
        deque1.addLast(4);

        for (int n : deque1) {
            System.out.print(n + " ");
        }
        System.out.println("\n");


        //14
        System.out.println("14 offer first/last return value");
        ArrayDeque<Integer> deque2 = new ArrayDeque<>();

        System.out.println(deque2.offerFirst(100));
        System.out.println(deque2.offerLast(200));

        System.out.println(deque2);
        System.out.println();


        //15
        System.out.println("15 peek variants");
        ArrayDeque<String> deque3 = new ArrayDeque<>();
        deque3.add("A");
        deque3.add("B");
        deque3.add("C");

        System.out.println("peek(): " + deque3.peek());
        System.out.println("peekFirst():" + deque3.peekFirst());
        System.out.println("peekLast(): " + deque3.peekLast());

        deque3.clear();
        System.out.println("empty peek():" + deque3.peek());
        System.out.println();


        //16
        System.out.println("16 poll variants");
        ArrayDeque<Integer> deque4 = new ArrayDeque<>();
        deque4.add(1);
        deque4.add(2);
        deque4.add(3);

        while (!deque4.isEmpty()) {
            System.out.println("poll(): " + deque4.poll());
        }
        System.out.println();


        //17
        System.out.println("17 remove first/last occurrence");
        ArrayDeque<String> deque5 = new ArrayDeque<>();
        deque5.add("a");
        deque5.add("b");
        deque5.add("c");
        deque5.add("b");
        deque5.add("a");

        deque5.removeFirstOccurrence("b");
        System.out.println(deque5);

        deque5.removeLastOccurrence("a");
        System.out.println(deque5);
        System.out.println();


        //18
        System.out.println("18 isEmpty & size");
        ArrayDeque<Integer> deque6 = new ArrayDeque<>();

        deque6.add(1);
        System.out.println("size:" + deque6.size() + ", isEmpty: " + deque6.isEmpty());

        deque6.remove();
        System.out.println("size: " + deque6.size() + ", isEmpty: " + deque6.isEmpty());
        System.out.println();


        //19
        System.out.println("19 clear deque");
        ArrayDeque<String> deque7 = new ArrayDeque<>();
        deque7.add("X");
        deque7.add("Y");

        deque7.clear();
        System.out.println("peek(): " + deque7.peek());
        System.out.println("isEmpty(): " + deque7.isEmpty());
        System.out.println();


        //20
        System.out.println("20 palindrome check");
        String word = "level";
        ArrayDeque<Character> chars = new ArrayDeque<>();

        for (char c : word.toCharArray()) {
            chars.addLast(c);
        }

        boolean isPalindrome = true;

        while (chars.size() > 1) {
            if (chars.pollFirst() != chars.pollLast()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println(word + " is palindrome: " + isPalindrome);
    }
}
