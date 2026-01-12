package Questions;

import java.util.Stack;

public class Q14 {
    public static void main(String[] args) {

        String word = "(){}[]";

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty() || stack.pop() != '(') {
                    System.out.println(false);
                }
            } else if (ch == '}') {
                if (stack.isEmpty() || stack.pop() != '{') {
                    System.out.println(false);
                }
            } else if (ch == ']') {
                if (stack.isEmpty() || stack.pop() != '[') {
                    System.out.println(false);
                }
            }
        }
        System.out.println(stack.isEmpty());

//        Map<String, String> map = new HashMap<>();
//        map.put(")", "(");
//        map.put("}", "{");
//        map.put("]", "[");
//
//        Stack<String> stack = new Stack<>();
//
//        String[] sentence = word.split("");
//
//        for (int i = 0; i < sentence.length; i++) {
//            if (map.containsKey(sentence[i])) {
//                if (!stack.empty() && stack.peek().equals(map.get(sentence[i]))) {
//                    stack.pop();
//                } else {
//                    System.out.println(false);
//                }
//            } else {
//                stack.push(sentence[i]);
//            }
//        }
//        System.out.println(stack.empty());
    }
}
