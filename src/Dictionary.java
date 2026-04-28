import java.io.*;
import java.util.List;

/**
 * English-Spanish dictionary backed by a BST.
 * Reads associations from diccionario.txt and translates texto.txt.
 */
public class Dictionary {

    private final BinaryTree<Association<String, String>> bst = new BinaryTree<>();

    // -------------------------------------------------------------------------
    // Load
    // -------------------------------------------------------------------------

    public void loadFromFile(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                Association<String, String> assoc = parseLine(line);
                if (assoc != null) bst.insert(assoc);
            }
        }
    }

    /** Parses "(english, spanish)" into an Association. */
    private Association<String, String> parseLine(String line) {
        if (!line.startsWith("(") || !line.endsWith(")")) return null;
        String inner = line.substring(1, line.length() - 1);
        int comma = inner.indexOf(',');
        if (comma < 0) return null;
        String key = inner.substring(0, comma).trim().toLowerCase();
        String value = inner.substring(comma + 1).trim();
        return new Association<>(key, value);
    }

    // -------------------------------------------------------------------------
    // In-order print
    // -------------------------------------------------------------------------

    public void printInOrder() {
        List<Association<String, String>> sorted = bst.inOrder();
        for (Association<String, String> a : sorted) {
            System.out.print(a + " ");
        }
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Translate
    // -------------------------------------------------------------------------

    /** Returns the Spanish translation, or null if not found. */
    public String translate(String englishWord) {
        String lower = englishWord.toLowerCase();
        Association<String, String> query = new Association<>(lower, null);
        Association<String, String> found = bst.search(query);
        return (found != null) ? found.getValue() : null;
    }

    public void translateFile(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(translateLine(line));
            }
        }
    }

    /**
     * Translates a single line word by word.
     * Punctuation attached to a word is preserved after the translated token.
     */
    String translateLine(String line) {
        StringBuilder sb = new StringBuilder();
        String[] tokens = line.split("(?<=\\s)|(?=\\s)");

        for (String token : tokens) {
            if (token.isBlank()) {
                sb.append(token);
                continue;
            }

            // Split trailing punctuation from the word
            int end = token.length();
            while (end > 0 && !Character.isLetterOrDigit(token.charAt(end - 1))) end--;
            String word = token.substring(0, end);
            String punctuation = token.substring(end);

            if (word.isEmpty()) {
                sb.append(token);
                continue;
            }

            String translation = translate(word);
            if (translation != null) {
                sb.append(translation).append(punctuation);
            } else {
                sb.append("*").append(word).append("*").append(punctuation);
            }
        }
        return sb.toString();
    }

    // -------------------------------------------------------------------------
    // Main
    // -------------------------------------------------------------------------

    public static void main(String[] args) {
        String dictPath = args.length > 0 ? args[0] : "diccionario.txt";
        String textPath = args.length > 1 ? args[1] : "texto.txt";

        Dictionary dict = new Dictionary();

        try {
            dict.loadFromFile(dictPath);
        } catch (IOException e) {
            System.err.println("Error reading dictionary: " + e.getMessage());
            return;
        }

        System.out.println("=== In-order traversal (sorted by English) ===");
        dict.printInOrder();

        System.out.println("\n=== Translation ===");
        try {
            dict.translateFile(textPath);
        } catch (IOException e) {
            System.err.println("Error reading text file: " + e.getMessage());
        }
    }
}
