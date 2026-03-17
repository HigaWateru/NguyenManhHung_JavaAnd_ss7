import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import classes.Customer;
import classes.FileOrderRepository;
import classes.DatabaseOrderRepository;
import classes.InvoiceGenerator;
import classes.Order;
import classes.OrderService;
import classes.Product;
import classes.VipDiscount;
import classes.PercentageDiscount;
import classes.FixedDiscount;
import classes.HolidayDiscount;
import classes.CODPayment;
import classes.CreditCardPayment;
import classes.MomoPayment;
import classes.VNPayPayment;
import classes.ZaloPayPayment;
import classes.EmailService;
import classes.SMSNotification;
import interfacees.OrderRepository;
import interfacees.NotificationService;
import interfacees.DiscountStrategy;
import interfacees.PaymentMethod;

public class ss7_5 {
    private static final Scanner scanner = new Scanner(System.in);

    private static final List<Product> products = new ArrayList<>();
    private static final List<Customer> customers = new ArrayList<>();
    private static final List<Order> orders = new ArrayList<>();

    private static double totalRevenue = 0;

    private static OrderRepository currentRepository = new FileOrderRepository();
    private static NotificationService currentNotification = new EmailService();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readInt("Chọn chức năng: ");
            switch (choice) {
                case 1 -> addProduct();
                case 2 -> addCustomer();
                case 3 -> createOrder();
                case 4 -> viewOrders();
                case 5 -> printRevenue();
                case 6 -> addNewPaymentMethod();
                case 7 -> addNewDiscountStrategy();
                case 8 -> {
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== MENU ===");
        System.out.println("1. Thêm sản phẩm mới");
        System.out.println("2. Thêm khách hàng mới");
        System.out.println("3. Tạo đơn hàng mới");
        System.out.println("4. Xem danh sách đơn hàng");
        System.out.println("5. Tính tổng doanh thu");
        System.out.println("6. Thêm phương thức thanh toán mới (mô phỏng)");
        System.out.println("7. Thêm chiến lược giảm giá mới (mô phỏng)");
        System.out.println("8. Thoát");
    }

    private static void addProduct() {
        System.out.println("=== Thêm sản phẩm ===");
        System.out.print("Mã: ");
        String id = scanner.nextLine();
        System.out.print("Tên: ");
        String name = scanner.nextLine();
        long price = readLong("Giá: ");
        System.out.print("Danh mục: ");
        String category = scanner.nextLine();

        Product p = new Product(id, name, price);
        products.add(p);
        System.out.println("Đã thêm sản phẩm " + id);
    }

    private static void addCustomer() {
        System.out.println("=== Thêm khách hàng ===");
        System.out.print("Tên: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("ĐT: ");
        String phone = scanner.nextLine();

        Customer c = new Customer(name, email, phone);
        customers.add(c);
        System.out.println("Đã thêm khách hàng " + name);
    }

    private static void createOrder() {
        if (customers.isEmpty() || products.isEmpty()) {
            System.out.println("Cần có ít nhất 1 khách hàng và 1 sản phẩm.");
            return;
        }

        System.out.println("Chọn khách hàng:");
        for (int i = 0; i < customers.size(); i++) System.out.println((i + 1) + ". " + customers.get(i).getName());
        int customerIndex = readInt("Chọn: ") - 1;
        if (customerIndex < 0 || customerIndex >= customers.size()) {
            System.out.println("Khách hàng không hợp lệ.");
            return;
        }
        Customer customer = customers.get(customerIndex);

        System.out.println("Chọn sản phẩm:");
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            System.out.println((i + 1) + ". " + p.getId() + " - " + p.getName() + " - " + p.getPrice());
        }
        int productIndex = readInt("Chọn: ") - 1;
        if (productIndex < 0 || productIndex >= products.size()) {
            System.out.println("Sản phẩm không hợp lệ.");
            return;
        }
        Product product = products.get(productIndex);
        int quantity = readInt("Số lượng: ");

        String orderId = "ORD" + String.format("%03d", orders.size() + 1);
        Order order = new Order(orderId, customer);
        order.addItem(product, quantity);

        DiscountStrategy discountStrategy = chooseDiscountStrategy();
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
        String invoice = invoiceGenerator.generateInvoice(order, discountStrategy);
        System.out.println(invoice);

        double amountToPay = discountStrategy.applyDiscount(order.getTotalAmount() == 0 ? product.getPrice() * quantity : order.getTotalAmount());
        totalRevenue += amountToPay;

        PaymentMethod paymentMethod = choosePaymentMethod();
        paymentMethod.pay(amountToPay);

        OrderService orderService = new OrderService(currentRepository, currentNotification);
        orderService.createOrder(order);

        orders.add(order);
    }

    private static DiscountStrategy chooseDiscountStrategy() {
        System.out.println("Chọn giảm giá:");
        System.out.println("1. 10%");
        System.out.println("2. Giảm 50.000");
        System.out.println("3. Holiday 15%");
        System.out.println("4. VIP 20%");
        int choice = readInt("Chọn: ");
        return switch (choice) {
            case 1 -> new PercentageDiscount(0.10);
            case 2 -> new FixedDiscount(50_000);
            case 3 -> new HolidayDiscount();
            case 4 -> new VipDiscount(0.20);
            default -> new VipDiscount(0.0);
        };
    }

    private static PaymentMethod choosePaymentMethod() {
        System.out.println("Chọn phương thức thanh toán:");
        System.out.println("1. COD");
        System.out.println("2. Thẻ tín dụng");
        System.out.println("3. MoMo");
        System.out.println("4. VNPay");
        System.out.println("5. ZaloPay");
        int choice = readInt("Chọn: ");
        return switch (choice) {
            case 1 -> new CODPayment();
            case 2 -> new CreditCardPayment();
            case 3 -> new MomoPayment();
            case 4 -> new VNPayPayment();
            case 5 -> new ZaloPayPayment();
            default -> new CODPayment();
        };
    }

    private static void viewOrders() {
        System.out.println("=== Danh sách đơn hàng ===");
        List<Order> savedOrders = currentRepository.findAll();
        if (savedOrders.isEmpty()) {
            System.out.println("Chưa có đơn hàng nào.");
            return;
        }
        for (Order o : savedOrders) System.out.println(o.getOrderId() + " - " + o.getCustomer().getName());
    }

    private static void printRevenue() {
        System.out.println("Tổng doanh thu: " + (long) totalRevenue);
    }

    private static void addNewPaymentMethod() {
        System.out.println("Thêm phương thức thanh toán mới (mô phỏng): ZaloPay");
        System.out.println("Đã thêm phương thức thanh toán ZaloPay");
    }

    private static void addNewDiscountStrategy() {
        System.out.println("Thêm chiến lược giảm giá mới (mô phỏng): VIP 20%");
        System.out.println("Đã thêm chiến lược giảm giá VIP");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Vui lòng nhập số: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static long readLong(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextLong()) {
            System.out.print("Vui lòng nhập số: ");
            scanner.next();
        }
        long value = scanner.nextLong();
        scanner.nextLine();
        return value;
    }
}
