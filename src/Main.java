public class Main {
    public static void main(String[] args) {
        int balans = 100;
        int popoln = 1500;
        int bonus = popoln / 100;
        int itog1 = balans + popoln;
        int itog2 = balans + popoln + bonus;
        if (popoln > 1000) {
            System.out.println(itog2);
        } else {
            System.out.println(itog1);


        }
    }
}
