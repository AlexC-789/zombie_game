package main;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

public class WordLoader {
    private List<String> words;

    public WordLoader(String resourcePath) {
        words = new ArrayList<>();

        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {

            if (is == null) {
                throw new RuntimeException("❌ Could not find resource: " + resourcePath);
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                String line;
                while ((line = br.readLine()) != null) {
                    words.add(line.trim());
                }
            }

            System.out.println("✅ Loaded " + words.size() + " words from " + resourcePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getWordByDifficulty(int level) {
        int minLen = Math.min(3 + level, 10);
        List<String> filtered = words.stream()
                .filter(w -> w.length() >= minLen && w.length() <= minLen + 3)
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            return "placeholder"; // prevent crash
        }

        Random rand = new Random();
        return filtered.get(rand.nextInt(filtered.size()));
    }
}
