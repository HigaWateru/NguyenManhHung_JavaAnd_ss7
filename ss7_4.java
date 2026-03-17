import classes.Customer;
import classes.Order;
import classes.FileOrderRepository;
import classes.DatabaseOrderRepository;
import classes.EmailService;
import classes.SMSNotification;
import classes.OrderService;
import interfacees.OrderRepository;
import interfacees.NotificationService;

public class ss7_4 {
    public static void main(String[] args) {
        OrderRepository fileRepo = new FileOrderRepository();
        NotificationService emailService = new EmailService();
        OrderService orderService1 = new OrderService(fileRepo, emailService);

        Customer customer1 = new Customer("Nguyễn Văn A", "a@example.com", "Hà Nội");
        Order order1 = new Order("ORD001", customer1);
        System.out.println("Dùng FileOrderRepository và EmailService");
        System.out.println("Tạo đơn hàng " + order1.getOrderId());
        orderService1.createOrder(order1);
        System.out.println();

        OrderRepository dbRepo = new DatabaseOrderRepository();
        NotificationService smsNotification = new SMSNotification();
        OrderService orderService2 = new OrderService(dbRepo, smsNotification);

        Customer customer2 = new Customer("Nguyễn Văn B", "0123456789", "HCM");
        Order order2 = new Order("ORD002", customer2);
        System.out.println("Đổi sang DatabaseOrderRepository và SMSNotification");
        System.out.println("Tạo đơn hàng " + order2.getOrderId());
        orderService2.createOrder(order2);
    }
}
