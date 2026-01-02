package store.domain;

import camp.nextstep.edu.missionutils.DateTimes;
import java.time.LocalDate;
import store.domain.dto.PromotionInfo;

public class Promotion {

    private final String name;
    private final int buy;
    private final int get;
    private final LocalDate startDate;
    private final LocalDate endDate;

    public Promotion(String name, int buy, int get, LocalDate startDate, LocalDate endDate) {
        this.name = name;
        this.buy = buy;
        this.get = get;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public boolean checkPromotionName(String promotionName) {
        return name.equals(promotionName);
    }

    public boolean checkValidDate() {
        LocalDate now = DateTimes.now().toLocalDate();

        return now.isAfter(startDate) && now.isBefore(endDate);
    }

    public String getName() {
        return name;
    }

    public PromotionInfo getPromotionInfo() {
        return new PromotionInfo(buy, get);
    }
}
