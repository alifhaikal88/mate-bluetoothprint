/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.impl.c.c
 *  com.applovin.impl.c.d
 *  com.applovin.impl.c.g
 *  com.applovin.impl.c.j
 *  com.applovin.impl.c.k
 *  com.applovin.impl.c.n
 *  com.applovin.impl.c.n$a
 *  com.applovin.impl.sdk.a.g
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.w
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.applovin.impl.c;

import android.net.Uri;
import com.applovin.impl.c.d;
import com.applovin.impl.c.g;
import com.applovin.impl.c.j;
import com.applovin.impl.c.k;
import com.applovin.impl.c.n;
import com.applovin.impl.c.o;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class a
extends e {
    private final String a;
    private final String b;
    private final j c;
    private final long d;
    private final n e;
    private final d f;
    private final String g;
    private final com.applovin.impl.c.c h;
    private final com.applovin.impl.sdk.a.g i;
    private final Set<k> j;
    private final Set<k> k;

    private a(a a2) {
        super(a2.a, a2.b, a2.c, a2.d);
        this.a = a2.f;
        this.c = a2.h;
        this.b = a2.g;
        this.e = a2.i;
        this.f = a2.j;
        this.h = a2.k;
        this.j = a2.l;
        this.k = a2.m;
        this.i = new com.applovin.impl.sdk.a.g(this);
        Uri uri = this.h();
        this.g = uri != null ? uri.toString() : "";
        this.d = a2.e;
    }

    private Set<k> a(b b2, String[] arrstring) {
        if (arrstring != null && arrstring.length > 0) {
            n n2;
            Map map;
            if (b2 == b.b && (n2 = this.e) != null) {
                map = n2.e();
            } else {
                b b3 = b.a;
                map = null;
                if (b2 == b3) {
                    d d2 = this.f;
                    map = null;
                    if (d2 != null) {
                        map = d2.d();
                    }
                }
            }
            HashSet hashSet = new HashSet();
            if (map != null && !map.isEmpty()) {
                for (String string2 : arrstring) {
                    if (!map.containsKey((Object)string2)) continue;
                    hashSet.addAll((Collection)map.get((Object)string2));
                }
            }
            return Collections.unmodifiableSet((Set)hashSet);
        }
        return Collections.emptySet();
    }

    private String be() {
        String string2 = this.getStringFromAdObject("vimp_url", null);
        String string3 = null;
        if (string2 != null) {
            string3 = string2.replace((CharSequence)"{CLCODE}", (CharSequence)this.getClCode());
        }
        return string3;
    }

    private n.a bf() {
        n.a[] arra = n.a.values();
        int n2 = (Integer)this.sdk.a(com.applovin.impl.sdk.c.b.fk);
        if (n2 >= 0 && n2 < arra.length) {
            return arra[n2];
        }
        return n.a.a;
    }

    private Set<k> bg() {
        n n2 = this.e;
        if (n2 != null) {
            return n2.d();
        }
        return Collections.emptySet();
    }

    private Set<k> bh() {
        d d2 = this.f;
        if (d2 != null) {
            return d2.c();
        }
        return Collections.emptySet();
    }

    @Override
    public boolean E() {
        boolean bl = this.getBooleanFromAdObject("video_clickable", false);
        boolean bl2 = false;
        if (bl) {
            Uri uri = this.j();
            bl2 = false;
            if (uri != null) {
                bl2 = true;
            }
        }
        return bl2;
    }

    public Set<k> a(c c2, String string2) {
        return this.a(c2, new String[]{string2});
    }

    public Set<k> a(c c2, String[] arrstring) {
        this.sdk.F();
        if (y.a()) {
            y y2 = this.sdk.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Retrieving trackers of type '");
            stringBuilder.append((Object)c2);
            stringBuilder.append("' and events '");
            stringBuilder.append((Object)arrstring);
            stringBuilder.append("'...");
            y2.b("VastAd", stringBuilder.toString());
        }
        if (c2 == c.a) {
            return this.j;
        }
        if (c2 == c.b) {
            return this.bg();
        }
        if (c2 == c.c) {
            return this.bh();
        }
        if (c2 == c.d) {
            return this.a(b.b, arrstring);
        }
        if (c2 == c.e) {
            return this.a(b.a, arrstring);
        }
        if (c2 == c.g) {
            return this.aW().e();
        }
        if (c2 == c.f) {
            return this.aW().f();
        }
        if (c2 == c.h) {
            return this.k;
        }
        this.sdk.F();
        if (y.a()) {
            y y3 = this.sdk.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to retrieve trackers of invalid type '");
            stringBuilder.append((Object)c2);
            stringBuilder.append("' and events '");
            stringBuilder.append((Object)arrstring);
            stringBuilder.append("'");
            y3.e("VastAd", stringBuilder.toString());
        }
        return Collections.emptySet();
    }

    @Override
    public void a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string2) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            JsonUtils.putString(this.adObject, "html_template", string2);
            return;
        }
    }

    public n aT() {
        return this.e;
    }

    public o aU() {
        Long l2 = i.n((com.applovin.impl.sdk.o)this.sdk);
        n n2 = this.e;
        n.a a2 = this.bf();
        long l3 = l2 != null ? l2 : 0L;
        return n2.a(a2, l3);
    }

    public d aV() {
        return this.f;
    }

    public g aW() {
        n n2 = this.e;
        if (n2 != null) {
            return n2.f();
        }
        return null;
    }

    public boolean aX() {
        return this.aW() != null;
    }

    public boolean aY() {
        return this.getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", false);
    }

    public String aZ() {
        return this.getStringFromAdObject("html_template", "");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public List<com.applovin.impl.sdk.d.a> ay() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return w.a((String)"vimp_urls", (JSONObject)this.adObject, (String)this.getClCode(), null, (String)this.be(), this.az(), (boolean)this.z(), (com.applovin.impl.sdk.o)this.sdk);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            this.adObject.remove("vast_is_streaming");
            return;
        }
    }

    public Uri ba() {
        String string2 = this.getStringFromAdObject("html_template_url", null);
        if (StringUtils.isValidString(string2)) {
            return Uri.parse((String)string2);
        }
        return null;
    }

    public boolean bb() {
        return this.getBooleanFromAdObject("cache_companion_ad", true);
    }

    public boolean bc() {
        return this.getBooleanFromAdObject("cache_video", true);
    }

    public com.applovin.impl.c.c bd() {
        return this.h;
    }

    public boolean c() {
        return this.getBooleanFromAdObject("iopms", false);
    }

    @Override
    public String d() {
        return this.g;
    }

    public boolean e() {
        return this.getBooleanFromAdObject("iopmsfsr", true);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof a)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        a a2 = (a)object;
        String string2 = this.a;
        if (string2 != null ? !string2.equals((Object)a2.a) : a2.a != null) {
            return false;
        }
        String string3 = this.b;
        if (string3 != null ? !string3.equals((Object)a2.b) : a2.b != null) {
            return false;
        }
        j j2 = this.c;
        if (j2 != null ? !j2.equals((Object)a2.c) : a2.c != null) {
            return false;
        }
        n n2 = this.e;
        if (n2 != null ? !n2.equals((Object)a2.e) : a2.e != null) {
            return false;
        }
        d d2 = this.f;
        if (d2 != null ? !d2.equals((Object)a2.f) : a2.f != null) {
            return false;
        }
        com.applovin.impl.c.c c2 = this.h;
        if (c2 != null ? !c2.equals((Object)a2.h) : a2.h != null) {
            return false;
        }
        Set<k> set = this.j;
        if (set != null ? !set.equals(a2.j) : a2.j != null) {
            return false;
        }
        Set<k> set2 = this.k;
        Set<k> set3 = a2.k;
        if (set2 != null) {
            return set2.equals(set3);
        }
        return set3 == null;
    }

    @Override
    public boolean f() {
        return this.getBooleanFromAdObject("vast_is_streaming", false);
    }

    public com.applovin.impl.sdk.a.g g() {
        return this.i;
    }

    @Override
    public long getCreatedAtMillis() {
        return this.d;
    }

    @Override
    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    @Override
    public Uri h() {
        o o2 = this.aU();
        if (o2 != null) {
            return o2.b();
        }
        return null;
    }

    @Override
    public boolean hasVideoUrl() {
        n n2 = this.e;
        boolean bl = false;
        if (n2 != null) {
            List list = n2.a();
            bl = false;
            if (list != null) {
                int n3 = list.size();
                bl = false;
                if (n3 > 0) {
                    bl = true;
                }
            }
        }
        return bl;
    }

    @Override
    public int hashCode() {
        int n2 = 31 * super.hashCode();
        String string2 = this.a;
        int n3 = string2 != null ? string2.hashCode() : 0;
        int n4 = 31 * (n2 + n3);
        String string3 = this.b;
        int n5 = string3 != null ? string3.hashCode() : 0;
        int n6 = 31 * (n4 + n5);
        j j2 = this.c;
        int n7 = j2 != null ? j2.hashCode() : 0;
        int n8 = 31 * (n6 + n7);
        n n9 = this.e;
        int n10 = n9 != null ? n9.hashCode() : 0;
        int n11 = 31 * (n8 + n10);
        d d2 = this.f;
        int n12 = d2 != null ? d2.hashCode() : 0;
        int n13 = 31 * (n11 + n12);
        com.applovin.impl.c.c c2 = this.h;
        int n14 = c2 != null ? c2.hashCode() : 0;
        int n15 = 31 * (n13 + n14);
        Set<k> set = this.j;
        int n16 = set != null ? set.hashCode() : 0;
        int n17 = 31 * (n15 + n16);
        Set<k> set2 = this.k;
        int n18 = 0;
        if (set2 != null) {
            n18 = set2.hashCode();
        }
        return n17 + n18;
    }

    public long i() {
        return this.getLongFromAdObject("real_close_delay", 0L);
    }

    @Override
    public boolean isOpenMeasurementEnabled() {
        return this.getBooleanFromAdObject("omsdk_enabled", true) && this.h != null;
    }

    @Override
    public Uri j() {
        n n2 = this.e;
        if (n2 != null) {
            return n2.c();
        }
        return null;
    }

    @Override
    public Uri k() {
        return this.j();
    }

    public b l() {
        if ("companion_ad".equalsIgnoreCase(this.getStringFromAdObject("vast_first_caching_operation", "companion_ad"))) {
            return b.a;
        }
        return b.b;
    }

    public boolean m() {
        return this.getBooleanFromAdObject("vast_immediate_ad_load", true);
    }

    public j n() {
        return this.c;
    }

    @Override
    public /* synthetic */ com.applovin.impl.sdk.a.b o() {
        return this.g();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastAd{title='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", adDescription='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append(", systemInfo=");
        stringBuilder.append((Object)this.c);
        stringBuilder.append(", videoCreative=");
        stringBuilder.append((Object)this.e);
        stringBuilder.append(", companionAd=");
        stringBuilder.append((Object)this.f);
        stringBuilder.append(", adVerifications=");
        stringBuilder.append((Object)this.h);
        stringBuilder.append(", impressionTrackers=");
        stringBuilder.append(this.j);
        stringBuilder.append(", errorTrackers=");
        stringBuilder.append(this.k);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static class a {
        private JSONObject a;
        private JSONObject b;
        private com.applovin.impl.sdk.ad.b c;
        private com.applovin.impl.sdk.o d;
        private long e;
        private String f;
        private String g;
        private j h;
        private n i;
        private d j;
        private com.applovin.impl.c.c k;
        private Set<k> l;
        private Set<k> m;

        public a a(long l2) {
            this.e = l2;
            return this;
        }

        public a a(com.applovin.impl.c.c c2) {
            this.k = c2;
            return this;
        }

        public a a(d d2) {
            this.j = d2;
            return this;
        }

        public a a(j j2) {
            this.h = j2;
            return this;
        }

        public a a(n n2) {
            this.i = n2;
            return this;
        }

        public a a(com.applovin.impl.sdk.ad.b b2) {
            this.c = b2;
            return this;
        }

        public a a(com.applovin.impl.sdk.o o2) {
            if (o2 != null) {
                this.d = o2;
                return this;
            }
            throw new IllegalArgumentException("No sdk specified.");
        }

        public a a(String string2) {
            this.f = string2;
            return this;
        }

        public a a(Set<k> set) {
            this.l = set;
            return this;
        }

        public a a(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.a = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No ad object specified.");
        }

        public a a() {
            return new a(this);
        }

        public a b(String string2) {
            this.g = string2;
            return this;
        }

        public a b(Set<k> set) {
            this.m = set;
            return this;
        }

        public a b(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.b = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No full ad response specified.");
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        private static final /* synthetic */ b[] c;

        static {
            b b2;
            b b3;
            a = b3 = new b();
            b = b2 = new b();
            c = new b[]{b3, b2};
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])c.clone();
        }
    }

    public static final class c
    extends Enum<c> {
        public static final /* enum */ c a;
        public static final /* enum */ c b;
        public static final /* enum */ c c;
        public static final /* enum */ c d;
        public static final /* enum */ c e;
        public static final /* enum */ c f;
        public static final /* enum */ c g;
        public static final /* enum */ c h;
        private static final /* synthetic */ c[] i;

        static {
            c c2;
            c c3;
            c c4;
            c c5;
            c c6;
            c c7;
            c c8;
            c c9;
            a = c9 = new c();
            b = c6 = new c();
            c = c2 = new c();
            d = c7 = new c();
            e = c5 = new c();
            f = c3 = new c();
            g = c8 = new c();
            h = c4 = new c();
            i = new c[]{c9, c6, c2, c7, c5, c3, c8, c4};
        }

        public static c valueOf(String string2) {
            return (c)Enum.valueOf(c.class, (String)string2);
        }

        public static c[] values() {
            return (c[])i.clone();
        }
    }

}

