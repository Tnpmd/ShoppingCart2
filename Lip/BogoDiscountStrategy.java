package Lip;
    
    /**
     * กลยุทธ์ส่วนลด BOGO (ซื้อ1แถม1)
     */
public class BogoDiscountStrategy implements DiscountStrategy{
    @Override
    public double calculatePrice(CartItem item) {
        int quantity = item.getQuantity();
        double price = item.getProduct().getPrice();
        int quantityToPay = (quantity + 1) / 2;
        return price*quantityToPay;
    }
    
}
