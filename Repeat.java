import java.lang.annotation.*;

// Аннотация доступна во время выполнения программы.
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Repeat {
    int value();
}
