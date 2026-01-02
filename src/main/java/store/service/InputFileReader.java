package store.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import store.domain.Product;
import store.domain.Promotion;
import store.repository.ProductRepository;
import store.repository.PromotionRepository;

public class InputFileReader {

    private final ProductRepository productRepository;
    private final PromotionRepository promotionRepository;

    public InputFileReader(ProductRepository productRepository, PromotionRepository promotionRepository) {
        this.productRepository = productRepository;
        this.promotionRepository = promotionRepository;
    }

    public void productsScan() {

        try {
            // 파일 입력스트림 생성
            FileReader fileReader = new FileReader("src/main/resources/products.md");
            // 입력 버퍼 생성
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            bufferedReader.readLine();

            while(true) {
                String rawProduct = bufferedReader.readLine();

                if (rawProduct == null) {
                    break;
                }

                addProduct(rawProduct);
            }

        } catch (IOException e) {
            System.out.println("잘못된 입력입니다.");
        }

    }
    public void promotionsScan() {

        try {
            // 파일 입력스트림 생성
            FileReader fileReader = new FileReader("src/main/resources/promotions.md");
            // 입력 버퍼 생성
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String rawPromotion = bufferedReader.readLine();
            while((rawPromotion = bufferedReader.readLine()) != null) {
                addPromotions(rawPromotion);
            }

        } catch (IOException e) {
            System.out.println("잘못된 입력입니다.");
        }
    }

    private void addProduct(String rawProduct) {
        String[] productInfo = rawProduct.split(",");

        String productName = productInfo[0];
        int productPrice = Integer.parseInt(productInfo[1]);
        int productQuantity = Integer.parseInt(productInfo[2]);
        String promotionName = productInfo[3];

        Promotion promotion = promotionRepository.findPromotion(promotionName);

        Product product = new Product(productName, productPrice, productQuantity, promotion);

        productRepository.addProduct(product);
    }

    private void addPromotions(String rawPromotion) {
        String[] promotionInfo = rawPromotion.split(",");

        String promotionName = promotionInfo[0];
        int promotionBuy = Integer.parseInt(promotionInfo[1]);
        int promotionGet = Integer.parseInt(promotionInfo[2]);
        LocalDate productStartDate = LocalDate.parse(promotionInfo[3]);
        LocalDate productEndDate = LocalDate.parse(promotionInfo[4]);

        Promotion promotion = new Promotion(promotionName, promotionBuy, promotionGet, productStartDate, productEndDate);

        promotionRepository.addPromotion(promotion);
    }
}
