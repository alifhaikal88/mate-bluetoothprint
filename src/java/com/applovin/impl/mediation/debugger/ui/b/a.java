/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.database.DataSetObserver
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.Menu
 *  android.view.MenuInflater
 *  android.view.MenuItem
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  com.applovin.impl.mediation.debugger.b.a.a
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.mediation.debugger.ui.b.a.a
 *  com.applovin.impl.mediation.debugger.ui.b.b
 *  com.applovin.impl.mediation.debugger.ui.b.b$a
 *  com.applovin.impl.mediation.debugger.ui.b.b$c
 *  com.applovin.impl.mediation.debugger.ui.b.b$d
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.b$a
 *  com.applovin.impl.sdk.utils.u
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxDebuggerDetailActivity
 *  com.applovin.mediation.MaxDebuggerTcfInfoListActivity
 *  com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity
 *  com.applovin.mediation.MaxDebuggerTestModeNetworkActivity
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.applovin.sdk.R$menu
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.b;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.mediation.debugger.ui.b.b;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.b;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.utils.w;
import com.applovin.mediation.MaxDebuggerAdUnitsListActivity;
import com.applovin.mediation.MaxDebuggerDetailActivity;
import com.applovin.mediation.MaxDebuggerTcfInfoListActivity;
import com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity;
import com.applovin.mediation.MaxDebuggerTestModeNetworkActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.List;

