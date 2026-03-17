package classes;

import interfacees.DiscountStrategy;

public class InvoiceGenerator {
    public String generateInvoice(Order order, DiscountStrategy discountStrategy) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== HÓA ĐƠN ===\n");
        sb.append("Khách: ").append(order.getCustomer().getName()).append("\n");

        long total = 0;
        for (var entry : order.getItems().entrySet()) {
            Product p = entry.getKey();
            int quantity = entry.getValue();
            long lineTotal = p.getPrice() * quantity;
            total += lineTotal;
            sb.append(p.getId())
              .append(" - ")
              .append(p.getName())
              .append(" - Số lượng: ").append(quantity)
              .append(" - Đơn giá: ").append(p.getPrice())
              .append(" - Thành tiền: ").append(lineTotal)
              .append("\n");
        }

        double discountedTotal = discountStrategy.applyDiscount(total);
        long discountAmount = total - (long) discountedTotal;

        sb.append("Tổng tiền: ").append(total).append("\n");
        sb.append("Giảm giá: ").append(discountAmount).append("\n");
        sb.append("Cần thanh toán: ").append((long) discountedTotal).append("\n");

        return sb.toString();
    }
}

