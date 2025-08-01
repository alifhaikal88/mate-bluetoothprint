/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.u
 *  com.mbridge.msdk.system.NoProGuard
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.out;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.system.NoProGuard;
import java.util.concurrent.ConcurrentHashMap;

public class CustomInfoManager
implements NoProGuard {
    private static CustomInfoManager INSTANCE;
    private static String TAG = "CustomInfoManager";
    public static final int TYPE_BID = 6;
    public static final int TYPE_BIDLOAD = 7;
    public static final int TYPE_LOAD = 8;
    private ConcurrentHashMap<String, String> infoMap = new ConcurrentHashMap();

    private CustomInfoManager() {
    }

    private String getCustomInfoByUnitId(String string, int n2) {
        boolean bl = TextUtils.isEmpty((CharSequence)string);
        String string2 = "";
        if (!bl) {
            if (n2 != 6) {
                if (n2 != 7) {
                    if (n2 != 8) {
                        return string2;
                    }
                    return (String)this.infoMap.get((Object)string);
                }
                ConcurrentHashMap<String, String> concurrentHashMap = this.infoMap;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("_bidload");
                return (String)concurrentHashMap.get((Object)stringBuilder.toString());
            }
            ConcurrentHashMap<String, String> concurrentHashMap = this.infoMap;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("_bid");
            string2 = (String)concurrentHashMap.get((Object)stringBuilder.toString());
        }
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static CustomInfoManager getInstance() {
        Class<CustomInfoManager> class_ = CustomInfoManager.class;
        synchronized (CustomInfoManager.class) {
            if (INSTANCE != null) return INSTANCE;
            class_ = CustomInfoManager.class;
            synchronized (CustomInfoManager.class) {
                if (INSTANCE != null) return INSTANCE;
                INSTANCE = new CustomInfoManager();
                // ** MonitorExit[var3] (shouldn't be in output)
                return INSTANCE;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String getCustomInfoByUnitId(String string, String string2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return "";
        }
        try {
            Uri uri = Uri.parse((String)string2);
            if (uri == null) return "";
            String string3 = uri.getHost();
            String string4 = uri.getPath();
            boolean bl = TextUtils.isEmpty((CharSequence)string3);
            if (!bl && string3.contains((CharSequence)"hb") && !TextUtils.isEmpty((CharSequence)string4) && string4.contains((CharSequence)"bid")) {
                return this.getCustomInfoByUnitId(string, 6);
            }
            if (!TextUtils.isEmpty((CharSequence)string3) && string3.contains((CharSequence)"hb") && !TextUtils.isEmpty((CharSequence)string4) && string4.contains((CharSequence)"load")) {
                return this.getCustomInfoByUnitId(string, 7);
            }
            if (TextUtils.isEmpty((CharSequence)string4)) return "";
            if (!string4.contains((CharSequence)"v3")) return "";
            return this.getCustomInfoByUnitId(string, 8);
        }
        catch (Throwable throwable) {
            aa.b((String)TAG, (String)"Exception", (Throwable)throwable);
        }
        return "";
    }

    public void setCustomInfo(String string, int n2, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string) && string2 != null) {
            String string3 = u.a((String)string2);
            if (n2 != 6) {
                if (n2 != 7) {
                    if (n2 != 8) {
                        return;
                    }
                    this.infoMap.put((Object)string, (Object)string3);
                    return;
                }
                ConcurrentHashMap<String, String> concurrentHashMap = this.infoMap;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("_bidload");
                concurrentHashMap.put((Object)stringBuilder.toString(), (Object)string3);
                return;
            }
            ConcurrentHashMap<String, String> concurrentHashMap = this.infoMap;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("_bid");
            concurrentHashMap.put((Object)stringBuilder.toString(), (Object)string3);
        }
    }
}

