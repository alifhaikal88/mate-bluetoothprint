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
import com.bytedance.sdk.component.adexpress.d.b;
import java.lang.ref.WeakReference;

public class c {
    private WeakReference<b> a;

    public c(b b2) {
        this.a = new WeakReference((Object)b2);
    }

    public void a(b b2) {
        this.a = new WeakReference((Object)b2);
    }

    @JavascriptInterface
    public void adAnalysisData(String string2) {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).a(string2);
        }
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            return ((b)this.a.get()).adInfo();
        }
        return "";
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            return ((b)this.a.get()).appInfo();
        }
        return "";
    }

    @JavascriptInterface
    public void changeVideoState(String string2) {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).changeVideoState(string2);
        }
    }

    @JavascriptInterface
    public void chooseAdResult(String string2) {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).chooseAdResult(string2);
        }
    }

    @JavascriptInterface
    public void clickEvent(String string2) {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).clickEvent(string2);
        }
    }

    @JavascriptInterface
    public void dynamicTrack(String string2) {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).dynamicTrack(string2);
        }
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            return ((b)this.a.get()).getCurrentVideoState();
        }
        return "";
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            return ((b)this.a.get()).getTemplateInfo();
        }
        return "";
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).initRenderFinish();
        }
    }

    @JavascriptInterface
    public void muteVideo(String string2) {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).muteVideo(string2);
        }
    }

    @JavascriptInterface
    public void renderDidFinish(String string2) {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).renderDidFinish(string2);
        }
    }

    @JavascriptInterface
    public void requestPauseVideo(String string2) {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).b(string2);
        }
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((b)this.a.get()).skipVideo();
        }
    }
}

