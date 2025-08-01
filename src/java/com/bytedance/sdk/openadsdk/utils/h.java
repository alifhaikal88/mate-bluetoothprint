/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.Closeable
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.c;
import com.bytedance.sdk.component.utils.l;
import java.io.Closeable;
import java.io.File;

public class h {
    private static String a;

    public static String a() {
        if (TextUtils.isEmpty((CharSequence)a)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object)c.a().getCacheDir());
            stringBuilder.append(File.separator);
            stringBuilder.append("proxy_cache");
            a = stringBuilder.toString();
        }
        return a;
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
                return;
            }
            catch (Throwable throwable) {
                l.c(throwable.getMessage());
            }
        }
    }
}

