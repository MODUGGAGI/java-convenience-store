package store.validator;

import java.util.List;
import store.message.ErrorMessage;

public class InputValidator {

    public static List<String> validateOrder(String order) {

        String[] orders = order.split(",");

        for (String eachOrder : orders) {
            boolean matches = eachOrder.matches("\\[[가-힣]+-[0-9]+\\]");

            if (!matches) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_FORMAT.toString());
            }
        }

        return List.of(orders);

    }

    public static boolean parseDemand(String demand) {

        validateDemand(demand);

        if (demand.equals("Y")) {
            return true;
        }

        return false;
    }

    private static void validateDemand(String demand) {
        if (!demand.equals("Y") && !demand.equals("N")) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.toString());
        }
    }
}
