import java.util.*;

class Transaction {
    int id;
    int amount;
    String merchant;

    Transaction(int id, int amount, String merchant) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
    }
}

public class problem9 {

    static void findTwoSum(List<Transaction> list, int target) {

        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : list) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                System.out.println("Pair: " + map.get(complement).id + ", " + t.id);
            }

            map.put(t.amount, t);
        }
    }

    static void detectDuplicates(List<Transaction> list) {

        Map<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : list) {

            String key = t.amount + "-" + t.merchant;

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(t);
        }

        for (String k : map.keySet()) {
            if (map.get(k).size() > 1) {
                System.out.println("Duplicate group: " + map.get(k));
            }
        }
    }

    public static void main(String[] args) {

        List<Transaction> transactions = List.of(
                new Transaction(1, 500, "StoreA"),
                new Transaction(2, 300, "StoreB"),
                new Transaction(3, 200, "StoreC")
        );

        findTwoSum(transactions, 500);
        detectDuplicates(transactions);
    }
}