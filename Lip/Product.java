package Lip;
/** ADT ที่เก็บข้อมูลสินค้าทั้งหมดที่มีอยู่ productID&productName ไม่เป็นnull/blank และ priceต้องไม่ติดลบ
 */
public final class Product {
    private final String productID ;
    private final String productName;
    private final double price;
    //Rep Invariant (RI) :
    //- productID&productName must not be null/blank.
    //- price must not be negative.

    //Abstraction Function(AF) :
    //- AF(productID, productName, price) = A product with the given ID, Name, and price

    /**
     * สร้าง obj product พร้อมตรวจสอบความถูกต้องของข้อมูล
     * @param Id รหัสของสินค้า
     * @param name ชื่อสินค้า
     * @param price ราคาของสินค้า
     */
    public Product(String Id, String name, double price){
        this.productID = Id;
        this.productName = name;
        this.price = price;
        checkRap();
    }
    public String getProductID(){ return productID; }
    public String getProductName(){ return productName; }
    public double getPrice(){ return price; }

    /**
     * ตรวจสอบว่า Rep Invariant เป็นจริงหรือไม่
     */
    private void checkRap(){
        if (productID == null || productID.isBlank()) {
            throw new RuntimeException("RI violated! : productID cannot be blank.");
        }if (productName == null||productName.isBlank()) {
            throw new RuntimeException("RI violated! : productName cannot be blank.");
        }
        if (price < 0) {
            throw new RuntimeException("RI violated! : price cannot be negative.");
        }
    }
    
    /**
     * เปรียบเทียบproductสองชิ้นเท่ากันเมื่อproductIDเหมือนกัน
     * @param obj objectที่ต้องการเปรียบเทียบ
     * @return ture เมื่อ productID เหมือนกัน
     */
    @Override
    public boolean equals(Object obj){
        if (this == obj)return true;
        if (obj == null|| getClass() != obj.getClass() )return false;
        Product product = (Product) obj;
        return this.productID.equals(product.productID);
    }
    
    }
