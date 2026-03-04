package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;
import static LexicalAnalyzer.TablesContainer.*;

public class SeparatorState extends BaseState{
    public SeparatorState(String lexeme, LexicalAnalyzer analyzer){ super(lexeme, analyzer); }

    public void execute(char simbol){
        if (simbol != ' ') { analyzer.addLexeme("R" + RSEPARATORS.get(simbol + "")); }
        analyzer.setState(new StartState("", analyzer));
    }
    public void executeLast(){}
}
