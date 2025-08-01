package Lip;

public class CartItem {
    private final Product product;
    private int quantity;
    //Rep Invariant (RI) :
    //- product must not be null.
    //- quantity>0.

    //Abstraction Function(AF) :
    //- AF(product,quantity) = An item in a shopping cart for the given"product"
    //  with the specified'quantity'

    /**
     * สร้างรายการในตะกร้า
     * @param product อ็อบเจกต์สินค้า
     * @param quantity จำนวนสินค้า ต้องมากกว่า0
     */
    public CartItem(Product product , int quantity){
        this.product = product;
        this.quantity = quantity;
        checkRap();
    }

    /**
     * @return อ็อบเจกต์ product
     */
    public Product getProduct(){ return product; }
    public int getQuantity(){ return quantity; }

    /**
     * ตรวจสอบว่า Rep Invariant เป็นจริงหรือไม่
     */
    private void checkRap(){
        if (product == null) {throw new RuntimeException("RI violated! : product cannot be null");}
        if (quantity <= 0) {throw new RuntimeException("RI violated! : quantity must be positive");}
    }

    /**
     * เพิ่มจำนวนสินค้าในรายการนี้
     * @param amount จำนวนที่ต้องการเพิ่ม(ต้องเป็นค่าบวก)
     */
    public void increaseQuantity(int amount){
        if (amount > 0) {
            this.quantity += amount;
        }
        checkRap();
    }
}
