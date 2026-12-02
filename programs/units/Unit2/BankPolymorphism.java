// Runtime polymorphism via method overriding (PU old-course question)
class Bank {
    double getRateOfInterest() { return 0; }
}
class SBI extends Bank {
    @Override double getRateOfInterest() { return 8.0; }
}
class NabilBank extends Bank {
    @Override double getRateOfInterest() { return 7.5; }
}
class NICAsia extends Bank {
    @Override double getRateOfInterest() { return 9.25; }
}

public class BankPolymorphism {
    static void printRate(Bank b) {                 // works for ANY Bank subclass
        System.out.println(b.getClass().getSimpleName() + " rate of interest: "
                           + b.getRateOfInterest() + "%");
    }
    public static void main(String[] args) {
        Bank b;                                     // superclass reference
        b = new SBI();       printRate(b);          // decided at RUN time
        b = new NabilBank(); printRate(b);
        b = new NICAsia();   printRate(b);
    }
}
