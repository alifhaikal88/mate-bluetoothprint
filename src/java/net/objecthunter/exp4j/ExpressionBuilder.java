/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package net.objecthunter.exp4j;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.function.Function;
import net.objecthunter.exp4j.function.Functions;
import net.objecthunter.exp4j.operator.Operator;
import net.objecthunter.exp4j.shuntingyard.ShuntingYard;
import net.objecthunter.exp4j.tokenizer.Token;

public class ExpressionBuilder {
    private final String expression;
    private boolean implicitMultiplication = true;
    private final Map<String, Function> userFunctions;
    private final Map<String, Operator> userOperators;
    private final Set<String> variableNames;

    public ExpressionBuilder(String string2) {
        if (string2 != null && string2.trim().length() != 0) {
            this.expression = string2;
            this.userOperators = new HashMap(4);
            this.userFunctions = new HashMap(4);
            this.variableNames = new HashSet(4);
            return;
        }
        throw new IllegalArgumentException("Expression can not be empty");
    }

    private void checkOperatorSymbol(Operator operator) {
        String string2 = operator.getSymbol();
        char[] arrc = string2.toCharArray();
        int n = arrc.length;
        for (int i = 0; i < n; ++i) {
            if (Operator.isAllowedOperatorChar(arrc[i])) {
                continue;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The operator symbol '");
            stringBuilder.append(string2);
            stringBuilder.append("' is invalid");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public Expression build() {
        IllegalArgumentException illegalArgumentException;
        if (this.expression.length() != 0) {
            this.variableNames.add((Object)"pi");
            this.variableNames.add((Object)"\u03c0");
            this.variableNames.add((Object)"e");
            this.variableNames.add((Object)"\u03c6");
            for (String string2 : this.variableNames) {
                if (Functions.getBuiltinFunction(string2) == null && !this.userFunctions.containsKey((Object)string2)) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("A variable can not have the same name as a function [");
                stringBuilder.append(string2);
                stringBuilder.append("]");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            return new Expression(ShuntingYard.convertToRPN(this.expression, this.userFunctions, this.userOperators, this.variableNames, this.implicitMultiplication), (Set<String>)this.userFunctions.keySet());
        }
        illegalArgumentException = new IllegalArgumentException("The expression can not be empty");
        throw illegalArgumentException;
    }

    public ExpressionBuilder function(Function function) {
        this.userFunctions.put((Object)function.getName(), (Object)function);
        return this;
    }

    public ExpressionBuilder functions(List<Function> list) {
        for (Function function : list) {
            this.userFunctions.put((Object)function.getName(), (Object)function);
        }
        return this;
    }

    public /* varargs */ ExpressionBuilder functions(Function ... arrfunction) {
        for (Function function : arrfunction) {
            this.userFunctions.put((Object)function.getName(), (Object)function);
        }
        return this;
    }

    public ExpressionBuilder implicitMultiplication(boolean bl) {
        this.implicitMultiplication = bl;
        return this;
    }

    public ExpressionBuilder operator(List<Operator> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            this.operator((Operator)iterator.next());
        }
        return this;
    }

    public ExpressionBuilder operator(Operator operator) {
        this.checkOperatorSymbol(operator);
        this.userOperators.put((Object)operator.getSymbol(), (Object)operator);
        return this;
    }

    public /* varargs */ ExpressionBuilder operator(Operator ... arroperator) {
        int n = arroperator.length;
        for (int i = 0; i < n; ++i) {
            this.operator(arroperator[i]);
        }
        return this;
    }

    public ExpressionBuilder variable(String string2) {
        this.variableNames.add((Object)string2);
        return this;
    }

    public ExpressionBuilder variables(Set<String> set) {
        this.variableNames.addAll(set);
        return this;
    }

    public /* varargs */ ExpressionBuilder variables(String ... arrstring) {
        Collections.addAll(this.variableNames, (Object[])arrstring);
        return this;
    }
}

