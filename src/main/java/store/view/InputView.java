package store.view;

import camp.nextstep.edu.missionutils.Console;
import store.message.InputMessage;

public class InputView {

    public String readOrder() {
        System.out.println(InputMessage.GET_ORDER);
        return Console.readLine();
    }

    public String readPromotionBenefit(String productName, int quantity) {
        System.out.printf(InputMessage.GET_PROMOTION_BENEFIT + "\n", productName, quantity);
        return Console.readLine();
    }

    public String readFullPricePayment(String productName, int quantity) {
        System.out.printf(InputMessage.GET_FULL_PRICE+ "\n", productName, quantity);
        return Console.readLine();
    }

    public String readMembershipDiscount() {
        System.out.println(InputMessage.GET_MEMBERSHIP_DISCOUNT);
        return Console.readLine();
    }

    public String readContinuePurchase() {
        System.out.println();
        System.out.println(InputMessage.GET_CONTINUE_PURCHASE);
        return Console.readLine();
    }
}
