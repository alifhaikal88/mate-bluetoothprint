/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.activity.TTDelegateActivity
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.a
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.d
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.f
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.g
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a$a
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.bytedance.sdk.openadsdk.utils.r
 *  com.bytedance.sdk.openadsdk.utils.w
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.feed.a;
import com.bytedance.sdk.openadsdk.apiImpl.feed.d;
import com.bytedance.sdk.openadsdk.apiImpl.feed.f;
import com.bytedance.sdk.openadsdk.apiImpl.feed.g;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.n.a.e;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class h
extends PAGNativeAd {
    protected n a;
    protected final q b;
    protected final Context c;
    protected a d;
    protected int e;
    protected int f;
    protected String g;
    private boolean h;
    private boolean i;

    public h(Context context, q q2, int n2, boolean bl) {
        String string2;
        if (q2 == null) {
            l.d((String)"materialMeta can't been null");
        }
        this.b = q2;
        this.c = context;
        this.e = n2;
        this.f = q2.aZ();
        this.g = string2 = ac.c((int)n2);
        if (bl) {
            n n3;
            this.d = new a(context, q2, string2);
            this.a = n3 = new n(context, this, q2, this.a(n2), this.d);
        }
    }

    private String a(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                return "embeded_ad";
            }
            return "interaction";
        }
        return "banner_ad";
    }

    private List<View> a(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        int n2 = 0;
        if (list != null && !list.isEmpty()) {
            int n3 = list.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                linkedList.add(list.get(i2));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int n4 = list2.size();
            while (n2 < n4) {
                linkedList.add(list2.get(n2));
                ++n2;
            }
        }
        return linkedList;
    }

    public void a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, final f f2) {
        if (viewGroup == null) {
            l.d((String)"container can't been null");
            return;
        }
        if (list2 == null) {
            l.d((String)"clickView can't been null");
            return;
        }
        if (list2.size() <= 0) {
            l.d((String)"clickViews size must been more than 1");
            return;
        }
        if (this.h()) {
            list3 = this.a(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && f2 != null && f2.b()) {
            view.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    final String string2 = r.a();
                    TTDelegateActivity.a((q)h.this.b, (String)string2, (a.a)new a.a(){

                        public void a() {
                            f2.a();
                            com.bytedance.sdk.openadsdk.core.h.b().d(string2);
                            PAGMediaView pAGMediaView = h.this.i().a();
                            if (pAGMediaView != null) {
                                pAGMediaView.close();
                            }
                        }
                    });
                }

            });
        }
        this.a.a(viewGroup, list, list2, list4, view, f2);
        e.a((View)viewGroup, (q)this.b, (int)-1);
    }

    protected void a(String string2) {
        this.g = string2;
    }

    public Map<String, Object> getMediaExtraInfo() {
        q q2 = this.b;
        if (q2 != null) {
            return q2.ai();
        }
        return null;
    }

    public PAGNativeAdData getNativeAdData() {
        return new d(this.i());
    }

    protected boolean h() {
        q q2 = this.b;
        if (q2 == null) {
            return false;
        }
        if (q2.M() == 5) {
            return false;
        }
        int n2 = o.d().c(this.f);
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    public a i() {
        return this.d;
    }

    public void loss(Double d2, String string2, String string3) {
        if (!this.i) {
            w.a((q)this.b, (Double)d2, (String)string2, (String)string3);
            this.i = true;
        }
    }

    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        this.registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener)pAGNativeAdInteractionCallback);
    }

    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null) {
            l.d((String)"container can't been null");
            return;
        }
        if (list == null) {
            l.d((String)"clickView can't been null");
            return;
        }
        if (list.size() <= 0) {
            l.d((String)"clickViews size must been more than 1");
            return;
        }
        this.a(viewGroup, null, list, list2, view, (f)new g(pAGNativeAdInteractionListener));
    }

    public void showPrivacyActivity() {
    }

    public void win(Double d2) {
        if (!this.h) {
            w.a((q)this.b, (Double)d2);
            this.h = true;
        }
    }

}

