/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.SpannedString
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation.debugger.ui.d;

import android.text.SpannedString;
import com.applovin.impl.mediation.debugger.ui.d.c;

public class e
extends c {
    public e(String string) {
        super(c.b.a);
        this.d = new SpannedString((CharSequence)string);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SectionListItemViewModel{text=");
        stringBuilder.append((Object)this.d);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

