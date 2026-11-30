package RefactoredCode.receipt;



import RefactoredCode.model.Order;
import RefactoredCode.model.OrderDetails;

public class ReceiptPrinter {

    public void printReceipt(
            Order order,
            double subtotal,
            double tax,
            double discount,
            double finalAmount) {

        OrderDetails details = order.getDetails();

        System.out.println("\n========== CAMPUSCRATE RECEIPT ==========");

        System.out.println(
                "Student: " + details.getStudent().getName()
        );

        System.out.println(
                "Phone: " + details.getStudent().getPhone()
        );

        System.out.println(
                "Address: " + details.getStudent().getAddress()
        );

        System.out.println(
                "Snack: " + details.getSnack().getName()
        );

        System.out.println(
                "Quantity: " + details.getQuantity()
        );

        System.out.printf("Subtotal: Rs. %.2f%n", subtotal);
        System.out.printf("Tax: Rs. %.2f%n", tax);
        System.out.printf("Discount: Rs. %.2f%n", discount);
        System.out.printf("Final Amount: Rs. %.2f%n", finalAmount);

        System.out.println("Status: " + order.getStatus());

        System.out.println("=========================================");
    }
}
