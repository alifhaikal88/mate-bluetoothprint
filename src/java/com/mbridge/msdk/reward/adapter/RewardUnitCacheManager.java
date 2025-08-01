/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.system.NoProGuard
 *  com.mbridge.msdk.videocommon.d.c
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.videocommon.d.c;
import java.util.concurrent.ConcurrentHashMap;

public final class RewardUnitCacheManager
implements NoProGuard {
    private static final String TAG = "RewardUnitCacheManager";
    private ConcurrentHashMap<String, c> rewardUnitSettings = new ConcurrentHashMap();

    private RewardUnitCacheManager() {
    }

    public static RewardUnitCacheManager getInstance() {
        return a.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void add(String string, String string2, c c2) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("_");
            stringBuilder.append(string2);
            String string3 = stringBuilder.toString();
            if (c2 != null && this.rewardUnitSettings.containsKey((Object)string3)) {
                this.rewardUnitSettings.remove((Object)string3);
            }
            this.rewardUnitSettings.put((Object)string3, (Object)c2);
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    public final c get(String string, String string2) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("_");
            stringBuilder.append(string2);
            String string3 = stringBuilder.toString();
            c c2 = (c)this.rewardUnitSettings.remove((Object)string3);
            return c2;
        }
        catch (Exception exception) {
            try {
                aa.d((String)TAG, (String)exception.getMessage());
            }
            catch (Throwable throwable) {}
        }
        return null;
    }

    private static final class a {
        private static final RewardUnitCacheManager a = new RewardUnitCacheManager();
    }

}

