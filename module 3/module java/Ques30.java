public class Ques30 {
    public static String getObjectType(Object obj) {
        return switch (obj) {
            case null -> "null";
            case Integer i -> "Integer: " + i;
            case String s -> "String: " + s;
            case Double d -> "Double: " + d;
            default -> "Other type";
        };
    }

    public static void main(String[] args) {
        System.out.println(getObjectType(42));
        System.out.println(getObjectType("Hello"));
        System.out.println(getObjectType(3.14));
        System.out.println(getObjectType(null));
    }
}
