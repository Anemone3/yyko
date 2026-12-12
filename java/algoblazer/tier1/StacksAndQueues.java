/*
    by: s_ariku
    @codewars ref: https://algoblazer.com/learn/category/stacks-queues
*/

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public class StacksAndQueues {
    public boolean isValidParentheses(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        Map<Character, Character> map = Map.of(
                '(', ')',
                '{', '}',
                '[', ']');

        for (char element : s.toCharArray()) {
            if (map.containsKey(element)) {
                stack.push(element);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }

                if (map.get(stack.pop()) != element) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}