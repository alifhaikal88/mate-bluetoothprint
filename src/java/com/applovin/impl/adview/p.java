/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.util.Base64
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.StringUtils
 *  com.applovin.impl.sdk.y
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.applovin.impl.adview;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.util.Map;

public class p {
    private final Map<String, Object> a;
    private final o b;

    public p(Map<String, Object> map, o o2) {
        this.a = map;
        this.b = o2;
    }

    private boolean a(Object object) {
        return object instanceof String && StringUtils.isValidString((String)((String)object));
    }

    public Drawable a() {
        Object object = this.a.get((Object)"google_watermark");
        if (!this.a(object)) {
            this.b.F();
            if (y.a()) {
                y y2 = this.b.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to render invalid watermark: ");
                stringBuilder.append(object);
                y2.e("GoogleWatermarkGenerator", stringBuilder.toString());
            }
            return null;
        }
        try {
            byte[] arrby = Base64.decode((String)((String)object), (int)0);
            Bitmap bitmap = BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(o.au().getResources(), bitmap);
            bitmapDrawable.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            return bitmapDrawable;
        }
        catch (Throwable throwable) {
            this.b.F();
            if (y.a()) {
                this.b.F().b("GoogleWatermarkGenerator", "Failed to render watermark", throwable);
            }
            return null;
        }
    }

    public String b() {
        return "google watermark";
    }

    public boolean c() {
        return this.a(this.a.get((Object)"google_watermark"));
    }
}

