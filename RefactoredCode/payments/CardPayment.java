package RefactoredCode.payments;


public class CardPayment implements Payment {
// Todo: Integrate a secure payment gateway.
// when real online payment functionality is introduced.

    @Override
    public boolean pay(double amount) {

        System.out.printf(
                "Card payment processed: Rs. %.2f%n",
                amount
        );

        return true;
    }
}