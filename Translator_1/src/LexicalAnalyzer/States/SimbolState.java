package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;
import java.lang.Character;
import static LexicalAnalyzer.TablesContainer.*;

public class SimbolState extends BaseState{

    public SimbolState(String lexeme, LexicalAnalyzer analyzer){
        super(lexeme, analyzer);
    }

    public void execute(char simbol){
        if (Character.isLetter(simbol)) { addCharToLexeme(simbol); }
        else if (isRseparator(simbol + "") || isOperation(simbol + "")){
            if (isWord(lexeme)){ analyzer.addLexeme( "W" + WORDS.get(lexeme)); }
            else if (analyzer.isIdentificator(lexeme)){ analyzer.addLexeme("I" + analyzer.getIdentificatorCode(lexeme));}
            else {
                analyzer.addIdentificator(lexeme);
                analyzer.addLexeme("I" + analyzer.getIdentificatorCode(lexeme));
            }
            BaseState start = (new StartState("", analyzer));
            analyzer.setState(start);
            start.execute(simbol);
        }
        else if (Character.isDigit(simbol) || simbol == '_') {
            analyzer.setState(new IdentificatorState(lexeme + simbol, analyzer));
        }
    }

    public void executeLast(){}
}