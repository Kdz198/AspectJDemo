package HoangTuGio.Org;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.saveOrder();
        orderService.cancelOrder();
    }
}