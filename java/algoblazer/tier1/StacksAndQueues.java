/*
    by: s_ariku
    @codewars ref: https://algoblazer.com/learn/category/stacks-queues
*/

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Queue;
import java.util.function.Function;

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

    public String reduceString(String s) {
        if (s.length() <= 1) {
            return s;
        }
        char[] ch = s.toCharArray();
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < ch.length; i++) {
            char current = ch[i];

            if (stack.isEmpty()) {
                stack.push(current);
                continue;
            }
            char eltope = stack.peek();
            int n = Math.abs(eltope - current);

            if (!(n == 1 || n == 25)) {
                stack.push(current);
            } else {
                stack.pop();
            }
        }

        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty()) {
            sb.append(stack.removeLast());
        }

        return sb.toString();
    }

    public int totalAfterOperations(String[] operations) {
        /*
         * Recibo operaciones, almacenare en una pila cada valor recibido, pero si es
         * C -> remuevo , D -> Sumo los 2 ultimos valores y agrego a la Pila.
         * _ -> Agrego el valor obtenido de operations
         * Al final el resultado de la lista se tendra que hacer una suma completa
         */

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < operations.length; i++) {
            switch (operations[i]) {
                case "C":
                    if (!stack.isEmpty()) {
                        stack.pop();
                    }
                    break;

                case "+":
                    if (stack.size() >= 2) {
                        int temp = stack.pop();
                        int peek = stack.peek();
                        int val = temp + peek;

                        stack.push(temp);
                        stack.push(val);
                    }
                    break;
                case "D":
                    if (!stack.isEmpty()) {
                        int peek = stack.peek();
                        int val = 2 * peek;
                        stack.push(val);
                    }
                    break;
                default:
                    int res = Integer.parseInt(operations[i]);
                    stack.push(res);
                    break;
            }
        }
        return stack.stream().reduce(0, (acc, value) -> acc + value);
    }

    public int evaluateTokens(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < tokens.length; i++) {
            String element = tokens[i];

            switch (element) {
                case "+" -> {
                    if (stack.size() >= 2) {
                        int last = stack.pop();
                        int peek = stack.pop();
                        int value = peek + last;
                        stack.push(value);
                    }
                }
                case "-" -> {
                    if (stack.size() >= 2) {
                        int last = stack.pop();
                        int peek = stack.pop();
                        int value = peek - last;
                        stack.push(value);
                    }
                }
                case "*" -> {
                    if (stack.size() >= 2) {
                        int last = stack.pop();
                        int peek = stack.pop();
                        int value = peek * last;
                        stack.push(value);
                    }
                }
                case "/" -> {
                    if (stack.size() >= 2) {
                        int last = stack.pop();
                        int peek = stack.pop();

                        int value = peek / last;
                        stack.push(value);
                    }
                }
                default -> {
                    int res = Integer.parseInt(element);
                    stack.push(res);
                }
            }
        }
        return stack.pop();
    }

<<<<<<< HEAD
    public String finalString(String[] commands) {

        record Keys(int action, String value) {
        }
        Function<String, Keys> getType = (value) -> {
            if (value.startsWith("type")) {
                return new Keys(0, value.substring(4).strip());
            }
            return new Keys(1, value);
        };

        Deque<String> stack = new ArrayDeque<>();
        Deque<String> history = new ArrayDeque<>();
        for (int i = 0; i < commands.length; i++) {
            Keys val = getType.apply(commands[i]);
            switch (val.action()) {
                case 0 -> {
                    String letter = val.value();
                    stack.push(letter);
                    history.clear();
                }
                case 1 -> {
                    if (val.value().equals("undo") && !stack.isEmpty()) {
                        history.push(stack.pop());
                    }

                    if (val.value().equals("redo") && !history.isEmpty()) {
                        stack.push(history.pop());
                    }
                }
            }
        }
        return String.join("", stack.reversed());
    }

    public int[] removalOrder(int n) {
        Queue<Integer> queue = new ArrayDeque<>();
        int[] result = new int[n];

        for (int i = 1; i <= n; i++) {
            queue.offer(i);
        }

        int index = 0;

        while (!queue.isEmpty()) {
            queue.offer(queue.poll());
            result[index++] = queue.poll();
        }

        return result;
=======
    public String expandRepeats(String s) {
        /*
         * Debo usar Pila
         * Empezare desde el final y encontrar [, para iniciar alli mi recursion
         * 
         */
        Deque<String> stack = new ArrayDeque<>();

        for (int i = s.length() - 1; i >= 0; i--) {
            char element = s.charAt(i);
            if (element == '[') {
                StringBuilder sb = new StringBuilder();

                while (!stack.isEmpty() && !stack.peek().equals("]")) {
                    sb.append(stack.pop());
                }

                stack.pop();

                int end = i;

                while (i > 0 && Character.isDigit(s.charAt(i - 1))) {
                    i--;
                }
                int number = Integer.parseInt(s.substring(i, end));

                stack.push(sb.toString().repeat(number));
            } else {
                stack.push(String.valueOf(element));
            }
        }
        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }

    public String survivingLabel(String order) {
        // Your code here
        return "";
>>>>>>> f56668a (..a)
    }
}