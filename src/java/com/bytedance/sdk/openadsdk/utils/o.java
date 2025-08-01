/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.component.widget.SSWebView;
import java.util.HashMap;
import java.util.Map;

public class o {
    public static void a(SSWebView sSWebView, String string) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"Referer", (Object)"https://www.pangleglobal.com/");
        sSWebView.a(string, (Map<String, String>)hashMap);
    }
}

