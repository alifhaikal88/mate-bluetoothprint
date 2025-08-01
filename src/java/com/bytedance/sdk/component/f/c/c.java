/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 */
package com.bytedance.sdk.component.f.c;

import java.util.Map;

public class c {
    public boolean a = false;
    public boolean b = true;
    public Map<String, Integer> c = null;
    public Map<String, String> d = null;
    public int e = 10;
    public int f = 1;
    public int g = 1;
    public int h = 10;
    public int i = 1;
    public int j = 1;
    public int k = 900;
    public int l = 120;
    public String m = null;
    public int n = 0;
    public long o = 0L;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" localEnable: ");
        stringBuilder.append(this.a);
        stringBuilder.append(" probeEnable: ");
        stringBuilder.append(this.b);
        stringBuilder.append(" hostFilter: ");
        Map<String, Integer> map = this.c;
        int n2 = map != null ? map.size() : 0;
        stringBuilder.append(n2);
        stringBuilder.append(" hostMap: ");
        Map<String, String> map2 = this.d;
        int n3 = 0;
        if (map2 != null) {
            n3 = map2.size();
        }
        stringBuilder.append(n3);
        stringBuilder.append(" reqTo: ");
        stringBuilder.append(this.e);
        stringBuilder.append("#");
        stringBuilder.append(this.f);
        stringBuilder.append("#");
        stringBuilder.append(this.g);
        stringBuilder.append(" reqErr: ");
        stringBuilder.append(this.h);
        stringBuilder.append("#");
        stringBuilder.append(this.i);
        stringBuilder.append("#");
        stringBuilder.append(this.j);
        stringBuilder.append(" updateInterval: ");
        stringBuilder.append(this.k);
        stringBuilder.append(" updateRandom: ");
        stringBuilder.append(this.l);
        stringBuilder.append(" httpBlack: ");
        stringBuilder.append(this.m);
        return stringBuilder.toString();
    }
}

