/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.mbridge.msdk.videocommon.download;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.concurrent.atomic.AtomicBoolean;

public final class l {
    private AtomicBoolean a;
    private AtomicBoolean b;

    private l() {
    }

    public static l a() {
        return a.a;
    }

    public final int a(String string2, int n2) {
        try {
            int n3 = ac.a().a(string2, n2);
            return n3;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("getRewardVideoCampaignRequestTimeout error: ");
                stringBuilder.append(exception.getMessage());
                aa.d("RewardVideoRefactorManager", stringBuilder.toString());
            }
            return n2;
        }
    }

    public final boolean a(int n2) {
        block5 : {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("isRewardVideoRefactor adType: ");
                stringBuilder.append(n2);
                stringBuilder.append(", key: REWARD_VIDEO_REFACTOR_FOR_LOAD");
                aa.b("RewardVideoRefactorManager", stringBuilder.toString());
            }
            if (n2 != 94 && n2 != 287) {
                return false;
            }
            AtomicBoolean atomicBoolean = this.a;
            if (atomicBoolean != null) {
                return atomicBoolean.get();
            }
            try {
                this.a = new AtomicBoolean(ac.a().a("r_v_r_f_l", false));
            }
            catch (Exception exception) {
                this.a = new AtomicBoolean(false);
                if (!MBridgeConstans.DEBUG) break block5;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("isRewardVideoRefactor error: ");
                stringBuilder.append(exception.getMessage());
                aa.d("RewardVideoRefactorManager", stringBuilder.toString());
            }
        }
        return this.a.get();
    }

    public final boolean b(int n2) {
        block5 : {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("isRewardVideoRefactor adType: ");
                stringBuilder.append(n2);
                stringBuilder.append(", key: REWARD_VIDEO_REFACTOR_FOR_CAMPAIGN_REQUEST");
                aa.b("RewardVideoRefactorManager", stringBuilder.toString());
            }
            if (n2 != 94 && n2 != 287) {
                return false;
            }
            AtomicBoolean atomicBoolean = this.b;
            if (atomicBoolean != null) {
                return atomicBoolean.get();
            }
            try {
                this.b = new AtomicBoolean(ac.a().a("r_v_r_f_c_r", false));
            }
            catch (Exception exception) {
                this.b = new AtomicBoolean(false);
                if (!MBridgeConstans.DEBUG) break block5;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("isRewardVideoRefactor error: ");
                stringBuilder.append(exception.getMessage());
                aa.d("RewardVideoRefactorManager", stringBuilder.toString());
            }
        }
        return this.b.get();
    }

    private static final class a {
        private static final l a = new l();
    }

}

