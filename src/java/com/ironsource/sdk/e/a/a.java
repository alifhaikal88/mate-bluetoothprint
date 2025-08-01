/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.ironsource.sdk.e.a;

import android.text.TextUtils;
import com.iab.omid.library.ironsrc.Omid;
import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.CreativeType;
import com.iab.omid.library.ironsrc.adsession.ImpressionType;
import com.iab.omid.library.ironsrc.adsession.Owner;
import com.iab.omid.library.ironsrc.adsession.Partner;
import com.ironsource.sdk.g.f;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

public final class a {
    public static final String a = Omid.getVersion();
    public final Partner b = Partner.createPartner("Ironsrc", "7");
    public final HashMap<String, AdSession> c = new HashMap();
    public boolean d = false;

    public final f a() {
        f f2 = new f();
        f2.a("omidVersion", SDKUtils.encodeString(a));
        f2.a("omidPartnerName", SDKUtils.encodeString("Ironsrc"));
        f2.a("omidPartnerVersion", SDKUtils.encodeString("7"));
        f2.a("omidActiveAdSessions", SDKUtils.encodeString(Arrays.toString((Object[])this.c.keySet().toArray())));
        return f2;
    }

    public void a(JSONObject jSONObject) {
        if (this.d) {
            if (jSONObject != null) {
                return;
            }
            throw new IllegalStateException("OMID Session has not started");
        }
        throw new IllegalStateException("OMID has not been activated");
    }

    public static final class a {
        public boolean a;
        public Owner b;
        public Owner c;
        public String d;
        public ImpressionType e;
        public CreativeType f;
        public String g;
        private Owner h;

        public static a a(JSONObject jSONObject) {
            a a2 = new a();
            a2.a = jSONObject.optBoolean("isolateVerificationScripts", false);
            String string2 = jSONObject.optString("impressionOwner", "");
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                try {
                    a2.b = Owner.valueOf(string2.toUpperCase());
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    StringBuilder stringBuilder = new StringBuilder("Invalid OMID impressionOwner ");
                    stringBuilder.append(string2);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                String string3 = jSONObject.optString("videoEventsOwner", "");
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    try {
                        a2.c = Owner.valueOf(string3.toUpperCase());
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        StringBuilder stringBuilder = new StringBuilder("Invalid OMID videoEventsOwner ");
                        stringBuilder.append(string3);
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                    a2.d = jSONObject.optString("customReferenceData", "");
                    a2.f = a.c(jSONObject);
                    a2.e = a.b(jSONObject);
                    String string4 = jSONObject.optString("adViewId", "");
                    if (!TextUtils.isEmpty((CharSequence)string4)) {
                        a2.g = string4;
                        a2.h = a.d(jSONObject);
                        return a2;
                    }
                    StringBuilder stringBuilder = new StringBuilder("Missing adview id in OMID params");
                    stringBuilder.append(string4);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                throw new IllegalArgumentException("Missing OMID videoEventsOwner");
            }
            throw new IllegalArgumentException("Missing OMID impressionOwner");
        }

        private static ImpressionType b(JSONObject jSONObject) {
            IllegalArgumentException illegalArgumentException;
            String string2 = jSONObject.optString("impressionType", "");
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                for (ImpressionType impressionType : ImpressionType.values()) {
                    if (!string2.equalsIgnoreCase(impressionType.toString())) continue;
                    return impressionType;
                }
                StringBuilder stringBuilder = new StringBuilder("Missing OMID creativeType");
                stringBuilder.append(string2);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder("Missing OMID creativeType");
            stringBuilder.append(string2);
            illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
            throw illegalArgumentException;
        }

        private static CreativeType c(JSONObject jSONObject) {
            IllegalArgumentException illegalArgumentException;
            String string2 = jSONObject.optString("creativeType", "");
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                for (CreativeType creativeType : CreativeType.values()) {
                    if (!string2.equalsIgnoreCase(creativeType.toString())) continue;
                    return creativeType;
                }
                StringBuilder stringBuilder = new StringBuilder("Missing OMID creativeType");
                stringBuilder.append(string2);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder("Missing OMID creativeType");
            stringBuilder.append(string2);
            illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
            throw illegalArgumentException;
        }

        private static Owner d(JSONObject jSONObject) {
            Owner owner;
            String string2 = jSONObject.optString("videoEventsOwner", "");
            owner = Owner.NONE;
            try {
                owner = Owner.valueOf(string2.toUpperCase());
            }
            catch (IllegalArgumentException illegalArgumentException) {}
            return owner;
        }
    }

}

