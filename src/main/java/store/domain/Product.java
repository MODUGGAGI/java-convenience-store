package store.domain;

import java.util.List;
import store.domain.dto.PromotionInfo;
import store.domain.dto.PromotionResult;

public class Product {

    private String name;
    private int price;
    private int quantity;
    private Promotion promotion;

    public Product(String name, int price, int quantity, Promotion promotion) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.promotion = promotion;
    }

    public List<String> productInfo() {

        String stringPrice = String.valueOf(price);
        String parsedPrice = stringPrice.replaceAll("\\B(?=(\\d{3})+(?!\\d))", ",");
        String stringQuantity = String.valueOf(quantity);
        String promotionName = promotion == null ? "" : promotion.getName();

        return List.of(name, parsedPrice, stringQuantity, promotionName);
    }

    public boolean matchName(String productName) {
        return name.equals(productName);
    }

    public boolean checkQuantity() {
        return quantity > 0;
    }

    public int getQuantity() {
        return quantity;
    }

    public Promotion getPromotion() {
        return promotion;
    }

    public int getPrice() {
        return this.price;
    }

    public PromotionResult calculateOrder(int orderQuantity) {

        if (promotion == null || !promotion.checkValidDate()) {
            // 프로모션이 없는 경우
            // 일반 구매이므로 필요없음
            return new PromotionResult(name, orderQuantity, 0, 0, 0, 0, orderQuantity);
        }

        PromotionInfo promotionInfo = promotion.getPromotionInfo();

        int buy = promotionInfo.buy;
        int get = promotionInfo.get;

        int bonus = buy + get;

        // 재고보다 주문 수량이 많은 경우
        if (orderQuantity > quantity) {
            int setCount = quantity / bonus;
            int promotionAppliedQuantity = quantity;  // 프로모션 재고 전부 사용
            int freeQuantity = setCount * get;
            int promotionDiscount = freeQuantity * price;
            int remainOrderQuantity = orderQuantity - quantity;  // 일반 재고에서 사용할 수량
            int additionalQuantity = 0;
            int nonPromotionQuantity = orderQuantity - (setCount * bonus);  // 프로모션 혜택 못 받은 수량
            return new PromotionResult(name, promotionAppliedQuantity, freeQuantity, promotionDiscount, remainOrderQuantity, additionalQuantity, nonPromotionQuantity);
        }

        int setCount = orderQuantity / bonus;
        int freeQuantity = setCount * get;
        int promotionDiscount = freeQuantity * price;
        int remainOrderQuantity = orderQuantity - (setCount * bonus);
        int additionalQuantity = 0;
        if (remainOrderQuantity == buy && orderQuantity + get <= this.quantity) {
            additionalQuantity = get;
        }
        // 프로모션 재고로 충분
        // 전체 주문 수량을 프로모션 재고에서 사용
        return new PromotionResult(name, orderQuantity, freeQuantity, promotionDiscount, 0, additionalQuantity, remainOrderQuantity);
    }

    public Order generateOrder(int orderQuantity) {
        return new Order(name, price, orderQuantity);
    }

    public String getName() {
        return name;
    }

    public void deductStock(int quantity) {
        this.quantity -= quantity;
    }
}
