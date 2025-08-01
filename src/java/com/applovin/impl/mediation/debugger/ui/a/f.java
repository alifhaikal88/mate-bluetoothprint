/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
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
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.mediation.debugger.ui.a;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class f
extends a {
    private String a;
    private o b;
    private d c;

    private List<c> a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            String string2 = ((String)iterator.next()).replace((CharSequence)"1:", (CharSequence)"+").replace((CharSequence)"0:", (CharSequence)"-");
            arrayList.add((Object)c.a(c.b.d).a(string2).a());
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
        return this.b;
    }

    public void initialize(String string2, List<String> list, o o2) {
        d d2;
        this.a = string2;
        this.b = o2;
        this.c = d2 = new d((Context)this, this.a(list)){
            final /* synthetic */ List a;
            {
                this.a = list;
                super(context);
            }

            @Override
            protected int a(int n2) {
                return this.a.size();
            }

            @Override
            protected c b(int n2) {
                return new e("KEYWORDS");
            }

            @Override
            protected List<c> c(int n2) {
                return this.a;
            }

            @Override
            protected int e() {
                return 1;
            }
        };
        d2.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/a/f;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_f_onCreate_125a9a6b4a95605a8521348084376573(bundle);
    }

    protected void safedk_f_onCreate_125a9a6b4a95605a8521348084376573(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.setTitle((CharSequence)this.a);
        ListView listView = (ListView)this.findViewById(R.id.listView);
        listView.setAdapter((ListAdapter)this.c);
        listView.setDividerHeight(0);
    }

}

