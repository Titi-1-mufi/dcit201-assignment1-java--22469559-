
//Nantogmah Mufida Maltit
//22469559
//question 2

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet W1 = new MoMoWallet(
                "Imoro Fataw", "0235647567", "1234"
        );
        MoMoWallet W2 = new MoMoWallet(
                "Ama Asantewaa", "0548762982", "5787"
        );
        System.out.println("Valid Deposit:" + W1.deposit(2000));
        System.out.println("Invalid Deposit:" + W1.deposit(-39));
        System.out.println("Wrong MOMO Pin:" + W2.withDraw(200, "4850"));
        System.out.println("Successful Withdrawal:" + W2.withDraw(200, "5787"));
        System.out.println("Successful Transfer:" + W1.transfer(W2, 100, "1234"));
        System.out.println("Insufficient balance:" + W1.withDraw(3000, "1234"));
        System.out.println("Daily Limit Exceeded:" + W1.withDraw(6000, "1234"));
        System.out.println("Pin Change:" + W2.changePin("5787", "7875"));
        try {
            MoMoWallet W3 = new MoMoWallet("unknown user", "189384575938", "6758");
        } catch (IllegalArgumentException e) {
            System.out.println("wrong phone caught:"+e.getMessage());
        }
        System.out.println("\nFinal wallet details");
        System.out.println(W1);
        System.out.println(W2);
    }
}
