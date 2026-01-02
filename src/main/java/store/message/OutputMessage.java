package store.message;

public enum OutputMessage {
    GREETING_MESSAGE("안녕하세요. W편의점입니다.\n" + "현재 보유하고 있는 상품입니다."),
    PRODUCT_LIST("- %s %s원 %s %s"),
    RECEIPT_HEADER("==============W 편의점================"),
    RECEIPT_PRODUCT_HEADER("상품명\t\t수량\t금액"),
    RECEIPT_GIFT_HEADER("=============증    정==============="),
    RECEIPT_DIVIDER("===================================="),
    RECEIPT_TOTAL("총구매액\t\t%d\t%s"),
    RECEIPT_PROMOTION_DISCOUNT("행사할인\t\t\t-%s"),
    RECEIPT_MEMBERSHIP_DISCOUNT("멤버십할인\t\t\t-%s"),
    RECEIPT_FINAL_PRICE("내실돈\t\t\t %s"),
    ;

    private final String description;

    OutputMessage(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
