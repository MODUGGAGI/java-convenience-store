package store.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import store.domain.Product;
import store.repository.ProductRepository;
import store.repository.PromotionRepository;

class InputFileReaderTest {

    ProductRepository productRepository = new ProductRepository();
    PromotionRepository promotionRepository = new PromotionRepository();
    InputFileReader fileReader;

    @BeforeEach
    void setup() {
        fileReader = new InputFileReader(productRepository, promotionRepository);
    }

    @DisplayName("파일의 상품 목록 읽기 테스트")
    @Test
    public void 상품_목록_읽기() {
        //given
        fileReader.productsScan();
        List<Product> allProduct = productRepository.findAll();

        //when
        Product firstProduct = allProduct.get(0);
        List<String> productInfo = firstProduct.productInfo();

        for (String s : productInfo) {
            System.out.println(s);
        }

        //then
        Assertions.assertThat(productInfo.contains("콜라")).isTrue();
    }

    @DisplayName("파일의 프로모션 목록 읽기 테스트")
    @Test
    public void 프로모션_목록_읽기() {
        //given
        fileReader.promotionsScan();

        //when

        //then
    }

}