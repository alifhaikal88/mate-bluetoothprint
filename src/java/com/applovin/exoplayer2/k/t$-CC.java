/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.k;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;

public final class t$-CC {
    public static /* synthetic */ boolean $r8$lambda$7QizEFvtPzToGjivLhxq10nZY5E(String string) {
        return t$-CC.a(string);
    }

    public static /* synthetic */ boolean a(String string) {
        boolean bl;
        block6 : {
            String string2;
            block7 : {
                if (string == null) {
                    return false;
                }
                string2 = Ascii.toLowerCase(string);
                boolean bl2 = TextUtils.isEmpty((CharSequence)string2);
                bl = false;
                if (bl2) break block6;
                if (!string2.contains((CharSequence)"text")) break block7;
                boolean bl3 = string2.contains((CharSequence)"text/vtt");
                bl = false;
                if (!bl3) break block6;
            }
            boolean bl4 = string2.contains((CharSequence)"html");
            bl = false;
            if (!bl4) {
                boolean bl5 = string2.contains((CharSequence)"xml");
                bl = false;
                if (!bl5) {
                    bl = true;
                }
            }
        }
        return bl;
    }
}

