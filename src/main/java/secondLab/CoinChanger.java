package secondLab;

import java.util.*;

/**
 * Размен суммы минимальным числом монет (универсально для любых номиналов).
 * Возвращает Map<номинал, количество> (отсортировано по убыванию номиналов).
 */
public class CoinChanger {

    public static Map<Integer, Integer> makeChange(List<Integer> coins, int amount) {
        if (coins == null || coins.isEmpty()) {
            throw new IllegalArgumentException("Набор монет пуст");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма должна быть неотрицательной");
        }

        // Убираем дубликаты, сортируем по убыванию (для красивого вывода)
        Set<Integer> uniq = new HashSet<>(coins);
        List<Integer> denoms = new ArrayList<>(uniq);
        denoms.sort(Comparator.reverseOrder());

        // DP по сумме: минимальное число монет и восстановление решения
        int INF = Integer.MAX_VALUE / 4;
        int[] dp = new int[amount + 1];
        int[] prev = new int[amount + 1];
        Arrays.fill(dp, INF);
        Arrays.fill(prev, -1);
        dp[0] = 0;

        for (int s = 1; s <= amount; s++) {
            for (int c : denoms) {
                if (c <= s && dp[s - c] + 1 < dp[s]) {
                    dp[s] = dp[s - c] + 1;
                    prev[s] = c;
                }
            }
        }

        if (dp[amount] >= INF) {
            throw new IllegalArgumentException("Размен невозможен для суммы " + amount);
        }

        // Восстановление ответа
        Map<Integer, Integer> res = new HashMap<>();
        int s = amount;
        while (s > 0) {
            int c = prev[s];
            res.put(c, res.getOrDefault(c, 0) + 1);
            s -= c;
        }

        // Упорядочим по убыванию номиналов
        List<Integer> keys = new ArrayList<>(res.keySet());
        keys.sort(Comparator.reverseOrder());
        Map<Integer, Integer> ordered = new LinkedHashMap<>();
        for (int k : keys) ordered.put(k, res.get(k));
        return ordered;
    }
}
