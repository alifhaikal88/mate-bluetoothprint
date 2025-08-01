/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  net.objecthunter.exp4j.ArrayStack
 *  net.objecthunter.exp4j.ValidationResult
 *  net.objecthunter.exp4j.function.Function
 *  net.objecthunter.exp4j.function.Functions
 *  net.objecthunter.exp4j.operator.Operator
 *  net.objecthunter.exp4j.tokenizer.FunctionToken
 *  net.objecthunter.exp4j.tokenizer.NumberToken
 *  net.objecthunter.exp4j.tokenizer.OperatorToken
 *  net.objecthunter.exp4j.tokenizer.Token
 *  net.objecthunter.exp4j.tokenizer.VariableToken
 */
package net.objecthunter.exp4j;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import net.objecthunter.exp4j.ArrayStack;
import net.objecthunter.exp4j.ValidationResult;
import net.objecthunter.exp4j.function.Function;
import net.objecthunter.exp4j.function.Functions;
import net.objecthunter.exp4j.operator.Operator;
import net.objecthunter.exp4j.tokenizer.FunctionToken;
import net.objecthunter.exp4j.tokenizer.NumberToken;
import net.objecthunter.exp4j.tokenizer.OperatorToken;
import net.objecthunter.exp4j.tokenizer.Token;
import net.objecthunter.exp4j.tokenizer.VariableToken;

public class Expression {
    private final Token[] tokens;
    private final Set<String> userFunctionNames;
    private final Map<String, Double> variables;

    public Expression(Expression expression) {
        HashMap hashMap;
        Object[] arrobject = expression.tokens;
        this.tokens = (Token[])Arrays.copyOf((Object[])arrobject, (int)arrobject.length);
        this.variables = hashMap = new HashMap();
        hashMap.putAll(expression.variables);
        this.userFunctionNames = new HashSet(expression.userFunctionNames);
    }

    Expression(Token[] arrtoken) {
        this.tokens = arrtoken;
        this.variables = Expression.createDefaultVariables();
        this.userFunctionNames = Collections.emptySet();
    }

    Expression(Token[] arrtoken, Set<String> set) {
        this.tokens = arrtoken;
        this.variables = Expression.createDefaultVariables();
        this.userFunctionNames = set;
    }

