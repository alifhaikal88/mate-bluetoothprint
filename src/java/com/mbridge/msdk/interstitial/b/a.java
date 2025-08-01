/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.controller.b
 *  com.mbridge.msdk.foundation.db.f
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.mbridge.msdk.interstitial.b;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class a {
    private static final String a = "com.mbridge.msdk.interstitial.b.a";
    private static a c;
    private f b;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private a() {
        Context context = b.d().g();
        if (context == null) return;
        try {
            this.b = f.a((g)h.a((Context)context));
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static a a() {
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (c == null) {
                c = new a();
            }
            a a2 = c;
            // ** MonitorExit[var2] (shouldn't be in output)
            return a2;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final List<CampaignEx> a(String string2, int n2) {
        ArrayList arrayList;
        void var4_10;
        block5 : {
            arrayList = null;
            boolean bl = TextUtils.isEmpty((CharSequence)string2);
            arrayList = null;
            if (bl) return arrayList;
            List list = this.b.a(string2, n2, 0, 1);
            arrayList = null;
            if (list == null) return arrayList;
            ArrayList arrayList2 = new ArrayList();
            try {
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    arrayList2.add((Object)((CampaignEx)iterator.next()));
                }
                return arrayList2;
            }
            catch (Exception exception) {
                arrayList = arrayList2;
            }
            break block5;
            catch (Exception exception) {
                // empty catch block
            }
        }
        var4_10.printStackTrace();
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(long l2, String string2) {
        a a2 = this;
        synchronized (a2) {
            try {
                try {
                    if (this.b != null && l2 != 0L && !TextUtils.isEmpty((CharSequence)string2)) {
                        this.b.b(l2, string2);
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    aa.d((String)a, (String)exception.getMessage());
                }
                return;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    public final void a(CampaignEx campaignEx, String string2) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    this.b.a(campaignEx.getId(), string2);
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public final void a(List<CampaignEx> list, String string2) {
        if (list != null && list.size() > 0 && !TextUtils.isEmpty((CharSequence)string2)) {
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                this.a((CampaignEx)iterator.next(), string2);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(CampaignEx campaignEx, String string2) {
        if (this.b == null || campaignEx == null) return;
        try {
            if (TextUtils.isEmpty((CharSequence)string2)) return;
            this.b.a(campaignEx, string2, 0);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

