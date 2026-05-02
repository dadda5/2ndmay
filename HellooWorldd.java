public class HellooWorldd {

    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // Feature added in another branch
        greetFeature();
    }

    // This method can be modified in different branches
    public static void greetFeature() {
        System.out.println("This is the MAIN branch feature");
    }
}
