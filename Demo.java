// Demo.java
public class Demo {
    public static void main(String[] args) {
        System.out.println("Hello, Java 演示文件！");
        int result = add(5, 7);
        System.out.println("5 + 7 = " + result);

        String message = buildMessage("Java");
        System.out.println(message);
    }

    private static int add(int a, int b) {
        return a + b;
    }

    private static String buildMessage(String topic) {
        return "这是一个关于 " + topic + " 的演示。";
    }
}