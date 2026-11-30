package RefactoredCode.service;



import RefactoredCode.Constants.OrderConstants;
import RefactoredCode.model.OrderDetails;


public class BillCalculator {

    public double calculateSubtotal(OrderDetails details) {

        return details.getSnack().getPrice()
                * details.getQuantity();
    }

    public double calculateTax(double subtotal) {

        return subtotal * OrderConstants.TAX_RATE;
    }

    public double calculateFinalAmount(
            double subtotal,
            double tax,
            double discount) {

        return subtotal + tax - discount;
    }
}
