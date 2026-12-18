public class Main {
    public static void main(String[] args) {

        // --- BankAccount ---
        BankAccount acc = new BankAccount("Иван", 1000, "ACC-123");
        System.out.println("Номер: " + acc.getAccountNumber());

        acc.withdraw(1500);
        acc.deposit(-100);
        acc.deposit(500);
        acc.withdraw(200);
        System.out.println("Баланс: " + acc.getBalance());

        // --- Parent & Child ---
        Parent p = new Parent();
        p.displayMessage();

        Child c = new Child();
        c.displayMessage();

        // --- MathUtils ---
        System.out.println("5 + 7 = " + MathUtils.add(5, 7));

        // --- Counter ---
        new Counter();
        new Counter();
        new Counter();
        System.out.println("Создано Counter: " + Counter.count);

        // --- Constants ---
        double r = 5;
        System.out.println("Площадь круга: " + Constants.PI * r * r);
    }

    public static class MathUtils {
        public static int add(int a, int b) { return a + b; }
    }

    public static class Counter {
        public static int count = 0;
        public Counter() { count++; }
    }

    public static class Constants {
        public static final double PI = 3.14159;
    }
}