/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.Frame
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$NativeAdListener
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.mbnative.c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class a
implements NativeListener.NativeAdListener {
    private static final String a = "a";
    private NativeListener.NativeAdListener b;
    private boolean c = false;
    private String d;
    private Context e;
    private boolean f;

    public a() {
    }

    public a(NativeListener.NativeAdListener nativeAdListener) {
        this.b = nativeAdListener;
    }

    public final void a(CampaignEx campaignEx, String string) {
        this.c = false;
        NativeListener.NativeAdListener nativeAdListener = this.b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(string);
            if (this.e == null) {
                this.e = b.d().g();
            }
            if (!TextUtils.isEmpty((CharSequence)this.d)) {
                com.mbridge.msdk.mbnative.d.a.a(this.e, string, this.d, this.f, campaignEx);
            }
        }
    }

    public final void a(String string) {
        this.d = string;
    }

    public final void a(boolean bl) {
        this.f = bl;
    }

    public final boolean a() {
        return this.f;
    }

    public final boolean b() {
        return this.c;
    }

    public final void c() {
        this.c = true;
    }

    public void onAdClick(Campaign campaign) {
        NativeListener.NativeAdListener nativeAdListener = this.b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick(campaign);
        }
    }

    public void onAdFramesLoaded(List<Frame> list) {
        NativeListener.NativeAdListener nativeAdListener = this.b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFramesLoaded(list);
        }
    }

    public void onAdLoadError(String string) {
        this.c = false;
        NativeListener.NativeAdListener nativeAdListener = this.b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(string);
            if (this.e == null) {
                this.e = b.d().g();
            }
            if (!TextUtils.isEmpty((CharSequence)this.d)) {
                com.mbridge.msdk.mbnative.d.a.a(this.e, string, this.d, this.f, null);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void onAdLoaded(List<Campaign> list, int n2) {
        this.c = false;
        List<Campaign> list2 = list;
        // MONITORENTER : list2
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
        // MONITOREXIT : list2
        try {
            if (this.b == null) return;
            if (copyOnWriteArrayList.size() > 0) {
                this.b.onAdLoaded((List)copyOnWriteArrayList, n2);
                return;
            }
            this.b.onAdLoaded(list, n2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void onLoggingImpression(int n2) {
        NativeListener.NativeAdListener nativeAdListener = this.b;
        if (nativeAdListener != null) {
            nativeAdListener.onLoggingImpression(n2);
        }
    }
}

