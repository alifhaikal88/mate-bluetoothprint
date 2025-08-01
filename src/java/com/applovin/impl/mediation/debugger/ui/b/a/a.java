/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.text.SpannableString
 *  android.text.SpannableStringBuilder
 *  android.text.SpannedString
 *  android.text.TextUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  com.applovin.sdk.R$drawable
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation.debugger.ui.b.a;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.mediation.debugger.b.c.b;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.g;
import com.applovin.sdk.R;

public class a
extends c {
    private final b a;
    private final Context o;

    public a(b b2, Context context) {
        super(c.b.d);
        this.a = b2;
        this.o = context;
        this.d = this.q();
        this.e = this.r();
    }

    private SpannedString q() {
        int n2 = this.c() ? -16777216 : -7829368;
        return StringUtils.createSpannedString(this.a.i(), n2, 18, 1);
    }

    private SpannedString r() {
        if (!this.c()) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence)this.s());
        spannableStringBuilder.append((CharSequence)new SpannableString((CharSequence)"\n"));
        spannableStringBuilder.append((CharSequence)this.t());
        if (this.a.a() == b.a.c) {
            spannableStringBuilder.append((CharSequence)new SpannableString((CharSequence)"\n"));
            spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSpannedString("Invalid Integration", -65536));
        }
        return new SpannedString((CharSequence)spannableStringBuilder);
    }

    private SpannedString s() {
        if (this.a.d()) {
            if (!TextUtils.isEmpty((CharSequence)this.a.j())) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)StringUtils.createListItemDetailSubSpannedString("SDK\t\t\t\t\t  ", -7829368));
                spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSpannedString(this.a.j(), -16777216));
                return new SpannedString((CharSequence)spannableStringBuilder);
            }
            String string2 = this.a.e() ? "Retrieving SDK Version..." : "SDK Found";
            return StringUtils.createListItemDetailSpannedString(string2, -16777216);
        }
        return StringUtils.createListItemDetailSpannedString("SDK Missing", -65536);
    }

    private SpannedString t() {
        if (this.a.e()) {
            if (!TextUtils.isEmpty((CharSequence)this.a.k())) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)StringUtils.createListItemDetailSubSpannedString("ADAPTER  ", -7829368));
                spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSpannedString(this.a.k(), -16777216));
                if (this.a.f()) {
                    spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSubSpannedString("  LATEST  ", Color.rgb((int)255, (int)127, (int)0)));
                    spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSpannedString(this.a.l(), -16777216));
                }
                return new SpannedString((CharSequence)spannableStringBuilder);
            }
            return StringUtils.createListItemDetailSpannedString("Adapter Found", -16777216);
        }
        return StringUtils.createListItemDetailSpannedString("Adapter Missing", -65536);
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
        return this.a.a() != b.a.a;
    }

    public b f() {
        return this.a;
    }

    @Override
    public int g() {
        int n2 = this.a.o();
        if (n2 > 0) {
            return n2;
        }
        return R.drawable.applovin_ic_mediation_placeholder;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediatedNetworkListItemViewModel{text=");
        stringBuilder.append((Object)this.d);
        stringBuilder.append(", detailText=");
        stringBuilder.append((Object)this.e);
        stringBuilder.append(", network=");
        stringBuilder.append((Object)this.a);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

