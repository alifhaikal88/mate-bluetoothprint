/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Iterator
 *  java.util.Objects
 */
package com.applovin.impl.mediation.debugger.ui.a;

import java.util.Iterator;
import java.util.Objects;

public final class c$$ExternalSyntheticBackport0 {
    public static /* synthetic */ String m(CharSequence charSequence, Iterable iterable) {
        Objects.requireNonNull((Object)charSequence, (String)"delimiter");
        StringBuilder stringBuilder = new StringBuilder();
        Iterator iterator = iterable.iterator();
        if (iterator.hasNext()) {
            do {
                stringBuilder.append((CharSequence)iterator.next());
                if (!iterator.hasNext()) break;
                stringBuilder.append(charSequence);
            } while (true);
        }
        return stringBuilder.toString();
    }
}

