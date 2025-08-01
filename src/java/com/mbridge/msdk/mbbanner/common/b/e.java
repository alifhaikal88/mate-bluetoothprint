/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.videocommon.download.g
 *  com.mbridge.msdk.videocommon.download.g$b
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.mbbanner.common.b;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbanner.common.c.b;
import com.mbridge.msdk.videocommon.download.g;

public class e
implements g.b {
    private static final String a = "e";
    private String b;
    private b c;
    private CampaignEx d;

    public e(b b2, String string, CampaignEx campaignEx) {
        this.c = b2;
        this.b = string;
        this.d = campaignEx;
    }

    public final void a(String string, String string2) {
        b b2 = this.c;
        if (b2 != null) {
            b2.a(this.b, 3, string, false, this.d);
        }
    }

    public final void a(String string, boolean bl) {
        b b2 = this.c;
        if (b2 != null) {
            b2.a(this.b, 3, string, true, this.d);
        }
    }
}

