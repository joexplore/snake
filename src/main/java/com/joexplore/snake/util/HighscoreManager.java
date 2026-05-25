package com.joexplore.snake.util;

import com.joexplore.snake.model.Difficulty;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class HighscoreManager {

    private static final Path FILE =
            Path.of(System.getProperty("user.home"), ".snake_highscores.json");

    private HighscoreManager() {}

    public static synchronized void saveIfHigher(Difficulty difficulty, int score) {
        int current = getHighscore(difficulty);
        if (score > current) {
            recordScore(difficulty, score);
        }
    }

    public static synchronized void recordScore(Difficulty difficulty, int score) {
        Map<Difficulty, List<Integer>> data = load();
        List<Integer> scores = new ArrayList<>(data.get(difficulty));
        scores.add(score);
        scores.sort(Comparator.reverseOrder());
        if (scores.size() > 5) {
            scores = scores.subList(0, 5);
        }
        data.put(difficulty, new ArrayList<>(scores));
        save(data);
    }

    public static synchronized int getHighscore(Difficulty difficulty) {
        List<Integer> scores = load().get(difficulty);
        return scores.isEmpty() ? 0 : scores.getFirst();
    }

    public static synchronized List<Integer> getTopScores(Difficulty difficulty) {
        return List.copyOf(load().get(difficulty));
    }

    private static Map<Difficulty, List<Integer>> load() {
        Map<Difficulty, List<Integer>> data = emptyData();
        if (!Files.exists(FILE)) {
            return data;
        }

        try {
            String json = Files.readString(FILE);
            for (Difficulty difficulty : Difficulty.values()) {
                String key = difficulty.name();
                Pattern pattern = Pattern.compile("\\\"" + key + "\\\"\\s*:\\s*\\[(.*?)\\]", Pattern.DOTALL);
                Matcher matcher = pattern.matcher(json);
                if (!matcher.find()) {
                    continue;
                }
                String[] tokens = matcher.group(1).split(",");
                List<Integer> scores = new ArrayList<>();
                for (String token : tokens) {
                    String trimmed = token.trim();
                    if (!trimmed.isEmpty()) {
                        try {
                            scores.add(Integer.parseInt(trimmed));
                        } catch (NumberFormatException ignored) {
                        }
                    }
                }
                scores.sort(Comparator.reverseOrder());
                if (scores.size() > 5) {
                    scores = scores.subList(0, 5);
                }
                data.put(difficulty, new ArrayList<>(scores));
            }
        } catch (IOException ignored) {
        }
        return data;
    }

    private static void save(Map<Difficulty, List<Integer>> data) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        Difficulty[] values = Difficulty.values();
        for (int i = 0; i < values.length; i++) {
            Difficulty difficulty = values[i];
            json.append("  \"").append(difficulty.name()).append("\": [");
            List<Integer> scores = data.get(difficulty);
            for (int j = 0; j < scores.size(); j++) {
                json.append(scores.get(j));
                if (j < scores.size() - 1) {
                    json.append(", ");
                }
            }
            json.append("]");
            if (i < values.length - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("}\n");

        try {
            Files.writeString(FILE, json.toString());
        } catch (IOException ignored) {
        }
    }

    private static Map<Difficulty, List<Integer>> emptyData() {
        Map<Difficulty, List<Integer>> data = new EnumMap<>(Difficulty.class);
        for (Difficulty difficulty : Difficulty.values()) {
            data.put(difficulty, new ArrayList<>());
        }
        return data;
    }
}

