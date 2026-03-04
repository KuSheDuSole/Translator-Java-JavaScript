package LexicalAnalyzer;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import static java.util.Map.entry;

public class TablesContainer {
    public static final Map<String, Integer> WORDS = Map.ofEntries(
            entry("public", 1),
            entry("private", 2),
            entry("protected", 3),
            entry("static", 4),
            entry("void", 5),
            entry("main", 6),
            entry("class", 7),
            entry("args", 8),
            entry("System", 9),
            entry("out", 10),
            entry("println", 11),
            entry("for", 12), //
            entry("return", 13),
            entry("int", 14),
            entry("float", 15),
            entry("char", 16),
            entry("String", 17),
            entry("if", 18),
            entry("else", 19),
            entry("while", 20),
            entry("new", 21),
            entry("boolean", 22), //
            entry("short", 23), //
            entry("byte", 24), //
            entry("long", 25), //
            entry("double", 26) //
    );

    public static final Map<String, Integer> OPERATIONS = Map.ofEntries(
            entry("+", 1),
            entry("-", 2),
            entry("*", 3),
            entry("/", 4),
            entry("%", 5),
            entry("<", 6),
            entry(">", 7),
            entry("==", 8),
            entry("!=", 9),
            entry("<=", 10),
            entry(">=", 11),
            entry("=", 12)
    );

    public static final Map<String, Integer> RSEPARATORS = Map.ofEntries(
            entry(" ", 1),
            entry(",", 2),
            entry(";", 3),
            entry("(", 4),
            entry(")", 5),
            entry(".", 6),
            entry("/*", 7),
            entry("*/", 8),
            entry("//", 9),
            entry("[", 10),
            entry("]", 11),
            entry("{", 12),
            entry("}", 13)
    );

    public static final Map<String, Integer> PARTOFTWOLITERAL = Map.ofEntries(
            entry("/", 1),
            entry("=", 2),
            entry("<", 3),
            entry(">", 4),
            entry("!", 5)
    );

    public static boolean isWord(String token) {
        return WORDS.containsKey(token);
    }

    public static boolean isOperation(String token) {
        return OPERATIONS.containsKey(token);
    }

    public static boolean isRseparator(String token) {
        return RSEPARATORS.containsKey(token);
    }

    public static boolean isPartOfTwoLiteral(String token) { return PARTOFTWOLITERAL.containsKey(token); }

    public static void saveWordsTable(String filename){ savePredefinedTable(filename, WORDS); }

    public static void saveOperationsTable(String filename){ savePredefinedTable(filename, OPERATIONS); }

    public static void saveRSeparatorsTable(String filename){ savePredefinedTable(filename, RSEPARATORS); }

    private static void savePredefinedTable(String filename, Map<String, Integer> map){
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Map.Entry<String, Integer> pair : map.entrySet()){
                writer.println(pair.getKey() + " " + pair.getValue());
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}







