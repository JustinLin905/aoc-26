import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Boilerplate {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java Boilerplate <input-file>");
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

        // quick sanity check
        System.out.println("Read " + lines.size() + " line(s)");
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
