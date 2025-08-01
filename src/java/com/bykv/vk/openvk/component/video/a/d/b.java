/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.media.MediaDataSource
 *  android.media.MediaPlayer
 *  android.media.MediaPlayer$OnBufferingUpdateListener
 *  android.media.MediaPlayer$OnCompletionListener
 *  android.media.MediaPlayer$OnErrorListener
 *  android.media.MediaPlayer$OnInfoListener
 *  android.media.MediaPlayer$OnPreparedListener
 *  android.media.MediaPlayer$OnSeekCompleteListener
 *  android.media.MediaPlayer$OnVideoSizeChangedListener
 *  android.media.PlaybackParams
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.text.TextUtils
 *  android.view.Surface
 *  android.view.SurfaceHolder
 *  java.io.FileDescriptor
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.lang.reflect.Constructor
 *  java.lang.reflect.Field
 *  java.lang.reflect.Method
 */
package com.bykv.vk.openvk.component.video.a.d;

import android.content.Context;
import android.media.MediaDataSource;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.component.video.a.a.b.c;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class b
extends com.bykv.vk.openvk.component.video.a.d.a {
    private final MediaPlayer b;
    private final a c;
    private com.bykv.vk.openvk.component.video.a.a.a d;
    private Surface e;
    private final Object f;
    private volatile boolean g;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public b() {
        Object object;
        MediaPlayer mediaPlayer;
        this.f = object = new Object();
        Object object2 = object;
        synchronized (object2) {
            this.b = mediaPlayer = new MediaPlayer();
        }
        this.a(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "setAudioStreamType error: ", throwable);
        }
        this.c = new a(this);
        this.p();
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT < 19) return;
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        Class class_ = Class.forName((String)"android.media.MediaTimeProvider");
        Class class_2 = Class.forName((String)"android.media.SubtitleController");
        Class class_3 = Class.forName((String)"android.media.SubtitleController$Anchor");
        Constructor constructor = class_2.getConstructor(new Class[]{Context.class, class_, Class.forName((String)"android.media.SubtitleController$Listener")});
        Object[] arrobject = new Object[]{com.bykv.vk.openvk.component.video.api.c.a(), null, null};
        Object object = constructor.newInstance(arrobject);
        Field field = class_2.getDeclaredField("mHandler");
        field.setAccessible(true);
        field.set(object, (Object)new Handler());
        field.setAccessible(false);
        mediaPlayer.getClass().getMethod("setSubtitleAnchor", new Class[]{class_2, class_3}).invoke((Object)mediaPlayer, new Object[]{object, null});
        return;
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "subtitleInstance error: ", throwable);
            {
                catch (Throwable throwable2) {
                    field.setAccessible(false);
                    throw throwable2;
                }
            }
            try {
                field.setAccessible(false);
                return;
            }
            catch (Throwable throwable3) {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "setSubtitleController error: ", throwable3);
            }
        }
    }

    private void o() {
        com.bykv.vk.openvk.component.video.a.a.a a2;
        if (Build.VERSION.SDK_INT >= 23 && (a2 = this.d) != null) {
            try {
                a2.close();
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "releaseMediaDataSource error: ", throwable);
            }
            this.d = null;
        }
    }

    private void p() {
        this.b.setOnPreparedListener((MediaPlayer.OnPreparedListener)this.c);
        this.b.setOnBufferingUpdateListener((MediaPlayer.OnBufferingUpdateListener)this.c);
        this.b.setOnCompletionListener((MediaPlayer.OnCompletionListener)this.c);
        this.b.setOnSeekCompleteListener((MediaPlayer.OnSeekCompleteListener)this.c);
        this.b.setOnVideoSizeChangedListener((MediaPlayer.OnVideoSizeChangedListener)this.c);
        this.b.setOnErrorListener((MediaPlayer.OnErrorListener)this.c);
        this.b.setOnInfoListener((MediaPlayer.OnInfoListener)this.c);
    }

    /*
     * Exception decompiling
     */
    private void q() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    @Override
    public void a(long l2, int n2) throws Throwable {
        if (Build.VERSION.SDK_INT >= 26) {
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            this.b.seekTo((int)l2);
                            return;
                        }
                        this.b.seekTo((long)((int)l2), 3);
                        return;
                    }
                    this.b.seekTo((long)((int)l2), 2);
                    return;
                }
                this.b.seekTo((long)((int)l2), 1);
                return;
            }
            this.b.seekTo((long)((int)l2), 0);
            return;
        }
        this.b.seekTo((int)l2);
    }

    @Override
    public void a(Surface surface) {
        this.q();
        this.e = surface;
        this.b.setSurface(surface);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(SurfaceHolder surfaceHolder) throws Throwable {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            try {
                if (!this.g && surfaceHolder != null && surfaceHolder.getSurface() != null && this.a) {
                    this.b.setDisplay(surfaceHolder);
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            return;
        }
    }

    @Override
    public void a(com.bykv.vk.openvk.component.video.api.b b2) throws Throwable {
        if (Build.VERSION.SDK_INT >= 23) {
            PlaybackParams playbackParams = this.b.getPlaybackParams().setSpeed(b2.a());
            this.b.setPlaybackParams(playbackParams);
        }
    }

    @Override
    public void a(com.bykv.vk.openvk.component.video.api.c.c c2) {
        b b2 = this;
        synchronized (b2) {
            this.d = com.bykv.vk.openvk.component.video.a.a.a.a(com.bykv.vk.openvk.component.video.api.c.a(), c2);
            c.a(c2);
            this.b.setDataSource((MediaDataSource)this.d);
            return;
        }
    }

    @Override
    public void a(FileDescriptor fileDescriptor) throws Throwable {
        this.b.setDataSource(fileDescriptor);
    }

    @Override
    public void a(String string2) throws Throwable {
        Uri uri = Uri.parse((String)string2);
        String string3 = uri.getScheme();
        if (!TextUtils.isEmpty((CharSequence)string3) && string3.equalsIgnoreCase("file")) {
            this.b.setDataSource(uri.getPath());
            return;
        }
        this.b.setDataSource(string2);
    }

    @Override
    public void b(boolean bl) throws Throwable {
        this.b.setScreenOnWhilePlaying(bl);
    }

    @Override
    public void c(boolean bl) throws Throwable {
        this.b.setLooping(bl);
    }

    @Override
    public void d(boolean bl) throws Throwable {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null) {
            return;
        }
        if (bl) {
            mediaPlayer.setVolume(0.0f, 0.0f);
            return;
        }
        mediaPlayer.setVolume(1.0f, 1.0f);
    }

    @Override
    public void e() throws Throwable {
        this.b.start();
    }

    @Override
    public void f() throws Throwable {
        this.b.stop();
    }

    protected void finalize() throws Throwable {
        Object.super.finalize();
        this.q();
    }

    @Override
    public void g() throws Throwable {
        this.b.pause();
    }

    @Override
    public void h() {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override
    public long i() {
        int n2;
        try {
            n2 = this.b.getCurrentPosition();
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "getCurrentPosition error: ", throwable);
            return 0L;
        }
        return n2;
    }

    @Override
    public long j() {
        int n2;
        try {
            n2 = this.b.getDuration();
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "getDuration error: ", throwable);
            return 0L;
        }
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k() throws Throwable {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            if (!this.g) {
                this.b.release();
                this.g = true;
                this.q();
                this.o();
                this.a();
                this.p();
            }
            return;
        }
    }

    @Override
    public void l() throws Throwable {
        try {
            this.b.reset();
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "reset error: ", throwable);
        }
        this.o();
        this.a();
        this.p();
    }

    @Override
    public int m() {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override
    public int n() {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    private static class a
    implements MediaPlayer.OnBufferingUpdateListener,
    MediaPlayer.OnCompletionListener,
    MediaPlayer.OnErrorListener,
    MediaPlayer.OnInfoListener,
    MediaPlayer.OnPreparedListener,
    MediaPlayer.OnSeekCompleteListener,
    MediaPlayer.OnVideoSizeChangedListener {
        private final WeakReference<b> a;

        public a(b b2) {
            this.a = new WeakReference((Object)b2);
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int n2) {
            b b2 = (b)this.a.get();
            if (b2 == null) return;
            try {
                b2.a(n2);
                return;
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onBufferingUpdate error: ", throwable);
            }
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public void onCompletion(MediaPlayer mediaPlayer) {
            b b2 = (b)this.a.get();
            if (b2 == null) return;
            try {
                b2.c();
                return;
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onCompletion error: ", throwable);
            }
        }

        public boolean onError(MediaPlayer mediaPlayer, int n2, int n3) {
            boolean bl;
            block3 : {
                b b2;
                try {
                    Object[] arrobject = new Object[]{"onError: ", n2, n3};
                    com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO", arrobject);
                    b2 = (b)this.a.get();
                    bl = false;
                    if (b2 == null) break block3;
                }
                catch (Throwable throwable) {
                    com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onError error: ", throwable);
                    return false;
                }
                boolean bl2 = b2.a(n2, n3);
                bl = false;
                if (!bl2) break block3;
                bl = true;
            }
            return bl;
        }

        public boolean onInfo(MediaPlayer mediaPlayer, int n2, int n3) {
            boolean bl;
            block3 : {
                b b2;
                try {
                    com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO", "onInfo: ");
                    b2 = (b)this.a.get();
                    bl = false;
                    if (b2 == null) break block3;
                }
                catch (Throwable throwable) {
                    com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onInfo error: ", throwable);
                    return false;
                }
                boolean bl2 = b2.b(n2, n3);
                bl = false;
                if (!bl2) break block3;
                bl = true;
            }
            return bl;
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public void onPrepared(MediaPlayer mediaPlayer) {
            b b2 = (b)this.a.get();
            if (b2 == null) return;
            try {
                b2.b();
                return;
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onPrepared error: ", throwable);
            }
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            b b2 = (b)this.a.get();
            if (b2 == null) return;
            try {
                b2.d();
                return;
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onSeekComplete error: ", throwable);
            }
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int n2, int n3) {
            b b2 = (b)this.a.get();
            if (b2 == null) return;
            try {
                b2.a(n2, n3, 1, 1);
                return;
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onVideoSizeChanged error: ", throwable);
            }
        }
    }

}

