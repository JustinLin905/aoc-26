import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class Solution {
    private static final String PATTERN = "roygbv";

    // P1
    private static int commandDistance(String robotProgram) {
        HashMap<String, Integer> jumpTable = new HashMap<>();

        // Pre-process pattern
        for (int i = 0; i < PATTERN.length(); i++) {
            jumpTable.put(PATTERN.charAt(i) + "-" + PATTERN.charAt(i), PATTERN.length());

            for (int j = i + 1; j < PATTERN.length(); j++) {
                int delta = j - i;
                jumpTable.put(PATTERN.charAt(i) + "-" + PATTERN.charAt(j), delta);
                jumpTable.put(PATTERN.charAt(j) + "-" + PATTERN.charAt(i), PATTERN.length() - delta);
            }
        }

        char cur = 'r';
        int distance = 0;

        // Do commands
        for (int i = 0; i < robotProgram.length(); i++) {
            char next = robotProgram.charAt(i);
            distance += jumpTable.get(cur + "-" + next);
            cur = next;
        }

        return distance;
    }

    // P2
    private static int optimalDistance(String robotProgram) {
        HashMap<Character, Integer> counter = new HashMap<>();
        for (int i = 0; i < robotProgram.length(); i++) {
            char c = robotProgram.charAt(i);
            counter.put(c, counter.getOrDefault(c, 0) + 1);
        }

        int end = 0;
        for (int i = 1; i < PATTERN.length(); i++) {
            if (counter.get(PATTERN.charAt(i)) != null) {
                end = i;
                break;
            }
        }

        return robotProgram.length() * PATTERN.length() - (PATTERN.length() - end);
    }

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java Solution <input-file>");
            return;
        }
        String inputPath = args[0];

        List<String> lines = new ArrayList<>();

        try {
            Path filePath = Paths.get(inputPath);
            lines = Files.readAllLines(filePath);
        } catch (IOException e) {
            System.err.println("Could not read " + inputPath + ": " + e.getMessage());
            return;
        }

        String robotProgram = lines.get(0);
        System.out.println("P1: " + commandDistance(robotProgram));
        System.out.println("P2: " + optimalDistance(robotProgram));
    }
}
