import LexicalAnalyzer.LexicalAnalyzer;

public class Main {
    public static void main(String[] args) {
        LexicalAnalyzer analyzer = new LexicalAnalyzer("tables_and_data/MyFile");
        analyzer.start();
    }
}