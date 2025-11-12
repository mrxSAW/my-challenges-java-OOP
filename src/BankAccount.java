public class BankAccount {
    // Attributs
    private int accountNumber;
    private double balance;

    // Constructeur
    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Méthode déposer de l'argent
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Dépôt de " + amount + " MAD effectué.");
        } else {
            System.out.println("Montant de dépôt invalide !");
        }
    }

    // Méthode pour retirer de l'argent
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Retrait de " + amount + " MAD effectué.");
        } else if (amount > balance) {
            System.out.println("Solde insuffisant !");
        } else {
            System.out.println("Montant de retrait invalide !");
        }
    }

    // Méthode afficher le solde
    public void displayBalance() {
        System.out.println("Compte N° " + accountNumber + " - Solde actuel : " + balance + " MAD");
    }

    // Programme principal
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(12345, 1000.0);

        account1.displayBalance();
        account1.deposit(5000.0);
        account1.withdraw(200.0);
        account1.withdraw(2000.0);
        account1.displayBalance();
    }
}

