package RefactoredCode.model;



public class OrderDetails {

    private Student student;
    private Snack snack;
    private int quantity;
    private String discountCode;
    private int dayOfWeek;

    public OrderDetails(
            Student student,
            Snack snack,
            int quantity,
            String discountCode,
            int dayOfWeek) {

        this.student = student;
        this.snack = snack;
        this.quantity = quantity;
        this.discountCode = discountCode;
        this.dayOfWeek = dayOfWeek;
    }

    public Student getStudent() {
        return student;
    }

    public Snack getSnack() {
        return snack;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDiscountCode() {
        return discountCode;
    }

    public int getDayOfWeek() {
        return dayOfWeek;
    }
}
