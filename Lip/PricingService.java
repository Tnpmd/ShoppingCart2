package Lip;
/**
 * class สำหรับจัดการโปรโมชันและคำนวณราคา
 */

import java.util.ArrayList;

public class PricingService {
    private record StrategyRule(String sku, DiscountStrategy strategy) {}
    private final ArrayList<StrategyRule> strategies = new ArrayList<>();
    private final DiscountStrategy defaulStrategy = new DefaultPricingStrategy();

    /**
     * ลงทะเบียนกลยุทธ์ส่วนลดสำหรับสินค้าskuที่กำหนด
     * หากมีโปรโมชันสำหรับ sku นี้อยู่แล้ว จะถูกแืนค่าด้วยอันใหม่
     * @param sku รหัสสินค้าที่ผูกกับโปรโมขัน
     * @param strategy กลยุทธ์ส่วนลดที่จะใช้
     */
    public void addStrategy(String sku, DiscountStrategy strategy){
        StrategyRule ruleToremove = null;
        for (StrategyRule rule : strategies) {
            if (rule.sku.equals(sku)) {
                ruleToremove = rule;
                break;
            }   
        }
        if (ruleToremove != null) {
                strategies.remove(ruleToremove);
            }
            strategies.add(new StrategyRule(sku, strategy));
    } 

    /**
     * คำนณราคาสุทธิของสินค้า 1 รายการโดยใช้กลยุทธ์ส่วนลดที่เหมาะสม
     * @param item รายการสินค้าที่ต้องการคำนวณราคา
     * @return ราคาสุทธิหลังหักส่วนลด
     */
    public double calculateItemPrice(CartItem item){
        String sku = item.getProduct().getProductID();
        for (StrategyRule rule : strategies) {
            if (rule.sku.equals(sku)) {
                return rule.strategy.calculatePrice(item);
            }
        }
        return defaulStrategy.calculatePrice(item);
        
    }
}
