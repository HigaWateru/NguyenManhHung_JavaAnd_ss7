package classes;

import interfacees.OrderRepository;
import interfacees.NotificationService;

public class OrderService {
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public OrderService(OrderRepository orderRepository, NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public void createOrder(Order order) {
        orderRepository.save(order);
        String message = "Đơn hàng " + order.getOrderId() + " đã được tạo";
        String recipient = order.getCustomer().getEmail();
        notificationService.send(message, recipient);
    }
}

