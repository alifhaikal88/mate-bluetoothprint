/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  java.lang.Object
 *  java.lang.ref.WeakReference
 */
package com.bykv.vk.openvk.component.video.api.d;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bykv.vk.openvk.component.video.api.b.a;
import java.lang.ref.WeakReference;

public interface b<T>
extends a {
    public void a();

    public void a(Drawable var1);

    public void a(T var1, WeakReference<Context> var2, boolean var3);

    public void a(boolean var1);

    public void b();

    public View c();
}

