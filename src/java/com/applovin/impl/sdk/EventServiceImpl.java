/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.network.j$a
 *  com.applovin.impl.sdk.network.k
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.utils.r$a
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinEventService
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinEventService;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class EventServiceImpl
implements AppLovinEventService {
    public static final List<String> ALLOW_PRE_INIT_EVENT_TYPES = Arrays.asList((Object[])new String[]{"landing", "paused", "resumed", "cf_start", "tos_ok", "gdpr_ok"});
    private final o a;
    private final Map<String, Object> b;
    private final AtomicBoolean c = new AtomicBoolean();

    public EventServiceImpl(o o2) {
        this.a = o2;
        if (((Boolean)o2.a(b.bt)).booleanValue()) {
            this.b = JsonUtils.toStringObjectMap((String)((String)o2.b(com.applovin.impl.sdk.c.d.H, (Object)"{}")));
            return;
        }
        this.b = new HashMap();
        o2.a(com.applovin.impl.sdk.c.d.H, (Object)"{}");
    }

    private String a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)this.a.a(b.bl));
        stringBuilder.append("4.0/pix");
        return stringBuilder.toString();
    }

    private Map<String, String> a(t t2, Map<String, String> map) {
        Map map2 = CollectionUtils.map(map);
        boolean bl = this.a.b(b.br).contains((Object)t2.a());
        String string = bl ? t2.a() : "postinstall";
        map2.put((Object)"AppLovin-Event", (Object)string);
        if (!bl) {
            map2.put((Object)"AppLovin-Sub-Event", (Object)t2.a());
        }
        return map2;
    }

    private Map<String, String> a(t t2, boolean bl) {
        boolean bl2 = this.a.b(b.br).contains((Object)t2.a());
        Map<String, Object> map = this.a.M() != null ? this.a.M().a(null, bl, false) : this.a.K().a(null, bl, false);
        String string = bl2 ? t2.a() : "postinstall";
        map.put((Object)"event", (Object)string);
        map.put((Object)"event_id", (Object)t2.d());
        map.put((Object)"ts", (Object)Long.toString((long)t2.c()));
        if (!bl2) {
            map.put((Object)"sub_event", (Object)t2.a());
        }
        return w.a(map);
    }

    private String b() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)this.a.a(b.bm));
        stringBuilder.append("4.0/pix");
        return stringBuilder.toString();
    }

    private void c() {
        if (((Boolean)this.a.a(b.bt)).booleanValue()) {
            String string = CollectionUtils.toJsonString(this.b, (String)"{}");
            this.a.a(com.applovin.impl.sdk.c.d.H, (Object)string);
        }
    }

    public Map<String, Object> getSuperProperties() {
        return CollectionUtils.map(this.b);
    }

    public void maybeTrackAppOpenEvent() {
        if (this.c.compareAndSet(false, true)) {
            this.a.x().trackEvent("landing");
        }
    }

    public void setSuperProperty(Object object, String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            y.j("AppLovinEventService", "Super property key cannot be null or empty");
            return;
        }
        if (object == null) {
            this.b.remove((Object)string);
            this.c();
            return;
        }
        List list = this.a.b(b.bs);
        if (!w.a((Object)object, (List)list, (o)this.a)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to set super property '");
            stringBuilder.append(object);
            stringBuilder.append("' for key '");
            stringBuilder.append(string);
            stringBuilder.append("' - valid super property types include: ");
            stringBuilder.append((Object)list);
            y.j("AppLovinEventService", stringBuilder.toString());
            return;
        }
        this.b.put((Object)string, w.a((Object)object, (o)this.a));
        this.c();
    }

    public String toString() {
        return "EventService{}";
    }

    public void trackCheckout(String string, Map<String, String> map) {
        Map map2 = CollectionUtils.map(map);
        map2.put((Object)"transaction_id", (Object)string);
        this.trackEvent("checkout", (Map<String, String>)map2);
    }

    public void trackEvent(String string) {
        this.trackEvent(string, (Map<String, String>)new HashMap());
    }

    public void trackEvent(String string, Map<String, String> map) {
        this.trackEvent(string, map, null);
    }

    public void trackEvent(String string, Map<String, String> map, final Map<String, String> map2) {
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Tracking event: \"");
            stringBuilder.append(string);
            stringBuilder.append("\" with parameters: ");
            stringBuilder.append(map);
            y2.b("AppLovinEventService", stringBuilder.toString());
        }
        final t t2 = new t(string, map, this.b);
        final boolean bl = ALLOW_PRE_INIT_EVENT_TYPES.contains((Object)string);
        try {
            this.a.G().a((d)new ac(this.a, bl, "submitTrackEventPostback", new Runnable(){

                public void run() {
                    Map map = EventServiceImpl.this.a(t2, false);
                    Map<String, Object> map22 = t2.b();
                    if (((Boolean)EventServiceImpl.this.a.a(b.fQ)).booleanValue() || ((Boolean)EventServiceImpl.this.a.a(b.fL)).booleanValue()) {
                        map22.putAll(map);
                        map = null;
                    }
                    j j2 = j.p().c(EventServiceImpl.this.a()).d(EventServiceImpl.this.b()).a(map).c(map22).b(EventServiceImpl.this.a(t2, (Map<String, String>)map2)).b(((Boolean)EventServiceImpl.this.a.a(b.ga)).booleanValue()).a(((Boolean)EventServiceImpl.this.a.a(b.fx)).booleanValue()).c(bl).a(r.a.a((int)((Integer)EventServiceImpl.this.a.a(b.fI)))).a();
                    EventServiceImpl.this.a.ai().a(j2);
                }
            }), r.b.c);
            return;
        }
        catch (Throwable throwable) {
            this.a.F();
            if (y.a()) {
                y y3 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to track event: ");
                stringBuilder.append((Object)t2);
                y3.b("AppLovinEventService", stringBuilder.toString(), throwable);
            }
            this.a.ag().a("AppLovinEventService", "trackEvent", throwable);
            return;
        }
    }

    public void trackEventSynchronously(String string) {
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Tracking event: \"");
            stringBuilder.append(string);
            stringBuilder.append("\" synchronously");
            y2.b("AppLovinEventService", stringBuilder.toString());
        }
        t t2 = new t(string, (Map<String, String>)new HashMap(), this.b);
        Map<String, String> map = this.a(t2, true);
        Map<String, Object> map2 = t2.b();
        if (((Boolean)this.a.a(b.fQ)).booleanValue() || ((Boolean)this.a.a(b.fL)).booleanValue()) {
            map2.putAll(map);
            map = null;
        }
        j j2 = j.p().c(this.a()).d(this.b()).a(map).c(map2).b(this.a(t2, null)).b(((Boolean)this.a.a(b.ga)).booleanValue()).a(((Boolean)this.a.a(b.fx)).booleanValue()).a();
        this.a.ai().a(j2);
    }

    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        Map map2 = CollectionUtils.map(map);
        try {
            map2.put((Object)"receipt_data", (Object)intent.getStringExtra("INAPP_PURCHASE_DATA"));
            map2.put((Object)"receipt_data_signature", (Object)intent.getStringExtra("INAPP_DATA_SIGNATURE"));
        }
        catch (Throwable throwable) {
            y.c("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", throwable);
            this.a.ag().a("AppLovinEventService", "trackIAP", throwable);
        }
        this.trackEvent("iap", (Map<String, String>)map2);
    }

}

