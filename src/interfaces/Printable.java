package interfaces;

public interface Printable {
    String toPrintString();

    default void print() {
        System.out.println(toPrintString());
    }

    static void printHeader(String title) {
        System.out.println("=== " + title + " ===");
    }
}