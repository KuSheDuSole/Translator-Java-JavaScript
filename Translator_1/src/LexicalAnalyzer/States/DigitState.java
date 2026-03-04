package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;

import static LexicalAnalyzer.TablesContainer.*;

public class DigitState extends BaseState{
    public DigitState(String lexeme, LexicalAnalyzer analyzer) { super(lexeme, analyzer); }

    public void execute(char simbol){
        if (Character.isDigit(simbol) || simbol == 'e' || simbol == 'E' || simbol == '+' || simbol == '-') {
            addCharToLexeme(simbol);
        }
        else if (simbol == '.') { analyzer.setState(new DotDigitState(lexeme + simbol, analyzer)); }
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
