package store.controller;

import java.util.List;
import store.domain.Order;
import store.domain.dto.PromotionResult;
import store.service.ConvenienceService;
import store.validator.InputValidator;
import store.view.InputView;
import store.view.OutputView;

public class ConvenienceController {

    private final ConvenienceService service = new ConvenienceService();
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void startSales() {
        service.startConvenienceStoreSetting();
        sales();


    }

    private void sales() {

        boolean shouldContinue = true;

        while (shouldContinue) {
            outputView.printProductList(service.retrieveProductList());
            order();
            shouldContinue = readContinuePurchase();
        }
    }

    private boolean readContinuePurchase() {
        try{
            String demand = inputView.readContinuePurchase();
            return InputValidator.parseDemand(demand);
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            return readContinuePurchase();
        }
    }

    private void order() {
        List<Order> orders = readOrder();
        service.processPromotion(orders);

        for (Order order : orders) {
            PromotionResult promotionResult = order.getPromotionResult();

            checkPromotionBenefit(order);
            checkFullPricePayment(promotionResult);
        }

        boolean memberShipDiscount = readMemberShipDiscount();

        service.confirmOrder(orders, memberShipDiscount);

        outputView.printReceipt(orders, memberShipDiscount);
    }

    private boolean readMemberShipDiscount() {
        try{
            String demand = inputView.readMembershipDiscount();
            return InputValidator.parseDemand(demand);
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            return readMemberShipDiscount();
        }
    }

    private void checkFullPricePayment(PromotionResult promotionResult) {
        if (promotionResult.regularPriceQuantity > 0) {
            boolean demand = readFullPricePayment(promotionResult.productName, promotionResult.nonPromotionQuantity);

            if (demand) {
                promotionResult.acceptRegularPrice();
            }
        }
    }

    private void checkPromotionBenefit(Order order) {
        PromotionResult promotionResult = order.getPromotionResult();
        if (promotionResult.additionalQuantity > 0) {
            boolean demand = readPromotionBenefit(promotionResult.productName, promotionResult.additionalQuantity);

            if (demand) {
                promotionResult.acceptAdditional(order.getPrice());
                order.increaseQuantity(promotionResult.additionalQuantity);
            }
        }
    }

    private boolean readFullPricePayment(String productName, int quantity) {
        try{
            String demand = inputView.readFullPricePayment(productName, quantity);
            return InputValidator.parseDemand(demand);
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            return readFullPricePayment(productName, quantity);
        }
    }

    private boolean readPromotionBenefit(String productName, int quantity) {
        try{
            String demand = inputView.readPromotionBenefit(productName, quantity);
            return InputValidator.parseDemand(demand);
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            return readPromotionBenefit(productName, quantity);
        }
    }

    private List<Order> readOrder() {
        try{
            String order = inputView.readOrder();
            List<String> orders = InputValidator.validateOrder(order);
            return service.parseOrder(orders);
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            return readOrder();
        }
    }
}
