/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Character
 *  java.lang.Double
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  java.util.Set
 */
package net.objecthunter.exp4j.tokenizer;

import java.util.Map;
import java.util.Set;
import net.objecthunter.exp4j.function.Function;
import net.objecthunter.exp4j.function.Functions;
import net.objecthunter.exp4j.operator.Operator;
import net.objecthunter.exp4j.operator.Operators;
import net.objecthunter.exp4j.tokenizer.ArgumentSeparatorToken;
import net.objecthunter.exp4j.tokenizer.CloseParenthesesToken;
import net.objecthunter.exp4j.tokenizer.FunctionToken;
import net.objecthunter.exp4j.tokenizer.NumberToken;
import net.objecthunter.exp4j.tokenizer.OpenParenthesesToken;
import net.objecthunter.exp4j.tokenizer.OperatorToken;
import net.objecthunter.exp4j.tokenizer.Token;
import net.objecthunter.exp4j.tokenizer.UnknownFunctionOrVariableException;
import net.objecthunter.exp4j.tokenizer.VariableToken;

public class Tokenizer {
    private final char[] expression;
    private final int expressionLength;
    private final boolean implicitMultiplication;
    private Token lastToken;
    private int pos = 0;
    private final Map<String, Function> userFunctions;
    private final Map<String, Operator> userOperators;
    private final Set<String> variableNames;

    public Tokenizer(String string2, Map<String, Function> map, Map<String, Operator> map2, Set<String> set) {
        this.expression = string2.trim().toCharArray();
        this.expressionLength = this.expression.length;
        this.userFunctions = map;
        this.userOperators = map2;
        this.variableNames = set;
        this.implicitMultiplication = true;
    }

    public Tokenizer(String string2, Map<String, Function> map, Map<String, Operator> map2, Set<String> set, boolean bl) {
        this.expression = string2.trim().toCharArray();
        this.expressionLength = this.expression.length;
        this.userFunctions = map;
        this.userOperators = map2;
        this.variableNames = set;
        this.implicitMultiplication = bl;
    }

    private Function getFunction(String string2) {
        Map<String, Function> map = this.userFunctions;
        Function function = map != null ? (Function)map.get((Object)string2) : null;
        if (function == null) {
            function = Functions.getBuiltinFunction(string2);
        }
        return function;
    }

    private Operator getOperator(String string2) {
        int n;
        int n2;
        Map<String, Operator> map = this.userOperators;
        Operator operator = map != null ? (Operator)map.get((Object)string2) : null;
        if (operator == null && (n2 = string2.length()) == (n = 1)) {
            Operator operator2;
            int n3;
            Token token = this.lastToken;
            if (token != null && (n3 = token.getType()) != 4 && n3 != 7 && (n3 != 2 || (operator2 = ((OperatorToken)this.lastToken).getOperator()).getNumOperands() != 2 && (operator2.getNumOperands() != n || operator2.isLeftAssociative()))) {
                n = 2;
            }
            operator = Operators.getBuiltinOperator(string2.charAt(0), n);
        }
        return operator;
    }

    public static boolean isAlphabetic(int n) {
        return Character.isLetter((int)n);
    }

    private boolean isArgumentSeparator(char c2) {
        return c2 == ',';
    }

    private boolean isCloseParentheses(char c2) {
        return c2 == ')' || c2 == '}' || c2 == ']';
        {
        }
    }

    private boolean isEndOfExpression(int n) {
        return this.expressionLength <= n;
    }

    private static boolean isNumeric(char c2, boolean bl) {
        return Character.isDigit((char)c2) || c2 == '.' || c2 == 'e' || c2 == 'E' || bl && (c2 == '-' || c2 == '+');
        {
        }
    }

    private boolean isOpenParentheses(char c2) {
        return c2 == '(' || c2 == '{' || c2 == '[';
        {
        }
    }

    public static boolean isVariableOrFunctionCharacter(int n) {
        return Tokenizer.isAlphabetic(n) || Character.isDigit((int)n) || n == 95 || n == 46;
        {
        }
    }

    private Token parseArgumentSeparatorToken(char c2) {
        this.pos = 1 + this.pos;
        this.lastToken = new ArgumentSeparatorToken();
        return this.lastToken;
    }

    private Token parseFunctionOrVariable() {
        UnknownFunctionOrVariableException unknownFunctionOrVariableException;
        int n = this.pos;
        if (this.isEndOfExpression(n)) {
            this.pos = 1 + this.pos;
        }
        int n2 = n + 1 - 1;
        Token token = null;
        int n3 = 1;
        int n4 = 1;
        while (!this.isEndOfExpression(n2) && Tokenizer.isVariableOrFunctionCharacter(this.expression[n2])) {
            block8 : {
                block7 : {
                    String string2;
                    block6 : {
                        string2 = new String(this.expression, n, n4);
                        Set<String> set = this.variableNames;
                        if (set == null || !set.contains((Object)string2)) break block6;
                        token = new VariableToken(string2);
                        break block7;
                    }
                    Function function = this.getFunction(string2);
                    if (function == null) break block8;
                    token = new FunctionToken(function);
                }
                n3 = n4;
            }
            n2 = n + ++n4 - 1;
        }
        if (token != null) {
            this.pos = n3 + this.pos;
            this.lastToken = token;
            return this.lastToken;
        }
        unknownFunctionOrVariableException = new UnknownFunctionOrVariableException(new String(this.expression), this.pos, n4);
        throw unknownFunctionOrVariableException;
    }

