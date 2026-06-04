import java.lang.reflect.Method;

class Dummy {
    public void greet(String name) {
        System.out.println("Hello, " + name);
    }
}

public class Ques39 {
    public static void main(String[] args) {
        try {
            Class<?> clazz = Class.forName("Dummy");
            Method[] methods = clazz.getDeclaredMethods();
            for (Method m : methods) {
                System.out.println(m.getName());
            }
            Object instance = clazz.getDeclaredConstructor().newInstance();
            Method method = clazz.getMethod("greet", String.class);
            method.invoke(instance, "Reflection");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
