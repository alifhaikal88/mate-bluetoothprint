/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.o
 *  java.io.ByteArrayInputStream
 *  java.io.File
 *  java.io.InputStream
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicLong
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.network;

import android.content.Context;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.f;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.u;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

public class h
extends d {
    private static final long a = TimeUnit.SECONDS.toMillis(5L);
    private final AtomicLong b = new AtomicLong();
    private final f c;
    private final y d;

    h(f f2, o o2) {
        super("PersistentPostbackQueueSaveTask", o2);
        this.d = o2.F();
        this.c = f2;
    }

    private void a(List<j> list) {
        JSONArray jSONArray = new JSONArray();
        for (j j2 : list) {
            try {
                jSONArray.put((Object)j2.o());
            }
            catch (Throwable throwable) {
                if (y.a()) {
                    this.d.b("PersistentPostbackQueueSaveTask", "Unable to serialize postback request to JSON.", throwable);
                }
                this.f.ag().a("PersistentPostbackQueueSaveTask", "serializePostback", throwable);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pb", (Object)jSONArray);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(jSONObject.toString().getBytes("UTF-8"));
            u u2 = this.f.S();
            u2.a((InputStream)byteArrayInputStream, u2.a("persistent_postback_cache.json", o.au()));
            if (y.a()) {
                this.d.b("PersistentPostbackQueueSaveTask", "Wrote updated postback queue to disk.");
                return;
            }
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.d.b("PersistentPostbackQueueSaveTask", "Failed to persist postbacks", throwable);
            }
            this.f.ag().a("PersistentPostbackQueueSaveTask", "serializePostbackQueue", throwable);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    ArrayList<j> a(int var1_1) {
        var2_2 = new ArrayList();
        var4_3 = this.f.S();
        if (!var4_3.b("persistent_postback_cache.json", o.au()) || !StringUtils.isValidString(var7_4 = var4_3.a(var4_3.a("persistent_postback_cache.json", o.au())))) return var2_2;
        var8_5 = new JSONObject(var7_4).getJSONArray("pb");
        var9_6 = y.a();
        if (!var9_6) ** GOTO lbl15
        var25_7 = this.d;
        var26_8 = new StringBuilder();
        var26_8.append("Deserializing ");
        var26_8.append(var8_5.length());
        var26_8.append(" postback(s).");
        var25_7.b("PersistentPostbackQueueSaveTask", var26_8.toString());
lbl15: // 2 sources:
        var2_2.ensureCapacity(Math.max((int)1, (int)var8_5.length()));
        var10_9 = (Integer)this.f.a(b.dm);
        var11_10 = 0;
        do {
            block13 : {
                if (var11_10 >= var8_5.length() || (var17_11 = var2_2.size()) >= var1_1) ** GOTO lbl-1000
                try {
                    var18_12 = new j(var8_5.getJSONObject(var11_10), this.f);
                    if (var18_12.l() < var10_9) {
                        var2_2.add((Object)var18_12);
                    } else if (y.a()) {
                        var20_14 = this.d;
                        var21_15 = new StringBuilder();
                        var21_15.append("Skipping deserialization because maximum attempt count exceeded for postback: ");
                        var21_15.append((Object)var18_12);
                        var20_14.b("PersistentPostbackQueueSaveTask", var21_15.toString());
                    }
                    break block13;
                }
                catch (Throwable var19_13) {
                    if (y.a()) {
                        this.d.b("PersistentPostbackQueueSaveTask", "Unable to deserialize postback request from json", var19_13);
                    }
                    this.f.ag().a("PersistentPostbackQueueSaveTask", "deserializePostback", var19_13);
                }
                break block13;
lbl-1000: // 1 sources:
                {
                    if (!y.a()) return var2_2;
                    var12_16 = this.d;
                    var13_17 = new StringBuilder();
                    var13_17.append("Successfully loaded postback queue with ");
                    var13_17.append(var2_2.size());
                    var13_17.append(" postback(s).");
                    var12_16.b("PersistentPostbackQueueSaveTask", var13_17.toString());
                    return var2_2;
                }
                {
                    catch (Throwable var3_18) {
                        if (y.a()) {
                            this.d.b("PersistentPostbackQueueSaveTask", "Failed to deserialize postback queue", var3_18);
                        }
                        this.f.ag().a("PersistentPostbackQueueSaveTask", "deserializePostbackQueue", var3_18);
                    }
                }
                return var2_2;
            }
            ++var11_10;
        } while (true);
    }

    void a() {
        this.b.set(System.currentTimeMillis());
        this.f.G().a((d)this, r.b.e, a);
    }

    public void run() {
        if (this.c.a() > this.b.get()) {
            this.a(this.c.b());
        }
        this.a();
    }
}

