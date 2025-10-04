public class Main {
    public static void main(String[] args) {
        int balance = 100;
        int deposit = 1500;
        int bonus = deposit / 100;
        int result1 = balance + deposit;
        int result2 = balance + deposit + bonus;
        if (deposit > 1000) {
            System.out.println("Итоговый счет: " + result2);
            System.out.println("Бонусные рубли: " + bonus);
        } else {
            System.out.println("Итоговый счет: " + result1);
            System.out.println("Бонусные рубли: " + bonus);


        }
    }
}
