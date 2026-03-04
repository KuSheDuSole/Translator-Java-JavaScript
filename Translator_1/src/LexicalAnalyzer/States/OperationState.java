package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;
import static LexicalAnalyzer.TablesContainer.*;

public class OperationState extends BaseState{
    public OperationState(String lexeme, LexicalAnalyzer analyzer){ super(lexeme, analyzer); }

    public void execute(char simbol){
        analyzer.addLexeme("O" + OPERATIONS.get(simbol + ""));

        analyzer.setState(new StartState("", analyzer));
    }
    public void executeLast(){}
}
