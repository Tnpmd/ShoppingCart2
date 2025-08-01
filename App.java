import Lip.*;

public class App {
    private static int passedCount = 0;
    private static int failedCount = 0;
    /**
     * เมธอดเสริมสำหรับตรวจสอบเงื่อนไขและพิมพ์ผลลัพธ์
     * @param testName ชื่อของกรณีทดสอบ
     * @param condition เงื่อนไขที่ต้องเป็นจริงเพื่อให้เทสต์ผ่าน
     */
    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("PASSED: " + testName);
            passedCount++;
        } else {
            System.out.println("FAILED: " + testName);
            failedCount++;
        }
    }

    /**
     * จุดเริ่มต้นการทำงานของโปรแกรมทดสอบ
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("--- Starting Comprehensive E-commerce System Tests ---");
        
        // --- สร้าง Product, ProductCatalog, PricingService---
        Product Milk = new Product("W001","Milk", 12.0);
        Product Pepsi = new Product("W002", "Pepsi", 16.0);
        Product Lays = new Product("S001", "Lay's", 22);
        Product Masita = new Product("S002", "Masita", 20.0);
        Product Pantene = new Product("P001", "Pantene", 169.0);
        Product ParrotOil = new Product("P002", "Parrot", 180.0);

        ProductCatalog catalog = new ProductCatalog();
        catalog.addProduct(Milk);
        catalog.addProduct(Pepsi);
        catalog.addProduct(Lays);
        catalog.addProduct(Masita);
        catalog.addProduct(Pantene);
        catalog.addProduct(ParrotOil);

        PricingService pricingService = new PricingService();
        pricingService.addStrategy("P001", new BogoDiscountStrategy());
        pricingService.addStrategy("W002", new BulkDiscountStrategy(4, 0.05));
        pricingService.addStrategy("P002", new BulkDiscountStrategy(6, 0.10));
       
        
        // --- Test Cases ---
        System.out.println("\n--- Testing ShoppingCart ---");
        ShoppingCart cart = new ShoppingCart(pricingService, catalog);
        check("New cart should be empty", cart.getItemCount() == 0 && cart.getTotalPrice() == 0.0);

        // case 1 : เพิ่มสินค้าใหม่ลงในตะกร้า
        cart.addItem("P001", 3); // Pantene x3
        check("Add new item correctly", cart.getItemCount() == 1 && cart.getTotalPrice() == 338.0); // BOGO: pay for 2
        cart.addItem("W002", 4); // Pepsi x4
        check("Add another new item", cart.getItemCount() == 2 && cart.getTotalPrice() == 338.0 + 60.8); // BUlK: discount of 5% (398.8)
        cart.addItem("P002", 2); // ParrotOil x2
        check("Add a new item", cart.getItemCount() == 3 && cart.getTotalPrice() == 338.0 + 60.8 + 360.0); //(758.8)

        // case 2 : เพิ่มสินค้าซ้ำ
        cart.addItem("P001", 2); // Pantene x3+2 = 5
        check("Add existing item increases quantity", cart.getItemCount() == 3 && cart.getTotalPrice() == 507.0 + 60.8 + 360); // BOGO: pay for 3 (927.8)

        cart.addItem("P002", 4); // ParrotOil x2+4 =6
        check("Add item to meet bulk discount threshold", cart.getItemCount() == 3 && cart.getTotalPrice() == 507.0 + 60.8 +(1080*0.9)); // BUlK: discount of 10% (1539.8)

        // case 3 : เพิ่มสินค้าที่ไม่มีในแคทตาล็อก
        cart.addItem("A001", 1); // Non-existent product
        check("Adding non-existent product does not change cart", cart.getItemCount() == 3 && cart.getTotalPrice() == 1539.8);


        cart.addItem("W001", 0); // Invalid quantity
        check("Adding item with zero quantity does not change cart", cart.getItemCount() == 3 && cart.getTotalPrice() == 1539.8);

        // case 4 : ลบสินค้าออกจากตะกร้า
        cart.removeItem("P002"); // Remove ParrotOil
        check("Remove item correctly updates count and price", cart.getItemCount() == 2 && cart.getTotalPrice() == 567.8);

        // ลบสินค้าที่ไม่มีในแคทตาล็อก
        cart.removeItem("A001"); // Remove non-existent item
        check("Removing non-existent item does not change cart", cart.getItemCount() == 2 && cart.getTotalPrice() == 567.8);
        
        // case 5 : clear cart
        cart.clearCart();
        check("Clear cart works correctly", cart.getItemCount() == 0 && cart.getTotalPrice() == 0.0);

       
        System.out.println("\n--- Testing PricingService and Strategies ---");
        CartItem singlePantene = new CartItem(Pantene, 1);
        CartItem twoPantene = new CartItem(Pantene, 2);
        CartItem threePepsi = new CartItem(Pepsi, 3);
        CartItem tenPepsi = new CartItem(Pepsi, 10);
        CartItem normalMilk = new CartItem(Milk, 3);

        check("BOGO Strategy (1 item)", pricingService.calculateItemPrice(singlePantene) == 169.0);
        check("BOGO Strategy (2 items)", pricingService.calculateItemPrice(twoPantene) == 169.0);
        check("Bulk Strategy (below threshold)", pricingService.calculateItemPrice(threePepsi) == 48.0);
        check("Bulk Strategy (above threshold)", pricingService.calculateItemPrice(tenPepsi) == 152.0);
        check("Default Strategy", pricingService.calculateItemPrice(normalMilk) == 36.0);

        pricingService.addStrategy("P001", new BulkDiscountStrategy(3, 0.50)); // เปลี่ยนโปรโมชัน Pantene เป็นซื้อ 3 ลด 50%
        CartItem threePantene = new CartItem(Pantene, 3);
        check("Promotion update works", pricingService.calculateItemPrice(threePantene) == 253.5); // 507 * 0.5 = 253.5

        System.out.println("\n--- Testing ProductCatalog ---");
        check("Find existing product", catalog.findById("P001").equals(Pantene)); //เทียบว่าproductสองชิ้นเท่ากันไหม(เท่ากันก็ต่อเมื่อ productID เหมือนกัน)
        check("Find non-existent product returns null", catalog.findById("P999") == null);

        // --- สรุปผล ---
        System.out.println("\n--------------------");
        System.out.println("--- Test Summary ---");
        System.out.println("Passed: " + passedCount + ", Failed: " + failedCount);
        if (failedCount == 0) {
            System.out.println("Excellent! All tests passed!");
        } else {
            System.out.println("Some tests failed.");
        }
    }
}