    private void checkVariableName(String string2) {
        if (!this.userFunctionNames.contains((Object)string2) && Functions.getBuiltinFunction((String)string2) == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The variable name '");
        stringBuilder.append(string2);
        stringBuilder.append("' is invalid. Since there exists a function with the same name");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private static Map<String, Double> createDefaultVariables() {
        HashMap hashMap = new HashMap(4);
        Double d2 = 3.141592653589793;
        hashMap.put((Object)"pi", (Object)d2);
        hashMap.put((Object)"\u03c0", (Object)d2);
        hashMap.put((Object)"\u03c6", (Object)1.61803398874);
        hashMap.put((Object)"e", (Object)2.718281828459045);
        return hashMap;
    }

    public double evaluate() {
        IllegalArgumentException illegalArgumentException;
        Token[] arrtoken;
        ArrayStack arrayStack = new ArrayStack();
        for (int i2 = 0; i2 < (arrtoken = this.tokens).length; ++i2) {
            Token token = arrtoken[i2];
            if (token.getType() == 1) {
                arrayStack.push(((NumberToken)token).getValue());
                continue;
            }
            if (token.getType() == 6) {
                String string2 = ((VariableToken)token).getName();
                Double d2 = (Double)this.variables.get((Object)string2);
                if (d2 != null) {
                    arrayStack.push(d2.doubleValue());
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No value has been set for the setVariable '");
                stringBuilder.append(string2);
                stringBuilder.append("'.");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            if (token.getType() == 2) {
                OperatorToken operatorToken = (OperatorToken)token;
                if (arrayStack.size() >= operatorToken.getOperator().getNumOperands()) {
                    if (operatorToken.getOperator().getNumOperands() == 2) {
                        double d3 = arrayStack.pop();
                        double d4 = arrayStack.pop();
                        arrayStack.push(operatorToken.getOperator().apply(new double[]{d4, d3}));
                        continue;
                    }
                    if (operatorToken.getOperator().getNumOperands() != 1) continue;
                    double d5 = arrayStack.pop();
                    arrayStack.push(operatorToken.getOperator().apply(new double[]{d5}));
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid number of operands available for '");
                stringBuilder.append(operatorToken.getOperator().getSymbol());
                stringBuilder.append("' operator");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            if (token.getType() != 3) continue;
            FunctionToken functionToken = (FunctionToken)token;
            int n2 = functionToken.getFunction().getNumArguments();
            if (arrayStack.size() >= n2) {
                double[] arrd = new double[n2];
                for (int i3 = n2 - 1; i3 >= 0; --i3) {
                    arrd[i3] = arrayStack.pop();
                }
                arrayStack.push(functionToken.getFunction().apply(arrd));
                continue;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid number of arguments available for '");
            stringBuilder.append(functionToken.getFunction().getName());
            stringBuilder.append("' function");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        if (arrayStack.size() <= 1) {
            return arrayStack.pop();
        }
        illegalArgumentException = new IllegalArgumentException("Invalid number of items on the output queue. Might be caused by an invalid number of arguments for a function.");
        throw illegalArgumentException;
    }

    public Future<Double> evaluateAsync(ExecutorService executorService) {
        return executorService.submit((Callable)new Callable<Double>(){

            public Double call() throws Exception {
                return Expression.this.evaluate();
            }
        });
    }

    public Set<String> getVariableNames() {
        HashSet hashSet = new HashSet();
        for (Token token : this.tokens) {
            if (token.getType() != 6) continue;
            hashSet.add((Object)((VariableToken)token).getName());
        }
        return hashSet;
    }

    public Expression setVariable(String string2, double d2) {
        this.checkVariableName(string2);
        this.variables.put((Object)string2, (Object)d2);
        return this;
    }

    public Expression setVariables(Map<String, Double> map) {
        for (Map.Entry entry : map.entrySet()) {
            this.setVariable((String)entry.getKey(), (Double)entry.getValue());
        }
        return this;
    }

    public ValidationResult validate() {
        return this.validate(true);
    }

    public ValidationResult validate(boolean bl) {
        ArrayList arrayList = new ArrayList(0);
        if (bl) {
            for (Token token : this.tokens) {
                String string2;
                if (token.getType() != 6 || this.variables.containsKey((Object)(string2 = ((VariableToken)token).getName()))) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The setVariable '");
                stringBuilder.append(string2);
                stringBuilder.append("' has not been set");
                arrayList.add((Object)stringBuilder.toString());
            }
        }
        Token[] arrtoken = this.tokens;
        int n2 = arrtoken.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            block10 : {
                block7 : {
                    Token token;
                    block8 : {
                        int n4;
                        block11 : {
                            block9 : {
                                token = arrtoken[i2];
                                int n5 = token.getType();
                                if (n5 == 1) break block7;
                                if (n5 == 2) break block8;
                                if (n5 == 3) break block9;
                                if (n5 == 6) break block7;
                                break block10;
                            }
                            Function function = ((FunctionToken)token).getFunction();
                            n4 = function.getNumArguments();
                            if (n4 > n3) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Not enough arguments for '");
                                stringBuilder.append(function.getName());
                                stringBuilder.append("'");
                                arrayList.add((Object)stringBuilder.toString());
                            }
                            if (n4 <= 1) break block11;
                            n3 -= n4 - 1;
                            break block10;
                        }
                        if (n4 != 0) break block10;
                        break block7;
                    }
                    if (((OperatorToken)token).getOperator().getNumOperands() == 2) {
                        --n3;
                    }
                    break block10;
                }
                ++n3;
            }
            if (n3 >= 1) continue;
            arrayList.add((Object)"Too many operators");
            return new ValidationResult(false, (List)arrayList);
        }
        if (n3 > 1) {
            arrayList.add((Object)"Too many operands");
        }
        if (arrayList.size() == 0) {
            return ValidationResult.SUCCESS;
        }
        return new ValidationResult(false, (List)arrayList);
    }

}

