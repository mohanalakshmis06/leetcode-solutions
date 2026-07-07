import java.util.Stack;

public class InfixEvaluation {

    // Operator precedence
    static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
                return 2;

            default:
                return 0;
        }
    }

    // Apply operation
    static int apply(int a, int b, char op) {

        switch (op) {
            case '+':
                return a + b;

            case '-':
                return a - b;

            case '*':
                return a * b;

            case '/':
                return a / b;
        }

        return 0;
    }

    static int evaluate(String exp) {

        Stack<Integer> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        boolean expectOperand = true;
        // true means next token should be:
        // number, '(' or unary +/-.

        for (int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            // Ignore spaces
            if (ch == ' ')
                continue;

            // Number
            if (Character.isDigit(ch)) {

                int num = 0;

                while (i < exp.length() &&
                        Character.isDigit(exp.charAt(i))) {

                    num = num * 10 + (exp.charAt(i) - '0');
                    i++;
                }

                values.push(num);

                i--;
                expectOperand = false;
            }

            // Opening bracket
            else if (ch == '(') {

                ops.push(ch);
                expectOperand = true;
            }

            // Closing bracket
            else if (ch == ')') {

                while (!ops.isEmpty() && ops.peek() != '(') {

                    int b = values.pop();
                    int a = values.pop();

                    values.push(apply(a, b, ops.pop()));
                }

                ops.pop(); // remove '('
                expectOperand = false;
            }

            // Operator
            else {

                // Unary + or -
                if ((ch == '+' || ch == '-') && expectOperand) {
                    values.push(0);
                }

                while (!ops.isEmpty()
                        && ops.peek() != '('
                        && precedence(ops.peek()) >= precedence(ch)) {

                    int b = values.pop();
                    int a = values.pop();

                    values.push(apply(a, b, ops.pop()));
                }

                ops.push(ch);

                expectOperand = true;
            }
        }

        while (!ops.isEmpty()) {

            int b = values.pop();
            int a = values.pop();

            values.push(apply(a, b, ops.pop()));
        }

        return values.pop();
    }

    public static void main(String[] args) {

        String[] tests = {

                "12-1 + 22*(12/6)",

                "1-(-2)",

                "-5+3",

                "10+(5*2)",

                "(10+20)*3",

                "100/(2+3)",

                "2*-5",

                "-(3+4)",

                "((2+3)*4)-5"
        };

        for (String exp : tests) {

            System.out.println(exp + " = " + evaluate(exp));
        }
    }
}
class Solution {
    public int calculate(String s) {
        InfixEvaluation x=new InfixEvaluation();
        return x.evaluate(s);
    }
}
