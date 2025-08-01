/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.same.net.g;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.g.b;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;

public class f
extends b {
    public f(Context context) {
        super(context);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public void addExtraParams(String var1_1, d var2_2) {
        block5 : {
            var5_3 = af.f();
            var6_4 = af.g();
            if (var2_2 == null) break block5;
            var2_2.a("misk_spt", String.valueOf((int)var5_3));
            if (TextUtils.isEmpty((CharSequence)var6_4)) break block5;
            var2_2.a("misk_spt_det", var6_4);
        }
lbl9: // 2 sources:
        do {
            super.addExtraParams(var1_1, var2_2);
            return;
            break;
        } while (true);
        {
            catch (Throwable var4_5) {
            }
            catch (Exception var3_6) {}
            {
                aa.a("CampaignRequest", var3_6.getMessage());
                ** continue;
            }
        }
        super.addExtraParams(var1_1, var2_2);
        throw var4_5;
    }
}

