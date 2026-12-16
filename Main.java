import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Практическая работа № 2. Аннотации и Reflection API");
        try {
            new MethodInvoker().invokeAnnotated(new ExampleMethods(),
                    new ConsoleArgumentProvider(), System.out::println);
        } catch (ReflectiveOperationException e) {
            System.err.println("Ошибка вызова метода: " + e.getMessage());
        }
    }
}
