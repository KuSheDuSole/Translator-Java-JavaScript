package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;

public class CommentsState extends BaseState{
    public CommentsState(String lexeme, LexicalAnalyzer analyzer) { super(lexeme, analyzer); }

    public void execute(char simbol){}

    public void executeLast(){
        analyzer.setState(new StartState("", analyzer));
    }
}
