/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.o
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.net.Uri;
import com.applovin.impl.sdk.d.e;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.u;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.io.File;
import java.util.Collections;
import java.util.List;

public class a
extends d {
    private final e a = new e();
    private final AppLovinNativeAdImpl b;
    private final a c;

    public a(AppLovinNativeAdImpl appLovinNativeAdImpl, o o2, a a2) {
        super("TaskCacheNativeAd", o2);
        this.b = appLovinNativeAdImpl;
        this.c = a2;
    }

    private Uri a(Uri uri) {
        String string2;
        if (uri == null) {
            return null;
        }
        if (y.a()) {
            y y2 = this.h;
            String string3 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Attempting to cache resource: ");
            stringBuilder.append((Object)uri);
            y2.b(string3, stringBuilder.toString());
        }
        if (StringUtils.isValidString(string2 = this.f.S().a(this.f(), uri.toString(), this.b.getCachePrefix(), (List<String>)Collections.emptyList(), false, false, this.a))) {
            File file = this.f.S().a(string2, this.f());
            if (file != null) {
                Uri uri2 = Uri.fromFile((File)file);
                if (uri2 != null) {
                    return uri2;
                }
                if (y.a()) {
                    this.h.e(this.g, "Unable to extract Uri from image file");
                    return null;
                }
            } else if (y.a()) {
                y y3 = this.h;
                String string4 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to retrieve File from cached image filename = ");
                stringBuilder.append(string2);
                y3.e(string4, stringBuilder.toString());
            }
        }
        return null;
    }

    public void run() {
        Uri uri;
        Uri uri2;
        Uri uri3;
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Begin caching ad #");
            stringBuilder.append(this.b.getAdIdNumber());
            stringBuilder.append("...");
            y2.b(string2, stringBuilder.toString());
        }
        if ((uri3 = this.a(this.b.getIconUri())) != null) {
            this.b.setIconUri(uri3);
        }
        if ((uri2 = this.a(this.b.getMainImageUri())) != null) {
            this.b.setMainImageUri(uri2);
        }
        if ((uri = this.a(this.b.getPrivacyIconUri())) != null) {
            this.b.setPrivacyIconUri(uri);
        }
        if (y.a()) {
            y y3 = this.h;
            String string3 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Finished caching ad #");
            stringBuilder.append(this.b.getAdIdNumber());
            y3.b(string3, stringBuilder.toString());
        }
        this.c.a(this.b);
    }

    public static interface a {
        public void a(AppLovinNativeAdImpl var1);
    }

}

