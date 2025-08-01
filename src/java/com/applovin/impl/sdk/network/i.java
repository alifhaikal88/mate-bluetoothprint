/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.o
 *  java.io.ByteArrayInputStream
 *  java.io.File
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.network;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.network.g;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.u;
import com.applovin.impl.sdk.y;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class i
extends d {
    private final g a;
    private final y b;
    private AtomicBoolean c = new AtomicBoolean();
    private boolean d = false;

    i(g g2, o o2) {
        super("PersistentPostbackQueueSaveTaskV2", o2);
        this.a = g2;
        this.b = o2.F();
    }

    private void a(List<j> list) {
        if (this.d && list.isEmpty()) {
            return;
        }
        if (!this.c.compareAndSet(false, true)) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (j j2 : list) {
            try {
                jSONArray.put((Object)j2.o());
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to serialize postback to JSON: ");
                stringBuilder.append((Object)j2);
                y.c("PersistentPostbackQueueSaveTaskV2", stringBuilder.toString(), throwable);
                this.f.ag().a("PersistentPostbackQueueSaveTaskV2", "serializePostback", throwable);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pb", (Object)jSONArray);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(jSONObject.toString().getBytes("UTF-8"));
            u u2 = this.f.S();
            u2.a((InputStream)byteArrayInputStream, u2.a("persistent_postback_cache.json", o.au()));
            if (y.a()) {
                this.b.b("PersistentPostbackQueueSaveTaskV2", "Exported postback queue to disk.");
            }
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to export postbacks to disk: ");
            stringBuilder.append((Object)jSONArray);
            y.c("PersistentPostbackQueueSaveTaskV2", stringBuilder.toString(), throwable);
            this.f.ag().a("PersistentPostbackQueueSaveTaskV2", "serializePostbackQueue", throwable);
        }
        this.c.set(false);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public List<j> a(int var1_1) {
        var2_2 = new ArrayList();
        var3_3 = this.f.S();
        if (!var3_3.b("persistent_postback_cache.json", o.au())) {
            y.j("PersistentPostbackQueueSaveTaskV2", "Postbacks queue file does not exist.");
            return var2_2;
        }
        var4_4 = var3_3.a(var3_3.a("persistent_postback_cache.json", o.au()));
        if (TextUtils.isEmpty((CharSequence)var4_4)) {
            y.j("PersistentPostbackQueueSaveTaskV2", "Postbacks queue file has no content.");
            return var2_2;
        }
        var6_5 = new JSONObject(var4_4).getJSONArray("pb");
        if (y.a()) {
            var21_6 = this.b;
            var22_7 = new StringBuilder();
            var22_7.append("Deserializing ");
            var22_7.append(var6_5.length());
            var22_7.append(" postback(s)...");
            var21_6.b("PersistentPostbackQueueSaveTaskV2", var22_7.toString());
        }
        var2_2.ensureCapacity(Math.max((int)1, (int)var6_5.length()));
        var7_8 = (Integer)this.f.a(b.dm);
        var8_9 = 0;
        do {
            block12 : {
                if (var8_9 >= var6_5.length() || (var14_10 = var2_2.size()) >= var1_1) ** GOTO lbl-1000
                try {
                    var15_11 = new j(var6_5.getJSONObject(var8_9), this.f);
                    if (var15_11.l() < var7_8) {
                        var2_2.add((Object)var15_11);
                        break block12;
                    }
                    var17_13 = new StringBuilder();
                    var17_13.append("Skipping deserialization because maximum attempt count exceeded for postback: ");
                    var17_13.append((Object)var15_11);
                    y.j("PersistentPostbackQueueSaveTaskV2", var17_13.toString());
                }
                catch (Throwable var16_12) {
                    y.c("PersistentPostbackQueueSaveTaskV2", "Unable to deserialize postback from json", var16_12);
                    this.f.ag().a("PersistentPostbackQueueSaveTaskV2", "deserializePostback", var16_12);
                }
                break block12;
lbl-1000: // 1 sources:
                {
                    if (y.a()) {
                        var9_14 = this.b;
                        var10_15 = new StringBuilder();
                        var10_15.append("Successfully loaded postback queue with ");
                        var10_15.append(var2_2.size());
                        var10_15.append(" postback(s).");
                        var9_14.b("PersistentPostbackQueueSaveTaskV2", var10_15.toString());
                    }
                }
                {
                    catch (Throwable var5_16) {
                        y.c("PersistentPostbackQueueSaveTaskV2", "Failed to load postback queue", var5_16);
                        this.f.ag().a("PersistentPostbackQueueSaveTaskV2", "deserializePostbackQueue", var5_16);
                    }
                }
                this.d = var2_2.isEmpty();
                return var2_2;
            }
            ++var8_9;
        } while (true);
    }

    public void run() {
        this.a(this.a.a());
    }
}

