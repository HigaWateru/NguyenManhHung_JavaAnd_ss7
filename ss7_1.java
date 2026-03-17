import classes.Product;
import classes.Customer;
import classes.Order;
import classes.OrderCalculator;
import classes.EmailService;
import classes.FileOrderRepository;
import interfacees.OrderRepository;
public class ss7_1 {
    public static void main(String[] args) {

        Product sp01 = new Product("SP01", "Laptop", 15_000_000);
        Product sp02 = new Product("SP02", "Chuột", 300_000);
        System.out.println("Tạo sản phẩm: SP01 - Laptop - 15000000, SP02 - Chuột - 300000");
        System.out.println("Đã thêm sản phẩm SP01, SP02");
        System.out.println();

        Customer customer = new Customer("Nguyễn Văn A", "a@example.com", "Hà Nội");
        System.out.println("Tạo khách hàng: " + customer.getName() + " - " + customer.getEmail());
        System.out.println("Đã thêm khách hàng");
        System.out.println();

        Order order = new Order("ORD001", customer);
        order.addItem(sp01, 1);
        order.addItem(sp02, 2);
        System.out.println("Tạo đơn hàng: SP01 (1 cái), SP02 (2 cái)");
        System.out.println("Đơn hàng " + order.getOrderId() + " được tạo");
        System.out.println();

        System.out.println("Tính tổng tiền");
        OrderCalculator calculator = new OrderCalculator();
        long total = calculator.calculateTotal(order);
        order.setTotalAmount(total);
        System.out.println("Tổng tiền: " + total);
        System.out.println();

        System.out.println("Lưu đơn hàng");
        OrderRepository repository = new FileOrderRepository();
        repository.save(order);
        System.out.println();

        System.out.println("Gửi email xác nhận");
        EmailService emailService = new EmailService();
        emailService.sendOrderConfirmation(order);
    }
}