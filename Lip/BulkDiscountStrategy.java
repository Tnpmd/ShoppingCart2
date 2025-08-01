package Lip;

    /**
     * กลยุทธ์ส่วนลด Bulk(ซื้อเยอะลดราคา)
     */
public class BulkDiscountStrategy implements DiscountStrategy{
    private final int minimumQuanity;
    private final double discountPercentage;
    
    public BulkDiscountStrategy(int minimumQuanity, double discountPercentage){
        this.minimumQuanity = minimumQuanity;
        this.discountPercentage = discountPercentage;
    }
    @Override
    public double calculatePrice(CartItem item) {
        double originalPrice = item.getProduct().getPrice()*item.getQuantity();
        if (item.getQuantity() >= minimumQuanity) {
            return originalPrice*(1.0 - discountPercentage);
        }
        return originalPrice;
    }
    
}
