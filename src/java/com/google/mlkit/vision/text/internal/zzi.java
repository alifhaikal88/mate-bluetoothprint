/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.util.Comparator
 *  java.util.Map
 *  java.util.Map$Entry
 */
package com.google.mlkit.vision.text.internal;

import java.util.Comparator;
import java.util.Map;

public final class zzi
implements Comparator {
    public static final /* synthetic */ zzi zza;

    static /* synthetic */ {
        zza = new zzi();
    }

    private /* synthetic */ zzi() {
    }

    public final int compare(Object object, Object object2) {
        Map.Entry entry = (Map.Entry)object;
        Map.Entry entry2 = (Map.Entry)object2;
        return ((Integer)entry.getValue()).compareTo((Integer)entry2.getValue());
    }
}

