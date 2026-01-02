package store.repository;

import java.util.ArrayList;
import java.util.List;
import store.domain.Promotion;

public class PromotionRepository {

    private final List<Promotion> promotions = new ArrayList<>();

    public void addPromotion(Promotion promotion) {
        promotions.add(promotion);
    }

    public Promotion findPromotion(String promotionName) {

        if (promotionName == null || promotionName.equals("null")) {
            return null;
        }

        for (Promotion promotion : promotions) {
            if (promotion.checkPromotionName(promotionName)) {
                return promotion;
            }
        }

        return null;
    }

}
