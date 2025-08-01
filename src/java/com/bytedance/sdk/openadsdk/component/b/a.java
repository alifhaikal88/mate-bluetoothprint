/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.b
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b
 *  com.bytedance.sdk.openadsdk.common.b
 *  com.bytedance.sdk.openadsdk.core.g
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.p
 *  com.bytedance.sdk.openadsdk.core.p$a
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.component.b;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.model.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class a {
    private static volatile a a;
    private final p b = o.c();

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a() {
        if (a != null) return a;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (a != null) return a;
            a = new a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    public void a(final Context context, final AdSlot adSlot, final com.bytedance.sdk.openadsdk.common.b b2) {
        final ab ab2 = ab.a();
        p p2 = this.b;
        s s2 = new s();
        p.a a2 = new p.a(){

            private PAGNativeAd a(Context context2, q q2, AdSlot adSlot2) {
                if (q2.u() != 2) {
                    return new com.bytedance.sdk.openadsdk.apiImpl.feed.b(context2, q2, 5, adSlot2);
                }
                if (q2.K() != null) {
                    return new com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a(context2, q2, adSlot2);
                }
                return new com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b(context2, q2, adSlot2);
            }

            public void a(int n2, String string) {
                b2.onError(n2, string);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public void a(com.bytedance.sdk.openadsdk.core.model.a a2, b b22) {
                if (a2.c() != null && !a2.c().isEmpty()) {
                    int n2;
                    List<q> list = a2.c();
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator iterator = list.iterator();
                    do {
                        boolean bl = iterator.hasNext();
                        n2 = 1;
                        if (!bl) break;
                        q q2 = (q)iterator.next();
                        if (q.c(q2) || q2 != null && q2.am()) {
                            PAGNativeAd pAGNativeAd = this.a(context, q2, adSlot);
                            if (b2 instanceof PAGNativeAdLoadListener) {
                                arrayList.add((Object)pAGNativeAd);
                            }
                        }
                        if (!q.c(q2) || q2.K() == null || q2.K().k() == null) continue;
                        int n3 = q2.aZ();
                        if (!o.d().e(String.valueOf((int)n3)) || !o.d().X()) continue;
                        if (q2.K() != null) {
                            q2.K().f(n2);
                        }
                        if (q2.aN() != null) {
                            q2.aN().f(n2);
                        }
                        com.bytedance.sdk.openadsdk.core.video.a.b b3 = q.a(CacheDirFactory.getICacheDir((int)q2.aK()).c(), q2);
                        b3.a("material_meta", q2);
                        b3.a("ad_slot", adSlot);
                        com.bytedance.sdk.openadsdk.core.video.d.a.a(b3, null);
                    } while (true);
                    if (!(b2 instanceof PAGNativeAdLoadListener) || arrayList.isEmpty()) {
                        n2 = 0;
                    }
                    if (n2 != 0) {
                        AdSlot adSlot2 = adSlot;
                        if (adSlot2 != null) {
                            if (!TextUtils.isEmpty((CharSequence)adSlot2.getBidAdm())) {
                                long l2 = ab2.c();
                                c.c((q)list.get(0), "embeded_ad", l2);
                            } else {
                                c.b((q)list.get(0), ac.c(adSlot.getDurationSlotType()), ab2);
                            }
                        } else {
                            c.b((q)list.get(0), ac.c(5), ab2);
                        }
                        com.bytedance.sdk.openadsdk.common.b b4 = b2;
                        if (b4 instanceof PAGNativeAdLoadListener) {
                            ((PAGNativeAdLoadListener)b4).onAdLoaded(arrayList.get(0));
                        }
                        if (b22.e() == null || b22.e().isEmpty()) return;
                        b.a(b22);
                        return;
                    }
                    b2.onError(-4, g.a((int)-4));
                    b22.a(-4);
                    b.a(b22);
                    return;
                }
                b2.onError(-3, g.a((int)-3));
                b22.a(-3);
                b.a(b22);
            }
        };
        p2.a(adSlot, s2, 5, a2);
    }

}

