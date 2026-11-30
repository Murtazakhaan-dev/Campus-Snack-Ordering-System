package RefactoredCode.service;


import RefactoredCode.Constants.OrderConstants;
import RefactoredCode.model.Order;
import RefactoredCode.model.OrderDetails;
import RefactoredCode.model.OrderStatus;
import RefactoredCode.payments.Payment;
import RefactoredCode.receipt.ReceiptPrinter;

public class OrderService {

    private BillCalculator billCalculator;
    private DiscountService discountService;
    private ReceiptPrinter receiptPrinter;

    public OrderService(
            BillCalculator billCalculator,
            DiscountService discountService,
            ReceiptPrinter receiptPrinter) {

        this.billCalculator = billCalculator;
        this.discountService = discountService;
        this.receiptPrinter = receiptPrinter;
    }

    public void placeOrder(OrderDetails details, Payment payment) {

        if (!validateOrder(details)) {
            System.out.println("Invalid order. Please check details.");
            return;
        }

        Order order = new Order(details);

        double subtotal =
                billCalculator.calculateSubtotal(details);

        double tax =
                billCalculator.calculateTax(subtotal);

        double discount =
                discountService.calculateDiscount(
                        subtotal,
                        details.getDiscountCode()
                );

        double finalAmount =
                billCalculator.calculateFinalAmount(
                        subtotal,
                        tax,
                        discount
                );

        if (!payment.pay(finalAmount)) {
            System.out.println("Payment failed. Order not completed.");
            order.setStatus(OrderStatus.CANCELLED);
            return;
        }

        order.setStatus(OrderStatus.COMPLETED);

        checkWeekendOrder(details);

        receiptPrinter.printReceipt(
                order,
                subtotal,
                tax,
                discount,
                finalAmount
        );
    }

    private boolean validateOrder(OrderDetails details) {

        if (details == null) {
            return false;
        }

        if (details.getStudent() == null ||
                details.getSnack() == null) {
            return false;
        }

        if (details.getStudent().getName() == null ||
                details.getStudent().getName().isBlank()) {
            return false;
        }

        return details.getQuantity() > 0
                && details.getSnack().getPrice() > 0;
    }

    private void checkWeekendOrder(OrderDetails details) {

        int day = details.getDayOfWeek();

        if (day == OrderConstants.SATURDAY ||
                day == OrderConstants.SUNDAY) {

            System.out.println("Weekend order detected.");
        }
    }
}