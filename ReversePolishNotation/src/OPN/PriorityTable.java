package OPN;

import java.util.Map;

import static java.util.Map.entry;

public class PriorityTable {
    public static final Map<String, Integer> OPERATIONS = Map.ofEntries(
            entry("R4", 5),         // (
            entry("R10", 5),        // [
            entry("AEM", 5),        // AEM
            entry("F", 5),          // F
            entry("IF", 5),         // IF
            entry("R12", 5),        // {
            entry("Class", 5),      // Class
            entry("ClassSt", 5),    // ClassSt
            entry("FuncSt", 5),     // FuncSt
            entry("For", 5),        // For
            entry("ForSt", 5),      // ForSt
            entry("While", 5),      // While
            entry("WhileSt", 5),    // WhileSt
            entry("Print", 5),      // Print


            entry("R5", 4),          // )
            entry("R11", 4),          // ]
            entry("R2", 4),          // ,
            entry("W19", 4),       // else
            entry("R13", 4),          // }
            entry("R3", 4),          // ;
            entry("W14", 4),        // int
            entry("W15", 4),      // float
            entry("W16", 4),       // char
            entry("W17", 4),     // String
            entry("W22", 4),        // boolean
            entry("W14_Arr", 4),        // int[]
            entry("W15_Arr", 4),      // float[]
            entry("W16_Arr", 4),       // char[]
            entry("W17_Arr", 4),     // String[]
            entry("W22_Arr", 4),     // boolean[]

            entry("O12", 3),          // =
            entry("W13", 3),     // return

            entry("O7", 2),          // >
            entry("O6", 2),          // <
            entry("O9", 2),         // !=
            entry("O11", 2),         // >=
            entry("O10", 2),         // <=
            entry("O8", 2),          // ==
            entry("W21", 2),         // new

            entry("O1", 1),          // +
            entry("O2", 1),          // -

            entry("O3", 0),          // *
            entry("O4", 0),          // /
            entry("O5", 0)           // %
    );

    public static boolean hasOperation(String token) {
        if (token.endsWith("AEM") || token.endsWith("F")) return true;
        return OPERATIONS.containsKey(token);
    }

    public static int getPriority(String token) {
        if (!hasOperation(token)) throw new IllegalArgumentException("Неправильная подача аргумента, баран: " + token);
        if (token.endsWith("AEM")) return OPERATIONS.get("AEM");
        else if (token.endsWith("F")) return OPERATIONS.get("F");
        return OPERATIONS.get(token);
    }

}
