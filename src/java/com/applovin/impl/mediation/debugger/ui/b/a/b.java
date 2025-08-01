/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.SpannedString
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.mediation.debugger.ui.b.a;

import android.content.Context;
import android.text.SpannedString;
import com.applovin.impl.b.a;
import com.applovin.impl.mediation.debugger.ui.d.c;

public class b
extends c {
    private final a.a a;
    private final Context o;
    private final boolean p;

    public b(a.a a2, boolean bl, Context context) {
        super(c.b.e);
        this.a = a2;
        this.o = context;
        this.d = new SpannedString((CharSequence)a2.a());
        this.p = bl;
    }

    @Override
    public boolean c() {
        return false;
    }

    @Override
    public SpannedString d() {
        return new SpannedString((CharSequence)this.a.b(this.o));
    }

    @Override
    public boolean j_() {
        Boolean bl = this.a.a(this.o);
        if (bl != null) {
            return bl.equals((Object)this.p);
        }
        return false;
    }
}

