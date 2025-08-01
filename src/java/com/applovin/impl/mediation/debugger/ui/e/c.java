/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.text.SpannableStringBuilder
 *  android.text.SpannedString
 *  android.view.MotionEvent
 *  android.view.View
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.e;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.b.b.b;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

public class c
extends com.applovin.impl.mediation.debugger.ui.a {
    private o a;
    private com.applovin.impl.b.b.c b;
    private d c;

    private com.applovin.impl.mediation.debugger.ui.d.c a(b.e e2, b.a a2) {
        c.a a3 = com.applovin.impl.mediation.debugger.ui.d.c.a(c.b.e);
        if (e2 == b.e.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object)e2);
            stringBuilder.append(".");
            a3.a(stringBuilder.toString());
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)StringUtils.createListItemDetailSpannedString(e2.toString(), -16776961));
            spannableStringBuilder.append((CharSequence)" required for ");
            spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSpannedString(a2.toString(), -16776961));
            spannableStringBuilder.append((CharSequence)".");
            a3.a(new SpannedString((CharSequence)spannableStringBuilder));
        }
        return a3.a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c a(String string2, String string3, boolean bl) {
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.a(c.b.e).a(string2).b(string3);
        int n2 = bl ? -16777216 : -65536;
        return a2.b(n2).a();
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> a() {
        ArrayList arrayList = new ArrayList(a.a.c);
        boolean bl = this.b.d();
        arrayList.add((Object)this.a("Approved by User for Consent", String.valueOf((boolean)bl), bl));
        boolean bl2 = this.b.e();
        arrayList.add((Object)this.a("Approved by User for Legitimate Interest", String.valueOf((boolean)bl2), bl2));
        b.a a2 = this.b.a();
        boolean bl3 = a2 == b.a.a || a2 == b.a.b;
        arrayList.add((Object)this.a("Expected Ad Service Type", a2.toString(), bl3));
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> a(int n2) {
        ArrayList arrayList = new ArrayList(a.b.c);
        arrayList.add((Object)this.a(this.b.b(n2), this.b.a(n2)));
        arrayList.add((Object)this.a("User Selection", this.b.c(n2).toString(), this.b.d(n2)));
        return arrayList;
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected o getSdk() {
        return this.a;
    }

    public void initialize(com.applovin.impl.b.b.c c2, o o2) {
        d d2;
        this.a = o2;
        this.b = c2;
        this.c = d2 = new d((Context)this){

            @Override
            protected int a(int n2) {
                if (n2 == a.a.ordinal()) {
                    return a.a.c;
                }
                return a.b.c;
            }

            @Override
            protected com.applovin.impl.mediation.debugger.ui.d.c b(int n2) {
                if (n2 == a.a.ordinal()) {
                    return new e("VENDOR INFO");
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PURPOSE ");
                stringBuilder.append(n2);
                return new e(stringBuilder.toString());
            }

            @Override
            protected List<com.applovin.impl.mediation.debugger.ui.d.c> c(int n2) {
                if (n2 == a.a.ordinal()) {
                    return c.this.a();
                }
                return c.this.a(n2);
            }

            @Override
            protected int e() {
                return 1 + b.b.values().length;
            }
        };
        d2.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/e/c;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_c_onCreate_79cab5ba4a53fbe6781eee1f2e846d4e(bundle);
    }

    protected void safedk_c_onCreate_79cab5ba4a53fbe6781eee1f2e846d4e(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.setTitle((CharSequence)this.b.c());
        ((ListView)this.findViewById(R.id.listView)).setAdapter((ListAdapter)this.c);
    }

    private static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        private static final /* synthetic */ a[] d;
        private final int c;

        static {
            a a2;
            a a3;
            a = a2 = new a(3);
            b = a3 = new a(2);
            d = new a[]{a2, a3};
        }

        private a(int n3) {
            this.c = n3;
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

}

