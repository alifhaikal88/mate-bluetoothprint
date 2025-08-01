/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.os.Bundle
 *  android.preference.PreferenceManager
 *  com.applovin.impl.b.a
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.network.c
 *  com.applovin.impl.sdk.network.c$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class b {
    private static JSONObject d;
    protected final o a;
    protected final String b;
    protected final SharedPreferences c;

    protected b(String string, o o2) {
        this.b = string;
        this.a = o2;
        this.c = PreferenceManager.getDefaultSharedPreferences((Context)o.au());
    }

    private JSONArray a(Bundle bundle, MaxAdFormat maxAdFormat, JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putDouble((JSONObject)jSONObject2, (String)"bidfloor", (double)bundle.getDouble("bidfloor", 0.0));
        if (maxAdFormat.isAdViewAd()) {
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.putInt((JSONObject)jSONObject3, (String)"w", (int)bundle.getInt("width", maxAdFormat.getSize().getWidth()));
            JsonUtils.putInt((JSONObject)jSONObject3, (String)"h", (int)bundle.getInt("height", maxAdFormat.getSize().getHeight()));
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(3);
            jSONArray2.put(5);
            jSONArray2.put(6);
            JsonUtils.putJsonArray((JSONObject)jSONObject3, (String)"api", (JSONArray)jSONArray2);
            JsonUtils.putJSONObject((JSONObject)jSONObject2, (String)"banner", (JSONObject)jSONObject3);
        }
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject2, (String)"ext", (JSONObject)jSONObject);
        jSONArray.put((Object)jSONObject2);
        return jSONArray;
    }

    /*
     * Exception decompiling
     */
    private static JSONObject a(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22.1 : NEW : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    private JSONObject a(Bundle bundle, JSONObject jSONObject, Context context) {
        JSONObject jSONObject2 = b.a(context);
        JsonUtils.putString((JSONObject)jSONObject2, (String)"domain", (String)bundle.getString("domain", ""));
        JsonUtils.putString((JSONObject)jSONObject2, (String)"storeurl", (String)bundle.getString("storeurl", ""));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject2, (String)"ext", (JSONObject)jSONObject);
        return jSONObject2;
    }

    private JSONObject a(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt((JSONObject)jSONObject, (String)"w", (int)((Integer)map.get((Object)"dx")));
        JsonUtils.putInt((JSONObject)jSONObject, (String)"h", (int)((Integer)map.get((Object)"dy")));
        return jSONObject;
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject2, (String)"ext", (JSONObject)jSONObject);
        return jSONObject2;
    }

    private JSONObject a(JSONObject jSONObject, Context context) {
        JSONObject jSONObject2 = new JSONObject();
        Boolean bl = com.applovin.impl.b.a.a().a(context);
        if (bl != null) {
            JsonUtils.putBoolean((JSONObject)jSONObject2, (String)"coppa", (boolean)bl);
        }
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject2, (String)"ext", (JSONObject)jSONObject);
        return jSONObject2;
    }

    private JSONObject a(JSONObject jSONObject, Map<String, Object> map, o o2) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString((JSONObject)jSONObject2, (String)"ua", (String)String.valueOf((Object)map.get((Object)"ua")));
        JsonUtils.putBoolean((JSONObject)jSONObject2, (String)"dnt", (boolean)((Boolean)map.get((Object)"dnt")));
        JsonUtils.putBoolean((JSONObject)jSONObject2, (String)"lmt", (boolean)((Boolean)map.get((Object)"dnt")));
        JsonUtils.putString((JSONObject)jSONObject2, (String)"ifa", (String)String.valueOf((Object)map.get((Object)"idfa")));
        JsonUtils.putString((JSONObject)jSONObject2, (String)"make", (String)String.valueOf((Object)map.get((Object)"brand_name")));
        JsonUtils.putString((JSONObject)jSONObject2, (String)"model", (String)String.valueOf((Object)map.get((Object)"model")));
        JsonUtils.putString((JSONObject)jSONObject2, (String)"os", (String)"android");
        JsonUtils.putString((JSONObject)jSONObject2, (String)"osv", (String)String.valueOf((Object)map.get((Object)"os")));
        JsonUtils.putInt((JSONObject)jSONObject2, (String)"devicetype", (int)1);
        JsonUtils.putInt((JSONObject)jSONObject2, (String)"connectiontype", (int)i.g((o)o2));
        JsonUtils.putInt((JSONObject)jSONObject2, (String)"w", (int)((Integer)map.get((Object)"dx")));
        JsonUtils.putInt((JSONObject)jSONObject2, (String)"h", (int)((Integer)map.get((Object)"dy")));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject2, (String)"ext", (JSONObject)jSONObject);
        return jSONObject2;
    }

    private JSONObject b(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject2, (String)"ext", (JSONObject)jSONObject);
        return jSONObject2;
    }

    public c a(String string, String string2, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, a a2, Map<String, String> map, boolean bl, o o2) {
        o2.F();
        if (y.a()) {
            y y2 = o2.F();
            String string3 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Creating OpenRTB request with ");
            stringBuilder.append(string2);
            y2.b(string3, stringBuilder.toString());
        }
        Bundle bundle = maxAdapterResponseParameters.getCustomParameters();
        Context context = o.au();
        Map<String, Object> map2 = o2.M() != null ? o2.M().b() : o2.K().a(false);
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString((JSONObject)jSONObject, (String)"id", (String)string2);
        JsonUtils.putBoolean((JSONObject)jSONObject, (String)"test", (boolean)maxAdapterResponseParameters.isTesting());
        JsonUtils.putJsonArrayIfValid((JSONObject)jSONObject, (String)"imp", (JSONArray)this.a(bundle, maxAdFormat, a2.b));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject, (String)"app", (JSONObject)this.a(bundle, a2.c, context));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject, (String)"device", (JSONObject)this.a(a2.d, map2, o2));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject, (String)"user", (JSONObject)this.a(a2.e));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject, (String)"source", (JSONObject)this.b(a2.f));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject, (String)"regs", (JSONObject)this.a(a2.g, context));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject, (String)"format", (JSONObject)this.a(map2));
        JsonUtils.putJSONObjectIfValid((JSONObject)jSONObject, (String)"ext", (JSONObject)a2.a);
        return c.a((o)o2).a(string).b("POST").b(map).a(jSONObject).a((Object)new JSONObject()).d(false).f(bl).a();
    }

    protected JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.a.M() != null ? this.a.M().e() : this.a.K().h();
        JsonUtils.putObject((JSONObject)jSONObject, (String)"gdpr", (Object)map.get((Object)"IABTCF_gdprApplies"));
        Boolean bl = com.applovin.impl.b.a.c().a(o.au());
        if (bl != null) {
            String string = bl != false ? "1YY-" : "1YN-";
            JsonUtils.putString((JSONObject)jSONObject, (String)"us_privacy", (String)string);
        }
        return jSONObject;
    }

    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        Boolean bl = this.c();
        if (bl != null && bl.booleanValue()) {
            JsonUtils.putBoolean((JSONObject)jSONObject, (String)"did_consent", (boolean)com.applovin.impl.b.a.b().a(o.au()));
            String string = this.a.M() != null ? this.a.L().C().a() : String.valueOf((Object)this.a.K().h().get((Object)"IABTCF_TCString"));
            JsonUtils.putString((JSONObject)jSONObject, (String)"consent", (String)string);
        }
        return jSONObject;
    }

    protected Boolean c() {
        SharedPreferences sharedPreferences;
        String string;
        block8 : {
            boolean bl;
            block10 : {
                block9 : {
                    sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)o.au());
                    if (!sharedPreferences.contains(string = d.y.a())) {
                        return null;
                    }
                    String string2 = e.a(string, "", String.class, sharedPreferences, false);
                    if (!StringUtils.isValidString(string2)) break block8;
                    if (string2.equals((Object)"1")) break block9;
                    boolean bl2 = string2.equalsIgnoreCase("true");
                    bl = false;
                    if (!bl2) break block10;
                }
                bl = true;
            }
            return bl;
        }
        Integer n2 = e.a(string, Integer.MAX_VALUE, Integer.class, sharedPreferences, false);
        if (n2 != null && n2 != Integer.MAX_VALUE) {
            int n3 = n2;
            boolean bl = false;
            if (n3 > 0) {
                bl = true;
            }
            return bl;
        }
        Long l2 = e.a(string, Long.MAX_VALUE, Long.class, sharedPreferences, false);
        if (l2 != null && l2 != Long.MAX_VALUE) {
            long l3 = l2 LCMP 0L;
            boolean bl = false;
            if (l3 > 0) {
                bl = true;
            }
            return bl;
        }
        return e.a(string, false, Boolean.class, sharedPreferences, false);
    }

    public static class com.applovin.impl.mediation.b.b$a {
        private final JSONObject a;
        private final JSONObject b;
        private final JSONObject c;
        private final JSONObject d;
        private final JSONObject e;
        private final JSONObject f;
        private final JSONObject g;

        com.applovin.impl.mediation.b.b$a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5, JSONObject jSONObject6, JSONObject jSONObject7) {
            this.a = jSONObject;
            this.b = jSONObject2;
            this.c = jSONObject3;
            this.d = jSONObject4;
            this.e = jSONObject5;
            this.f = jSONObject6;
            this.g = jSONObject7;
        }

        public static a a() {
            return new a();
        }

        public static class a {
            private JSONObject a;
            private JSONObject b;
            private JSONObject c;
            private JSONObject d;
            private JSONObject e;
            private JSONObject f;
            private JSONObject g;

            a() {
            }

            public a a(JSONObject jSONObject) {
                this.a = jSONObject;
                return this;
            }

            public com.applovin.impl.mediation.b.b$a a() {
                com.applovin.impl.mediation.b.b$a a2 = new com.applovin.impl.mediation.b.b$a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
                return a2;
            }

            public a b(JSONObject jSONObject) {
                this.b = jSONObject;
                return this;
            }

            public a c(JSONObject jSONObject) {
                this.e = jSONObject;
                return this;
            }

            public a d(JSONObject jSONObject) {
                this.g = jSONObject;
                return this;
            }

            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("S2SApiService.Extensions.Builder(bidRequestExtObject=");
                stringBuilder.append((Object)this.a);
                stringBuilder.append(", impExtObject=");
                stringBuilder.append((Object)this.b);
                stringBuilder.append(", appExtObject=");
                stringBuilder.append((Object)this.c);
                stringBuilder.append(", deviceExtObject=");
                stringBuilder.append((Object)this.d);
                stringBuilder.append(", userExtObject=");
                stringBuilder.append((Object)this.e);
                stringBuilder.append(", sourceExtObject=");
                stringBuilder.append((Object)this.f);
                stringBuilder.append(", regsExtObject=");
                stringBuilder.append((Object)this.g);
                stringBuilder.append(")");
                return stringBuilder.toString();
            }
        }

    }

}

