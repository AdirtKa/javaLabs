package secondLab;

import java.util.*;

/**
 * Простая и понятная реализация «скидок за разные тома».
 * Жадно собираем группы из разных книг + трюк замены (5+3) -> (4+4).
 */
public class BookStore {
    private static final int PRICE = 400;
    private static final int[] DISCOUNT = {0, 0, 5, 10, 20, 25}; // по размеру группы

    public static int calculateBasketCost(List<Integer> books) {
        if (books == null || books.isEmpty()) return 0;

        int[] count = new int[5]; // тома 1..5 -> индексы 0..4
        for (Integer id : books) {
            if (id == null || id < 1 || id > 5) {
                throw new IllegalArgumentException("Книга вне диапазона 1..5: " + id);
            }
            count[id - 1]++;
        }

        // Жадно делаем группы из максимально разных книг
        int[] groups = new int[6]; // groups[k] = сколько групп размера k
        while (true) {
            int taken = 0;
            for (int i = 0; i < 5; i++) {
                if (count[i] > 0) {
                    count[i]--;
                    taken++;
                }
            }
            if (taken == 0) break;
            groups[taken]++;
        }

        // Трюк оптимальности: пары (5 и 3) заменяем на (4 и 4)
        int pairs = Math.min(groups[5], groups[3]);
        if (pairs > 0) {
            groups[5] -= pairs;
            groups[3] -= pairs;
            groups[4] += 2 * pairs;
        }

        int total = 0;
        for (int k = 1; k <= 5; k++) {
            if (groups[k] == 0) continue;
            int full = k * PRICE;
            int withDiscount = full * (100 - DISCOUNT[k]) / 100;
            total += groups[k] * withDiscount;
        }
        return total;
    }
}
