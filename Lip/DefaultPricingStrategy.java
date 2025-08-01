package Lip;

public class DefaultPricingStrategy implements DiscountStrategy{
    /**
     * การคำนวณราคาปกติ(ไม่มีส่วนลด)
     */
    @Override
    public double calculatePrice(CartItem item) {
        return item.getProduct().getPrice()*item.getQuantity();
    }
    
}
