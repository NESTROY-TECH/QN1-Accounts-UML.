public class Main {
    public static void main(String[] args) {

        Customer alice = new Customer("C001", "Alice Nakato");

        SavingsAccount savings = new SavingsAccount("SAV-1001", 1000.0, 5.0); 
        CurrentAccount current = new CurrentAccount("CUR-2001", 200.0, 500.0); 

        alice.addAccount(savings);
        alice.addAccount(current);

        System.out.println("Initial statements ");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        System.out.println(" Transactions ");
        savings.deposit(500);                
        boolean r1 = savings.withdraw(2000);  
        System.out.println("Savings withdraw 2000 succeeded? " + r1);
        boolean r2 = savings.withdraw(300);   
        System.out.println("Savings withdraw 300 succeeded? " + r2);
        savings.addInterest();              
        boolean r3 = current.withdraw(600);   
        System.out.println("Current withdraw 600 succeeded? " + r3);
        boolean r4 = current.withdraw(200);   
        System.out.println("Current withdraw 200 succeeded? " + r4);
        System.out.println("Final statements ");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Customer total worth ");
        System.out.println(alice.getName() + "'s total worth: " + alice.totalWorth());
    }
}