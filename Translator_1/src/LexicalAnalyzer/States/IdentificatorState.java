package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;

import static LexicalAnalyzer.TablesContainer.*;

public class IdentificatorState extends BaseState{
    public IdentificatorState(String lexeme, LexicalAnalyzer analyzer) { super(lexeme, analyzer); }

    public void execute(char simbol){
        if (Character.isLetterOrDigit(simbol) || simbol == '_') { addCharToLexeme(simbol); }
        else if (isRseparator(simbol + "") || isOperation(simbol + "")){
            if (analyzer.isIdentificator(lexeme)){ analyzer.addLexeme("I" + analyzer.getIdentificatorCode(lexeme));}
            else {
                analyzer.addIdentificator(lexeme);
                analyzer.addLexeme("I" + analyzer.getIdentificatorCode(lexeme));
            }
            BaseState start = (new StartState("", analyzer));
            analyzer.setState(start);
            start.execute(simbol);
        }
    }
    public void executeLast(){}
}
