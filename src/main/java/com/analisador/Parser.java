package com.analisador;

import java.util.List;

public class Parser {
    List<Token> tokens;
    Token token;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public Token getNexToken(){
        if (tokens.size() > 0) {
            return tokens.remove(0);
        }

        return null;
    }

    private void success(){
        System.out.println("DEU CERTO!!!!");
        System.out.println("---------------------------" );
    }
    private void erro(String regra){
        System.out.println("Regra" + regra);
        System.out.println("token invalido" + token.lexema);
        System.out.println("---------------------------" );
    }

    public void main() {
        token = getNexToken();
        if (ifelse()) {
            if (token.tipo == "EOF") {
                success();
                return;
            }
        }
        erro("main");
    }
    public boolean ifelse() {
        if (token.tipo == "reservada_if") {
            token = getNexToken();
            if (condicao() && token.tipo == "reservada_then") {
                token = getNexToken();
                if (expressao() && token.tipo == "reservada_else") {
                    token = getNexToken();
                    return expressao();
                }
            }
        }
        erro("ifelse");
        return false;
    }

    public boolean condicao() {
        if (token.tipo == "id") {
            token = getNexToken();
            if (token.tipo == "operador_condicional") {
                token = getNexToken();
                if (token.tipo == "num") {
                    token = getNexToken();
                    return true;
                }
            }
        }
        erro("condicao");
        return false;
    }

    public boolean expressao() {
        if (token.tipo == "id") {
            token = getNexToken();
            if (token.tipo == "operador_atribuicao") {
                token = getNexToken();
                if (token.tipo == "num") {
                    token = getNexToken();
                    return true;
                }
            }
        }
        erro("expressao");
        return false;
    }
    
}
