import interfacees.DiscountStrategy;
import classes.PercentageDiscount;
import classes.FixedDiscount;
import classes.NoDiscount;
import classes.HolidayDiscount;
import classes.OrderCalculator;

public class ss7_2 {
    public static void main(String[] args) {
        double total = 1_000_000;

        DiscountStrategy percentage10 = new PercentageDiscount(0.10);
        OrderCalculator calc1 = new OrderCalculator(percentage10);
        double result1 = percentage10.applyDiscount(total);
        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng PercentageDiscount 10%");
        System.out.println("Số tiền sau giảm: " + (long) result1);
        System.out.println();

        DiscountStrategy fixed50k = new FixedDiscount(50_000);
        double result2 = fixed50k.applyDiscount(total);
        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng FixedDiscount 50.000");
        System.out.println("Số tiền sau giảm: " + (long) result2);
        System.out.println();

        DiscountStrategy noDiscount = new NoDiscount();
        double result3 = noDiscount.applyDiscount(total);
        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng NoDiscount");
        System.out.println("Số tiền sau giảm: " + (long) result3);
        System.out.println();

        DiscountStrategy holiday15 = new HolidayDiscount();
        double result4 = holiday15.applyDiscount(total);
        System.out.println("Thêm HolidayDiscount 15% (không sửa code cũ)");
        System.out.println("Số tiền sau giảm: " + (long) result4);
    }
}

