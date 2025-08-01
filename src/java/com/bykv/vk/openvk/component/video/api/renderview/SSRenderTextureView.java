/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.SurfaceTexture
 *  android.util.AttributeSet
 *  android.view.SurfaceHolder
 *  android.view.TextureView
 *  android.view.TextureView$SurfaceTextureListener
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.component.video.api.renderview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.component.video.api.f.c;
import com.bykv.vk.openvk.component.video.api.renderview.a;
import com.bykv.vk.openvk.component.video.api.renderview.b;

public class SSRenderTextureView
extends TextureView
implements TextureView.SurfaceTextureListener,
b {
    private a a;
    private b.a b;

    public SSRenderTextureView(Context context) {
        this(context, null);
    }

    public SSRenderTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    public void a(int n2, int n3) {
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        layoutParams.height = n3;
        layoutParams.width = n2;
        this.setLayoutParams(layoutParams);
    }

    @Override
    public void a(a a2) {
        this.a = a2;
        this.setSurfaceTextureListener((TextureView.SurfaceTextureListener)this);
    }

    @Override
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override
    public View getView() {
        return this;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            if (c.c()) {
                c.b("CSJ_VIDEO_TextureView", "rethrow exception for debug & local_test, (TextureView)", throwable);
            }
            return;
        }
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int n2, int n3) {
        c.b("CSJ_VIDEO_TextureView", "onSurfaceTextureAvailable: ");
        a a2 = this.a;
        if (a2 != null) {
            a2.a(surfaceTexture, n2, n3);
        }
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        c.b("CSJ_VIDEO_TextureView", "onSurfaceTextureDestroyed: ");
        a a2 = this.a;
        if (a2 != null) {
            return a2.a(surfaceTexture);
        }
        return false;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int n2, int n3) {
        c.b("CSJ_VIDEO_TextureView", "onSurfaceTextureSizeChanged: ");
        a a2 = this.a;
        if (a2 != null) {
            a2.b(surfaceTexture, n2, n3);
        }
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        a a2 = this.a;
        if (a2 != null) {
            a2.b(surfaceTexture);
        }
    }

    protected void onWindowVisibilityChanged(int n2) {
        super.onWindowVisibilityChanged(n2);
        b.a a2 = this.b;
        if (a2 != null) {
            a2.a(n2);
        }
    }

    public void setWindowVisibilityChangedListener(b.a a2) {
        this.b = a2;
    }
}

