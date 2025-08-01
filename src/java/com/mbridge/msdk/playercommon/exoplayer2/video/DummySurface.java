/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.graphics.SurfaceTexture
 *  android.opengl.EGL14
 *  android.opengl.EGLDisplay
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.HandlerThread
 *  android.os.Message
 *  android.view.Surface
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.EGLSurfaceTexture
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Error
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 */
package com.mbridge.msdk.playercommon.exoplayer2.video;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.EGLSurfaceTexture;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class DummySurface
extends Surface {
    private static final String EXTENSION_PROTECTED_CONTENT = "EGL_EXT_protected_content";
    private static final String EXTENSION_SURFACELESS_CONTEXT = "EGL_KHR_surfaceless_context";
    private static final String TAG = "DummySurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final DummySurfaceThread thread;
    private boolean threadReleased;

    private DummySurface(DummySurfaceThread dummySurfaceThread, SurfaceTexture surfaceTexture, boolean bl) {
        super(surfaceTexture);
        this.thread = dummySurfaceThread;
        this.secure = bl;
    }

    private static void assertApiLevel17OrHigher() {
        if (Util.SDK_INT >= 17) {
            return;
        }
        throw new UnsupportedOperationException("Unsupported prior to API level 17");
    }

    private static int getSecureModeV24(Context context) {
        if (Util.SDK_INT < 26 && ("samsung".equals((Object)Util.MANUFACTURER) || "XT1650".equals((Object)Util.MODEL))) {
            return 0;
        }
        if (Util.SDK_INT < 26 && !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return 0;
        }
        String string = EGL14.eglQueryString((EGLDisplay)EGL14.eglGetDisplay((int)0), (int)12373);
        if (string == null) {
            return 0;
        }
        if (!string.contains((CharSequence)EXTENSION_PROTECTED_CONTENT)) {
            return 0;
        }
        if (string.contains((CharSequence)EXTENSION_SURFACELESS_CONTEXT)) {
            return 1;
        }
        return 2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean isSecureSupported(Context context) {
        Class<DummySurface> class_ = DummySurface.class;
        synchronized (DummySurface.class) {
            int n2;
            boolean bl = secureModeInitialized;
            boolean bl2 = true;
            if (!bl) {
                int n3 = Util.SDK_INT < 24 ? 0 : DummySurface.getSecureModeV24(context);
                secureMode = n3;
                secureModeInitialized = bl2;
            }
            if ((n2 = secureMode) == 0) return false;
            // ** MonitorExit[var6_1] (shouldn't be in output)
            return bl2;
        }
    }

    public static DummySurface newInstanceV17(Context context, boolean bl) {
        DummySurface.assertApiLevel17OrHigher();
        boolean bl2 = !bl || DummySurface.isSecureSupported(context);
        Assertions.checkState((boolean)bl2);
        DummySurfaceThread dummySurfaceThread = new DummySurfaceThread();
        int n2 = 0;
        if (bl) {
            n2 = secureMode;
        }
        return dummySurfaceThread.init(n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void release() {
        DummySurfaceThread dummySurfaceThread;
        super.release();
        DummySurfaceThread dummySurfaceThread2 = dummySurfaceThread = this.thread;
        synchronized (dummySurfaceThread2) {
            if (!this.threadReleased) {
                this.thread.release();
                this.threadReleased = true;
            }
            return;
        }
    }

    private static class DummySurfaceThread
    extends HandlerThread
    implements Handler.Callback {
        private static final int MSG_INIT = 1;
        private static final int MSG_RELEASE = 2;
        private EGLSurfaceTexture eglSurfaceTexture;
        private Handler handler;
        private Error initError;
        private RuntimeException initException;
        private DummySurface surface;

        public DummySurfaceThread() {
            super("dummySurface");
        }

        private void initInternal(int n2) {
            Assertions.checkNotNull((Object)this.eglSurfaceTexture);
            this.eglSurfaceTexture.init(n2);
            SurfaceTexture surfaceTexture = this.eglSurfaceTexture.getSurfaceTexture();
            boolean bl = n2 != 0;
            this.surface = new DummySurface(this, surfaceTexture, bl);
        }

        private void releaseInternal() {
            Assertions.checkNotNull((Object)this.eglSurfaceTexture);
            this.eglSurfaceTexture.release();
        }

        /*
         * Exception decompiling
         */
        public boolean handleMessage(Message var1_1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
            // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
            // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
            // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
            // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
            // org.benf.cfr.reader.b.a(Driver.java:128)
            // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
            // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
            // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
            // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
            // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
            // java.lang.Thread.run(Thread.java:929)
            throw new IllegalStateException("Decompilation failed");
        }

        /*
         * Exception decompiling
         */
        public DummySurface init(int var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : ALOAD_0 : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
            // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
            // org.benf.cfr.reader.b.a(Driver.java:128)
            // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
            // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
            // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
            // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
            // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
            // java.lang.Thread.run(Thread.java:929)
            throw new IllegalStateException("Decompilation failed");
        }

        public void release() {
            Assertions.checkNotNull((Object)this.handler);
            this.handler.sendEmptyMessage(2);
        }
    }

}

