/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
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
package com.applovin.impl.a;

import android.net.Uri;
import com.applovin.impl.a.a;
import com.applovin.impl.a.d;
import com.applovin.impl.a.i;
import com.applovin.impl.a.j;
import com.applovin.impl.a.m;
import com.applovin.impl.a.n;
import com.applovin.impl.sdk.a.g;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.impl.sdk.w;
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
    private final i c;
    private final long d;
    private final m e;
    private final d f;
    private final String g;
    private final com.applovin.impl.a.c h;
    private final g i;
    private final Set<j> j;
    private final Set<j> k;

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
        this.i = new g(this);
        Uri uri = this.h();
        String string2 = uri != null ? uri.toString() : "";
        this.g = string2;
        this.d = a2.e;
    }

    private Set<j> a(b b2, String[] arrstring) {
        if (arrstring != null && arrstring.length > 0) {
            m m2;
            Map<String, Set<j>> map;
            if (b2 == b.b && (m2 = this.e) != null) {
                map = m2.e();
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

    private String aS() {
        String string2 = this.getStringFromAdObject("vimp_url", null);
        String string3 = null;
        if (string2 != null) {
            string3 = string2.replace((CharSequence)"{CLCODE}", (CharSequence)this.getClCode());
        }
        return string3;
    }

    private m.a aT() {
        m.a[] arra = m.a.values();
        int n2 = this.sdk.a(com.applovin.impl.sdk.c.b.el);
        if (n2 >= 0 && n2 < arra.length) {
            return arra[n2];
        }
        return m.a.a;
    }

    private Set<j> aU() {
        m m2 = this.e;
        if (m2 != null) {
            return m2.d();
        }
        return Collections.emptySet();
    }

    private Set<j> aV() {
        d d2 = this.f;
        if (d2 != null) {
            return d2.c();
        }
        return Collections.emptySet();
    }

    @Override
    public boolean D() {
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

    public Set<j> a(c c2, String string2) {
        return this.a(c2, new String[]{string2});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public Set<j> a(c c2, String[] arrstring) {
        b b2;
        if (w.a()) {
            w w2 = this.sdk.A();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Retrieving trackers of type '");
            stringBuilder.append((Object)c2);
            stringBuilder.append("' and events '");
            stringBuilder.append((Object)arrstring);
            stringBuilder.append("'...");
            w2.b("VastAd", stringBuilder.toString());
        }
        if (c2 == c.a) {
            return this.j;
        }
        if (c2 == c.b) {
            return this.aU();
        }
        if (c2 == c.c) {
            return this.aV();
        }
        if (c2 == c.d) {
            b2 = b.b;
            do {
                return this.a(b2, arrstring);
                break;
            } while (true);
        }
        if (c2 == c.e) {
            b2 = b.a;
            return this.a(b2, arrstring);
        }
        if (c2 == c.f) {
            return this.k;
        }
        if (!w.a()) return Collections.emptySet();
        w w3 = this.sdk.A();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to retrieve trackers of invalid type '");
        stringBuilder.append((Object)c2);
        stringBuilder.append("' and events '");
        stringBuilder.append((Object)arrstring);
        stringBuilder.append("'");
        w3.e("VastAd", stringBuilder.toString());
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

    public d aL() {
        return this.f;
    }

    public boolean aM() {
        return this.getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", false);
    }

    public String aN() {
        return this.getStringFromAdObject("html_template", "");
    }

    public Uri aO() {
        String string2 = this.getStringFromAdObject("html_template_url", null);
        boolean bl = StringUtils.isValidString(string2);
        Uri uri = null;
        if (bl) {
            uri = Uri.parse((String)string2);
        }
        return uri;
    }

    public boolean aP() {
        return this.getBooleanFromAdObject("cache_companion_ad", true);
    }

    public boolean aQ() {
        return this.getBooleanFromAdObject("cache_video", true);
    }

    public com.applovin.impl.a.c aR() {
        return this.h;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public List<com.applovin.impl.sdk.d.a> ar() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return Utils.getPostbacks("vimp_urls", this.adObject, this.getClCode(), null, this.aS(), this.as(), this.y(), this.sdk);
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

    public g c() {
        return this.i;
    }

    @Override
    public String d() {
        return this.g;
    }

    public long e() {
        return this.getLongFromAdObject("real_close_delay", 0L);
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
        i i2 = this.c;
        if (i2 != null ? !i2.equals(a2.c) : a2.c != null) {
            return false;
        }
        m m2 = this.e;
        if (m2 != null ? !m2.equals(a2.e) : a2.e != null) {
            return false;
        }
        d d2 = this.f;
        if (d2 != null ? !d2.equals(a2.f) : a2.f != null) {
            return false;
        }
        com.applovin.impl.a.c c2 = this.h;
        if (c2 != null ? !c2.equals(a2.h) : a2.h != null) {
            return false;
        }
        Set<j> set = this.j;
        if (set != null ? !set.equals(a2.j) : a2.j != null) {
            return false;
        }
        Set<j> set2 = this.k;
        Set<j> set3 = a2.k;
        if (set2 != null) {
            return set2.equals(set3);
        }
        return set3 == null;
    }

    @Override
    public boolean f() {
        return this.getBooleanFromAdObject("vast_is_streaming", false);
    }

    public b g() {
        if ("companion_ad".equalsIgnoreCase(this.getStringFromAdObject("vast_first_caching_operation", "companion_ad"))) {
            return b.a;
        }
        return b.b;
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
        n n2 = this.n();
        if (n2 != null) {
            return n2.b();
        }
        return null;
    }

    @Override
    public boolean hasVideoUrl() {
        m m2 = this.e;
        boolean bl = false;
        if (m2 != null) {
            List<n> list = m2.a();
            bl = false;
            if (list != null) {
                int n2 = list.size();
                bl = false;
                if (n2 > 0) {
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
        i i2 = this.c;
        int n7 = i2 != null ? i2.hashCode() : 0;
        int n8 = 31 * (n6 + n7);
        m m2 = this.e;
        int n9 = m2 != null ? m2.hashCode() : 0;
        int n10 = 31 * (n8 + n9);
        d d2 = this.f;
        int n11 = d2 != null ? d2.hashCode() : 0;
        int n12 = 31 * (n10 + n11);
        com.applovin.impl.a.c c2 = this.h;
        int n13 = c2 != null ? c2.hashCode() : 0;
        int n14 = 31 * (n12 + n13);
        Set<j> set = this.j;
        int n15 = set != null ? set.hashCode() : 0;
        int n16 = 31 * (n14 + n15);
        Set<j> set2 = this.k;
        int n17 = 0;
        if (set2 != null) {
            n17 = set2.hashCode();
        }
        return n16 + n17;
    }

    public boolean i() {
        return this.getBooleanFromAdObject("vast_immediate_ad_load", true);
    }

    @Override
    public boolean isOpenMeasurementEnabled() {
        return this.getBooleanFromAdObject("omsdk_enabled", true) && this.h != null;
    }

    @Override
    public Uri j() {
        m m2 = this.e;
        if (m2 != null) {
            return m2.c();
        }
        return null;
    }

    @Override
    public Uri k() {
        return this.j();
    }

    public i l() {
        return this.c;
    }

    public m m() {
        return this.e;
    }

    public n n() {
        m m2 = this.e;
        if (m2 != null) {
            return m2.a(this.aT());
        }
        return null;
    }

    @Override
    public /* synthetic */ com.applovin.impl.sdk.a.b o() {
        return this.c();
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

}

