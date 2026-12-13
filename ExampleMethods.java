public class ExampleMethods {
    @Repeat(2)
    public String publicGreeting(String name) {
        return "Публичный метод: " + name;
    }

    public int publicSum(int a, int b) {
        return a + b;
    }

    @Repeat(3)
    protected String protectedGreeting(String name) {
        return "Привет, " + name + "!";
    }

    @Repeat(2)
    protected int protectedSum(int a, int b) {
        return a + b;
    }

    protected String protectedUnused(String text) {
        return text;
    }

    @Repeat(2)
    private double privateMultiply(double a, double b) {
        return a * b;
    }

    @Repeat(1)
    private String privateInfo(String text, int count, boolean active) {
        return text + ", количество: " + count + ", активен: " + active;
    }

    private String privateUnused(String text) {
        return text;
    }
}
