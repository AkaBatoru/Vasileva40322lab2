import java.lang.reflect.*;
import java.util.*;
import java.util.function.Consumer;

public class MethodInvoker {
    // Не зависит от имён методов, числа и конкретных типов аргументов.
    public void invokeAnnotated(Object target, ArgumentProvider provider,
                                Consumer<String> output) throws ReflectiveOperationException {
        Method[] methods = target.getClass().getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName)
                .thenComparing(Method::toGenericString));
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            Repeat repeat = method.getAnnotation(Repeat.class);
            if (repeat == null || !(Modifier.isProtected(modifiers)
                    || Modifier.isPrivate(modifiers))) continue;
            if (repeat.value() < 0) throw new IllegalArgumentException("Отрицательное число повторений");
            if (repeat.value() == 0) continue;
            output.accept("\nМетод: " + method.getName() + ", повторений: " + repeat.value());
            Parameter[] parameters = method.getParameters();
            Object[] arguments = new Object[parameters.length];
            for (int i = 0; i < parameters.length; i++) {
                arguments[i] = Objects.requireNonNull(provider.getArgument(parameters[i]),
                        "Аргумент не может быть null");
            }
            // Разрешаем доступ к закрытому методу через Reflection API.
            if (!method.trySetAccessible()) throw new IllegalAccessException(method.getName());
            for (int i = 0; i < repeat.value(); i++) {
                Object result = method.invoke(target, arguments);
                output.accept("Вызов " + (i + 1) + "/" + repeat.value()
                        + ": " + (method.getReturnType() == void.class ? "выполнен" : result));
            }
        }
    }
}
