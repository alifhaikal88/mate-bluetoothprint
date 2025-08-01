/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.SurfaceTexture
 *  android.graphics.SurfaceTexture$OnFrameAvailableListener
 *  android.opengl.EGL14
 *  android.opengl.EGLConfig
 *  android.opengl.EGLContext
 *  android.opengl.EGLDisplay
 *  android.opengl.EGLSurface
 *  android.opengl.GLES20
 *  android.os.Handler
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;

public final class EGLSurfaceTexture
implements SurfaceTexture.OnFrameAvailableListener,
Runnable {
    private static final int[] EGL_CONFIG_ATTRIBUTES = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    private static final int EGL_PROTECTED_CONTENT_EXT = 12992;
    public static final int SECURE_MODE_NONE = 0;
    public static final int SECURE_MODE_PROTECTED_PBUFFER = 2;
    public static final int SECURE_MODE_SURFACELESS_CONTEXT = 1;
    private EGLContext context;
    private EGLDisplay display;
    private final Handler handler;
    private EGLSurface surface;
    private SurfaceTexture texture;
    private final int[] textureIdHolder;

    public EGLSurfaceTexture(Handler handler) {
        this.handler = handler;
        this.textureIdHolder = new int[1];
    }

    private static EGLConfig chooseEGLConfig(EGLDisplay eGLDisplay) {
        EGLConfig[] arreGLConfig = new EGLConfig[1];
        int[] arrn = new int[1];
        boolean bl = EGL14.eglChooseConfig((EGLDisplay)eGLDisplay, (int[])EGL_CONFIG_ATTRIBUTES, (int)0, (EGLConfig[])arreGLConfig, (int)0, (int)1, (int[])arrn, (int)0);
        if (bl && arrn[0] > 0 && arreGLConfig[0] != null) {
            return arreGLConfig[0];
        }
        Object[] arrobject = new Object[]{bl, arrn[0], arreGLConfig[0]};
        throw new GlException(Util.formatInvariant("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", arrobject));
    }

    private static EGLContext createEGLContext(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int n2) {
        int[] arrn = n2 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344};
        EGLContext eGLContext = EGL14.eglCreateContext((EGLDisplay)eGLDisplay, (EGLConfig)eGLConfig, (EGLContext)EGL14.EGL_NO_CONTEXT, (int[])arrn, (int)0);
        if (eGLContext != null) {
            return eGLContext;
        }
        throw new GlException("eglCreateContext failed");
    }

    private static EGLSurface createEGLSurface(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int n2) {
        block6 : {
            EGLSurface eGLSurface;
            block5 : {
                block4 : {
                    if (n2 != 1) break block4;
                    eGLSurface = EGL14.EGL_NO_SURFACE;
                    break block5;
                }
                int[] arrn = n2 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344};
                eGLSurface = EGL14.eglCreatePbufferSurface((EGLDisplay)eGLDisplay, (EGLConfig)eGLConfig, (int[])arrn, (int)0);
                if (eGLSurface == null) break block6;
            }
            if (EGL14.eglMakeCurrent((EGLDisplay)eGLDisplay, (EGLSurface)eGLSurface, (EGLSurface)eGLSurface, (EGLContext)eGLContext)) {
                return eGLSurface;
            }
            throw new GlException("eglMakeCurrent failed");
        }
        throw new GlException("eglCreatePbufferSurface failed");
    }

    private static void generateTextureIds(int[] arrn) {
        GLES20.glGenTextures((int)1, (int[])arrn, (int)0);
        int n2 = GLES20.glGetError();
        if (n2 == 0) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glGenTextures failed. Error: ");
        stringBuilder.append(Integer.toHexString((int)n2));
        throw new GlException(stringBuilder.toString());
    }

    private static EGLDisplay getDefaultDisplay() {
        EGLDisplay eGLDisplay = EGL14.eglGetDisplay((int)0);
        if (eGLDisplay != null) {
            int[] arrn = new int[2];
            if (EGL14.eglInitialize((EGLDisplay)eGLDisplay, (int[])arrn, (int)0, (int[])arrn, (int)1)) {
                return eGLDisplay;
            }
            throw new GlException("eglInitialize failed");
        }
        throw new GlException("eglGetDisplay failed");
    }

    public final SurfaceTexture getSurfaceTexture() {
        return (SurfaceTexture)Assertions.checkNotNull((Object)this.texture);
    }

    public final void init(int n2) {
        SurfaceTexture surfaceTexture;
        EGLDisplay eGLDisplay;
        EGLContext eGLContext;
        this.display = eGLDisplay = EGLSurfaceTexture.getDefaultDisplay();
        EGLConfig eGLConfig = EGLSurfaceTexture.chooseEGLConfig(eGLDisplay);
        this.context = eGLContext = EGLSurfaceTexture.createEGLContext(this.display, eGLConfig, n2);
        this.surface = EGLSurfaceTexture.createEGLSurface(this.display, eGLConfig, eGLContext, n2);
        EGLSurfaceTexture.generateTextureIds(this.textureIdHolder);
        this.texture = surfaceTexture = new SurfaceTexture(this.textureIdHolder[0]);
        surfaceTexture.setOnFrameAvailableListener((SurfaceTexture.OnFrameAvailableListener)this);
    }

    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.handler.post((Runnable)this);
    }

    public final void release() {
        block8 : {
            this.handler.removeCallbacks((Runnable)this);
            SurfaceTexture surfaceTexture = this.texture;
            if (surfaceTexture == null) break block8;
            surfaceTexture.release();
            GLES20.glDeleteTextures((int)1, (int[])this.textureIdHolder, (int)0);
        }
        return;
        finally {
            EGLSurface eGLSurface;
            EGLContext eGLContext;
            EGLDisplay eGLDisplay = this.display;
            if (eGLDisplay != null && !eGLDisplay.equals((Object)EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglMakeCurrent((EGLDisplay)this.display, (EGLSurface)EGL14.EGL_NO_SURFACE, (EGLSurface)EGL14.EGL_NO_SURFACE, (EGLContext)EGL14.EGL_NO_CONTEXT);
            }
            if ((eGLSurface = this.surface) != null && !eGLSurface.equals((Object)EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface((EGLDisplay)this.display, (EGLSurface)this.surface);
            }
            if ((eGLContext = this.context) != null) {
                EGL14.eglDestroyContext((EGLDisplay)this.display, (EGLContext)eGLContext);
            }
            if (Util.SDK_INT >= 19) {
                EGL14.eglReleaseThread();
            }
            this.display = null;
            this.context = null;
            this.surface = null;
            this.texture = null;
        }
    }

    public final void run() {
        SurfaceTexture surfaceTexture = this.texture;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    public static final class GlException
    extends RuntimeException {
        private GlException(String string2) {
            super(string2);
        }
    }

    public static @interface SecureMode {
    }

}

