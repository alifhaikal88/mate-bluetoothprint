/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.a.a.a;
import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.b;
import java.io.File;

public class CacheDirFactory {
    public static volatile com.bykv.vk.openvk.component.video.api.a.b MEDIA_CACHE_DIR;
    public static String ROOT_DIR;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;
    private static String a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static com.bykv.vk.openvk.component.video.api.a.b a() {
        if (MEDIA_CACHE_DIR != null) return MEDIA_CACHE_DIR;
        Class<CacheDirFactory> class_ = CacheDirFactory.class;
        synchronized (CacheDirFactory.class) {
            if (MEDIA_CACHE_DIR != null) return MEDIA_CACHE_DIR;
            MEDIA_CACHE_DIR = new a();
            MEDIA_CACHE_DIR.a(CacheDirFactory.getRootDir());
            MEDIA_CACHE_DIR.d();
            // ** MonitorExit[var1] (shouldn't be in output)
            return MEDIA_CACHE_DIR;
        }
    }

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(CacheDirFactory.getRootDir());
        stringBuilder.append(File.separator);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public static com.bykv.vk.openvk.component.video.api.a.b getICacheDir(int n2) {
        return CacheDirFactory.a();
    }

    public static String getImageCacheDir() {
        if (a == null) {
            a = CacheDirFactory.getDiskCacheDirPath("image");
        }
        return a;
    }

    public static String getRootDir() {
        String string2;
        if (!TextUtils.isEmpty((CharSequence)ROOT_DIR)) {
            return ROOT_DIR;
        }
        File file = f.a(o.a(), b.c(), "tt_ad");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        ROOT_DIR = string2 = file.getAbsolutePath();
        return string2;
    }
}

