/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.o
 *  com.bytedance.sdk.openadsdk.b.a.d
 *  com.bytedance.sdk.openadsdk.b.b.a
 *  com.bytedance.sdk.openadsdk.b.b.b
 *  com.bytedance.sdk.openadsdk.b.b.c
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.r
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.a.d;
import com.bytedance.sdk.openadsdk.b.b.b;
import com.bytedance.sdk.openadsdk.b.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

public class a
implements com.bytedance.sdk.component.e.a.d.a.b {
    private static final Set<String> j = new HashSet((Collection)Arrays.asList((Object[])new String[]{"insight_log"}));
    public final String a;
    protected final JSONObject b;
    private boolean c;
    private long d;
    private long e;
    private final String f = "adiff";
    private int g;
    private int h;
    private int i;
    private final AtomicBoolean k = new AtomicBoolean(false);
    private JSONObject l = new JSONObject();
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private com.bytedance.sdk.openadsdk.b.b.a s;
    private String t;
    private String u;
    private int v;
    private String w;

    a(a a2) {
        JSONObject jSONObject;
        String string = TextUtils.isEmpty((CharSequence)a2.b) ? r.a() : a2.b;
        this.a = string;
        this.s = a2.o;
        this.u = a2.f;
        this.m = a2.c;
        this.n = a2.d;
        String string2 = TextUtils.isEmpty((CharSequence)a2.e) ? "app_union" : a2.e;
        this.o = string2;
        this.t = a2.k;
        this.p = a2.h;
        this.r = a2.i;
        this.q = a2.g;
        this.v = a2.l;
        this.w = a2.m;
        JSONObject jSONObject2 = a2.j != null ? a2.j : new JSONObject();
        this.l = a2.j = jSONObject2;
        this.b = jSONObject = new JSONObject();
        if (!TextUtils.isEmpty((CharSequence)a2.m)) {
            try {
                jSONObject.put("app_log_url", (Object)a2.m);
            }
            catch (JSONException jSONException) {
                l.e((String)"AdEvent", (String)jSONException.getMessage());
            }
        }
        this.g = a2.q;
        this.h = a2.r;
        this.i = a2.a;
        this.c = a2.s;
        this.e = System.currentTimeMillis();
        this.f();
    }

    public a(String string, JSONObject jSONObject) {
        this.a = string;
        this.b = jSONObject;
    }

    private static void a(JSONObject jSONObject, String string) {
        try {
            Set<String> set = j;
            if (!set.contains((Object)string)) {
                if (set.contains(jSONObject.get("label"))) {
                    return;
                }
                jSONObject.putOpt("is_ad_event", (Object)"1");
                return;
            }
            return;
        }
        catch (Throwable throwable) {
            l.d((String)"AdEvent", (Object[])new Object[]{throwable});
            return;
        }
    }

    private boolean a(String string, String string2, String string3) {
        CharSequence charSequence = string;
        boolean bl = TextUtils.isEmpty((CharSequence)charSequence);
        boolean bl2 = false;
        if (!bl) {
            if (TextUtils.equals((CharSequence)charSequence, (CharSequence)"0")) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)string3)) {
                return false;
            }
            string2.hashCode();
            int n2 = -1;
            switch (string2.hashCode()) {
                default: {
                    break;
                }
                case 1844205361: {
                    if (!string2.equals((Object)"app_union")) break;
                    n2 = 3;
                    break;
                }
                case 278118978: {
                    if (!string2.equals((Object)"event_v3")) break;
                    n2 = 2;
                    break;
                }
                case 278118976: {
                    if (!string2.equals((Object)"event_v1")) break;
                    n2 = 1;
                    break;
                }
                case 111399750: {
                    if (!string2.equals((Object)"umeng")) break;
                    n2 = 0;
                }
            }
            switch (n2) {
                default: {
                    return false;
                }
                case 0: 
                case 1: 
                case 2: 
                case 3: 
            }
            bl2 = true;
        }
        return bl2;
    }

    private boolean b(String string) {
        string.hashCode();
        int n2 = string.hashCode();
        boolean bl = true;
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 1844205361: {
                if (!string.equals((Object)"app_union")) break;
                n3 = 3;
                break;
            }
            case 278118978: {
                if (!string.equals((Object)"event_v3")) break;
                n3 = 2;
                break;
            }
            case 278118976: {
                if (!string.equals((Object)"event_v1")) break;
                n3 = 1;
                break;
            }
            case 111399750: {
                if (!string.equals((Object)"umeng")) break;
                n3 = 0;
            }
        }
        switch (n3) {
            default: {
                bl = false;
            }
            case 0: 
            case 1: 
            case 2: 
            case 3: 
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void f() {
        JSONObject jSONObject = this.l;
        if (jSONObject == null) {
            if (!this.a(this.p, this.o, this.u)) {
                return;
            }
        } else {
            String string = jSONObject.optString("value");
            String string2 = this.l.optString("category");
            String string3 = this.l.optString("log_extra");
            boolean bl = this.a(this.p, this.o, this.u);
            CharSequence charSequence = string;
            if (bl) {
                if (!TextUtils.isEmpty((CharSequence)charSequence) && TextUtils.equals((CharSequence)charSequence, (CharSequence)"0")) {
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence)string2) && !this.b(string2)) {
                    return;
                }
            } else {
                if (TextUtils.isEmpty((CharSequence)charSequence) || TextUtils.equals((CharSequence)charSequence, (CharSequence)"0")) {
                    if (TextUtils.isEmpty((CharSequence)this.p)) return;
                    if (TextUtils.equals((CharSequence)this.p, (CharSequence)"0")) {
                        return;
                    }
                }
                if (TextUtils.isEmpty((CharSequence)this.o) || !this.b(this.o)) {
                    if (TextUtils.isEmpty((CharSequence)string2)) return;
                    if (!this.b(string2)) {
                        return;
                    }
                }
                if (TextUtils.isEmpty((CharSequence)this.u) && TextUtils.isEmpty((CharSequence)string3)) {
                    return;
                }
            }
        }
        this.d = d.a.incrementAndGet();
    }

    /*
     * Exception decompiling
     */
    private void g() throws JSONException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public long a() {
        return this.e;
    }

    @Override
    public JSONObject a(String string) {
        return this.c();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public JSONObject a(boolean bl) {
        JSONObject jSONObject = this.c();
        if (bl) {
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            JSONObject jSONObject3 = jSONObject2.optJSONObject("params");
            if (jSONObject3 == null) return jSONObject2;
            jSONObject3.remove("app_log_url");
            return jSONObject2;
        }
        try {
            JSONObject jSONObject4 = new JSONObject(jSONObject.toString());
            jSONObject4.remove("app_log_url");
            return jSONObject4;
        }
        catch (JSONException jSONException) {
            l.e((String)"AdEvent", (String)jSONException.getMessage());
            return jSONObject;
        }
    }

    @Override
    public long b() {
        return this.d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject c() {
        if (this.k.get()) {
            return this.b;
        }
        try {
            boolean bl;
            this.g();
            com.bytedance.sdk.openadsdk.b.b.a a2 = this.s;
            if (a2 != null) {
                a2.a(this.b);
            }
            if (bl = this.b.has("ad_extra_data")) {
                Object object = this.b.opt("ad_extra_data");
                if (object != null) {
                    try {
                        if (object instanceof JSONObject) {
                            l.e((String)"AdEvent", (String)"ad_extra_data is JSONObject");
                            if (!((JSONObject)object).has("adiff")) {
                                ((JSONObject)object).put("adiff", (Object)this.a);
                            }
                            if (this.c) {
                                if (!((JSONObject)object).has("interaction_method")) {
                                    ((JSONObject)object).put("interaction_method", this.g);
                                }
                                if (!((JSONObject)object).has("real_interaction_method")) {
                                    ((JSONObject)object).put("real_interaction_method", this.h);
                                }
                                if (!((JSONObject)object).has("image_mode")) {
                                    ((JSONObject)object).put("image_mode", this.i);
                                }
                            }
                            this.b.put("ad_extra_data", (Object)object.toString());
                        } else if (object instanceof String) {
                            JSONObject jSONObject = new JSONObject((String)object);
                            if (!jSONObject.has("adiff")) {
                                jSONObject.put("adiff", (Object)this.a);
                            }
                            if (this.c) {
                                if (!jSONObject.has("interaction_method")) {
                                    jSONObject.put("interaction_method", this.g);
                                }
                                if (!jSONObject.has("real_interaction_method")) {
                                    jSONObject.put("real_interaction_method", this.h);
                                }
                                if (!jSONObject.has("image_mode")) {
                                    jSONObject.put("image_mode", this.i);
                                }
                            }
                            this.b.put("ad_extra_data", (Object)jSONObject.toString());
                        }
                    }
                    catch (JSONException jSONException) {
                        Object[] arrobject = new Object[]{"json error", jSONException.getMessage()};
                        l.d((String)"AdEvent", (Object[])arrobject);
                    }
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("adiff", (Object)this.a);
                    if (this.c) {
                        jSONObject.put("interaction_method", this.g);
                        jSONObject.put("real_interaction_method", this.h);
                        jSONObject.put("image_mode", this.i);
                    }
                    this.b.put("ad_extra_data", (Object)jSONObject.toString());
                }
                catch (JSONException jSONException) {
                    Object[] arrobject = new Object[]{"json error", jSONException.getMessage()};
                    l.d((String)"AdEvent", (Object[])arrobject);
                }
            }
            this.k.set(true);
            return this.b;
        }
        catch (Throwable throwable) {
            l.c((String)"AdEvent", (Object[])new Object[]{throwable});
        }
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public boolean e() {
        if (this.b == null) {
            return false;
        }
        Set<String> set = o.d().m();
        if (set == null) {
            return false;
        }
        String string = this.b.optString("label");
        if (TextUtils.isEmpty((CharSequence)string)) {
            if (TextUtils.isEmpty((CharSequence)this.n)) {
                return false;
            }
            return set.contains((Object)this.n);
        }
        return set.contains((Object)string);
    }

    public static final class a {
        public int a = -1;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private String i;
        private JSONObject j;
        private String k;
        private final int l;
        private String m;
        private b n;
        private com.bytedance.sdk.openadsdk.b.b.a o;
        private final long p;
        private int q = -1;
        private int r = -1;
        private boolean s;

        public a(long l2, q q2) {
            if (q2 != null) {
                this.s = t.b(q2);
                this.q = q2.p();
                this.r = q2.o();
                this.a = q2.ad();
            }
            this.p = l2;
            this.l = com.bytedance.sdk.component.utils.o.c((Context)o.a());
        }

        public a a(String string) {
            this.m = string;
            return this;
        }

        public a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.j = jSONObject;
            return this;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void a(com.bytedance.sdk.openadsdk.b.b.a a2) {
            this.o = a2;
            final a a3 = new a(this);
            try {
                b b2 = this.n;
                if (b2 != null) {
                    b2.a(a3.b, this.p);
                } else {
                    new c().a(a3.b, this.p);
                }
            }
            catch (Throwable throwable) {
                l.c((String)"AdEvent", (Object[])new Object[]{throwable});
            }
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                aa.c((h)new h("dispatchEvent"){

                    public void run() {
                        d.a((a)a3);
                    }
                });
                return;
            }
            d.a((a)a3);
        }

        public a b(String string) {
            this.c = string;
            return this;
        }

        public a c(String string) {
            this.d = string;
            return this;
        }

        public a d(String string) {
            this.e = string;
            return this;
        }

        public a e(String string) {
            this.f = string;
            return this;
        }

        public a f(String string) {
            this.h = string;
            return this;
        }

        public a g(String string) {
            this.i = string;
            return this;
        }

        public a h(String string) {
            this.g = string;
            return this;
        }

    }

}

