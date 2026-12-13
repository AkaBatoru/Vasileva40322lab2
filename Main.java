import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ReflectiveOperationException {
        System.out.println("Практическая работа № 2. Аннотации и Reflection API");
        try (Scanner scanner = new Scanner(System.in)) {
            new MethodInvoker().invokeAnnotated(new ExampleMethods(),
                    new ConsoleArgumentProvider(scanner), System.out::println);
        }
    }
}
