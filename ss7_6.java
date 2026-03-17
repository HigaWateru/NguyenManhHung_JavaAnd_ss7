import java.util.Scanner;

import classes.Customer;
import classes.FileOrderRepository;
import classes.InvoiceGenerator;
import classes.Order;
import classes.OrderService;
import classes.Product;
import classes.WebsiteSalesChannelFactory;
import classes.MobileAppSalesChannelFactory;
import classes.StorePosSalesChannelFactory;
import interfacees.SalesChannelFactory;
import interfacees.DiscountStrategy;
import interfacees.NotificationService;
import interfacees.PaymentMethod;
import interfacees.OrderRepository;

public class ss7_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Chọn kênh bán:");
        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. POS (Store)");
        System.out.print("Lựa chọn: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        SalesChannelFactory factory;
        switch (choice) {
            case 1 -> factory = new WebsiteSalesChannelFactory();
            case 2 -> factory = new MobileAppSalesChannelFactory();
            case 3 -> factory = new StorePosSalesChannelFactory();
            default -> {
                System.out.println("Lựa chọn không hợp lệ, dùng mặc định Website.");
                factory = new WebsiteSalesChannelFactory();
            }
        }

        System.out.println("Bạn đã chọn kênh " + factory.getName());

        Customer customer = new Customer("Nguyễn Văn A", "a@example.com", "0123456789");
        Product product;
        String channelName = factory.getName();
        if ("Website".equals(channelName)) {
            product = new Product("SP01", "Laptop", 15_000_000);
            System.out.println("Tạo đơn hàng (Website) - Sản phẩm: " + product.getName() + ", Mã giảm giá: WEB10");
        } else if ("Mobile App".equals(channelName)) {
            product = new Product("SP02", "Điện thoại", 10_000_000);
            System.out.println("Tạo đơn hàng (Mobile App) - Sản phẩm: " + product.getName() + ", Lần đầu mua");
        } else {
            product = new Product("SP03", "Phụ kiện", 500_000);
            System.out.println("Tạo đơn hàng (Store POS) - Sản phẩm: " + product.getName() + ", Thành viên cửa hàng");
        }

        Order order = new Order("ORD_CHANNEL", customer);
        order.addItem(product, 1);

        DiscountStrategy discount = factory.createDiscountStrategy();
        PaymentMethod paymentMethod = factory.createPaymentMethod();
        NotificationService notification = factory.createNotificationService();

        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
        String invoice = invoiceGenerator.generateInvoice(order, discount);
        System.out.println(invoice);

        double amountAfterDiscount = discount.applyDiscount(product.getPrice());
        paymentMethod.pay(amountAfterDiscount);

        OrderRepository repo = new FileOrderRepository();
        OrderService orderService = new OrderService(repo, notification);
        orderService.createOrder(order);

        scanner.close();
    }
}
