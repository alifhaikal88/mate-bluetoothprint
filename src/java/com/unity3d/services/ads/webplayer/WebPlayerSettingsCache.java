/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  org.json.JSONObject
 */
package com.unity3d.services.ads.webplayer;

import java.util.HashMap;
import org.json.JSONObject;

public class WebPlayerSettingsCache {
    private static WebPlayerSettingsCache instance;
    private HashMap<String, JSONObject> _webPlayerEventSettings = new HashMap();
    private HashMap<String, JSONObject> _webPlayerSettings = new HashMap();
    private HashMap<String, JSONObject> _webSettings = new HashMap();

    public static WebPlayerSettingsCache getInstance() {
        if (instance == null) {
            instance = new WebPlayerSettingsCache();
        }
        return instance;
    }

    public void addWebPlayerEventSettings(String string, JSONObject jSONObject) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            this._webPlayerEventSettings.put((Object)string, (Object)jSONObject);
            return;
        }
    }

    public void addWebPlayerSettings(String string, JSONObject jSONObject) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            this._webPlayerSettings.put((Object)string, (Object)jSONObject);
            return;
        }
    }

    public void addWebSettings(String string, JSONObject jSONObject) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            this._webSettings.put((Object)string, (Object)jSONObject);
            return;
        }
    }

    public JSONObject getWebPlayerEventSettings(String string) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            block4 : {
                if (!this._webPlayerEventSettings.containsKey((Object)string)) break block4;
                JSONObject jSONObject = (JSONObject)this._webPlayerEventSettings.get((Object)string);
                return jSONObject;
            }
            JSONObject jSONObject = new JSONObject();
            return jSONObject;
        }
    }

    public JSONObject getWebPlayerSettings(String string) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            block4 : {
                if (!this._webPlayerSettings.containsKey((Object)string)) break block4;
                JSONObject jSONObject = (JSONObject)this._webPlayerSettings.get((Object)string);
                return jSONObject;
            }
            JSONObject jSONObject = new JSONObject();
            return jSONObject;
        }
    }

    public JSONObject getWebSettings(String string) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            block4 : {
                if (!this._webSettings.containsKey((Object)string)) break block4;
                JSONObject jSONObject = (JSONObject)this._webSettings.get((Object)string);
                return jSONObject;
            }
            JSONObject jSONObject = new JSONObject();
            return jSONObject;
        }
    }

    public void removeWebPlayerEventSettings(String string) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            if (this._webPlayerEventSettings.containsKey((Object)string)) {
                this._webPlayerEventSettings.remove((Object)string);
            }
            return;
        }
    }

    public void removeWebPlayerSettings(String string) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            if (this._webPlayerSettings.containsKey((Object)string)) {
                this._webPlayerSettings.remove((Object)string);
            }
            return;
        }
    }

    public void removeWebSettings(String string) {
        WebPlayerSettingsCache webPlayerSettingsCache = this;
        synchronized (webPlayerSettingsCache) {
            if (this._webSettings.containsKey((Object)string)) {
                this._webSettings.remove((Object)string);
            }
            return;
        }
    }
}

