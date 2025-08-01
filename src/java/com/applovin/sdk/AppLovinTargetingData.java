/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.sdk;

import com.applovin.sdk.AppLovinAdContentRating;
import com.applovin.sdk.AppLovinGender;
import java.util.List;

public interface AppLovinTargetingData {
    public void clearAll();

    public String getEmail();

    public AppLovinGender getGender();

    public List<String> getInterests();

    public List<String> getKeywords();

    public AppLovinAdContentRating getMaximumAdContentRating();

    public String getPhoneNumber();

    public Integer getYearOfBirth();

    public void setEmail(String var1);

    public void setGender(AppLovinGender var1);

    public void setInterests(List<String> var1);

    public void setKeywords(List<String> var1);

    public void setMaximumAdContentRating(AppLovinAdContentRating var1);

    public void setPhoneNumber(String var1);

    public void setYearOfBirth(Integer var1);
}

