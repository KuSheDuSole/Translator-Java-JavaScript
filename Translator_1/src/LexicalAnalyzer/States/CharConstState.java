package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;

public class CharConstState extends BaseState{
    public CharConstState(String lexeme, LexicalAnalyzer analyzer){ super(lexeme, analyzer); }

    public void execute(char simbol){
        if (lexeme.charAt(0) == simbol) {
            analyzer.addCharConst(lexeme + simbol);
            analyzer.addLexeme("C" + analyzer.getCharConstCode());

            analyzer.setState(new StartState("", analyzer));
        }
        else {  addCharToLexeme(simbol); }
    }
    public void executeLast(){}
}
