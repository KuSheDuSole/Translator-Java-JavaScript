package LexicalAnalyzer;
import LexicalAnalyzer.States.*;
import static LexicalAnalyzer.TablesContainer.*;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LexicalAnalyzer {
    private State state;
    private Scanner scanner;
    private PrintWriter outputWriter;
    private String outputFileName;
    private String outputDir;
    private Map<Integer, String> identificators = new HashMap<>();
    private Map<Integer, String> numericConstants = new HashMap<>();
    private Map<Integer, String> charConstants = new HashMap<>();
    private String lexemesLine = "";

    public LexicalAnalyzer(String filename){

        try{
            File file = new File(filename);
            outputDir = file.getParent() + "/";
            scanner = new Scanner(file);
            state = new StartState("", this);

            outputFileName = filename + "_output";
            outputWriter = new PrintWriter(new FileWriter(outputFileName));
        }
        catch (FileNotFoundException e){
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getLexemesLine() { return lexemesLine; }

    public void setLexemesLine(String lexemesLine) { this.lexemesLine = lexemesLine; }

    public void setState(State state){ this.state = state; }

    public boolean isIdentificator(String token){ return identificators.containsValue(token); }

    public int getIdentificatorCode(String token) {
        for (Map.Entry<Integer, String> pair : identificators.entrySet()){
            if (pair.getValue().equals(token)) return pair.getKey();
        }
        return 0;
    }

    public void addIdentificator(String token){ identificators.put(identificators.size() + 1, token); }

    public void addNumericConst(String token){ numericConstants.put(numericConstants.size() + 1, token); }

    public int getNumericConstCode() { return numericConstants.size(); }

    public void addCharConst(String token){ charConstants.put(charConstants.size() + 1, token); }

    public int getCharConstCode() { return charConstants.size(); }

    public void addLexeme(String lexeme) { lexemesLine += lexeme + " "; }

    public void start(){
        while(scanner.hasNextLine()){
            String line = scanner.nextLine();

            char[] chars = line.toCharArray();

            for (char simbol : chars) { state.execute(simbol); }
            state.executeLast();
            System.out.println(lexemesLine);
            outputWriter.println(lexemesLine);
            lexemesLine = "";
        }

        outputWriter.close();
        saveTablesToFiles();
    }

    private void saveTablesToFiles(){
        saveTable(outputDir + "IdentificatorTable", identificators);
        saveTable(outputDir + "NumericConstantsTable", numericConstants);
        saveTable(outputDir + "CharConstantsTable", charConstants);
        saveWordsTable(outputDir + "WordsTable");
        saveOperationsTable(outputDir + "OperationsTable");
        saveRSeparatorsTable(outputDir + "RSeparatorsTable");
    }

    private static void saveTable(String filename, Map<Integer, String> map){
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Map.Entry<Integer, String> pair : map.entrySet()){
                writer.println(pair.getKey() + " " + pair.getValue());
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}








