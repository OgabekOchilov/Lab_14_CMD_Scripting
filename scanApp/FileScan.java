import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import javax.swing.JFileChooser;

public class FileScan {
    public static void main(String[] args) {
        if (args.length > 1) {
            System.err.println("Usage: java FileScan [fileName]");
            System.exit(2);
        }

        Path file;
        try {
            // A filename lets the batch file run without opening the chooser.
            file = args.length == 1 ? Path.of(args[0]) : chooseFile();
        } catch (InvalidPathException e) {
            System.err.println("Invalid file name: " + args[0]);
            System.exit(2);
            return;
        }

        if (file == null) {
            System.out.println("No file selected.");
            return;
        }

        scanFile(file);
    }

    private static Path chooseFile() {
        JFileChooser chooser = new JFileChooser(Path.of(".").toAbsolutePath().normalize().toFile());
        chooser.setDialogTitle("Choose a file to scan");

        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        return chooser.getSelectedFile().toPath();
    }

    private static void scanFile(Path file) {
        long lineCount = 0;
        long wordCount = 0;
        long characterCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lineCount++;
                characterCount += line.length();
                if (!line.isBlank()) {
                    wordCount += line.strip().split("(?U)\\s+").length;
                }
            }
        } catch (IOException e) {
            System.err.println("Could not read " + file + ": " + e.getMessage());
            System.exit(1);
            return;
        }

        System.out.println();
        System.out.println("File Summary");
        System.out.println("File name: " + file.getFileName());
        System.out.println("Number of lines: " + lineCount);
        System.out.println("Number of words: " + wordCount);
        System.out.println("Number of characters: " + characterCount);
    }
}
