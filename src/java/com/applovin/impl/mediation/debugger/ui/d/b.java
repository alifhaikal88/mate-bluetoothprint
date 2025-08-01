/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Typeface
 *  android.text.SpannedString
 *  android.text.TextUtils
 *  android.widget.ImageView
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 */
package com.applovin.impl.mediation.debugger.ui.d;

import android.graphics.Typeface;
import android.text.SpannedString;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.mediation.debugger.ui.d.c;

public class b {
    public TextView a;
    public TextView b;
    public ImageView c;
    public ImageView d;
    private c e;
    private int f;

    public int a() {
        return this.f;
    }

    public void a(int n2) {
        this.f = n2;
    }

    public void a(c c2) {
        this.e = c2;
        this.a.setText((CharSequence)c2.k());
        this.a.setTextColor(c2.n());
        if (this.b != null) {
            if (!TextUtils.isEmpty((CharSequence)c2.d())) {
                this.b.setTypeface(null, 0);
                this.b.setVisibility(0);
                this.b.setText((CharSequence)c2.d());
                this.b.setTextColor(c2.e());
                if (c2.j_()) {
                    this.b.setTypeface(null, 1);
                }
            } else {
                this.b.setVisibility(8);
            }
        }
        if (this.c != null) {
            if (c2.g() > 0) {
                this.c.setImageResource(c2.g());
                this.c.setColorFilter(c2.o());
                this.c.setVisibility(0);
            } else {
                this.c.setVisibility(8);
            }
        }
        if (this.d != null) {
            if (c2.a() > 0) {
                this.d.setImageResource(c2.a());
                this.d.setColorFilter(c2.b());
                this.d.setVisibility(0);
                return;
            }
            this.d.setVisibility(8);
        }
    }

    public c b() {
        return this.e;
    }
}

