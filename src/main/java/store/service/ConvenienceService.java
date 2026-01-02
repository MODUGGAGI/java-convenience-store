package store.service;

import java.util.ArrayList;
import java.util.List;
import store.domain.Order;
import store.domain.Product;
import store.domain.dto.PromotionResult;
import store.message.ErrorMessage;
import store.repository.OrderRepository;
import store.repository.ProductRepository;
import store.repository.PromotionRepository;

public class ConvenienceService {

    private final ProductRepository productRepository = new ProductRepository();
    private final PromotionRepository promotionRepository = new PromotionRepository();
    private final OrderRepository orderRepository = new OrderRepository();

    private final InputFileReader inputFileReader = new InputFileReader(productRepository, promotionRepository);

    public void startConvenienceStoreSetting() {
        inputFileReader.promotionsScan();
        inputFileReader.productsScan();
    }

    public List<Product> retrieveProductList() {
        return productRepository.findAll();
    }

    public List<Order> parseOrder(List<String> rawOrders) {

        List<Order> orders = new ArrayList<>();

        for (String eachOrder : rawOrders) {

            eachOrder = eachOrder.replace("[", "");
            eachOrder = eachOrder.replace("]", "");
            String[] orderInfo = eachOrder.split("-");

            String productName = orderInfo[0];
            int orderQuantity = Integer.parseInt(orderInfo[1]);

            validateCustomerOrder(productName, orderQuantity);

            orders.add(generateOrder(productName, orderQuantity));
        }

        return orders;
    }

    public void processPromotion(List<Order> orders) {
        for (Order order : orders) {
            String productName = order.getName();
            Product promotionProduct = getPromotionProduct(productName);

            if (promotionProduct != null) {
                PromotionResult promotionResult = promotionProduct.calculateOrder(order.getQuantity());
                order.setPromotionResult(promotionResult);
                continue;
            }

            Product regularProduct = getRegularProduct(productName);
            PromotionResult promotionResult = regularProduct.calculateOrder(order.getQuantity());
            order.setPromotionResult(promotionResult);
        }
    }

    private Product getRegularProduct(String productName) {

        List<Product> products = productRepository.findProductByName(productName);

        return products.stream()
                .filter(p -> p.getPromotion() == null)
                .findFirst()
                .orElse(null);
    }

    private Product getPromotionProduct(String productName) {

        List<Product> products = productRepository.findProductByName(productName);

        return products.stream()
                .filter(p -> p.getPromotion() != null)
                .findFirst()
                .orElse(null);
    }

    private Order generateOrder(String productName, int orderQuantity) {

        List<Product> products = productRepository.findProductByName(productName);

        return products.get(0).generateOrder(orderQuantity);
    }

    public void confirmOrder(List<Order> orders, boolean membershipDiscount) {
        for (Order order : orders) {
            String productName = order.getName();
            PromotionResult result = order.getPromotionResult();

            // 프로모션 재고에서 차감할 양 계산
            int promotionDeduct = calculatePromotionDeduction(result);

            // 일반 재고에서 차감할 양 계산
            int regularDeduct = calculateRegularDeduction(result);

            // 재고 차감
            deductInventory(productName, promotionDeduct, regularDeduct);
        }
    }

    private int calculatePromotionDeduction(PromotionResult result) {
        int promotionStock = result.promotionAppliedQuantity;

        if (result.acceptedAdditional) {
            promotionStock += result.additionalQuantity;
        }

        return promotionStock;
    }

    private int calculateRegularDeduction(PromotionResult result) {
        if (!result.acceptedRegularPrice) {
            return 0;
        }

        return result.regularPriceQuantity;
    }

    private void deductInventory(String productName, int promotionDeduct, int regularDeduct) {
        Product promotionProduct = getPromotionProduct(productName);
        Product regularProduct = getRegularProduct(productName);

        // 프로모션 재고에서 차감
        if (promotionProduct != null && promotionDeduct > 0) {
            promotionProduct.deductStock(promotionDeduct);
        }
        // 프로모션 상품이 없는데 promotionDeduct가 있으면 일반 재고에서 차감
        else if (promotionProduct == null && promotionDeduct > 0 && regularProduct != null) {
            regularProduct.deductStock(promotionDeduct);
        }

        // 일반 재고에서 추가 차감
        if (regularProduct != null && regularDeduct > 0) {
            regularProduct.deductStock(regularDeduct);
        }
    }

    private void validateCustomerOrder(String productName, int orderQuantity) {

        List<Product> products = productRepository.findProductByName(productName);

        if (products.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.NO_PRODUCT.toString());
        }

        int totalQuantity = products.stream().mapToInt(Product::getQuantity).sum();

        if (totalQuantity < orderQuantity) {
            throw new IllegalArgumentException(ErrorMessage.PRODUCT_OVER_STOCK.toString());
        }
    }
}
