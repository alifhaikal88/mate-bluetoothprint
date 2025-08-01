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
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.mediation.debugger.b.c.b$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.b$a
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.c;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.mediation.debugger.b.c.b;
import com.applovin.impl.mediation.debugger.ui.c.b;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.b;
import com.applovin.impl.sdk.utils.w;
import com.applovin.mediation.MaxDebuggerMultiAdActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.List;

public class a
extends com.applovin.impl.mediation.debugger.ui.a {
    private b a;
    private ListView b;

    public a() {
        this.communicatorTopics.add((Object)"adapter_initialization_status");
        this.communicatorTopics.add((Object)"network_sdk_version_updated");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected o getSdk() {
        b b2 = this.a;
        if (b2 != null) {
            return b2.a().y();
        }
        return null;
    }

    public void initialize(final com.applovin.impl.mediation.debugger.b.c.b b2) {
        b b3;
        this.setTitle((CharSequence)b2.i());
        this.a = b3 = new b(b2, (Context)this);
        b3.a(new d.a(){

            @Override
            public void onClick(com.applovin.impl.mediation.debugger.ui.d.a a2, c c2) {
                if (a2.a() == b.a.e.ordinal()) {
                    o o2 = b2.y();
                    b.b b22 = b2.c();
                    if (a.this.a.a(a2)) {
                        if (b.b.e == b22) {
                            com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerMultiAdActivity.class, (com.applovin.impl.sdk.a)o2.E(), (b.a)new b.a<MaxDebuggerMultiAdActivity>(){

                                public void a(MaxDebuggerMultiAdActivity maxDebuggerMultiAdActivity) {
                                    maxDebuggerMultiAdActivity.initialize(b2);
                                }

                                public /* synthetic */ void onActivityCreated(Activity activity) {
                                    this.a((MaxDebuggerMultiAdActivity)activity);
                                }
                            });
                            return;
                        }
                        if (b.b.d == b22) {
                            o2.as().d();
                            w.a(c2.l(), c2.m(), (Context)a.this);
                            return;
                        }
                        w.a(c2.l(), c2.m(), (Context)a.this);
                        return;
                    }
                    w.a(c2.l(), c2.m(), (Context)a.this);
                    return;
                }
                w.a(c2.l(), c2.m(), (Context)a.this);
            }

        });
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/c/a;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_a_onCreate_1af33748847e6410258a3a1bdca61605(bundle);
    }

    @Override
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        String string2 = appLovinCommunicatorMessage.getMessageData().getString("adapter_class", "");
        if (this.a.a().m().equals((Object)string2)) {
            this.a.b();
            this.a.m();
        }
    }

    protected void safedk_a_onCreate_1af33748847e6410258a3a1bdca61605(Bundle bundle) {
        ListView listView;
        super.onCreate(bundle);
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.b = listView = (ListView)this.findViewById(R.id.listView);
        listView.setAdapter((ListAdapter)this.a);
    }

}

