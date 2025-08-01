/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.graphics.Bitmap
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.f.a
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a$a
 *  com.bytedance.sdk.openadsdk.core.k
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.b.c
 *  com.bytedance.sdk.openadsdk.dislike.TTDislikeListView
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.multipro.d.d
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.g
 *  com.bytedance.sdk.openadsdk.utils.s
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashSet
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.core.k;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.b.c;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.multipro.d.d;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.g;
import com.bytedance.sdk.openadsdk.utils.s;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class h {
    public static k a;
    public static final Set<String> b;
    private static boolean q;
    private boolean c = false;
    private String d;
    private String e;
    private int f;
    private boolean g;
    private String h;
    private String i;
    private int j = 0;
    private boolean k = true;
    private boolean l = false;
    private Bitmap m = null;
    private Integer n = null;
    private Integer o = null;
    private Integer p = null;
    private int r = 0;
    private boolean s;
    private String t;
    private c u;
    private volatile ConcurrentHashMap<String, a.a> v = null;

    static {
        b = new HashSet<String>(){
            {
                this.add((Object)"8025677");
                this.add((Object)"5001121");
            }
        };
    }

    private h() {
        try {
            com.bykv.vk.openvk.component.video.api.f.a.a((Context)o.a());
        }
        catch (Throwable throwable) {}
    }

    private String a(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            String string = (String)packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
            return string;
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            return "";
        }
    }

    public static String a(String string, long l2) {
        JSONObject jSONObject;
        block5 : {
            if (TextUtils.isEmpty((CharSequence)string)) {
                return null;
            }
            jSONObject = h.h(string);
            if (jSONObject != null) break block5;
            return null;
        }
        try {
            long l3 = jSONObject.getLong("time");
            if (System.currentTimeMillis() - l3 <= l2) {
                String string2 = jSONObject.getString("value");
                return string2;
            }
        }
        catch (JSONException jSONException) {
            com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", jSONException.getMessage());
        }
        return null;
    }

    public static void a(k k2) {
        a = k2;
    }

    private void a(Integer n2, int n3) {
        if (n2 == null) {
            if (d.a((String)"sp_global_privacy", (String)"sdk_coppa", (int)-1) != n3) {
                d.a((String)"sp_global_privacy", (String)"sdk_coppa", (Integer)n3);
                com.bytedance.sdk.openadsdk.core.settings.o.ai().a(3, true);
                return;
            }
        } else {
            d.a((String)"sp_global_privacy", (String)"sdk_coppa", (Integer)n3);
            com.bytedance.sdk.openadsdk.core.settings.o.ai().a(3, true);
        }
    }

    public static void a(String string, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", (Object)string2);
                jSONObject.put("time", System.currentTimeMillis());
                d.a((String)"sp_global_file", (String)string, (String)jSONObject.toString());
                return;
            }
            catch (JSONException jSONException) {
                com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", jSONException.getMessage());
            }
        }
    }

    public static h b() {
        return a.a;
    }

    private void b(Integer n2, int n3) {
        if (n2 == null) {
            if (d.a((String)"sp_global_privacy", (String)"tt_gdpr", (int)-1) != n3) {
                d.a((String)"sp_global_privacy", (String)"tt_gdpr", (Integer)n3);
                com.bytedance.sdk.openadsdk.core.settings.o.ai().a(4, true);
                return;
            }
        } else {
            d.a((String)"sp_global_privacy", (String)"tt_gdpr", (Integer)n3);
            com.bytedance.sdk.openadsdk.core.settings.o.ai().a(4, true);
        }
    }

    private void c(Integer n2, int n3) {
        if (n2 == null) {
            if (d.a((String)"sp_global_privacy", (String)"global_ccpa", (int)-1) != n3) {
                d.a((String)"sp_global_privacy", (String)"global_ccpa", (Integer)n3);
                com.bytedance.sdk.openadsdk.core.settings.o.ai().a(5, true);
                return;
            }
        } else {
            d.a((String)"sp_global_privacy", (String)"global_ccpa", (Integer)n3);
            com.bytedance.sdk.openadsdk.core.settings.o.ai().a(5, true);
        }
    }

    public static boolean e(String string) {
        return !(!s.a || string.contains((CharSequence)"sp_full_screen_video") || string.contains((CharSequence)"sp_reward_video") || string.contains((CharSequence)"tt_openad") || string.contains((CharSequence)"pag_sp_bad_par"));
        {
        }
    }

    private static void f(String string) {
        k k2;
        if (TextUtils.isEmpty((CharSequence)string) && (k2 = a) != null) {
            k2.fail(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", "appid cannot be empty");
    }

    private static void g(String string) {
        if (!TextUtils.isEmpty((CharSequence)string) && string.length() > 1000) {
            k k2 = a;
            if (k2 != null) {
                k2.fail(4000, "Data is very long, the longest is 1000");
            }
            com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
        }
    }

    private static JSONObject h(String string) {
        String string2 = d.b((String)"sp_global_file", (String)string, null);
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string2);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", jSONException.getMessage());
            return null;
        }
    }

    public static boolean v() {
        return q;
    }

    public static void w() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals((Object)Build.MODEL)) {
            q = true;
        }
    }

    public void a(int n2) {
        if (b.c()) {
            d.a((String)"sp_global_icon_id", (String)"icon_id", (Integer)n2);
        }
        this.f = n2;
    }

    public void a(String string) {
        h.f(string);
        this.d = string;
        if (!TextUtils.isEmpty((CharSequence)string)) {
            h.a("app_id", string);
            com.bytedance.sdk.openadsdk.core.settings.o.ai().d(7);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void a(String string, a.a a2) {
        if (TextUtils.isEmpty((CharSequence)string)) return;
        if (a2 == null) return;
        if (b.c()) {
            TTDislikeListView.a((int)6, (String)string, (a.a)a2);
            return;
        }
        if (this.v == null) {
            Class<h> class_ = h.class;
            // MONITORENTER : com.bytedance.sdk.openadsdk.core.h.class
            if (this.v == null) {
                this.v = new ConcurrentHashMap();
            }
            // MONITOREXIT : class_
        }
        this.v.put((Object)string, (Object)a2);
    }

    public void a(boolean bl) {
        this.s = bl;
    }

    public boolean a() {
        return this.s;
    }

    public void b(final int n2) {
        if (n2 == 0 || n2 == 1 || n2 == -1) {
            final Integer n3 = this.n;
            if (n3 != null && n3 == n2) {
                return;
            }
            this.n = n2;
            if (!aa.e()) {
                this.a(n3, n2);
                return;
            }
            l.b().post(new Runnable(){

                public void run() {
                    h.this.a(n3, n2);
                }
            });
        }
    }

    public void b(final String string) {
        h.g(string);
        if (aa.e()) {
            l.b().post(new Runnable(){

                public void run() {
                    if (b.c()) {
                        d.a((String)"sp_global_file", (String)"extra_data", (String)string);
                    }
                }
            });
        } else if (b.c()) {
            d.a((String)"sp_global_file", (String)"extra_data", (String)string);
        }
        this.i = string;
    }

    public void b(boolean bl) {
        d.a((String)"sp_global_file", (String)"sdk_activate_init", (Boolean)bl);
    }

    public a.a c(String string) {
        if (this.v != null && string != null) {
            return (a.a)this.v.get((Object)string);
        }
        return null;
    }

    public void c(final int n2) {
        if (n2 == 1) {
            n2 = 0;
        } else if (n2 == 0) {
            n2 = 1;
        }
        if (n2 == 0 || n2 == 1 || n2 == -1) {
            final Integer n3 = this.o;
            if (n3 != null && n3 == n2) {
                return;
            }
            this.o = n2;
            if (!aa.e()) {
                this.b(n3, n2);
                return;
            }
            l.b().post(new Runnable(){

                public void run() {
                    h.this.b(n3, n2);
                }
            });
        }
    }

    public void c(boolean bl) {
        if (b.c()) {
            d.a((String)"sp_global_file", (String)"is_use_texture", (Boolean)bl);
        }
        this.l = bl;
    }

    public boolean c() {
        return d.a((String)"sp_global_file", (String)"sdk_activate_init", (boolean)true);
    }

    public String d() {
        if (b.c()) {
            return h.a("app_id", Long.MAX_VALUE);
        }
        return this.d;
    }

    public void d(int n2) {
        if (n2 != 0 && n2 != 1) {
            n2 = -99;
        }
        d.a((String)"sp_global_privacy", (String)"global_coppa", (Integer)n2);
        this.r = n2;
    }

    public void d(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (b.c()) {
                TTDislikeListView.a((int)6, (String)string);
                return;
            }
            if (this.v != null) {
                this.v.remove((Object)string);
            }
        }
    }

    public void d(boolean bl) {
        this.c = bl;
    }

    public String e() {
        if (TextUtils.isEmpty((CharSequence)this.e)) {
            this.e = this.a(o.a());
        }
        return this.e;
    }

    public void e(int n2) {
        if (b.c()) {
            d.a((String)"sp_global_file", (String)"title_bar_theme", (Integer)n2);
        }
        this.j = n2;
    }

    public int f() {
        if (b.c()) {
            return d.a((String)"sp_global_icon_id", (String)"icon_id", (int)0);
        }
        return this.f;
    }

    public void f(final int n2) {
        if (n2 == 0 || n2 == 1 || n2 == -1) {
            final Integer n3 = this.p;
            if (n3 != null && n3 == n2) {
                return;
            }
            this.p = n2;
            if (!aa.e()) {
                this.c(n3, n2);
                return;
            }
            l.b().post(new Runnable(){

                public void run() {
                    h.this.c(n3, n2);
                }
            });
        }
    }

    public int g() {
        Integer n2 = this.n;
        if (n2 != null) {
            return n2;
        }
        return d.a((String)"sp_global_privacy", (String)"sdk_coppa", (int)-1);
    }

    public int h() {
        Integer n2 = this.o;
        if (n2 != null) {
            return n2;
        }
        return d.a((String)"sp_global_privacy", (String)"tt_gdpr", (int)-1);
    }

    public int i() {
        int n2;
        this.r = n2 = d.a((String)"sp_global_privacy", (String)"global_coppa", (int)-99);
        if (n2 == -99) {
            this.r = this.g();
        }
        return this.r;
    }

    public boolean j() {
        if (b.c()) {
            return d.a((String)"sp_global_file", (String)"is_paid", (boolean)false);
        }
        return this.g;
    }

    public String k() {
        if (b.c()) {
            return d.b((String)"sp_global_file", (String)"keywords", null);
        }
        return this.h;
    }

    public String l() {
        if (b.c()) {
            return d.b((String)"sp_global_file", (String)"extra_data", null);
        }
        return this.i;
    }

    public int m() {
        if (b.c()) {
            return d.a((String)"sp_global_file", (String)"title_bar_theme", (int)0);
        }
        return this.j;
    }

    public c n() {
        if (this.u == null) {
            this.u = new c(10, 8);
        }
        return this.u;
    }

    public boolean o() {
        if (b.c()) {
            return d.a((String)"sp_global_file", (String)"is_use_texture", (boolean)false);
        }
        return this.l;
    }

    public Bitmap p() {
        if (b.c()) {
            return com.bytedance.sdk.component.utils.d.a(d.b((String)"sp_global_file", (String)"pause_icon", null));
        }
        return this.m;
    }

    public boolean q() {
        return b.contains((Object)this.d);
    }

    public boolean r() {
        return "com.union_test.internationad".equals((Object)ac.e());
    }

    public String s() {
        String string;
        if (!TextUtils.isEmpty((CharSequence)this.t)) {
            return this.t;
        }
        this.t = string = g.a();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return this.t;
        }
        String string2 = String.valueOf((long)System.currentTimeMillis());
        g.a((String)string2);
        this.t = string2;
        return string2;
    }

    public int t() {
        Integer n2 = this.p;
        if (n2 != null) {
            return n2;
        }
        return d.a((String)"sp_global_privacy", (String)"global_ccpa", (int)-1);
    }

    public void u() {
        if (this.v != null && this.v.size() == 0) {
            this.v = null;
        }
    }

    private static class a {
        private static final h a = new h();
    }

}

