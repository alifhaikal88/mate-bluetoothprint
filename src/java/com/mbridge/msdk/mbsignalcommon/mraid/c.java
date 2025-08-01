/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.webkit.WebView
 *  com.mbridge.msdk.foundation.tools.u
 *  com.mbridge.msdk.mbsignalcommon.mraid.a
 *  com.mbridge.msdk.mbsignalcommon.mraid.a$a
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.LinkedHashSet
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbsignalcommon.mraid;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.mbsignalcommon.mraid.a;
import com.mbridge.msdk.mbsignalcommon.mraid.b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public final class c {
    private static volatile ConcurrentHashMap<String, String> a = new ConcurrentHashMap();
    private static ArrayList<String> b = new ArrayList();

    public static com.mbridge.msdk.mbsignalcommon.windvane.a a(WindVaneWebView windVaneWebView, String string) {
        Uri uri = Uri.parse((String)string);
        String string2 = uri.getScheme();
        if (!TextUtils.isEmpty((CharSequence)string2) && string2.contains((CharSequence)"mraid")) {
            Set set;
            com.mbridge.msdk.mbsignalcommon.windvane.a a2 = new com.mbridge.msdk.mbsignalcommon.windvane.a();
            a2.d = u.b((String)"n+ztLkxpVTzBLkxgHN==");
            a2.e = uri.getHost();
            int n2 = b.size();
            int n3 = 0;
            if (n2 == 0) {
                for (Method method : b.class.getDeclaredMethods()) {
                    b.add((Object)method.getName());
                }
            }
            if (!b.contains((Object)a2.e) && windVaneWebView != null) {
                String string3 = windVaneWebView.getCampaignId();
                String string4 = a2.e;
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    if (a.containsKey((Object)string3)) {
                        String string5 = (String)a.get((Object)string3);
                        if (!TextUtils.isEmpty((CharSequence)string4) && !string5.contains((CharSequence)string4)) {
                            if (string5.length() > 0) {
                                string5 = string5.concat(",");
                            }
                            String string6 = string5.concat(string4);
                            a.put((Object)string3, (Object)string6);
                        }
                    } else {
                        a.put((Object)string3, (Object)string4);
                    }
                }
                a.a.a().a((WebView)windVaneWebView, a2.e);
                a.a.a().a((WebView)windVaneWebView, a2.e, "Specified command is not implemented");
                return null;
            }
            String string7 = uri.getEncodedQuery();
            if (string7 == null) {
                set = Collections.emptySet();
            } else {
                int n4;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                do {
                    int n5;
                    if ((n4 = string7.indexOf(38, n3)) == -1) {
                        n4 = string7.length();
                    }
                    if ((n5 = string7.indexOf(61, n3)) > n4 || n5 == -1) {
                        n5 = n4;
                    }
                    linkedHashSet.add((Object)Uri.decode((String)string7.substring(n3, n5)));
                } while ((n3 = n4 + 1) < string7.length());
                set = Collections.unmodifiableSet((Set)linkedHashSet);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                for (String string8 : set) {
                    jSONObject.put(string8, (Object)uri.getQueryParameter(string8));
                }
                a2.f = jSONObject.toString();
                return a2;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return a2;
            }
        }
        return null;
    }

    public static String a(String string) {
        if (a.containsKey((Object)string)) {
            return (String)a.get((Object)string);
        }
        return null;
    }

    public static void b(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        a.remove((Object)string);
    }
}

