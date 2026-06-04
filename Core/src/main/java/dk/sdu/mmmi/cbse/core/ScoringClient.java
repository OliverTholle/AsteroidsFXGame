package dk.sdu.mmmi.cbse.core;

import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScoringClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;
    private final Path localScorePath = Paths.get(".asteroidsfx", "score.txt");
    private final Object localScoreLock = new Object();
    private volatile boolean warnedAboutFallback;

    public ScoringClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        this.baseUrl = resolveBaseUrl();
    }

    public int getScore() {
        try {
            Integer score = restTemplate.getForObject(baseUrl, Integer.class);
            int resolvedScore = score != null ? score : 0;
            writeLocalScore(resolvedScore);
            return resolvedScore;
        } catch (Exception e) {
            warnAndUseLocalFallback("fetch", e);
            return readLocalScore();
        }
    }

    public void addScore(int points) {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(baseUrl + "/add")
                    .queryParam("points", points)
                    .toUriString();
            Integer updatedScore = restTemplate.postForObject(url, null, Integer.class);
            if (updatedScore != null) {
                writeLocalScore(updatedScore);
            }
        } catch (Exception e) {
            warnAndUseLocalFallback("add", e);
            addToLocalScore(points);
        }
    }

    public void resetScore() {
        try {
            restTemplate.postForObject(baseUrl + "/reset", null, Void.class);
            writeLocalScore(0);
        } catch (Exception e) {
            warnAndUseLocalFallback("reset", e);
            writeLocalScore(0);
        }
    }

    private void warnAndUseLocalFallback(String action, Exception e) {
        if (!warnedAboutFallback) {
            System.err.println("Scoring MicroService unavailable during '" + action + "'. Using local file at '"
                    + localScorePath.toAbsolutePath() + "'. Root cause: " + e.getMessage());
            warnedAboutFallback = true;
        }
    }

    private String resolveBaseUrl() {
        String fromProperty = System.getProperty("scoring.baseUrl");
        if (fromProperty != null && !fromProperty.isBlank()) {
            return trimTrailingSlash(fromProperty.trim());
        }

        String fromEnvironment = System.getenv("SCORING_BASE_URL");
        if (fromEnvironment != null && !fromEnvironment.isBlank()) {
            return trimTrailingSlash(fromEnvironment.trim());
        }

        return "http://localhost:8080/score";
    }

    private String trimTrailingSlash(String value) {
        return value.endsWith("/") ? value.substring(0, value.length() - 1) : value;
    }

    private int readLocalScore() {
        synchronized (localScoreLock) {
            try {
                ensureLocalScoreFile();
                String value = Files.readString(localScorePath, StandardCharsets.UTF_8).trim();
                return value.isEmpty() ? 0 : Integer.parseInt(value);
            } catch (IOException | NumberFormatException e) {
                return 0;
            }
        }
    }

    private void addToLocalScore(int points) {
        synchronized (localScoreLock) {
            int current = readLocalScore();
            writeLocalScore(current + points);
        }
    }

    private void writeLocalScore(int score) {
        synchronized (localScoreLock) {
            try {
                ensureLocalScoreFile();
                Files.writeString(localScorePath, Integer.toString(score), StandardCharsets.UTF_8);
            } catch (IOException e) {
                System.err.println("Failed to persist local score file: " + e.getMessage());
            }
        }
    }

    private void ensureLocalScoreFile() throws IOException {
        Path parent = localScorePath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        if (!Files.exists(localScorePath)) {
            Files.writeString(localScorePath, "0", StandardCharsets.UTF_8);
        }
    }
}
