package LexicalAnalyzer.States;

public interface State {
    void execute(char simbol);

    void executeLast();
}
