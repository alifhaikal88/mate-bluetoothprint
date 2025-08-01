/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.g;

public abstract class h
implements Comparable<h>,
Runnable {
    private int a = 0;
    private String b;

    public h(String string2) {
        this.a = 5;
        this.b = string2;
    }

    public h(String string2, int n2) {
        if (n2 == 0) {
            n2 = 5;
        }
        this.a = n2;
        this.b = string2;
    }

    public int compareTo(h h2) {
        if (this.getPriority() < h2.getPriority()) {
            return 1;
        }
        if (this.getPriority() >= h2.getPriority()) {
            return -1;
        }
        return 0;
    }

    public String getName() {
        return this.b;
    }

    public int getPriority() {
        return this.a;
    }

    public void setPriority(int n2) {
        this.a = n2;
    }
}

