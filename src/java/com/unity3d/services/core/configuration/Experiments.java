/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.managers.ScarBiddingManagerType
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.unity3d.services.core.configuration;

import com.unity3d.services.ads.gmascar.managers.ScarBiddingManagerType;
import com.unity3d.services.core.configuration.ExperimentsBase;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class Experiments
extends ExperimentsBase {
    private static final Set<String> NEXT_SESSION_FLAGS = new HashSet((Collection)Collections.singletonList((Object)"tsi_prw"));
    private final JSONObject _experimentData;

    public Experiments() {
        this(null);
    }

    public Experiments(JSONObject jSONObject) {
        if (jSONObject == null) {
            this._experimentData = new JSONObject();
            return;
        }
        this._experimentData = jSONObject;
    }

    public JSONObject getCurrentSessionExperiments() {
        if (this._experimentData == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator iterator = this._experimentData.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            if (NEXT_SESSION_FLAGS.contains((Object)string)) continue;
            hashMap.put((Object)string, (Object)String.valueOf((boolean)this._experimentData.optBoolean(string)));
        }
        return new JSONObject((Map)hashMap);
    }

    public Map<String, String> getExperimentTags() {
        HashMap hashMap = new HashMap();
        Iterator iterator = this._experimentData.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            hashMap.put((Object)string, (Object)String.valueOf((Object)this._experimentData.opt(string)));
        }
        return hashMap;
    }

    public JSONObject getExperimentsAsJson() {
        return this._experimentData;
    }

    public JSONObject getNextSessionExperiments() {
        if (this._experimentData == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator iterator = this._experimentData.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            if (!NEXT_SESSION_FLAGS.contains((Object)string)) continue;
            hashMap.put((Object)string, (Object)String.valueOf((boolean)this._experimentData.optBoolean(string)));
        }
        return new JSONObject((Map)hashMap);
    }

    public String getScarBiddingManager() {
        return this._experimentData.optString("scar_bm", ScarBiddingManagerType.DISABLED.getName());
    }

    public boolean isCaptureHDRCapabilitiesEnabled() {
        return this._experimentData.optBoolean("hdrc", false);
    }

    public boolean isJetpackLifecycle() {
        return this._experimentData.optBoolean("gjl", false);
    }

    public boolean isNativeLoadTimeoutDisabled() {
        return this._experimentData.optBoolean("nltd", false);
    }

    public boolean isNativeShowTimeoutDisabled() {
        return this._experimentData.optBoolean("nstd", false);
    }

    public boolean isNativeWebViewCacheEnabled() {
        return this._experimentData.optBoolean("nwc", false);
    }

    public boolean isOkHttpEnabled() {
        return this._experimentData.optBoolean("okhttp", false);
    }

    public boolean isPCCheckEnabled() {
        return this._experimentData.optBoolean("pc_check", false);
    }

    public boolean isScarBannerHbEnabled() {
        return this._experimentData.optBoolean("scar_bn", false);
    }

    public boolean isScarInitEnabled() {
        return this._experimentData.optBoolean("scar_init", false);
    }

    public boolean isWebAssetAdCaching() {
        return this._experimentData.optBoolean("wac", false);
    }

    public boolean isWebGestureNotRequired() {
        return this._experimentData.optBoolean("wgr", false);
    }

    public boolean isWebMessageEnabled() {
        return this._experimentData.optBoolean("jwm", false);
    }

    public boolean isWebViewAsyncDownloadEnabled() {
        return this._experimentData.optBoolean("wad", false);
    }

    public boolean shouldNativeTokenAwaitPrivacy() {
        return this._experimentData.optBoolean("tsi_prw", false);
    }
}

