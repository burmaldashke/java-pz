package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

class LeaderboardRegistry {

    private final Map<String, Integer> playerScores = new HashMap<>();
    private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());

    public void registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.isBlank()) {
            return;
        }
        if (playerScores.containsKey(nickname)) {
            int oldScore = playerScores.get(nickname);
            rankedPlayers.remove(oldScore);
        }
        playerScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
    }

    public int getScore(String nickname) {
        return playerScores.getOrDefault(nickname, -1);
    }

    public void printAllPlayers() {
        int place = 1;
        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            System.out.printf("    #%d | %-11s — %d балів%n", place++, entry.getValue(), entry.getKey());
        }
    }

    public void printTopPlayers(int limit) {
        List<String> top = new ArrayList<>();
        int count = 0;
        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            if (count >= limit) {
                break;
            }
            top.add(entry.getValue() + "=" + entry.getKey());
            count++;
        }
        System.out.println("  ТОП-" + limit + " гравців: " + top);
    }

    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        NavigableMap<Integer, String> range = rankedPlayers.subMap(maxScore, true, minScore, true);
        Map<Integer, String> copy = new TreeMap<>(Collections.reverseOrder());
        copy.putAll(range);
        return copy;
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playerScores);
    }

    public Map.Entry<Integer, String> getLeader() {
        return rankedPlayers.firstEntry();
    }

    public Map.Entry<Integer, String> getLastPlace() {
        return rankedPlayers.lastEntry();
    }

    public int size() {
        return playerScores.size();
    }
}

public class Task2LeaderboardSortedRegistry {

    public static void main(String[] args) {
        LeaderboardRegistry registry = new LeaderboardRegistry();

        registry.registerOrUpdatePlayer("CyberWolf", 1450);
        registry.registerOrUpdatePlayer("NovaStar", 2100);
        registry.registerOrUpdatePlayer("ByteNinja", 1820);
        registry.registerOrUpdatePlayer("PixelQueen", 2480);
        registry.registerOrUpdatePlayer("ShadowFox", 1290);
        registry.registerOrUpdatePlayer("IronByte", 1960);

        System.out.println("=== 1. РЕЄСТРАЦІЯ ТА ОНОВЛЕННЯ БАЛІВ ===");
        System.out.println("  Додано 6 гравців.");
        registry.registerOrUpdatePlayer("ByteNinja", 2220);
        System.out.println("  Оновлено рахунок ByteNinja: 1820 -> 2220");

        System.out.println("\n=== 2. ПОШУК БАЛІВ ЗА НІКНЕЙМОМ (O(1)) ===");
        System.out.println("  NovaStar:    " + registry.getScore("NovaStar"));
        System.out.println("  GhostPlayer: " + registry.getScore("GhostPlayer"));

        System.out.println("\n=== 3. РЕЙТИНГ ТА НАВІГАЦІЯ (O(log n)) ===");
        System.out.println("  Повний рейтинг (" + registry.size() + " гравців):");
        registry.printAllPlayers();

        Map.Entry<Integer, String> leader = registry.getLeader();
        Map.Entry<Integer, String> last = registry.getLastPlace();
        System.out.println("  Лідер (firstEntry):        " + leader.getValue() + " (" + leader.getKey() + ")");
        System.out.println("  Останнє місце (lastEntry): " + last.getValue() + " (" + last.getKey() + ")");
        registry.printTopPlayers(3);

        Map<Integer, String> midRange = registry.getPlayersInScoreRange(2300, 1800);
        System.out.println("  Діапазон [2300 .. 1800]:   " + midRange + " (" + midRange.size() + " гравці)");

        System.out.println("\n=== 4. ПЕРЕВІРКА NULL-КЛЮЧА ТА ЗАХИСНОЇ КОПІЇ ===");
        try {
            NavigableMap<Integer, String> testTree = new TreeMap<>(Collections.reverseOrder());
            testTree.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("  Перехоплено NullPointerException при спробі додати null-ключ у TreeMap.");
        }

        Map<String, Integer> snapshot = registry.getScoresSnapshot();
        snapshot.put("HACKER", 99999);
        System.out.println("  Після зміни snapshot: getScore(\"HACKER\") = " + registry.getScore("HACKER")
                + ", розмір реєстру = " + registry.size());
    }
}