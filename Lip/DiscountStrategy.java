package Lip;

/**
 * interface สำหรับกลยุทธ์การคำนวณราคาสินค้า
 */
public interface DiscountStrategy {
    /**
     * คำนวณราคาสุทธิ์สำหรับสินค้า1ชิ้น
     * @param item รายการสินค้าในตะกร้า
     * @return ราคาโปรโมชัน
     */
    double calculatePrice(CartItem item);
}