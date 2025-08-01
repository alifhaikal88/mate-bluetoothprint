/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.text.SpannedString
 *  android.view.MotionEvent
 *  android.view.View
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  com.applovin.impl.mediation.debugger.b.a.a
 *  com.applovin.impl.mediation.debugger.b.a.b
 *  com.applovin.impl.mediation.debugger.b.a.e
 *  com.applovin.impl.mediation.debugger.b.a.f
 *  com.applovin.impl.mediation.debugger.ui.a.c$
 *  com.applovin.impl.mediation.debugger.ui.a.c$$ExternalSyntheticLambda1
 *  com.applovin.impl.mediation.debugger.ui.a.c$$ExternalSyntheticLambda2
 *  com.applovin.impl.mediation.debugger.ui.a.c$$ExternalSyntheticLambda3
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.b$a
 *  com.applovin.mediation.MaxDebuggerAdUnitDetailActivity
 *  com.applovin.mediation.MaxDebuggerWaterfallKeywordsActivity
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.mediation.debugger.b.a.b;
import com.applovin.impl.mediation.debugger.b.a.f;
import com.applovin.impl.mediation.debugger.ui.a.c$;
import com.applovin.impl.mediation.debugger.ui.a.c$$ExternalSyntheticBackport0;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.b;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallKeywordsActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

