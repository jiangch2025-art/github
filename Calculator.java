import java.util.Scanner;
import java.util.Stack;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("高级计算器 (支持 + - * / ^ sqrt sin cos tan log)");
        System.out.print("输入表达式 (例如: 2 + 3 * 4 或 sin(30)): ");
        String expression = scanner.nextLine();

        try {
            double result = evaluate(expression);
            System.out.println("结果: " + result);
        } catch (Exception e) {
            System.out.println("错误: " + e.getMessage());
        }
        scanner.close();
    }

    private static double evaluate(String expression) {
        // 简单表达式求值器，支持基本运算和函数
        expression = expression.replaceAll("\\s+", ""); // 移除空格
        return parseExpression(expression);
    }

    private static double parseExpression(String expr) {
        Stack<Double> numbers = new Stack<>();
        Stack<Character> operators = new Stack<>();
        int i = 0;
        while (i < expr.length()) {
            char ch = expr.charAt(i);
            if (Character.isDigit(ch) || ch == '.') {
                StringBuilder num = new StringBuilder();
                while (i < expr.length() && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    num.append(expr.charAt(i));
                    i++;
                }
                numbers.push(Double.parseDouble(num.toString()));
                continue;
            } else if (ch == '(') {
                operators.push(ch);
            } else if (ch == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    applyOperator(numbers, operators);
                }
                operators.pop(); // 移除 '('
            } else if (isOperator(ch)) {
                while (!operators.isEmpty() && precedence(operators.peek()) >= precedence(ch)) {
                    applyOperator(numbers, operators);
                }
                operators.push(ch);
            } else if (Character.isLetter(ch)) {
                // 处理函数如 sin, cos, etc.
                StringBuilder func = new StringBuilder();
                while (i < expr.length() && Character.isLetter(expr.charAt(i))) {
                    func.append(expr.charAt(i));
                    i++;
                }
                if (i < expr.length() && expr.charAt(i) == '(') {
                    i++; // 跳过 '('
                    StringBuilder arg = new StringBuilder();
                    int parenCount = 1;
                    while (i < expr.length() && parenCount > 0) {
                        if (expr.charAt(i) == '(') parenCount++;
                        else if (expr.charAt(i) == ')') parenCount--;
                        if (parenCount > 0) arg.append(expr.charAt(i));
                        i++;
                    }
                    double argVal = parseExpression(arg.toString());
                    double funcResult = applyFunction(func.toString(), argVal);
                    numbers.push(funcResult);
                    continue;
                } else {
                    throw new IllegalArgumentException("无效函数");
                }
            }
            i++;
        }
        while (!operators.isEmpty()) {
            applyOperator(numbers, operators);
        }
        return numbers.pop();
    }

    private static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^';
    }

    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }

    private static void applyOperator(Stack<Double> numbers, Stack<Character> operators) {
        char op = operators.pop();
        double b = numbers.pop();
        double a = numbers.pop();
        switch (op) {
            case '+':
                numbers.push(a + b);
                break;
            case '-':
                numbers.push(a - b);
                break;
            case '*':
                numbers.push(a * b);
                break;
            case '/':
                if (b == 0) throw new ArithmeticException("除数不能为0");
                numbers.push(a / b);
                break;
            case '^':
                numbers.push(Math.pow(a, b));
                break;
        }
    }

    private static double applyFunction(String func, double arg) {
        switch (func.toLowerCase()) {
            case "sin":
                return Math.sin(Math.toRadians(arg));
            case "cos":
                return Math.cos(Math.toRadians(arg));
            case "tan":
                return Math.tan(Math.toRadians(arg));
            case "sqrt":
                return Math.sqrt(arg);
            case "log":
                return Math.log10(arg);
            default:
                throw new IllegalArgumentException("未知函数: " + func);
        }
    }
}