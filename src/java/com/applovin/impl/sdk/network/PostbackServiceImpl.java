/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.j;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.l;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinPostbackService;
import java.util.List;
import java.util.Map;

public class PostbackServiceImpl
implements AppLovinPostbackService {
    private final o a;

    public PostbackServiceImpl(o o2) {
        this.a = o2;
    }

    private boolean a(l l2) {
        Map<String, String> map = l2.c();
        if (map == null) {
            return false;
        }
        Object object = map.get((Object)"event");
        if ("postinstall".equals(object)) {
            object = map.get((Object)"sub_event");
        }
        return EventServiceImpl.ALLOW_PRE_INIT_EVENT_TYPES.contains(object);
    }

    @Override
    public void dispatchPostbackAsync(String string2, AppLovinPostbackListener appLovinPostbackListener) {
        this.dispatchPostbackRequest(l.b(this.a).d(string2).g(false).b(), appLovinPostbackListener);
    }

    public void dispatchPostbackRequest(l l2, r.b b2, AppLovinPostbackListener appLovinPostbackListener) {
        j j2 = new j(l2, b2, this.a, appLovinPostbackListener);
        j2.a(this.a(l2));
        this.a.G().a((d)j2, b2);
    }

    public void dispatchPostbackRequest(l l2, AppLovinPostbackListener appLovinPostbackListener) {
        this.dispatchPostbackRequest(l2, r.b.e, appLovinPostbackListener);
    }

    public String toString() {
        return "PostbackService{}";
    }
}

