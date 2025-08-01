/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.opengl.EGL14
 *  android.opengl.EGLConfig
 *  android.opengl.EGLContext
 *  android.opengl.EGLDisplay
 *  android.opengl.EGLSurface
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 */
package com.unity3d.ads.gl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import dalvik.annotation.SourceDebugExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@SourceDebugExtension(value="SMAP\nEglCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EglCore.kt\ncom/unity3d/ads/gl/EglCore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n")
@Metadata(d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\b\u0010\u001a\u001a\u00020\u0013H\u0004J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001f\u001a\u00020\u0013J\u0010\u0010 \u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u000f*\u0004\u0018\u00010\u00030\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00110\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lcom/unity3d/ads/gl/EglCore;", "", "sharedContext", "Landroid/opengl/EGLContext;", "flags", "", "(Landroid/opengl/EGLContext;I)V", "glVersion", "getGlVersion", "()I", "setGlVersion", "(I)V", "mEGLConfig", "Landroid/opengl/EGLConfig;", "mEGLContext", "kotlin.jvm.PlatformType", "mEGLDisplay", "Landroid/opengl/EGLDisplay;", "checkEglError", "", "msg", "", "createOffscreenSurface", "Landroid/opengl/EGLSurface;", "width", "height", "finalize", "getConfig", "version", "makeCurrent", "eglSurface", "release", "releaseSurface", "", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class EglCore {
    public static final Companion Companion = new Companion(null);
    private static final int EGL_RECORDABLE_ANDROID = 12610;
    public static final int FLAG_RECORDABLE = 1;
    public static final int FLAG_TRY_GLES3 = 2;
    private int glVersion;
    private EGLConfig mEGLConfig;
    private EGLContext mEGLContext;
    private EGLDisplay mEGLDisplay;

    public EglCore() {
        this(null, 0, 3, null);
    }

    public EglCore(EGLContext eGLContext, int n) {
        this.mEGLDisplay = EGL14.EGL_NO_DISPLAY;
        this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        this.glVersion = -1;
        if (this.mEGLDisplay == EGL14.EGL_NO_DISPLAY) {
            EGLDisplay eGLDisplay;
            if (eGLContext == null) {
                eGLContext = EGL14.EGL_NO_CONTEXT;
            }
            this.mEGLDisplay = eGLDisplay = EGL14.eglGetDisplay((int)0);
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                int[] arrn = new int[2];
                if (EGL14.eglInitialize((EGLDisplay)this.mEGLDisplay, (int[])arrn, (int)0, (int[])arrn, (int)1)) {
                    EGLConfig eGLConfig;
                    if ((n & 2) != 0 && (eGLConfig = this.getConfig(n, 3)) != null) {
                        int[] arrn2 = new int[]{12440, 3, 12344};
                        EGLContext eGLContext2 = EGL14.eglCreateContext((EGLDisplay)this.mEGLDisplay, (EGLConfig)eGLConfig, (EGLContext)eGLContext, (int[])arrn2, (int)0);
                        if (EGL14.eglGetError() == 12288) {
                            this.mEGLConfig = eGLConfig;
                            this.mEGLContext = eGLContext2;
                            this.glVersion = 3;
                        }
                    }
                    if (this.mEGLContext == EGL14.EGL_NO_CONTEXT) {
                        EGLConfig eGLConfig2 = this.getConfig(n, 2);
                        if (eGLConfig2 != null) {
                            int[] arrn3 = new int[]{12440, 2, 12344};
                            EGLContext eGLContext3 = EGL14.eglCreateContext((EGLDisplay)this.mEGLDisplay, (EGLConfig)eGLConfig2, (EGLContext)eGLContext, (int[])arrn3, (int)0);
                            this.checkEglError("eglCreateContext");
                            this.mEGLConfig = eGLConfig2;
                            this.mEGLContext = eGLContext3;
                            this.glVersion = 2;
                        } else {
                            throw new RuntimeException("Unable to find a suitable EGLConfig");
                        }
                    }
                    int[] arrn4 = new int[1];
                    EGL14.eglQueryContext((EGLDisplay)this.mEGLDisplay, (EGLContext)this.mEGLContext, (int)12440, (int[])arrn4, (int)0);
                    return;
                }
                this.mEGLDisplay = null;
                throw new RuntimeException("unable to initialize EGL14");
            }
            throw new RuntimeException("unable to get EGL14 display");
        }
        throw new RuntimeException("EGL already set up");
    }

    public /* synthetic */ EglCore(EGLContext eGLContext, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            eGLContext = null;
        }
        if ((n2 & 2) != 0) {
            n = 0;
        }
        this(eGLContext, n);
    }

    private final void checkEglError(String string) {
        int n = EGL14.eglGetError();
        if (n == 12288) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(": EGL error: 0x");
        stringBuilder.append(Integer.toHexString((int)n));
        throw new RuntimeException(stringBuilder.toString());
    }

    private final EGLConfig getConfig(int n, int n2) {
        EGLConfig[] arreGLConfig;
        int[] arrn;
        int n3 = n2 >= 3 ? 68 : 4;
        int[] arrn2 = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, n3, 12344, 0, 12344};
        if ((n & 1) != 0) {
            arrn2[10] = 12610;
            arrn2[11] = 1;
        }
        if (!EGL14.eglChooseConfig((EGLDisplay)this.mEGLDisplay, (int[])arrn2, (int)0, (EGLConfig[])(arreGLConfig = new EGLConfig[1]), (int)0, (int)1, (int[])(arrn = new int[1]), (int)0)) {
            return null;
        }
        return arreGLConfig[0];
    }

    public final EGLSurface createOffscreenSurface(int n, int n2) {
        int[] arrn = new int[]{12375, n, 12374, n2, 12344};
        EGLSurface eGLSurface = EGL14.eglCreatePbufferSurface((EGLDisplay)this.mEGLDisplay, (EGLConfig)this.mEGLConfig, (int[])arrn, (int)0);
        this.checkEglError("eglCreatePbufferSurface");
        if (eGLSurface != null) {
            return eGLSurface;
        }
        throw new RuntimeException("surface was null");
    }

    protected final void finalize() {
        if (this.mEGLDisplay != EGL14.EGL_NO_DISPLAY) {
            this.release();
        }
    }

    public final int getGlVersion() {
        return this.glVersion;
    }

    public final void makeCurrent(EGLSurface eGLSurface) {
        if (EGL14.eglMakeCurrent((EGLDisplay)this.mEGLDisplay, (EGLSurface)eGLSurface, (EGLSurface)eGLSurface, (EGLContext)this.mEGLContext)) {
            return;
        }
        throw new RuntimeException("eglMakeCurrent failed");
    }

    public final void release() {
        if (this.mEGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglMakeCurrent((EGLDisplay)this.mEGLDisplay, (EGLSurface)EGL14.EGL_NO_SURFACE, (EGLSurface)EGL14.EGL_NO_SURFACE, (EGLContext)EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext((EGLDisplay)this.mEGLDisplay, (EGLContext)this.mEGLContext);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay)this.mEGLDisplay);
        }
        this.mEGLDisplay = EGL14.EGL_NO_DISPLAY;
        this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        this.mEGLConfig = null;
    }

    public final boolean releaseSurface(EGLSurface eGLSurface) {
        return EGL14.eglDestroySurface((EGLDisplay)this.mEGLDisplay, (EGLSurface)eGLSurface);
    }

    public final void setGlVersion(int n) {
        this.glVersion = n;
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/unity3d/ads/gl/EglCore$Companion;", "", "()V", "EGL_RECORDABLE_ANDROID", "", "FLAG_RECORDABLE", "FLAG_TRY_GLES3", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

