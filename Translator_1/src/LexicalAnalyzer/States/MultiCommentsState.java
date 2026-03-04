package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;

public class MultiCommentsState extends BaseState{
    public MultiCommentsState(String lexeme, LexicalAnalyzer analyzer) { super(lexeme, analyzer); }

    public void execute(char simbol){
        if (simbol == '*') { analyzer.setState(new MultiCommentsStopState("*", analyzer)); }
    }
    public void executeLast(){}
}
