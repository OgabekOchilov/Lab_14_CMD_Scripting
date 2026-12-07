import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();

        System.out.println("Data Saver");
        do {
            System.out.println();
            System.out.println("Record " + (records.size() + 1));
            String firstName = SafeInput.getNonZeroLenString(input, "First name");
            String lastName = SafeInput.getNonZeroLenString(input, "Last name");
            String id = SafeInput.getRegExString(input, "ID number (6 digits)", "[0-9]{6}");
            String email = SafeInput.getRegExString(input, "Email",
                    "[^\\s@,]+@[^\\s@,]+\\.[^\\s@,]+");
            int year = SafeInput.getRangedInt(input, "Year of birth", 1000, 9999);

            records.add(String.join(",", csvField(firstName), csvField(lastName),
                    id, csvField(email), Integer.toString(year)));
        } while (SafeInput.getYNConfirm(input, "Add another record"));

        String fileName = SafeInput.getRegExString(input, "CSV file name",
                "[\\p{L}\\p{N}][\\p{L}\\p{N} ._-]*");
        if (!fileName.toLowerCase(Locale.ROOT).endsWith(".csv")) {
            fileName += ".csv";
        }
        Path output = Path.of(System.getProperty("user.dir"), "src", fileName);

        try {
            Files.write(output, records);
            System.out.println("Saved " + records.size() + " records to src/" + fileName);
        } catch (IOException e) {
            System.out.println("Could not save " + fileName + ": " + e.getMessage());
        }
    }

    private static String csvField(String value) {
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
