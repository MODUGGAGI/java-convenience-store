package store.view;

import java.util.List;
import store.domain.Order;
import store.domain.Product;
import store.domain.dto.PromotionResult;
import store.message.OutputMessage;

public class OutputView {

    public void printProductList(List<Product> productList) {
        System.out.println(OutputMessage.GREETING_MESSAGE);
        System.out.println();

        for (Product product : productList) {
            List<String> productInfo = product.productInfo();
            printEachProduct(productInfo);
        }
    }

    public void printError(String errorMessage) {
        System.out.println(errorMessage);
    }

    public void printReceipt(List<Order> orders, boolean membershipDiscount) {
        System.out.println();
        System.out.println(OutputMessage.RECEIPT_HEADER);
        System.out.println(OutputMessage.RECEIPT_PRODUCT_HEADER);

        int totalQuantity = 0;
        int totalAmount = 0;
        int promotionDiscount = 0;

        // 구매 상품 출력 및 계산
        for (Order order : orders) {
            String name = order.getName();
            int quantity = order.getQuantity();
            int price = order.getPrice();
            int amount = quantity * price;

            totalQuantity += quantity;
            totalAmount += amount;

            PromotionResult result = order.getPromotionResult();
            if (result != null) {
                promotionDiscount += result.promotionDiscount;
            }

            System.out.printf("%s\t\t%d\t%s\n", name, quantity, formatPrice(amount));
        }

        // 증정 상품 출력
        System.out.println(OutputMessage.RECEIPT_GIFT_HEADER);
        for (Order order : orders) {
            PromotionResult result = order.getPromotionResult();
            if (result != null && result.freeQuantity > 0) {
                System.out.printf("%s\t\t%d\n", result.productName, result.freeQuantity);
            }
        }

        // 금액 계산
        int membershipDiscountAmount = 0;
        if (membershipDiscount) {
            membershipDiscountAmount = calculateMembershipDiscount(orders);
        }

        int finalAmount = totalAmount - promotionDiscount - membershipDiscountAmount;

        // 합계 출력
        System.out.println(OutputMessage.RECEIPT_DIVIDER);
        System.out.printf(OutputMessage.RECEIPT_TOTAL + "\n", totalQuantity, formatPrice(totalAmount));
        System.out.printf(OutputMessage.RECEIPT_PROMOTION_DISCOUNT + "\n", formatPrice(promotionDiscount));
        System.out.printf(OutputMessage.RECEIPT_MEMBERSHIP_DISCOUNT + "\n", formatPrice(membershipDiscountAmount));
        System.out.printf(OutputMessage.RECEIPT_FINAL_PRICE + "\n", formatPrice(finalAmount));
    }

    private int calculateMembershipDiscount(List<Order> orders) {
        int regularPriceAmount = 0;

        for (Order order : orders) {
            PromotionResult result = order.getPromotionResult();
            if (result != null) {
                // 프로모션 미적용 금액 = 프로모션 혜택 못 받은 수량 * 가격
                regularPriceAmount += result.nonPromotionQuantity * order.getPrice();
            }
        }

        int discount = (int)(regularPriceAmount * 0.3);
        return Math.min(discount, 8000);
    }

    private String formatPrice(int price) {
        return String.format("%,d", price);
    }

    private void printEachProduct(List<String> productInfo) {
        String productName = productInfo.get(0);
        String productPrice = productInfo.get(1);
        String productQuantity = productInfo.get(2) + "개";
        String productPromotion = productInfo.get(3) == null ? "" : productInfo.get(3);

        if (productQuantity.equals("0개")) {
            productQuantity = "재고없음";
        }

        if (productPromotion.equals("null")) {
            productPromotion = "";
        }

        System.out.printf(OutputMessage.PRODUCT_LIST + "\n", productName, productPrice, productQuantity, productPromotion);
    }
}
