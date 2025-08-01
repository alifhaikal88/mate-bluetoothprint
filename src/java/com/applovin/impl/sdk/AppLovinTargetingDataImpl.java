/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdContentRating;
import com.applovin.sdk.AppLovinGender;
import com.applovin.sdk.AppLovinTargetingData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AppLovinTargetingDataImpl
implements AppLovinTargetingData {
    private final Map<String, String> a = new HashMap();
    private final Object b = new Object();
    private Integer c = null;
    private AppLovinGender d = null;
    private AppLovinAdContentRating e = null;
    private String f = null;
    private String g = null;
    private List<String> h = null;
    private List<String> i = null;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(String string2, String string3) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        Object object2 = object = this.b;
        synchronized (object2) {
            if (StringUtils.isValidString(string3)) {
                this.a.put((Object)string2, (Object)string3);
            } else {
                this.a.remove((Object)string2);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void clearAll() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.a.clear();
        }
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Map<String, String> getAllData() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            return CollectionUtils.map(this.a);
        }
    }

    @Override
    public String getEmail() {
        return this.f;
    }

    @Override
    public AppLovinGender getGender() {
        return this.d;
    }

    @Override
    public List<String> getInterests() {
        return this.i;
    }

    @Override
    public List<String> getKeywords() {
        return this.h;
    }

    @Override
    public AppLovinAdContentRating getMaximumAdContentRating() {
        return this.e;
    }

    @Override
    public String getPhoneNumber() {
        return this.g;
    }

    @Override
    public Integer getYearOfBirth() {
        return this.c;
    }

    @Override
    public void setEmail(String string2) {
        String string3 = string2 != null ? StringUtils.toFullSHA1Hash(string2.toLowerCase().trim()) : string2;
        this.a("email", string3);
        this.f = string2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    @Override
    public void setGender(AppLovinGender var1_1) {
        if (var1_1 == null) ** GOTO lbl-1000
        if (var1_1 == AppLovinGender.FEMALE) {
            var2_2 = "F";
        } else if (var1_1 == AppLovinGender.MALE) {
            var2_2 = "M";
        } else if (var1_1 == AppLovinGender.OTHER) {
            var2_2 = "O";
        } else lbl-1000: // 2 sources:
        {
            var2_2 = null;
        }
        this.a("gender", var2_2);
        this.d = var1_1;
    }

    @Override
    public void setInterests(List<String> list) {
        String string2 = list == null ? null : CollectionUtils.implode(list, (int)list.size());
        this.a("interests", string2);
        this.i = list;
    }

    @Override
    public void setKeywords(List<String> list) {
        String string2 = list == null ? null : CollectionUtils.implode(list, (int)list.size());
        this.a("keywords", string2);
        this.h = list;
    }

    @Override
    public void setMaximumAdContentRating(AppLovinAdContentRating appLovinAdContentRating) {
        String string2 = appLovinAdContentRating != null && appLovinAdContentRating != AppLovinAdContentRating.NONE ? Integer.toString((int)appLovinAdContentRating.ordinal()) : null;
        this.a("maximum_ad_content_rating", string2);
        this.e = appLovinAdContentRating;
    }

    @Override
    public void setPhoneNumber(String string2) {
        String string3 = string2 != null ? StringUtils.toFullSHA1Hash(string2.replaceAll("[^0-9]", "")) : string2;
        this.a("phone_number", string3);
        this.g = string2;
    }

    @Override
    public void setYearOfBirth(Integer n2) {
        String string2 = n2 == null ? null : Integer.toString((int)n2);
        this.a("year_of_birth", string2);
        this.c = n2;
    }
}