public class a
extends com.applovin.impl.mediation.debugger.ui.a {
    private b a;
    private DataSetObserver b;
    private FrameLayout c;
    private ListView d;
    private com.applovin.impl.adview.a e;

    private void a() {
        String string2 = this.a.l();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", string2);
        intent.putExtra("android.intent.extra.TITLE", "Mediation Debugger logs");
        intent.putExtra("android.intent.extra.SUBJECT", "MAX Mediation Debugger logs");
        a.safedk_a_startActivity_72089c07c055777128c1d83905283aa6(this, Intent.createChooser((Intent)intent, null));
    }

    private void a(final Context context) {
        if (StringUtils.isValidString(this.a.h()) && !this.a.b()) {
            this.a.a(true);
            this.runOnUiThread(new Runnable(){

                public void run() {
                    w.a((String)a.this.a.g(), (String)a.this.a.h(), (Context)context);
                }
            });
        }
    }

    private void b() {
        com.applovin.impl.adview.a a2;
        this.c();
        this.e = a2 = new com.applovin.impl.adview.a((Context)this, 50, 16842874);
        a2.setColor(-3355444);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.c.addView((View)this.e, (ViewGroup.LayoutParams)layoutParams);
        this.c.bringChildToFront((View)this.e);
        this.e.a();
    }

    private void c() {
        com.applovin.impl.adview.a a2 = this.e;
        if (a2 != null) {
            a2.b();
            this.c.removeView((View)this.e);
            this.e = null;
        }
    }

    public static void safedk_a_startActivity_72089c07c055777128c1d83905283aa6(a a2, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lcom/applovin/impl/mediation/debugger/ui/b/a;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        a2.startActivity(intent);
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
            return b2.c();
        }
        return null;
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/b/a;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_a_onCreate_4bf979a0543182e89bb3b1127eee1f16(bundle);
    }

    public boolean onCreateOptionsMenu(Menu menu2) {
        this.getMenuInflater().inflate(R.menu.mediation_debugger_activity_menu, menu2);
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        b b2 = this.a;
        if (b2 != null) {
            b2.unregisterDataSetObserver(this.b);
            this.a.a(null);
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_share == menuItem.getItemId()) {
            this.a();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    protected void onStart() {
        super.onStart();
        b b2 = this.a;
        if (b2 != null && !b2.a()) {
            this.b();
        }
    }

    protected void safedk_a_onCreate_4bf979a0543182e89bb3b1127eee1f16(Bundle bundle) {
        ListView listView;
        super.onCreate(bundle);
        this.setTitle((CharSequence)"MAX Mediation Debugger");
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.c = (FrameLayout)this.findViewById(16908290);
        this.d = listView = (ListView)this.findViewById(R.id.listView);
        listView.setAdapter((ListAdapter)this.a);
    }

    public void setListAdapter(b b2, final com.applovin.impl.sdk.a a2) {
        DataSetObserver dataSetObserver;
        b b3 = this.a;
        if (b3 != null && (dataSetObserver = this.b) != null) {
            b3.unregisterDataSetObserver(dataSetObserver);
        }
        this.a = b2;
        this.b = new DataSetObserver(){

            public void onChanged() {
                a.this.c();
                a a2 = a.this;
                a2.a((Context)a2);
            }
        };
        this.a((Context)this);
        this.a.registerDataSetObserver(this.b);
        this.a.a(new d.a(){

            @Override
            public void onClick(com.applovin.impl.mediation.debugger.ui.d.a a22, final c c2) {
                int n2 = a22.a();
                if (n2 == b.d.a.ordinal()) {
                    w.a((String)c2.l(), (String)c2.m(), (Context)a.this);
                    return;
                }
                if (n2 == b.d.b.ordinal()) {
                    o o2 = a.this.a.c();
                    if (o2.aa().b()) {
                        if (a22.b() == b.c.e.ordinal()) {
                            if (o2.aa().d() != null) {
                                u.a((Uri)o2.aa().d(), (Context)o.au(), (o)o2);
                                return;
                            }
                            w.a((String)"Missing Privacy Policy URL", (String)"You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL", (Context)a.this);
                            return;
                        }
                        if (a22.b() == b.c.f.ordinal()) {
                            if (o2.aa().e() != null) {
                                u.a((Uri)o2.aa().e(), (Context)o.au(), (o)o2);
                            }
                            return;
                        }
                    }
                    w.a((String)c2.l(), (String)c2.m(), (Context)a.this);
                    return;
                }
                if (n2 == b.d.c.ordinal()) {
                    if (StringUtils.isValidString(a.this.a.c().ab().a())) {
                        com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerTcfInfoListActivity.class, (com.applovin.impl.sdk.a)a2, (b.a)new b.a<MaxDebuggerTcfInfoListActivity>(){

                            public void a(MaxDebuggerTcfInfoListActivity maxDebuggerTcfInfoListActivity) {
                                maxDebuggerTcfInfoListActivity.initialize(a.this.a.c());
                            }

                            public /* synthetic */ void onActivityCreated(Activity activity) {
                                this.a((MaxDebuggerTcfInfoListActivity)activity);
                            }
                        });
                        return;
                    }
                    w.a((String)"", (String)c2.m(), (Context)a.this);
                    return;
                }
                if (n2 == b.d.d.ordinal()) {
                    if (a22.b() == b.a.a.ordinal()) {
                        if (a.this.a.d().size() > 0) {
                            com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerAdUnitsListActivity.class, (com.applovin.impl.sdk.a)a2, (b.a)new b.a<MaxDebuggerAdUnitsListActivity>(){

                                public void a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                                    maxDebuggerAdUnitsListActivity.initialize((List<com.applovin.impl.mediation.debugger.b.a.a>)a.this.a.d(), false, a.this.a.c());
                                }

                                public /* synthetic */ void onActivityCreated(Activity activity) {
                                    this.a((MaxDebuggerAdUnitsListActivity)activity);
                                }
                            });
                            return;
                        }
                        w.a((String)"No live ad units", (String)"Please setup or enable your MAX ad units on https://applovin.com.", (Context)a.this);
                        return;
                    }
                    if (a22.b() == b.a.b.ordinal()) {
                        if (a.this.a.i().size() <= 0 && a.this.a.j().size() <= 0) {
                            w.a((String)"Complete Integrations", (String)"Please complete integrations in order to access this.", (Context)a.this);
                            return;
                        }
                        if (a.this.a.c().as().a()) {
                            w.a((String)"Restart Required", (String)c2.m(), (Context)a.this);
                            return;
                        }
                        com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerTestLiveNetworkActivity.class, (com.applovin.impl.sdk.a)a2, (b.a)new b.a<MaxDebuggerTestLiveNetworkActivity>(){

                            public void a(MaxDebuggerTestLiveNetworkActivity maxDebuggerTestLiveNetworkActivity) {
                                maxDebuggerTestLiveNetworkActivity.initialize(a.this.a.i(), a.this.a.j(), a.this.a.c());
                            }

                            public /* synthetic */ void onActivityCreated(Activity activity) {
                                this.a((MaxDebuggerTestLiveNetworkActivity)activity);
                            }
                        });
                        return;
                    }
                    if (a22.b() == b.a.c.ordinal()) {
                        if (!a.this.a.c().as().a()) {
                            a.this.getSdk().as().d();
                            w.a((String)"Restart Required", (String)c2.m(), (Context)a.this);
                            return;
                        }
                        if (a.this.a.k().size() > 0) {
                            com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerTestModeNetworkActivity.class, (com.applovin.impl.sdk.a)a2, (b.a)new b.a<MaxDebuggerTestModeNetworkActivity>(){

                                public void a(MaxDebuggerTestModeNetworkActivity maxDebuggerTestModeNetworkActivity) {
                                    maxDebuggerTestModeNetworkActivity.initialize(a.this.a.k(), a.this.a.c());
                                }

                                public /* synthetic */ void onActivityCreated(Activity activity) {
                                    this.a((MaxDebuggerTestModeNetworkActivity)activity);
                                }
                            });
                            return;
                        }
                        w.a((String)"Complete Integrations", (String)"Please complete integrations in order to access this.", (Context)a.this);
                        return;
                    }
                    if (a22.b() == b.a.d.ordinal()) {
                        com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerAdUnitsListActivity.class, (com.applovin.impl.sdk.a)a2, (b.a)new b.a<MaxDebuggerAdUnitsListActivity>(){

                            public void a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                                maxDebuggerAdUnitsListActivity.initialize((List<com.applovin.impl.mediation.debugger.b.a.a>)a.this.a.f(), true, a.this.a.c());
                            }

                            public /* synthetic */ void onActivityCreated(Activity activity) {
                                this.a((MaxDebuggerAdUnitsListActivity)activity);
                            }
                        });
                        return;
                    }
                } else if ((n2 == b.d.e.ordinal() || n2 == b.d.f.ordinal()) && c2 instanceof com.applovin.impl.mediation.debugger.ui.b.a.a) {
                    com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxDebuggerDetailActivity.class, (com.applovin.impl.sdk.a)a2, (b.a)new b.a<MaxDebuggerDetailActivity>(){

                        public void a(MaxDebuggerDetailActivity maxDebuggerDetailActivity) {
                            maxDebuggerDetailActivity.initialize(((com.applovin.impl.mediation.debugger.ui.b.a.a)c2).f());
                        }

                        public /* synthetic */ void onActivityCreated(Activity activity) {
                            this.a((MaxDebuggerDetailActivity)activity);
                        }
                    });
                }
            }

        });
    }

}

