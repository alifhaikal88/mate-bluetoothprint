/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Set
 *  java.util.TreeSet
 */
package com.applovin.mediation.nativeAds.adPlacer;

import com.applovin.impl.sdk.y;
import java.util.Set;
import java.util.TreeSet;

public class MaxAdPlacerSettings {
    public static final int MIN_REPEATING_INTERVAL = 2;
    private final String a;
    private String b;
    private final Set<Integer> c = new TreeSet();
    private int d = 0;
    private int e = 256;
    private int f = 4;

    public MaxAdPlacerSettings(String string2) {
        this.a = string2;
    }

    public void addFixedPosition(int n2) {
        this.c.add((Object)n2);
    }

    public String getAdUnitId() {
        return this.a;
    }

    public Set<Integer> getFixedPositions() {
        return this.c;
    }

    public int getMaxAdCount() {
        return this.e;
    }

    public int getMaxPreloadedAdCount() {
        return this.f;
    }

    public String getPlacement() {
        return this.b;
    }

    public int getRepeatingInterval() {
        return this.d;
    }

    public boolean hasValidPositioning() {
        return !this.c.isEmpty() || this.isRepeatingEnabled();
        {
        }
    }

    public boolean isRepeatingEnabled() {
        return this.d >= 2;
    }

    public void resetFixedPositions() {
        this.c.clear();
    }

    public void setMaxAdCount(int n2) {
        this.e = n2;
    }

    public void setMaxPreloadedAdCount(int n2) {
        this.f = n2;
    }

    public void setPlacement(String string2) {
        this.b = string2;
    }

    public void setRepeatingInterval(int n2) {
        if (n2 >= 2) {
            this.d = n2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Repeating interval set to ");
            stringBuilder.append(n2);
            y.f("MaxAdPlacerSettings", stringBuilder.toString());
            return;
        }
        this.d = 0;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Repeating interval has been disabled, since it has been set to ");
        stringBuilder.append(n2);
        stringBuilder.append(", which is less than minimum value of ");
        stringBuilder.append(2);
        y.h("MaxAdPlacerSettings", stringBuilder.toString());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxAdPlacerSettings{adUnitId='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", fixedPositions=");
        stringBuilder.append(this.c);
        stringBuilder.append(", repeatingInterval=");
        stringBuilder.append(this.d);
        stringBuilder.append(", maxAdCount=");
        stringBuilder.append(this.e);
        stringBuilder.append(", maxPreloadedAdCount=");
        stringBuilder.append(this.f);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

