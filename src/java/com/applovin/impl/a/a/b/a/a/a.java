/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.SpannableStringBuilder
 *  android.text.SpannedString
 *  com.applovin.impl.a.a.a.a
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  com.applovin.sdk.R$drawable
 *  java.lang.CharSequence
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.a.a.b.a.a;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.sdk.utils.g;
import com.applovin.impl.sdk.utils.w;
import com.applovin.sdk.R;

public class a
extends c {
    private final com.applovin.impl.a.a.a.a a;
    private final Context o;

    public a(com.applovin.impl.a.a.a.a a2, Context context) {
        super(c.b.d);
        this.a = a2;
        this.o = context;
        this.d = this.q();
        this.e = this.r();
    }

    private SpannedString q() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence)this.a.a());
        spannableStringBuilder.append((CharSequence)" - ");
        spannableStringBuilder.append((CharSequence)this.a.b());
        return new SpannedString((CharSequence)spannableStringBuilder);
    }

    private SpannedString r() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Displayed ");
        stringBuilder.append(w.a(this.a.d(), true));
        return new SpannedString((CharSequence)stringBuilder.toString());
    }

    @Override
    public int a() {
        if (this.c()) {
            return R.drawable.applovin_ic_disclosure_arrow;
        }
        return super.g();
    }

    @Override
    public int b() {
        return g.a(R.color.applovin_sdk_disclosureButtonColor, this.o);
    }

    @Override
    public boolean c() {
        return true;
    }
}

