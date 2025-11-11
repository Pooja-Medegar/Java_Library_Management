class Bank{
   private int balance;
    Bank(){
        System.out.println("Balance is " + balance);
    }
    Bank(int balance){
        this.balance = balance;
        System.out.println("Balance is " + balance);
    }
}

class SBI extends Bank{
    SBI(int balance){
        super(500000);
        System.out.println("Balance is " + balance);
    }
}

class Karnataka extends Bank{
    Karnataka(int balance){
        super();
        System.out.println("Balance is " + balance);
    }
}


public class Prgm5 {
    public static void main(String[] args) {
        Bank bank = new SBI(1000);
        Bank bank2 = new Karnataka(60500);
    }
}
