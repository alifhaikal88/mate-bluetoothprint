/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.b$a
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.e;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.b.b.b;
import com.applovin.impl.b.b.c;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.b;
import com.applovin.mediation.MaxDebuggerTcfStringActivity;
import com.applovin.mediation.MaxDebuggerTcfVendorDetailListActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

public class a
extends com.applovin.impl.mediation.debugger.ui.a {
    private o a;
    private d b;

    private List<com.applovin.impl.mediation.debugger.ui.d.c> a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add((Object)this.c());
        arrayList.add((Object)this.d());
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> b() {
        List<c> list = this.a.ab().e();
        ArrayList arrayList = new ArrayList(list.size());
        for (c c2 : list) {
            arrayList.add((Object)com.applovin.impl.mediation.debugger.ui.d.c.a(c.b.d).a(c2.c()).a(true).a((Context)this).a());
        }
        return arrayList;
    }

    private com.applovin.impl.mediation.debugger.ui.d.c c() {
        String string2 = this.a.ab().d();
        boolean bl = StringUtils.isValidString(string2);
        boolean bl2 = b.a(string2);
        if (bl && string2.length() > 35) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2.substring(0, 35));
            stringBuilder.append("...");
            string2 = stringBuilder.toString();
        }
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.a(c.b.d).a("IABTCF_TCString");
        if (!bl) {
            string2 = "No value set";
        }
        c.a a3 = a2.b(string2);
        int n2 = bl2 ? -16777216 : -65536;
        c.a a4 = a3.b(n2).a(bl);
        if (bl) {
            a4.a((Context)this);
        }
        return a4.a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c d() {
        Integer n2 = this.a.ab().c();
        c.a a2 = com.applovin.impl.mediation.debugger.ui.d.c.p().a("IABTCF_gdprApplies");
        String string2 = n2 != null ? n2.toString() : "No value set";
        c.a a3 = a2.b(string2);
        int n3 = n2 != null ? -16777216 : -65536;
        return a3.b(n3).a();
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

    public void initialize(final o o2) {
        d d2;
        this.a = o2;
        final List<c> list = o2.ab().e();
        this.b = d2 = new d((Context)this){

            @Override
            protected int a(int n2) {
                if (n2 == a.a.ordinal()) {
                    return 2;
                }
                return list.size();
            }

            @Override
            protected com.applovin.impl.mediation.debugger.ui.d.c b(int n2) {
                if (n2 == a.a.ordinal()) {
                    return new e("TC DATA");
                }
                return new e("VENDORS (GOOGLE SUPPORT ONLY)");
            }

            @Override
            protected List<com.applovin.impl.mediation.debugger.ui.d.c> c(int n2) {
                if (n2 == a.a.ordinal()) {
                    return a.this.a();
                }
                return a.this.b();
            }

            @Override
            protected int e() {
                return a.values().length;
            }
        };
        d2.a(new d.a(){

            @Override
            public void onClick(final com.applovin.impl.mediation.debugger.ui.d.a a2, com.applovin.impl.mediation.debugger.ui.d.c c2) {
                if (a2.a() == a.a.ordinal()) {
                    com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerTcfStringActivity.class, (com.applovin.impl.sdk.a)o2.E(), (b.a)new b.a<MaxDebuggerTcfStringActivity>(){

                        public void a(MaxDebuggerTcfStringActivity maxDebuggerTcfStringActivity) {
                            maxDebuggerTcfStringActivity.initialize(o2);
                        }

                        public /* synthetic */ void onActivityCreated(Activity activity) {
                            this.a((MaxDebuggerTcfStringActivity)activity);
                        }
                    });
                    return;
                }
                com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerTcfVendorDetailListActivity.class, (com.applovin.impl.sdk.a)o2.E(), (b.a)new b.a<MaxDebuggerTcfVendorDetailListActivity>(){

                    public void a(MaxDebuggerTcfVendorDetailListActivity maxDebuggerTcfVendorDetailListActivity) {
                        maxDebuggerTcfVendorDetailListActivity.initialize((c)list.get(a2.b()), o2);
                    }

                    public /* synthetic */ void onActivityCreated(Activity activity) {
                        this.a((MaxDebuggerTcfVendorDetailListActivity)activity);
                    }
                });
            }

        });
        this.b.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/e/a;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_a_onCreate_90c287181c2d0527dbc2e43e1061005a(bundle);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        d d2 = this.b;
        if (d2 != null) {
            d2.a(null);
        }
    }

    protected void safedk_a_onCreate_90c287181c2d0527dbc2e43e1061005a(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.setTitle((CharSequence)"CMP (Consent Management Platform)");
        ((ListView)this.findViewById(R.id.listView)).setAdapter((ListAdapter)this.b);
    }

    private static final class a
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

