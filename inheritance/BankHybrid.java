package inheritance;

class Account {
    void open() {
        System.out.println("Account opened");
    }
}

class Savings extends Account {
    void addInterest() {
        System.out.println("Interest added");
    }
}

class Checking extends Account {
    void writeCheck() {
        System.out.println("Check issued");
    }
}

class FixedDeposit extends Savings {
    void lockFunds() {
        System.out.println("Funds locked for term");
    }
}

public class BankHybrid {
    public static void main(String[] args) {
        FixedDeposit fd = new FixedDeposit();
        fd.open();
        fd.addInterest();
        fd.lockFunds();

        Checking chk = new Checking();
        chk.open();
        chk.writeCheck();
    }
}