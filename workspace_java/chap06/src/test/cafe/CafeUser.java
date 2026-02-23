package test.cafe;

public class CafeUser {

    int inout;   // 매장 / 포장
    int drink;   // 음료
    int option;  // 옵션
    int cups;    // 음료 개수

    public CafeUser(int inout, int drink, int option, int cups) {
        this.inout = inout;
        this.drink = drink;
        this.option = option;
        this.cups = cups;
    }
}
