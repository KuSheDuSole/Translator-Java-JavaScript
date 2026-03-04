package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;

import static LexicalAnalyzer.TablesContainer.*;

public class DotDigitState extends BaseState{
    public DotDigitState(String lexeme, LexicalAnalyzer analyzer) { super(lexeme, analyzer); }

    public void execute(char simbol){
        if (Character.isDigit(simbol) || simbol == 'e' || simbol == 'E' || simbol == '+' || simbol == '-') {
            addCharToLexeme(simbol);
        }
        else if (Character.isLetter(simbol)) {
            analyzer.addLexeme("R" + RSEPARATORS.get(lexeme));

            BaseState start = (new StartState("", analyzer));
            analyzer.setState(start);
            start.execute(simbol);
        }
        else if (isRseparator(simbol + "") || isOperation(simbol + "")){
            analyzer.addNumericConst(lexeme);
            analyzer.addLexeme("N" + analyzer.getNumericConstCode());

            BaseState start = (new StartState("", analyzer));
            analyzer.setState(start);
            start.execute(simbol);
        }
    }
    public void executeLast(){}
}
