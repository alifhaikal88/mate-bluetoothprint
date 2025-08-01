/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 */
package com.unity3d.services.ads.webplayer;

import com.unity3d.services.ads.webplayer.WebPlayerView;
import java.util.HashMap;

public class WebPlayerViewCache {
    private static WebPlayerViewCache instance;
    private HashMap<String, WebPlayerView> _webPlayerMap = new HashMap();

    public static WebPlayerViewCache getInstance() {
        if (instance == null) {
            instance = new WebPlayerViewCache();
        }
        return instance;
    }

    public void addWebPlayer(String string2, WebPlayerView webPlayerView) {
        WebPlayerViewCache webPlayerViewCache = this;
        synchronized (webPlayerViewCache) {
            this._webPlayerMap.put((Object)string2, (Object)webPlayerView);
            return;
        }
    }

    public WebPlayerView getWebPlayer(String string2) {
        WebPlayerViewCache webPlayerViewCache = this;
        synchronized (webPlayerViewCache) {
            if (this._webPlayerMap.containsKey((Object)string2)) {
                WebPlayerView webPlayerView = (WebPlayerView)((Object)this._webPlayerMap.get((Object)string2));
                return webPlayerView;
            }
            return null;
        }
    }

    public void removeWebPlayer(String string2) {
        WebPlayerViewCache webPlayerViewCache = this;
        synchronized (webPlayerViewCache) {
            if (this._webPlayerMap.containsKey((Object)string2)) {
                this._webPlayerMap.remove((Object)string2);
            }
            return;
        }
    }
}

