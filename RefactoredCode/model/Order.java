package RefactoredCode.model;


public class Order {

    private OrderDetails details;
    private OrderStatus status;

    public Order(OrderDetails details) {
        this.details = details;
        this.status = OrderStatus.PENDING;
    }

    public OrderDetails getDetails() {
        return details;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
