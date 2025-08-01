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
 *  com.applovin.impl.mediation.debugger.b.a.a
 *  com.applovin.impl.mediation.debugger.b.a.b
 *  com.applovin.impl.mediation.debugger.b.a.e
 *  com.applovin.impl.mediation.debugger.ui.a.d$
 *  com.applovin.impl.mediation.debugger.ui.a.d$$ExternalSyntheticLambda0
 *  com.applovin.impl.mediation.debugger.ui.a.d$$ExternalSyntheticLambda1
 *  com.applovin.impl.mediation.debugger.ui.a.d$$ExternalSyntheticLambda2
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.b$a
 *  com.applovin.mediation.MaxDebuggerAdUnitDetailActivity
 *  com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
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
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.mediation.debugger.b.a.b;
import com.applovin.impl.mediation.debugger.ui.a;
import com.applovin.impl.mediation.debugger.ui.a.d$;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.b;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class d
extends a {
    private o a;
    private com.applovin.impl.mediation.debugger.ui.d.d b;
    private List<c> c;
    private boolean d;
    private ListView e;

    public static /* synthetic */ void $r8$lambda$1mx8FeBEsjE3nm07MZl6swAvuNM(com.applovin.impl.mediation.debugger.b.a.a a2, o o2, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(a2, null, null, o2);
    }

    public static /* synthetic */ void $r8$lambda$7qUTfHw4rxAOYF1G5dis5KhZceU(d d2, List list, o o2, com.applovin.impl.mediation.debugger.ui.d.a a2, c c2) {
        d2.a(list, o2, a2, c2);
    }

    public static /* synthetic */ void $r8$lambda$QElZuiYh--3KIW7o92xIGJ3CNPI(com.applovin.impl.mediation.debugger.b.a.a a2, o o2, MaxDebuggerAdUnitWaterfallsListActivity maxDebuggerAdUnitWaterfallsListActivity) {
        maxDebuggerAdUnitWaterfallsListActivity.initialize(a2, o2);
    }

    private List<c> a(List<com.applovin.impl.mediation.debugger.b.a.a> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (com.applovin.impl.mediation.debugger.b.a.a a2 : list) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)StringUtils.createListItemDetailSubSpannedString("ID\t\t\t\t\t\t", -7829368));
            spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSpannedString(a2.a(), -16777216));
            spannableStringBuilder.append((CharSequence)new SpannedString((CharSequence)"\n"));
            spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSubSpannedString("FORMAT  ", -7829368));
            spannableStringBuilder.append((CharSequence)StringUtils.createListItemDetailSpannedString(a2.c(), -16777216));
            arrayList.add((Object)c.a(c.b.d).a(StringUtils.createSpannedString(a2.b(), -16777216, 18, 1)).b(new SpannedString((CharSequence)spannableStringBuilder)).a((Context)this).a(true).a());
        }
        return arrayList;
    }

    private /* synthetic */ void a(List list, o o2, com.applovin.impl.mediation.debugger.ui.d.a a2, c c2) {
        com.applovin.impl.mediation.debugger.b.a.a a3 = (com.applovin.impl.mediation.debugger.b.a.a)list.get(a2.b());
        if (a3.f().size() == 1) {
            com.applovin.impl.sdk.utils.b.a((Context)this, MaxDebuggerAdUnitDetailActivity.class, (com.applovin.impl.sdk.a)o2.E(), (b.a)new $ExternalSyntheticLambda1(a3, o2));
            return;
        }
        com.applovin.impl.sdk.utils.b.a((Context)this, MaxDebuggerAdUnitWaterfallsListActivity.class, (com.applovin.impl.sdk.a)o2.E(), (b.a)new $ExternalSyntheticLambda2(a3, o2));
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

    public void initialize(final List<com.applovin.impl.mediation.debugger.b.a.a> list, boolean bl, o o2) {
        com.applovin.impl.mediation.debugger.ui.d.d d2;
        this.d = bl;
        this.a = o2;
        this.c = this.a(list);
        this.b = d2 = new com.applovin.impl.mediation.debugger.ui.d.d((Context)this){

            @Override
            protected int a(int n2) {
                return list.size();
            }

            @Override
            protected c b(int n2) {
                return new e("");
            }

            @Override
            protected List<c> c(int n2) {
                return d.this.c;
            }

            @Override
            protected int e() {
                return 1;
            }
        };
        d2.a(new $ExternalSyntheticLambda0(this, list, o2));
        this.b.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/a/d;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_d_onCreate_bf3815ea9e0f6a003652fe3dc134b1b7(bundle);
    }

    protected void safedk_d_onCreate_bf3815ea9e0f6a003652fe3dc134b1b7(Bundle bundle) {
        ListView listView;
        super.onCreate(bundle);
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = this.d ? "Selective Init " : "";
        stringBuilder.append(string2);
        stringBuilder.append("Ad Units");
        this.setTitle((CharSequence)stringBuilder.toString());
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.e = listView = (ListView)this.findViewById(R.id.listView);
        listView.setAdapter((ListAdapter)this.b);
    }

}

