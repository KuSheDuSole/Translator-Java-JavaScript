package LexicalAnalyzer.States;

import LexicalAnalyzer.LexicalAnalyzer;

import static LexicalAnalyzer.TablesContainer.*;

public class PartToLState extends BaseState{
    public PartToLState(String lexeme, LexicalAnalyzer analyzer) { super(lexeme, analyzer); }

    public void execute(char simbol){
        BaseState start = (new StartState("", analyzer));
        analyzer.setState(start);

        if (isOperation(lexeme + simbol)){ analyzer.addLexeme( "O" + OPERATIONS.get(lexeme + simbol)); }
        else if ((lexeme + simbol).equals("//")) { analyzer.setState(new CommentsState("", analyzer)); }
        else if ((lexeme + simbol).equals("/*")) { analyzer.setState(new MultiCommentsState("", analyzer)); }
        else {
            analyzer.addLexeme( "O" + OPERATIONS.get(lexeme));
            start.execute(simbol);
        }
    }
    public void executeLast(){}
}
