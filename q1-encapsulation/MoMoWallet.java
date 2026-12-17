//Nantogmah Mufida Maltiti
//22469559
// Question 1

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;


    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        if (!phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException(
                    "phone number must begin with 0 and contain 10digits");
        }

        if (!pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("pin must be a four digit number");
        }
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        } else {
            balance += amount;
            transactionCount++;
            return true;
        }
    }

    public boolean withDraw(double amount, String pin) {
        if (!pin.equals(this.pin) ||
                amount <= 0 ||
                amount > balance ||
                withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        } else {
            balance -= amount;
            withdrawnToday += amount;
            transactionCount++;
            return true;
        }
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null ||
                to == this
        ) {
            return false;
        }
        if (
                !withDraw(amount, pin)) {
            return false;
        }
        if(
                !to.deposit(amount)) {
            return false;
        } else {
            return true;
        }
    }

    public boolean changePin(String oldPin, String newPin){
    if (!this.pin.equals(oldPin)){
        return false;
    }   if (!newPin.matches("\\d{4}")){
        return false;
        }else {
        this.pin=newPin;
        return true;
        }
    }

    public double getBalance(){
        return balance;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public  String getPhoneNumber(){
        return  phoneNumber;
    }
    public int getTransactionCount(){
        return transactionCount;
    }
    public String getMaskedphone(){
        return phoneNumber.substring(0,3)+"****"+phoneNumber.substring(7);
    }
    @Override
    public  String toString(){
        return ownerName+"("+getMaskedphone()+"):GHS"+String.format("%2f",balance);
    }
}
