/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Map
 *  java.util.Set
 *  java.util.Stack
 */
package net.objecthunter.exp4j.shuntingyard;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import net.objecthunter.exp4j.function.Function;
import net.objecthunter.exp4j.operator.Operator;
import net.objecthunter.exp4j.tokenizer.OperatorToken;
import net.objecthunter.exp4j.tokenizer.Token;
import net.objecthunter.exp4j.tokenizer.Tokenizer;

public class ShuntingYard {
    public static Token[] convertToRPN(String string2, Map<String, Function> map, Map<String, Operator> map2, Set<String> set, boolean bl) {
        Stack stack = new Stack();
        ArrayList arrayList = new ArrayList();
        Tokenizer tokenizer = new Tokenizer(string2, map, map2, set, bl);
        block8 : while (tokenizer.hasNext()) {
            Token token = tokenizer.nextToken();
            switch (token.getType()) {
                default: {
                    throw new IllegalArgumentException("Unknown Token type encountered. This should not happen");
                }
                case 7: {
                    while (!stack.empty() && ((Token)stack.peek()).getType() != 4) {
                        arrayList.add(stack.pop());
                    }
                    if (!stack.empty() && ((Token)stack.peek()).getType() == 4) continue block8;
                    throw new IllegalArgumentException("Misplaced function separator ',' or mismatched parentheses");
                }
                case 5: {
                    while (((Token)stack.peek()).getType() != 4) {
                        arrayList.add(stack.pop());
                    }
                    stack.pop();
                    if (stack.isEmpty() || ((Token)stack.peek()).getType() != 3) continue block8;
                    arrayList.add(stack.pop());
                    continue block8;
                }
                case 4: {
                    stack.push((Object)token);
                    continue block8;
                }
                case 3: {
                    stack.add((Object)token);
                    continue block8;
                }
                case 2: {
                    while (!stack.empty() && ((Token)stack.peek()).getType() == 2) {
                        OperatorToken operatorToken = (OperatorToken)token;
                        OperatorToken operatorToken2 = (OperatorToken)stack.peek();
                        if (operatorToken.getOperator().getNumOperands() == 1 && operatorToken2.getOperator().getNumOperands() == 2 || (!operatorToken.getOperator().isLeftAssociative() || operatorToken.getOperator().getPrecedence() > operatorToken2.getOperator().getPrecedence()) && operatorToken.getOperator().getPrecedence() >= operatorToken2.getOperator().getPrecedence()) break;
                        arrayList.add(stack.pop());
                    }
                    stack.push((Object)token);
                    continue block8;
                }
                case 1: 
                case 6: 
            }
            arrayList.add((Object)token);
        }
        while (!stack.empty()) {
            Token token = (Token)stack.pop();
            if (token.getType() != 5 && token.getType() != 4) {
                arrayList.add((Object)token);
                continue;
            }
            throw new IllegalArgumentException("Mismatched parentheses detected. Please check the expression");
        }
        return (Token[])arrayList.toArray((Object[])new Token[arrayList.size()]);
    }
}

