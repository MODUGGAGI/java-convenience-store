package store.message;

public enum ErrorMessage {
    INVALID_INPUT_FORMAT("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해 주세요."),
    NO_PRODUCT("[ERROR] 존재하지 않는 상품입니다. 다시 입력해 주세요."),
    PRODUCT_OVER_STOCK("[ERROR] 재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해 주세요."),
    INVALID_INPUT("[ERROR] 잘못된 입력입니다. 다시 입력해 주세요.")
    ;

    private final String description;

    ErrorMessage(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
