/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Color
 *  com.applovin.impl.sdk.array.ArrayDirectDownloadAd
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk;

import android.graphics.Color;
import com.applovin.impl.sdk.a.a;
import com.applovin.impl.sdk.array.ArrayDirectDownloadAd;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.List;
import org.json.JSONObject;

public abstract class AppLovinAdBase
implements a,
ArrayDirectDownloadAd {
    protected final JSONObject adObject;
    protected final Object adObjectLock;
    private final long createdAtMillis;
    protected final JSONObject fullResponse;
    protected final Object fullResponseLock;
    protected final o sdk;

    protected AppLovinAdBase(JSONObject jSONObject, JSONObject jSONObject2, o o2) {
        if (jSONObject != null) {
            if (jSONObject2 != null) {
                if (o2 != null) {
                    this.adObject = jSONObject;
                    this.fullResponse = jSONObject2;
                    this.sdk = o2;
                    this.adObjectLock = new Object();
                    this.fullResponseLock = new Object();
                    this.createdAtMillis = System.currentTimeMillis();
                    return;
                }
                throw new IllegalArgumentException("No sdk specified");
            }
            throw new IllegalArgumentException("No response specified");
        }
        throw new IllegalArgumentException("No ad object specified");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected boolean containsKeyForAdObject(String string) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return this.adObject.has(string);
        }
    }

    public abstract long getAdIdNumber();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected boolean getBooleanFromAdObject(String string, Boolean bl) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return JsonUtils.getBoolean((JSONObject)this.adObject, (String)string, (Boolean)bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected boolean getBooleanFromFullResponse(String string, boolean bl) {
        Object object;
        Object object2 = object = this.fullResponseLock;
        synchronized (object2) {
            return JsonUtils.getBoolean((JSONObject)this.fullResponse, (String)string, (Boolean)bl);
        }
    }

    public String getClCode() {
        String string = this.getStringFromAdObject("clcode", "");
        if (StringUtils.isValidString(string)) {
            return string;
        }
        return this.getStringFromFullResponse("clcode", "");
    }

    protected int getColorFromAdObject(String string, int n2) {
        String string2 = this.getStringFromAdObject(string, null);
        if (StringUtils.isValidString(string2)) {
            n2 = Color.parseColor((String)string2);
        }
        return n2;
    }

    public long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public String getDspName() {
        return this.getStringFromFullResponse("dsp_name", "");
    }

    public long getFetchLatencyMillis() {
        return this.getLongFromFullResponse("ad_fetch_latency_millis", -1L);
    }

    public long getFetchResponseSize() {
        return this.getLongFromFullResponse("ad_fetch_response_size", -1L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected float getFloatFromAdObject(String string, float f2) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return JsonUtils.getFloat((JSONObject)this.adObject, (String)string, (float)f2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected float getFloatFromFullResponse(String string, float f2) {
        Object object;
        Object object2 = object = this.fullResponseLock;
        synchronized (object2) {
            return JsonUtils.getFloat((JSONObject)this.fullResponse, (String)string, (float)f2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected int getIntFromAdObject(String string, int n2) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return JsonUtils.getInt((JSONObject)this.adObject, (String)string, (int)n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected int getIntFromFullResponse(String string, int n2) {
        Object object;
        Object object2 = object = this.fullResponseLock;
        synchronized (object2) {
            return JsonUtils.getInt((JSONObject)this.fullResponse, (String)string, (int)n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected List<Integer> getIntegerListFromAdObject(String string, List<Integer> list) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return JsonUtils.getIntegerList((JSONObject)this.adObject, (String)string, list);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected JSONObject getJsonObjectFromAdObject(String string, JSONObject jSONObject) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return JsonUtils.getJSONObject((JSONObject)this.adObject, (String)string, (JSONObject)jSONObject);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected JSONObject getJsonObjectFromFullResponse(String string, JSONObject jSONObject) {
        Object object;
        Object object2 = object = this.fullResponseLock;
        synchronized (object2) {
            return JsonUtils.getJSONObject((JSONObject)this.fullResponse, (String)string, (JSONObject)jSONObject);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected long getLongFromAdObject(String string, long l2) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return JsonUtils.getLong((JSONObject)this.adObject, (String)string, (long)l2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected long getLongFromFullResponse(String string, long l2) {
        Object object;
        Object object2 = object = this.fullResponseLock;
        synchronized (object2) {
            return JsonUtils.getLong((JSONObject)this.fullResponse, (String)string, (long)l2);
        }
    }

    public String getPrimaryKey() {
        return this.getStringFromAdObject("pk", "NA");
    }

    public o getSdk() {
        return this.sdk;
    }

    public String getSecondaryKey1() {
        return this.getStringFromAdObject("sk1", null);
    }

    public String getSecondaryKey2() {
        return this.getStringFromAdObject("sk2", null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected String getStringFromAdObject(String string, String string2) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return JsonUtils.getString((JSONObject)this.adObject, (String)string, (String)string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected String getStringFromFullResponse(String string, String string2) {
        Object object;
        Object object2 = object = this.fullResponseLock;
        synchronized (object2) {
            return JsonUtils.getString((JSONObject)this.fullResponse, (String)string, (String)string2);
        }
    }
}

