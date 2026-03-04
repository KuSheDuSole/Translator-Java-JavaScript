package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;
import static LexicalAnalyzer.TablesContainer.*;

public class StartState extends BaseState {

    public StartState(String lexeme, LexicalAnalyzer analyzer){
        super(lexeme, analyzer);
    }

    public void execute(char simbol){
        if (Character.isLetter(simbol)) {
            BaseState state = new SimbolState("", analyzer);
            analyzer.setState(state);
            state.execute(simbol);
        }
        else if (simbol == '_' || simbol == '$') {
            BaseState state = new IdentificatorState("", analyzer);
            analyzer.setState(state);
            state.execute(simbol);
        }
        else if (Character.isDigit(simbol)) {
            BaseState state = new DigitState("", analyzer);
            analyzer.setState(state);
            state.execute(simbol);
        }
        else if (simbol == '.') {
            BaseState state = new DotDigitState(".", analyzer);
            analyzer.setState(state);
        }
        else if (simbol == '"' || simbol == '\'') {
            BaseState state = new CharConstState("" + simbol, analyzer);
            analyzer.setState(state);
        }
        else if (isPartOfTwoLiteral(simbol + "")) {
            BaseState state = new PartToLState("" + simbol, analyzer);
            analyzer.setState(state);
        }
        else if (isRseparator(simbol + "")) {
            BaseState state = new SeparatorState("", analyzer);
            analyzer.setState(state);
            state.execute(simbol);
        }
        else if (isOperation(simbol + "")) {
            BaseState state = new OperationState("", analyzer);
            analyzer.setState(state);
            state.execute(simbol);
        }
        else{

        }
    }
    public void executeLast(){}
}