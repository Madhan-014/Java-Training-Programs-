import java.util.Scanner;

public class OnlinePaymentSystem {
    private interface PaymentMethod {
        void pay(double amount);
    }

    private static final class UpiPayment implements PaymentMethod {
        private final String upiId;

        private UpiPayment(String upiId) {
            this.upiId = upiId;
        }

        @Override
        public void pay(double amount) {
            System.out.printf("Paid %.2f using UPI ID %s%n", amount, upiId);
        }
    }

    private static final class CardPayment implements PaymentMethod {
        private final String cardNumber;

        private CardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }

        @Override
        public void pay(double amount) {
            String lastFourDigits = cardNumber.length() >= 4
                    ? cardNumber.substring(cardNumber.length() - 4)
                    : cardNumber;
            String masked = "XXXX-XXXX-XXXX-" + lastFourDigits;
            System.out.printf("Paid %.2f using card %s%n", amount, masked);
        }
    }

    private static final class NetBankingPayment implements PaymentMethod {
        private final String bankName;

        private NetBankingPayment(String bankName) {
            this.bankName = bankName;
        }

        @Override
        public void pay(double amount) {
            System.out.printf("Paid %.2f via %s net banking%n", amount, bankName);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.println("3. Net Banking");
        System.out.print("Choose payment mode: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        PaymentMethod paymentMethod;
        if (choice == 1) {
            System.out.print("Enter UPI ID: ");
            paymentMethod = new UpiPayment(scanner.nextLine());
        } else if (choice == 2) {
            System.out.print("Enter card number: ");
            String cardNumber = scanner.nextLine().replaceAll("\s+", "");
            if (cardNumber.length() < 4) {
                System.out.println("Invalid card number");
                return;
            }
            paymentMethod = new CardPayment(cardNumber);
        } else if (choice == 3) {
            System.out.print("Enter bank name: ");
            paymentMethod = new NetBankingPayment(scanner.nextLine());
        } else {
            System.out.println("Invalid choice");
            return;
        }

        paymentMethod.pay(amount);
    }
}
