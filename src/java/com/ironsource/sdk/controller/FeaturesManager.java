/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import com.ironsource.sdk.utils.SDKUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class FeaturesManager {
    private static volatile FeaturesManager a;
    private Map<String, ?> b;
    private final ArrayList<String> c = new ArrayList<String>(this){
        private /* synthetic */ FeaturesManager a;
        {
            this.a = featuresManager;
            this.add((Object)"webviewperad-v1");
            this.add((Object)"noPackagesInstallationPolling");
            this.add((Object)"removeViewOnDestroy");
            this.add((Object)"bannerMultipleInstances");
            this.add((Object)"lastUpdateTimeRemoval");
            this.add((Object)"isnFileSystemAPI");
            this.add((Object)"controlActivityLifecycle");
            this.add((Object)"bannersOpenMeasurement");
            this.add((Object)"initRecovery");
        }
    };

    private FeaturesManager() {
        if (a == null) {
            this.b = new HashMap();
            return;
        }
        throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static FeaturesManager getInstance() {
        if (a != null) return a;
        Class<FeaturesManager> class_ = FeaturesManager.class;
        synchronized (FeaturesManager.class) {
            if (a != null) return a;
            a = new FeaturesManager();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    final ArrayList<String> a() {
        return new ArrayList(this.c);
    }

    public JSONObject getDataManagerConfig() {
        JSONObject jSONObject = SDKUtils.getNetworkConfiguration();
        if (jSONObject.has("dataManager")) {
            return jSONObject.optJSONObject("dataManager");
        }
        return new JSONObject();
    }

    public int getDebugMode() {
        Integer n2 = 0;
        try {
            if (this.b.containsKey((Object)"debugMode")) {
                Integer n3;
                n2 = n3 = (Integer)this.b.get((Object)"debugMode");
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (n2 != null) {
            return n2;
        }
        return 0;
    }

    public int getInitRecoverTrials() {
        JSONObject jSONObject = SDKUtils.getNetworkConfiguration().optJSONObject("init");
        if (jSONObject != null) {
            return jSONObject.optInt("recoverTrials", 0);
        }
        return 0;
    }

    public void updateDebugConfigurations(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.b = map;
    }

}

