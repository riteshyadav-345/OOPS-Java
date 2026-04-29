abstract class Bank {
    abstract int getBalance();  // abstract method
}

class BankA extends Bank {
    int getBalance() {
        return 100;
    }
}

class BankB extends Bank {
    int getBalance() {
        return 150;
    }
}

class BankC extends Bank {
    int getBalance() {
        return 200;
    }
}

public class Q7 {
    public static void main(String[] args) {
        Bank a = new BankA();
        Bank b = new BankB();
        Bank c = new BankC();

        System.out.println("Balance in Bank A: $" + a.getBalance());
        System.out.println("Balance in Bank B: $" + b.getBalance());
        System.out.println("Balance in Bank C: $" + c.getBalance());
    }
}
