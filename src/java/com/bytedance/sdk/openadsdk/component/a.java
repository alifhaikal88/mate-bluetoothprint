/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.component;

import android.view.View;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.l;

public class a
implements c.a,
com.bytedance.sdk.openadsdk.component.f.a {
    public void a() {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onTimeOut");
    }

    @Override
    public void a(int n2, int n3, boolean bl) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onTimeChanged");
    }

    public void a(long l2, int n2) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onComplete");
    }

    public void a(long l2, long l3) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onProgressUpdate");
    }

    @Override
    public void a(View view) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onClickSkip");
    }

    @Override
    public void b() {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onCountDownFinish");
    }

    public void b(long l2, int n2) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onError");
    }

    @Override
    public void b(View view) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onClickDislike");
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
    }
}

