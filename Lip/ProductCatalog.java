package Lip;

import java.util.ArrayList;

public class ProductCatalog {
    private ArrayList<Product> products = new ArrayList<>();
    //RI : products list is not null, contains no null elements, and no duplicate products.
    //AF :AF(products) = A catalog of all available products.
    
    private void checkRap(){
        if (products == null) {
            throw new RuntimeException("RI violated! : products list cannot be null");
        }
        // check for duplicate products
        for (int i = 0; i < products.size(); i++) {
            for (int j = i+1; j < products.size(); j++) {
                if (products.get(i).equals(products.get(j))) {
                     throw new RuntimeException("RI violated! : catalog contains duplicate products.");
                }
            }
        }
    }

    public ProductCatalog(){
        checkRap();
    }

    /**
     * เพิ่มสินค้าใหม่เข้าสู่แคทตาล็อก
     * @param product สินค้าที่ต้องการเพิ่ม
     */
    public void addProduct(Product product){
        if (product != null && !products.contains(product)) {
            products.add(product);
        }
        checkRap();
    }
    /**
     * ค้นหาสินค้าจากรหัสสินค้า
     * @param productID รหัสสินค้าที่ต้องการค้นหา
     * @return อ็อบเจกต์ product หากพบ หรือ null หากไม่พบ
     */
    public Product findById(String productID){
        for (Product p : products) {
            if (p.getProductID().equals(productID)) {
                return p;
            }
        }
        return null;
    }
}
