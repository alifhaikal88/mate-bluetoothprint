/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.AdColonyAdSize
 *  com.adcolony.sdk.AdColonyAdView
 *  com.adcolony.sdk.AdColonyZone
 *  com.adcolony.sdk.p0
 *  java.lang.Object
 *  java.lang.String
 */
package com.adcolony.sdk;

import com.adcolony.sdk.AdColonyAdSize;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyZone;
import com.adcolony.sdk.p0;

public abstract class AdColonyAdViewListener {
    String a = "";
    AdColonyAdSize b;
    p0 c;

    AdColonyAdSize a() {
        return this.b;
    }

    void a(AdColonyAdSize adColonyAdSize) {
        this.b = adColonyAdSize;
    }

    void a(p0 p02) {
        this.c = p02;
    }

    void a(String string2) {
        this.a = string2;
    }

    p0 b() {
        return this.c;
    }

    String c() {
        return this.a;
    }

    public void onClicked(AdColonyAdView adColonyAdView) {
    }

    public void onClosed(AdColonyAdView adColonyAdView) {
    }

    public void onLeftApplication(AdColonyAdView adColonyAdView) {
    }

    public void onOpened(AdColonyAdView adColonyAdView) {
    }

    public abstract void onRequestFilled(AdColonyAdView var1);

    public void onRequestNotFilled(AdColonyZone adColonyZone) {
    }

    public void onShow(AdColonyAdView adColonyAdView) {
    }
}

