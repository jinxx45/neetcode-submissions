class Solution {

    public static boolean isNumber(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        int i = 0;
        if (s.charAt(0) == '-' || s.charAt(0) == '+') {
            if (s.length() == 1) {
                return false;
            }
            i = 1;
        }
        for (; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private int doExpression(int number2, int number1, String op) {
        switch (op) {
            case "+":
                return number2 + number1;
            case "-":
                return number2 - number1;
            case "*":
                return number2 * number1;
            case "/":
                return number2 / number1;
            default:
                throw new IllegalArgumentException("Invalid operator: " + op);
        }
    }

    public int evalRPN(String[] tokens) {
        Stack<String> stack = new Stack<>();
        int result = 0;
        for (String s : tokens) {
            if (isNumber(s)) {
                stack.push(s);
            } else {
                int number1 = Integer.parseInt(stack.pop());
                int number2 = Integer.parseInt(stack.pop());
                result = doExpression(number2, number1, s);
                stack.push(String.valueOf(result));
            }
        }
        return Integer.parseInt(stack.pop());
    }
}