public class c
extends com.applovin.impl.mediation.debugger.ui.a {
    private com.applovin.impl.mediation.debugger.b.a.a a;
    private o b;
    private d c;

    public static /* synthetic */ void $r8$lambda$Cim4eTVcv7kb2_jr0O2a_RFlHOI(c c2, o o2, com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.ui.d.a a3, com.applovin.impl.mediation.debugger.ui.d.c c3) {
        c2.a(o2, a2, a3, c3);
    }

    public static /* synthetic */ void $r8$lambda$FSMNnscJnU8EULDL4EPX8GcSalg(com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.ui.d.a a3, o o2, MaxDebuggerWaterfallKeywordsActivity maxDebuggerWaterfallKeywordsActivity) {
        c.a(a2, a3, o2, maxDebuggerWaterfallKeywordsActivity);
    }

    public static /* synthetic */ void $r8$lambda$lOsdvmvfimCCSHy4RtThLlHYBEQ(com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.ui.d.a a3, o o2, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(a2, (b)a2.f().get(a3.a()), null, o2);
    }

    private com.applovin.impl.mediation.debugger.ui.d.c a(String string2) {
        return com.applovin.impl.mediation.debugger.ui.d.c.a(c.b.e).a(StringUtils.createSpannedString(string2, -16777216, 18, 1)).a((Context)this).a(true).a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c a(String string2, String string3) {
        return com.applovin.impl.mediation.debugger.ui.d.c.a(c.b.e).a(string2).b(string3).a();
    }

    private String a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String string2 : list) {
            if (string2.equals((Object)"m")) {
                arrayList.add((Object)"Male");
                continue;
            }
            if (string2.equals((Object)"f")) {
                arrayList.add((Object)"Female");
                continue;
            }
            arrayList.add((Object)"Unknown");
        }
        return c$$ExternalSyntheticBackport0.m(", ", (Iterable)arrayList);
    }

    private static /* synthetic */ void a(com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.ui.d.a a3, o o2, MaxDebuggerWaterfallKeywordsActivity maxDebuggerWaterfallKeywordsActivity) {
        b b2 = (b)a2.f().get(a3.a());
        List list = b2.c().f();
        maxDebuggerWaterfallKeywordsActivity.initialize(b2.a(), list, o2);
    }

    private /* synthetic */ void a(o o2, com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.ui.d.a a3, com.applovin.impl.mediation.debugger.ui.d.c c2) {
        if (a3.b() == 0) {
            com.applovin.impl.sdk.utils.b.a((Context)this, MaxDebuggerAdUnitDetailActivity.class, (com.applovin.impl.sdk.a)o2.E(), (b.a)new $ExternalSyntheticLambda2(a2, a3, o2));
            return;
        }
        if (c2.k().toString().equals((Object)"Keywords")) {
            com.applovin.impl.sdk.utils.b.a((Context)this, MaxDebuggerWaterfallKeywordsActivity.class, (com.applovin.impl.sdk.a)o2.E(), (b.a)new $ExternalSyntheticLambda3(a2, a3, o2));
        }
    }

    private com.applovin.impl.mediation.debugger.ui.d.c b(List<String> list) {
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.a(c.b.d).a("Keywords");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(list.size());
        stringBuilder.append(" keyword group(s)");
        return a2.b(StringUtils.createSpannedString(stringBuilder.toString(), -7829368, 14)).a((Context)this).a(true).a();
    }

    private String b(String string2) {
        if (string2.equals((Object)"idfa")) {
            return "IDFA Only";
        }
        if (string2.equals((Object)"dnt")) {
            return "No IDFA Only";
        }
        return "All";
    }

    private String c(String string2) {
        if (string2.equals((Object)"phone")) {
            return "Phones";
        }
        if (string2.equals((Object)"tablet")) {
            return "Tablets";
        }
        return "All";
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected o getSdk() {
        return this.b;
    }

    public void initialize(final com.applovin.impl.mediation.debugger.b.a.a a2, o o2) {
        d d2;
        this.a = a2;
        this.b = o2;
        this.c = d2 = new d((Context)this){

            @Override
            protected int a(int n2) {
                b b2 = (b)a2.f().get(n2);
                int n3 = b2.b() != null ? 1 : 0;
                int n4 = 2;
                f f2 = b2.c();
                if (f2.c() != null && f2.d() != null) {
                    n4 = 3;
                }
                if (f2.e() != null) {
                    ++n4;
                }
                if (f2.f() != null) {
                    ++n4;
                }
                return n4 + (n3 + 1);
            }

            @Override
            protected com.applovin.impl.mediation.debugger.ui.d.c b(int n2) {
                if (n2 == a.a.ordinal()) {
                    return new e("TARGETED WATERFALL FOR CURRENT DEVICE");
                }
                if (n2 == a.b.ordinal()) {
                    return new e("OTHER WATERFALLS");
                }
                return new e("");
            }

            @Override
            protected List<com.applovin.impl.mediation.debugger.ui.d.c> c(int n2) {
                ArrayList arrayList = new ArrayList();
                b b2 = (b)a2.f().get(n2);
                arrayList.add((Object)c.this.a(b2.a()));
                if (b2.b() != null) {
                    arrayList.add((Object)c.this.a("AB Test Experiment Name", b2.b()));
                }
                f f2 = b2.c();
                c c2 = c.this;
                arrayList.add((Object)c2.a("Device ID Targeting", c2.b(f2.a())));
                c c3 = c.this;
                arrayList.add((Object)c3.a("Device Type Targeting", c3.c(f2.b())));
                if (f2.e() != null) {
                    c c4 = c.this;
                    arrayList.add((Object)c4.a("Gender", c4.a((List<String>)f2.e())));
                }
                if (f2.c() != null && f2.d() != null) {
                    c c5 = c.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(f2.c());
                    stringBuilder.append("-");
                    stringBuilder.append(f2.d());
                    arrayList.add((Object)c5.a("Age", stringBuilder.toString()));
                }
                if (f2.f() != null) {
                    arrayList.add((Object)c.this.b((List<String>)f2.f()));
                }
                return arrayList;
            }

            @Override
            protected int e() {
                return a2.f().size();
            }
        };
        d2.a(new $ExternalSyntheticLambda1(this, o2, a2));
        this.c.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/a/c;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_c_onCreate_e50b5500412ad712099d082f95633640(bundle);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        d d2 = this.c;
        if (d2 != null) {
            d2.a(null);
        }
    }

    protected void safedk_c_onCreate_e50b5500412ad712099d082f95633640(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.setTitle((CharSequence)this.a.b());
        ListView listView = (ListView)this.findViewById(R.id.listView);
        listView.setAdapter((ListAdapter)this.c);
        listView.setDividerHeight(0);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        private static final /* synthetic */ a[] c;

        static {
            a a2;
            a a3;
            a = a2 = new a();
            b = a3 = new a();
            c = new a[]{a2, a3};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])c.clone();
        }
    }

}

