public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        
        // 2. Ask for user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is your name? ");
        String name = scanner.nextLine();

        // 3. Greet the user using a variable
        System.out.println("Nice to meet you, " + name + "!");

        // 4. Add a simple loop
        System.out.println("Counting to 3:");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i);
        }

        scanner.close();
    }
}
