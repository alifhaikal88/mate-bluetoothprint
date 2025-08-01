/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.JavascriptInterface
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.component.adexpress.d;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.a.z;
import java.lang.ref.WeakReference;

public class d {
    private WeakReference<z> a;

    public d(z z2) {
        this.a = new WeakReference((Object)z2);
    }

    public void a(z z2) {
        this.a = new WeakReference((Object)z2);
    }

    @JavascriptInterface
    public void invokeMethod(String string2) {
        WeakReference<z> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((z)this.a.get()).invokeMethod(string2);
        }
    }
}

