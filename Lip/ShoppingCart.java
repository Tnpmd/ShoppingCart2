package Lip;

import java.util.ArrayList;

/**
 * ADT ShoppingCart: ตะกร้าสินค้าที่สามารถเพิ่ม/ลบสินค้า และคำนวณราคารวมได้
 */
public class ShoppingCart {
    private final ArrayList<CartItem> items;
    private final ProductCatalog catalog;
    private final PricingService pricingService;
    
    //RI : item list is not null and no duplicate products in CartItem.
    //AF :AF(item, catalog, pricingService) = A shopping cart containing unique products (via CartItem), with pricing information provided by the given catalog and pricingService.
    
    /**
     * ตรวจสอบความถูกต้องของโครงสร้างภายใน
     */
    private void checkRep() {
        if (items == null) {
            throw new RuntimeException("RI violated: items list is null");
        }

        for (CartItem item : items) {
            if (item == null || item.getProduct() == null) {
                throw new RuntimeException("RI violated: item or its product is null");
            }
        }
        // ตรวจสอบว่าไม่มีสินค้าเดียวกันซ้ำในตะกร้า
        for (int i = 0; i < items.size(); i++) {
            for (int j = i + 1; j < items.size(); j++) {
                if (items.get(i).getProduct().equals(items.get(j).getProduct())) {
                    throw new RuntimeException("RI violated: duplicate products in cart");
                }
            }
        }
    }
    
    /**
     * สร้างตะกร้าเปล่า ๆ ยังไม่มีสินค้า
     * @param pricingService กลยุทธ์สำหรับคำนวณสินค้า
     * @param catalog แคทตาล็อกสินค้า
     */
    public ShoppingCart(PricingService pricingService, ProductCatalog catalog){
        this.items = new ArrayList<>();
        this.catalog = catalog;
        this.pricingService = pricingService;
        checkRep();
    }

    /**
     * เพิ่มสินค้าลงตะกร้า
     * @param productID รหัสสินค้า
     * @param quantity จำนวนสินค้า
     */
    public void addItem(String productID, int quantity){
        Product product = catalog.findById(productID);
        if (product == null || quantity<=0) { return ;} 
        for (CartItem item : items) {
           if (item.getProduct().equals(product)) {
            item.increaseQuantity(quantity);
            checkRep();
            return;
           } 
        }
        items.add(new CartItem(product, quantity));
        checkRep();

    }
    
    /**
     * ลบสินค้าออกจากตะกร้า
     * @param productID รหัสสินค้า
     */
    public void removeItem(String productID){
        Product product = catalog.findById(productID);
        if (product == null) { return ;}
        for (int i = items.size() - 1; i >= 0; i--) {
            if (items.get(i).getProduct().equals(product)) {
                items.remove(i);
            }
        }
        checkRep();
    }

    /**
     * คำนวณราคารวมของสินค้าในตะกร้า(ใช้ PricingService)
     * @return ราคารวมทั้งหมด
     */
    public double getTotalPrice(){
        double total = 0.0;
        for (CartItem item : items) {
            total += pricingService.calculateItemPrice(item);
        }
        return total;

    }

    /**
     * นับจำนวนสินค้าในตะกร้า
     * @return จำนวนสินค้า
     */
    public int getItemCount(){
        return items.size();
    }

    /**
     * ล้างตะกร้า
     */
    public void clearCart(){
        items.clear();
        checkRep();
    }
}
