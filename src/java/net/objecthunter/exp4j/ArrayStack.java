/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.EmptyStackException
 */
package net.objecthunter.exp4j;

import java.util.EmptyStackException;

class ArrayStack {
    private double[] data;
    private int idx;

    ArrayStack() {
        this(5);
    }

    ArrayStack(int n) {
        if (n > 0) {
            this.data = new double[n];
            this.idx = -1;
            return;
        }
        throw new IllegalArgumentException("Stack's capacity must be positive");
    }

    boolean isEmpty() {
        return this.idx == -1;
    }

    double peek() {
        int n = this.idx;
        if (n != -1) {
            return this.data[n];
        }
        throw new EmptyStackException();
    }

    double pop() {
        int n = this.idx;
        if (n != -1) {
            double[] arrd = this.data;
            this.idx = n - 1;
            return arrd[n];
        }
        throw new EmptyStackException();
    }

    void push(double d2) {
        int n;
        int n2 = 1 + this.idx;
        double[] arrd = this.data;
        if (n2 == arrd.length) {
            double d3 = arrd.length;
            Double.isNaN((double)d3);
            double[] arrd2 = new double[1 + (int)(d3 * 1.2)];
            System.arraycopy((Object)arrd, (int)0, (Object)arrd2, (int)0, (int)arrd.length);
            this.data = arrd2;
        }
        double[] arrd3 = this.data;
        this.idx = n = 1 + this.idx;
        arrd3[n] = d2;
    }

    int size() {
        return 1 + this.idx;
    }
}

