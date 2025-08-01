/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.hardware.Sensor
 *  android.hardware.SensorEvent
 *  android.hardware.SensorEventListener
 *  com.bytedance.sdk.openadsdk.l.g
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.l;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.bytedance.sdk.openadsdk.l.d;
import com.bytedance.sdk.openadsdk.l.f;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.l.i;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class e {
    private Context a;
    private WeakReference<g> b;
    private Map<String, a> c = new HashMap();
    private SensorEventListener d = new SensorEventListener(){

        public void onAccuracyChanged(Sensor sensor, int n2) {
        }

        /*
         * Exception decompiling
         */
        public void onSensorChanged(SensorEvent var1) {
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
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
    };
    private SensorEventListener e = new SensorEventListener(){

        public void onAccuracyChanged(Sensor sensor, int n2) {
        }

        /*
         * Exception decompiling
         */
        public void onSensorChanged(SensorEvent var1) {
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
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
    };

    public e(g g2) {
        this.a = g2.a();
        this.b = new WeakReference((Object)g2);
        this.c();
    }

    private void c() {
        this.c.put((Object)"adInfo", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) {
                g g2 = e.this.d();
                if (g2 != null) {
                    return g2.n();
                }
                return null;
            }
        });
        this.c.put((Object)"appInfo", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("appName", (Object)"playable_sdk");
                jSONObject2.put("playableSdkEdition", (Object)"5.2.2");
                JSONArray jSONArray = new JSONArray();
                Iterator iterator = e.this.a().iterator();
                while (iterator.hasNext()) {
                    jSONArray.put((Object)((String)iterator.next()));
                }
                jSONObject2.put("supportList", (Object)jSONArray);
                g g2 = e.this.d();
                if (g2 != null) {
                    jSONObject2.put("deviceId", (Object)g2.g());
                    jSONObject2.put("netType", (Object)g2.k());
                    jSONObject2.put("innerAppName", (Object)g2.d());
                    jSONObject2.put("appName", (Object)g2.e());
                    jSONObject2.put("appVersion", (Object)g2.f());
                    Map map = g2.b();
                    for (String string : map.keySet()) {
                        jSONObject2.put(string, map.get((Object)string));
                    }
                }
                return jSONObject2;
            }
        });
        this.c.put((Object)"playableSDKInfo", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("appName", (Object)"playable_sdk");
                jSONObject2.put("playableSdkEdition", (Object)"5.2.2");
                jSONObject2.put("os", (Object)"android");
                return jSONObject2;
            }
        });
        this.c.put((Object)"subscribe_app_ad", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.l.a a2 = e.this.e();
                if (a2 == null) {
                    return null;
                }
                a2.b(jSONObject);
                return null;
            }
        });
        this.c.put((Object)"download_app_ad", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.l.a a2 = e.this.e();
                if (a2 == null) {
                    return null;
                }
                a2.c(jSONObject);
                return null;
            }
        });
        this.c.put((Object)"isViewable", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return new JSONObject();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("viewStatus", g2.i());
                return jSONObject2;
            }
        });
        this.c.put((Object)"getVolume", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return new JSONObject();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("endcard_mute", g2.h());
                return jSONObject2;
            }
        });
        this.c.put((Object)"getScreenSize", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return new JSONObject();
                }
                return g2.m();
            }
        });
        this.c.put((Object)"start_accelerometer_observer", (Object)new a(){

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            @Override
            public JSONObject a(JSONObject var1_1) throws Throwable {
                var2_2 = new JSONObject();
                var3_3 = 2;
                if (var1_1 == null) ** GOTO lbl6
                try {
                    var3_3 = var1_1.optInt("interval_android", var3_3);
lbl6: // 2 sources:
                    i.a(e.c(e.this), e.d(e.this), var3_3);
                    var2_2.put("code", 0);
                    return var2_2;
                }
                catch (Throwable var4_4) {
                    f.a("PlayableJsBridge", "invoke start_accelerometer_observer error", var4_4);
                    var2_2.put("code", -2);
                    var2_2.put("codeMsg", (Object)var4_4.toString());
                    return var2_2;
                }
            }
        });
        this.c.put((Object)"close_accelerometer_observer", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    i.a(e.this.a, e.this.d);
                    jSONObject2.put("code", 0);
                    return jSONObject2;
                }
                catch (Throwable throwable) {
                    f.a("PlayableJsBridge", "invoke close_accelerometer_observer error", throwable);
                    jSONObject2.put("code", -2);
                    jSONObject2.put("codeMsg", (Object)throwable.toString());
                    return jSONObject2;
                }
            }
        });
        this.c.put((Object)"start_gyro_observer", (Object)new a(){

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            @Override
            public JSONObject a(JSONObject var1_1) throws Throwable {
                var2_2 = new JSONObject();
                var3_3 = 2;
                if (var1_1 == null) ** GOTO lbl6
                try {
                    var3_3 = var1_1.optInt("interval_android", var3_3);
lbl6: // 2 sources:
                    i.b(e.c(e.this), e.e(e.this), var3_3);
                    var2_2.put("code", 0);
                    return var2_2;
                }
                catch (Throwable var4_4) {
                    f.a("PlayableJsBridge", "invoke start_gyro_observer error", var4_4);
                    var2_2.put("code", -2);
                    var2_2.put("codeMsg", (Object)var4_4.toString());
                    return var2_2;
                }
            }
        });
        this.c.put((Object)"close_gyro_observer", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    i.a(e.this.a, e.this.e);
                    jSONObject2.put("code", 0);
                    return jSONObject2;
                }
                catch (Throwable throwable) {
                    f.a("PlayableJsBridge", "invoke close_gyro_observer error", throwable);
                    jSONObject2.put("code", -2);
                    jSONObject2.put("codeMsg", (Object)throwable.toString());
                    return jSONObject2;
                }
            }
        });
        this.c.put((Object)"device_shake", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    i.a(e.this.a);
                    jSONObject2.put("code", 0);
                    return jSONObject2;
                }
                catch (Throwable throwable) {
                    f.a("PlayableJsBridge", "invoke device_shake error", throwable);
                    jSONObject2.put("code", -2);
                    jSONObject2.put("codeMsg", (Object)throwable.toString());
                    return jSONObject2;
                }
            }
        });
        this.c.put((Object)"playable_style", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 != null) {
                    return g2.c();
                }
                return null;
            }
        });
        this.c.put((Object)"sendReward", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 != null) {
                    g2.p();
                }
                return null;
            }
        });
        this.c.put((Object)"webview_time_track", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                return null;
            }
        });
        this.c.put((Object)"playable_event", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return null;
                }
                if (jSONObject == null) {
                    return null;
                }
                g2.b(jSONObject.optString("event", null), jSONObject.optJSONObject("params"));
                return null;
            }
        });
        this.c.put((Object)"reportAd", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return null;
                }
                g2.c(jSONObject);
                return null;
            }
        });
        this.c.put((Object)"close", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return null;
                }
                g2.d(jSONObject);
                return null;
            }
        });
        this.c.put((Object)"openAdLandPageLinks", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return null;
                }
                g2.e(jSONObject);
                return null;
            }
        });
        this.c.put((Object)"get_viewport", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return null;
                }
                return g2.o();
            }
        });
        this.c.put((Object)"jssdk_load_finish", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return null;
                }
                g2.s();
                return null;
            }
        });
        this.c.put((Object)"material_render_result", (Object)new a(){

            @Override
            public JSONObject a(JSONObject jSONObject) throws Throwable {
                g g2 = e.this.d();
                if (g2 == null) {
                    return null;
                }
                g2.b(jSONObject);
                return null;
            }
        });
    }

    private g d() {
        WeakReference<g> weakReference = this.b;
        if (weakReference == null) {
            return null;
        }
        return (g)weakReference.get();
    }

    private com.bytedance.sdk.openadsdk.l.a e() {
        g g2 = this.d();
        if (g2 == null) {
            return null;
        }
        return g2.l();
    }

    public Set<String> a() {
        return this.c.keySet();
    }

    public JSONObject a(String string, JSONObject jSONObject) {
        a a2;
        block3 : {
            try {
                a2 = (a)this.c.get((Object)string);
                if (a2 != null) break block3;
                return null;
            }
            catch (Throwable throwable) {
                f.a("PlayableJsBridge", "invoke error", throwable);
                return null;
            }
        }
        JSONObject jSONObject2 = a2.a(jSONObject);
        return jSONObject2;
    }

    public void b() {
        i.a(this.a, this.d);
        i.a(this.a, this.e);
    }

    static interface a {
        public JSONObject a(JSONObject var1) throws Throwable;
    }

}

