package RefactoredCode;

import RefactoredCode.model.Student;
import RefactoredCode.model.Snack;
import RefactoredCode.model.OrderDetails;

import RefactoredCode.service.OrderService;
import RefactoredCode.service.BillCalculator;
import RefactoredCode.service.DiscountService;

import RefactoredCode.payments.Payment;
import RefactoredCode.payments.CashPayment;


import RefactoredCode.receipt.ReceiptPrinter;
/*
  CampusCrate – Campus Snack Ordering System
  Developed as a university Clean Code assignment.
 */
public class CampusCrate {

    public static void main(String[] args) {

        Student student = new Student(
                "Ali",
                "03001234567",
                "Hostel A"
        );

        Snack snack = new Snack("Burger", 350);

        OrderDetails details = new OrderDetails(
                student,
                snack,
                2,
                "STUDENT",
                6
        );

        BillCalculator billCalculator = new BillCalculator();

        DiscountService discountService = new DiscountService();

        ReceiptPrinter receiptPrinter = new ReceiptPrinter();

        OrderService orderService = new OrderService(
                billCalculator,
                discountService,
                receiptPrinter
        );

        Payment payment = new CashPayment();

        orderService.placeOrder(details, payment);

        
    }
}