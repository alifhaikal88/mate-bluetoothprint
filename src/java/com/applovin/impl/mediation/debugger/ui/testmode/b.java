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
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.mediation.debugger.ui.b.a.a
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$drawable
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.testmode;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.mediation.debugger.ui.a;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.mediation.debugger.ui.testmode.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

public class b
extends a {
    private o a;
    private List<com.applovin.impl.mediation.debugger.b.c.b> b;
    private d c;
    private List<com.applovin.impl.mediation.debugger.ui.d.c> d;
    private ListView e;

    public b() {
        this.communicatorTopics.add((Object)"network_sdk_version_updated");
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> a(List<com.applovin.impl.mediation.debugger.b.c.b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (final com.applovin.impl.mediation.debugger.b.c.b b2 : list) {
            arrayList.add((Object)new com.applovin.impl.mediation.debugger.ui.b.a.a(b2, (Context)this){

                public int a() {
                    if (b.this.a.as().c() != null && b.this.a.as().c().equals((Object)b2.h())) {
                        return R.drawable.applovin_ic_check_mark_borderless;
                    }
                    return 0;
                }

                public int b() {
                    if (b.this.a.as().c() != null && b.this.a.as().c().equals((Object)b2.h())) {
                        return -16776961;
                    }
                    return super.b();
                }

                public SpannedString k() {
                    int n2 = this.c() ? -16777216 : -7829368;
                    return StringUtils.createSpannedString(b2.i(), n2, 18, 1);
                }
            });
        }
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

    public void initialize(final List<com.applovin.impl.mediation.debugger.b.c.b> list, final o o2) {
        d d2;
        this.a = o2;
        this.b = list;
        this.d = this.a(list);
        this.c = d2 = new d((Context)this){

            @Override
            protected int a(int n2) {
                return list.size();
            }

            @Override
            protected com.applovin.impl.mediation.debugger.ui.d.c b(int n2) {
                return new e("TEST MODE NETWORKS");
            }

            @Override
            protected List<com.applovin.impl.mediation.debugger.ui.d.c> c(int n2) {
                return b.this.d;
            }

            @Override
            protected int e() {
                return 1;
            }

            @Override
            protected com.applovin.impl.mediation.debugger.ui.d.c n() {
                return new c.a(c.b.b).a("Select a network to load test ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
            }
        };
        d2.a(new d.a(){

            @Override
            public void onClick(com.applovin.impl.mediation.debugger.ui.d.a a2, com.applovin.impl.mediation.debugger.ui.d.c c2) {
                String string2 = ((com.applovin.impl.mediation.debugger.b.c.b)list.get(a2.b())).h();
                String string3 = o2.as().c();
                if (StringUtils.isValidString(string2) && StringUtils.isValidString(string3) && string2.equals((Object)string3)) {
                    o2.as().a(null);
                } else {
                    o2.as().a(string2);
                }
                b.this.c.notifyDataSetChanged();
            }
        });
        this.c.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/testmode/b;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_b_onCreate_7ba449dfefd20388755e2f7efe2fa97c(bundle);
    }

    @Override
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.d = this.a(this.b);
        this.c.notifyDataSetChanged();
    }

    protected void safedk_b_onCreate_7ba449dfefd20388755e2f7efe2fa97c(Bundle bundle) {
        ListView listView;
        super.onCreate(bundle);
        this.setTitle((CharSequence)"Select Test Mode Network");
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.e = listView = (ListView)this.findViewById(R.id.listView);
        listView.setAdapter((ListAdapter)this.c);
    }

}

