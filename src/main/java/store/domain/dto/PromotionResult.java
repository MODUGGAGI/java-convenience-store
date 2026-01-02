package store.domain.dto;

public class PromotionResult {

    public String productName;
    public int promotionAppliedQuantity; // 프로모션 재고에서 사용하는 총 수량
    public int freeQuantity; // 프로모션 받아서 무료로 받을 수 있는 양
    public int promotionDiscount; // 프로모션으로 할인 받게 되는 금액
    public int regularPriceQuantity; // 정가로 구입해야 되는 양 (일반 재고 사용)
    public int additionalQuantity; // 프로모션으로 추가로 받을 수 있는 양
    public int nonPromotionQuantity; // 프로모션 혜택 못 받고 정가로 사는 수량

    public boolean acceptedAdditional = false;
    public boolean acceptedRegularPrice = false;

    public PromotionResult(String productName, int promotionAppliedQuantity, int freeQuantity, int promotionDiscount, int regularPriceQuantity, int additionalQuantity, int nonPromotionQuantity) {
        this.productName = productName;
        this.promotionAppliedQuantity = promotionAppliedQuantity;
        this.freeQuantity = freeQuantity;
        this.promotionDiscount = promotionDiscount;
        this.regularPriceQuantity = regularPriceQuantity;
        this.additionalQuantity = additionalQuantity;
        this.nonPromotionQuantity = nonPromotionQuantity;
    }

    public void acceptAdditional(int price) {
        acceptedAdditional = true;
        // 추가 수량 수락 시 값 업데이트
        promotionAppliedQuantity += additionalQuantity;
        freeQuantity += additionalQuantity;
        promotionDiscount += additionalQuantity * price;
        nonPromotionQuantity -= additionalQuantity;
    }

    public void acceptRegularPrice() {
        acceptedRegularPrice = true;
    }
}
