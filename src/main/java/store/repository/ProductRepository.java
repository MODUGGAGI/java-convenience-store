package store.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import store.domain.Product;

public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> findProductByName(String productName) {

        return products.stream()
                .filter(product -> product.matchName(productName))
                .filter(Product::checkQuantity)
                .toList();
    }

    public boolean checkPromotion(String productName) {
        return products.stream().anyMatch(product -> product.matchName(productName) && product.getPromotion() != null);
    }

    public Optional<Product> findProductByNameWithPromotion(String productName) {
        List<Product> productList = products.stream().filter(product -> product.matchName(productName)).toList();

        return productList.stream().filter(p -> (p.getPromotion() != null) && p.checkQuantity()).findFirst();
    }

    public Optional<Product> findProductByNameWithOutPromotion(String productName) {
        List<Product> productList = products.stream().filter(product -> product.matchName(productName)).toList();

        return productList.stream().filter(p -> (p.getPromotion() == null) && p.checkQuantity()).findFirst();
    }

    public List<Product> findAll() {
        return products;
    }
}
