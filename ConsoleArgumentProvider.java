import java.lang.reflect.Parameter;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.util.HashSet;
import java.util.Set;

public class ConsoleArgumentProvider implements ArgumentProvider {

    @Override
    public Object getArgument(Parameter parameter) {
        Class<?> type = parameter.getType();
        return createArgument(type, new HashSet<>());
    }

    private Object createArgument(Class<?> type, Set<Class<?>> path) {
        if (type.isPrimitive()) {
            return Array.get(Array.newInstance(type, 1), 0);
        }

        if (type.isArray()) {
            return Array.newInstance(type.getComponentType(), 0);
        }

        if (type.isEnum() && type.getEnumConstants().length > 0) {
            return type.getEnumConstants()[0];
        }

        if (!path.add(type)) {
            throw new IllegalArgumentException(
                    "Циклическая зависимость: " + type.getName());
        }

        try {
            for (Constructor<?> constructor : type.getDeclaredConstructors()) {
                try {
                    if (!constructor.trySetAccessible()) continue;

                    Class<?>[] types = constructor.getParameterTypes();
                    Object[] arguments = new Object[types.length];

                    for (int i = 0; i < types.length; i++) {
                        arguments[i] = createArgument(types[i], path);
                    }

                    return constructor.newInstance(arguments);

                } catch (ReflectiveOperationException | IllegalArgumentException e) {
                    // Пробуем следующий конструктор.
                }
            }

            throw new IllegalArgumentException(
                    "Не удалось создать аргумент типа " + type.getName());
        } finally {
            path.remove(type);
        }
    }
}