package store.domain;

import store.domain.dto.PromotionResult;

public class Order {

    private String name;
    // 주문 상품 1개의 정상가 (할인 적용 X)
    private int price;
    private int quantity;
    private PromotionResult promotionResult;

    public Order(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPrice() {
        return price;
    }

    public PromotionResult getPromotionResult() {
        return promotionResult;
    }

    public void setPromotionResult(PromotionResult promotionResult) {
        this.promotionResult = promotionResult;
    }

    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }
}
