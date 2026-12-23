import java.util.Scanner;

class DigitalWallet {
    int walletId;
    String ownerName;
    long balance;

    static int successfulTransactions = 0;
    static int failedTransactions = 0;

    public DigitalWallet(int walletId, String ownerName, long balance) {
        this.walletId = walletId;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public int getWalletId() {
        return walletId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public long getBalance() {
        return balance;
    }

    public boolean deposit(long amount) {
        if (amount <= 0) {
            failedTransactions++;
            return false;
        }
        this.balance += amount;
        successfulTransactions++;
        return true;
    }

    public boolean withdraw(long amount) {
        if (amount <= 0 || amount > this.balance) {
            failedTransactions++;
            return false;
        }
        this.balance -= amount;
        successfulTransactions++;
        return true;
    }

    public boolean transfer(DigitalWallet receiver, long amount) {
        if (receiver == null || this == receiver || amount <= 0 || amount > this.balance) {
            failedTransactions++;
            return false;
        }
        this.balance -= amount;
        receiver.balance += amount;
        successfulTransactions++;
        return true;
    }

    public void displayWallet() {
        System.out.println(walletId + " " + ownerName + " " + balance);
    }

    public static void displayTransactionSummary() {
        System.out.println(successfulTransactions + " " + failedTransactions);
    }
}

public class Main {
    static DigitalWallet findWallet(DigitalWallet[] wallets, int walletId) {
        for (int i = 0; i < wallets.length; i++) {
            if (wallets[i].getWalletId() == walletId) {
                return wallets[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        int q = scanner.nextInt();

        DigitalWallet[] wallets = new DigitalWallet[n];
        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            String name = scanner.next();
            long initialBalance = scanner.nextLong();
            wallets[i] = new DigitalWallet(id, name, initialBalance);
        }

        for (int i = 0; i < q; i++) {
            String type = scanner.next();
            boolean result = false;

            if ("D".equals(type)) {
                int walletId = scanner.nextInt();
                long amount = scanner.nextLong();
                DigitalWallet wallet = findWallet(wallets, walletId);
                if (wallet != null) {
                    result = wallet.deposit(amount);
                }
            } else if ("W".equals(type)) {
                int walletId = scanner.nextInt();
                long amount = scanner.nextLong();
                DigitalWallet wallet = findWallet(wallets, walletId);
                if (wallet != null) {
                    result = wallet.withdraw(amount);
                }
            } else if ("T".equals(type)) {
                int sourceId = scanner.nextInt();
                int destId = scanner.nextInt();
                long amount = scanner.nextLong();
                DigitalWallet source = findWallet(wallets, sourceId);
                DigitalWallet dest = findWallet(wallets, destId);
                if (source != null) {
                    result = source.transfer(dest, amount);
                }
            }

            System.out.println(result ? "Success" : "Failed");
        }

        for (int i = 0; i < wallets.length; i++) {
            wallets[i].displayWallet();
        }
        DigitalWallet.displayTransactionSummary();

        scanner.close();
    }
}
