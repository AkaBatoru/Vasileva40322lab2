import java.lang.reflect.Parameter;
import java.util.Scanner;

public class ConsoleArgumentProvider implements ArgumentProvider {
    private final Scanner scanner;

    public ConsoleArgumentProvider(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Object getArgument(Parameter parameter) {
        Class<?> type = parameter.getType();
        while (true) {
            System.out.print("Введите аргумент " + parameter.getName()
                    + " (" + type.getSimpleName() + "): ");
            String input = scanner.nextLine();
            try {
                if (type == String.class) return input;
                if (type == int.class || type == Integer.class) return Integer.valueOf(input.trim());
                if (type == double.class || type == Double.class) return Double.valueOf(input.trim());
                if (type == boolean.class || type == Boolean.class) {
                    if (input.equalsIgnoreCase("true")) return true;
                    if (input.equalsIgnoreCase("false")) return false;
                    throw new IllegalArgumentException("Ожидается true или false.");
                }
                throw new UnsupportedOperationException("Нет способа ввода для типа " + type.getName());
            } catch (IllegalArgumentException e) {
                System.out.println("Некорректное значение. Повторите ввод.");
            }
        }
    }
}
