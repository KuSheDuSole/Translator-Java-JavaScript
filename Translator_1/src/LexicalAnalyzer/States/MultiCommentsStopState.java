package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;

public class MultiCommentsStopState extends BaseState{
    public MultiCommentsStopState(String lexeme, LexicalAnalyzer analyzer) { super(lexeme, analyzer); }

    public void execute(char simbol){
        if (simbol == '/') { analyzer.setState(new StartState("", analyzer)); }
        else { analyzer.setState(new MultiCommentsState("", analyzer)); }
    }
    public void executeLast(){}
}
