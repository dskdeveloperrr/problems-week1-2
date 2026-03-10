import java.util.*;

public class problem4 {

    static HashMap<String, Set<String>> index = new HashMap<>();
    static int N = 5;

    static List<String> ngrams(String text) {
        String[] words = text.split("\\s+");
        List<String> grams = new ArrayList<>();

        for (int i = 0; i <= words.length - N; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < N; j++)
                sb.append(words[i + j]).append(" ");
            grams.add(sb.toString().trim());
        }
        return grams;
    }

    static void addDocument(String id, String text) {
        for (String g : ngrams(text)) {
            index.computeIfAbsent(g, k -> new HashSet<>()).add(id);
        }
    }

    static void analyze(String id, String text) {

        Map<String, Integer> matches = new HashMap<>();

        for (String g : ngrams(text)) {

            if (index.containsKey(g)) {
                for (String doc : index.get(g)) {
                    matches.put(doc, matches.getOrDefault(doc, 0) + 1);
                }
            }
        }

        System.out.println(matches);
    }

    public static void main(String[] args) {

        addDocument("essay1", "java programming is powerful and widely used");

        analyze("essay2", "java programming is powerful and useful");
    }
}