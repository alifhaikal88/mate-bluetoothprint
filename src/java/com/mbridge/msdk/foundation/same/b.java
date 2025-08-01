/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.same;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;

public final class b {
    public static int a(CampaignEx campaignEx, String string) {
        if (campaignEx == null) {
            return -1;
        }
        try {
            int n2 = !TextUtils.isEmpty((CharSequence)campaignEx.getMof_template_url()) ? af.l(campaignEx.getMof_template_url()) : af.l(string);
            return n2;
        }
        catch (Exception exception) {
            aa.d("SameTools", exception.getMessage());
            return -1;
        }
    }
}

