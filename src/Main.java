//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int account = 100;  // начальный счёт
        int recharge = 1100;  // пополнение

        int bonus = 0;
        if (recharge > 1000) {
            bonus = recharge / 100;
        }

        int total = account + recharge + bonus;

        System.out.println("Бонус: " + bonus);
        System.out.println("Итоговый счёт: " + total);
    }
}