package LexicalAnalyzer.States;
import LexicalAnalyzer.LexicalAnalyzer;

public abstract class BaseState implements State{
    protected LexicalAnalyzer analyzer;
    protected String lexeme = "";

    protected BaseState(String lexeme, LexicalAnalyzer analyzer){
        this.lexeme = lexeme;
        this.analyzer = analyzer;
    }

    protected void addCharToLexeme(char simbol) { lexeme += simbol;}
}