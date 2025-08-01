/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.SpannableStringBuilder
 *  android.text.style.ForegroundColorSpan
 *  android.text.style.StyleSpan
 *  android.text.style.TypefaceSpan
 *  android.text.style.UnderlineSpan
 *  com.applovin.exoplayer2.common.base.Charsets
 *  com.applovin.exoplayer2.l.q
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 *  java.util.List
 */
package com.applovin.exoplayer2.i.h;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.d;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.h.b;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import java.nio.charset.Charset;
import java.util.List;

public final class a
extends d {
    private final y a = new y();
    private final boolean b;
    private final int c;
    private final int d;
    private final String e;
    private final float f;
    private final int g;

    public a(List<byte[]> list) {
        super("Tx3gDecoder");
        int n2 = list.size();
        String string = "sans-serif";
        int n3 = 1;
        if (n2 == n3 && (((byte[])list.get(0)).length == 48 || ((byte[])list.get(0)).length == 53)) {
            int n4;
            byte[] arrby = (byte[])list.get(0);
            this.c = arrby[24];
            this.d = (255 & arrby[26]) << 24 | (255 & arrby[27]) << 16 | (255 & arrby[28]) << 8 | 255 & arrby[29];
            if ("Serif".equals((Object)ai.a(arrby, 43, arrby.length - 43))) {
                string = "serif";
            }
            this.e = string;
            this.g = n4 = 20 * arrby[25];
            if ((32 & arrby[0]) == 0) {
                n3 = 0;
            }
            this.b = n3;
            if (n3 != 0) {
                this.f = ai.a((float)((255 & arrby[10]) << 8 | 255 & arrby[11]) / (float)n4, 0.0f, 0.95f);
                return;
            }
            this.f = 0.85f;
            return;
        }
        this.c = 0;
        this.d = -1;
        this.e = string;
        this.b = false;
        this.f = 0.85f;
        this.g = -1;
    }

    private static String a(y y2) throws h {
        char c2;
        boolean bl = y2.a() >= 2;
        a.a(bl);
        int n2 = y2.i();
        if (n2 == 0) {
            return "";
        }
        if (y2.a() >= 2 && ((c2 = y2.g()) == '\ufeff' || c2 == '\ufffe')) {
            return y2.a(n2, Charsets.UTF_16);
        }
        return y2.a(n2, Charsets.UTF_8);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, int n2, int n3, int n4, int n5, int n6) {
        if (n2 != n3) {
            int n7 = n6 | 33;
            int n8 = n2 & 1;
            int n9 = 1;
            boolean bl = n8 != 0;
            boolean bl2 = (n2 & 2) != 0;
            if (bl) {
                if (bl2) {
                    spannableStringBuilder.setSpan((Object)new StyleSpan(3), n4, n5, n7);
                } else {
                    spannableStringBuilder.setSpan((Object)new StyleSpan(n9), n4, n5, n7);
                }
            } else if (bl2) {
                spannableStringBuilder.setSpan((Object)new StyleSpan(2), n4, n5, n7);
            }
            if ((n2 & 4) == 0) {
                n9 = 0;
            }
            if (n9 != 0) {
                spannableStringBuilder.setSpan((Object)new UnderlineSpan(), n4, n5, n7);
            }
            if (n9 == 0 && !bl && !bl2) {
                spannableStringBuilder.setSpan((Object)new StyleSpan(0), n4, n5, n7);
            }
        }
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, String string, int n2, int n3) {
        if (string != "sans-serif") {
            spannableStringBuilder.setSpan((Object)new TypefaceSpan(string), n2, n3, 16711713);
        }
    }

    private void a(y y2, SpannableStringBuilder spannableStringBuilder) throws h {
        int n2;
        boolean bl = y2.a() >= 12;
        a.a(bl);
        int n3 = y2.i();
        int n4 = y2.i();
        y2.e(2);
        int n5 = y2.h();
        y2.e(1);
        int n6 = y2.q();
        if (n4 > spannableStringBuilder.length()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Truncating styl end (");
            stringBuilder.append(n4);
            stringBuilder.append(") to cueText.length() (");
            stringBuilder.append(spannableStringBuilder.length());
            stringBuilder.append(").");
            q.c((String)"Tx3gDecoder", (String)stringBuilder.toString());
            n2 = spannableStringBuilder.length();
        } else {
            n2 = n4;
        }
        if (n3 >= n2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring styl with start (");
            stringBuilder.append(n3);
            stringBuilder.append(") >= end (");
            stringBuilder.append(n2);
            stringBuilder.append(").");
            q.c((String)"Tx3gDecoder", (String)stringBuilder.toString());
            return;
        }
        int n7 = this.c;
        int n8 = n2;
        a.a(spannableStringBuilder, n5, n7, n3, n8, 0);
        a.b(spannableStringBuilder, n6, this.d, n3, n8, 0);
    }

    private static void a(boolean bl) throws h {
        if (bl) {
            return;
        }
        throw new h("Unexpected subtitle format.");
    }

    private static void b(SpannableStringBuilder spannableStringBuilder, int n2, int n3, int n4, int n5, int n6) {
        if (n2 != n3) {
            spannableStringBuilder.setSpan((Object)new ForegroundColorSpan((n2 & 255) << 24 | n2 >>> 8), n4, n5, n6 | 33);
        }
    }

    @Override
    protected f a(byte[] arrby, int n2, boolean bl) throws h {
        this.a.a(arrby, n2);
        String string = a.a(this.a);
        if (string.isEmpty()) {
            return b.a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)string);
        a.a(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        a.b(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        a.a(spannableStringBuilder, this.e, 0, spannableStringBuilder.length());
        float f2 = this.f;
        while (this.a.a() >= 8) {
            int n3 = this.a.c();
            int n4 = this.a.q();
            int n5 = this.a.q();
            boolean bl2 = true;
            if (n5 == 1937013100) {
                if (this.a.a() < 2) {
                    bl2 = false;
                }
                a.a(bl2);
                int n6 = this.a.i();
                for (int i2 = 0; i2 < n6; ++i2) {
                    this.a(this.a, spannableStringBuilder);
                }
            } else if (n5 == 1952608120 && this.b) {
                if (this.a.a() < 2) {
                    bl2 = false;
                }
                a.a(bl2);
                f2 = ai.a((float)this.a.i() / (float)this.g, 0.0f, 0.95f);
            }
            this.a.d(n3 + n4);
        }
        return new b(new a.a().a((CharSequence)spannableStringBuilder).a(f2, 0).a(0).e());
    }
}

