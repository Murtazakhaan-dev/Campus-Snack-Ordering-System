package RefactoredCode.service;



import RefactoredCode.Constants.OrderConstants;

public class DiscountService {
//Clarify: Students can receive only one discount per order
    public double calculateDiscount(
            double subtotal,
            String discountCode) {

        if (discountCode == null ||
                !discountCode.equalsIgnoreCase(
                        OrderConstants.STUDENT_DISCOUNT_CODE)) {

            return 0;
        }
        /* Intent Comment:Larger student orders receive a higher discount
        to encourage bulk purchases. */ 
        if (subtotal > OrderConstants.HIGH_ORDER_LIMIT) {
            return subtotal * OrderConstants.HIGH_DISCOUNT_RATE;
        }

        if (subtotal > OrderConstants.LOW_ORDER_LIMIT) {
            return subtotal * OrderConstants.LOW_DISCOUNT_RATE;
        }

        return 0;
    }
}
