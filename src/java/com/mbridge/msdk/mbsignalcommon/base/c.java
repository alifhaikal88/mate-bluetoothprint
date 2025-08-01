/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.mbsignalcommon.base;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.mbsignalcommon.base.a;

public final class c
implements a {
    @Override
    public final boolean a(String string) {
        String string2;
        if (!TextUtils.isEmpty((CharSequence)string) && !TextUtils.isEmpty((CharSequence)(string2 = Uri.parse((String)string).getScheme())) && string2.equals((Object)"intent")) {
            return com.mbridge.msdk.click.b.d(b.d().g(), string);
        }
        return false;
    }
}

