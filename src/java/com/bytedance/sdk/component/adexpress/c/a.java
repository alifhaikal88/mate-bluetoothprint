/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.renderscript.Allocation
 *  android.renderscript.Element
 *  android.renderscript.RenderScript
 *  android.renderscript.ScriptIntrinsicBlur
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.adexpress.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

public class a {
    public static Bitmap a(Context context, Bitmap bitmap, int n2) {
        Bitmap bitmap2;
        RenderScript renderScript;
        Bitmap bitmap3;
        block3 : {
            try {
                bitmap3 = Bitmap.createScaledBitmap((Bitmap)bitmap, (int)Math.round((float)(0.2f * (float)bitmap.getWidth())), (int)Math.round((float)(0.2f * (float)bitmap.getHeight())), (boolean)false);
                bitmap2 = Bitmap.createBitmap((Bitmap)bitmap3);
                renderScript = RenderScript.create((Context)context);
                if (renderScript != null) break block3;
                return null;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return null;
            }
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = ScriptIntrinsicBlur.create((RenderScript)renderScript, (Element)Element.U8_4((RenderScript)renderScript));
        Allocation allocation = Allocation.createFromBitmap((RenderScript)renderScript, (Bitmap)bitmap3);
        Allocation allocation2 = Allocation.createFromBitmap((RenderScript)renderScript, (Bitmap)bitmap2);
        scriptIntrinsicBlur.setRadius((float)n2);
        scriptIntrinsicBlur.setInput(allocation);
        scriptIntrinsicBlur.forEach(allocation2);
        allocation2.copyTo(bitmap2);
        return bitmap2;
    }
}