    private Token parseNumberToken(char c2) {
        int n;
        int n2;
        char[] arrc;
        int n3 = this.pos;
        this.pos = n3 + 1;
        if (this.isEndOfExpression(n3 + 1)) {
            this.lastToken = new NumberToken(Double.parseDouble((String)String.valueOf((char)c2)));
            return this.lastToken;
        }
        int n4 = 1;
        while (!this.isEndOfExpression(n2 = n3 + n4)) {
            char[] arrc2 = this.expression;
            char c3 = arrc2[n2];
            int n5 = n2 - 1;
            boolean bl = arrc2[n5] == 'e' || arrc2[n5] == 'E';
            if (!Tokenizer.isNumeric(c3, bl)) break;
            ++n4;
            this.pos = 1 + this.pos;
        }
        if ((arrc = this.expression)[n = n2 - 1] == 'e' || arrc[n] == 'E') {
            --n4;
            --this.pos;
        }
        this.lastToken = new NumberToken(this.expression, n3, n4);
        return this.lastToken;
    }

    private Token parseOperatorToken(char c2) {
        Operator operator;
        StringBuilder stringBuilder;
        block3 : {
            int n;
            int n2 = this.pos;
            stringBuilder = new StringBuilder();
            stringBuilder.append(c2);
            int n3 = 1;
            while (!this.isEndOfExpression(n = n2 + n3) && Operator.isAllowedOperatorChar(this.expression[n])) {
                char[] arrc = this.expression;
                ++n3;
                stringBuilder.append(arrc[n]);
            }
            while (stringBuilder.length() > 0) {
                operator = this.getOperator(stringBuilder.toString());
                if (operator == null) {
                    stringBuilder.setLength(stringBuilder.length() - 1);
                    continue;
                }
                break block3;
            }
            operator = null;
        }
        this.pos += stringBuilder.length();
        this.lastToken = new OperatorToken(operator);
        return this.lastToken;
    }

    private Token parseParentheses(boolean bl) {
        this.lastToken = bl ? new OpenParenthesesToken() : new CloseParenthesesToken();
        this.pos = 1 + this.pos;
        return this.lastToken;
    }

    public boolean hasNext() {
        return this.expression.length > this.pos;
    }

    public Token nextToken() {
        char c2 = this.expression[this.pos];
        while (Character.isWhitespace((char)c2)) {
            int n;
            char[] arrc = this.expression;
            this.pos = n = 1 + this.pos;
            c2 = arrc[n];
        }
        if (!Character.isDigit((char)c2) && c2 != '.') {
            if (this.isArgumentSeparator(c2)) {
                return this.parseArgumentSeparatorToken(c2);
            }
            if (this.isOpenParentheses(c2)) {
                Token token = this.lastToken;
                if (token != null && this.implicitMultiplication && token.getType() != 2 && this.lastToken.getType() != 4 && this.lastToken.getType() != 3 && this.lastToken.getType() != 7) {
                    this.lastToken = new OperatorToken(Operators.getBuiltinOperator('*', 2));
                    return this.lastToken;
                }
                return this.parseParentheses(true);
            }
            if (this.isCloseParentheses(c2)) {
                return this.parseParentheses(false);
            }
            if (Operator.isAllowedOperatorChar(c2)) {
                return this.parseOperatorToken(c2);
            }
            if (!Tokenizer.isAlphabetic(c2) && c2 != '_') {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to parse char '");
                stringBuilder.append(c2);
                stringBuilder.append("' (Code:");
                stringBuilder.append((int)c2);
                stringBuilder.append(") at [");
                stringBuilder.append(this.pos);
                stringBuilder.append("]");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            Token token = this.lastToken;
            if (token != null && this.implicitMultiplication && token.getType() != 2 && this.lastToken.getType() != 4 && this.lastToken.getType() != 3 && this.lastToken.getType() != 7) {
                this.lastToken = new OperatorToken(Operators.getBuiltinOperator('*', 2));
                return this.lastToken;
            }
            return this.parseFunctionOrVariable();
        }
        Token token = this.lastToken;
        if (token != null) {
            if (token.getType() != 1) {
                if (this.implicitMultiplication && this.lastToken.getType() != 2 && this.lastToken.getType() != 4 && this.lastToken.getType() != 3 && this.lastToken.getType() != 7) {
                    this.lastToken = new OperatorToken(Operators.getBuiltinOperator('*', 2));
                    return this.lastToken;
                }
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to parse char '");
                stringBuilder.append(c2);
                stringBuilder.append("' (Code:");
                stringBuilder.append((int)c2);
                stringBuilder.append(") at [");
                stringBuilder.append(this.pos);
                stringBuilder.append("]");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return this.parseNumberToken(c2);
    }
}

