package RefactoredCode.payments;


public class CashPayment implements Payment {

    @Override
    public boolean pay(double amount) {

        System.out.printf(
                "Cash payment received: Rs. %.2f%n",
                amount
        );

        return true;
    }
}