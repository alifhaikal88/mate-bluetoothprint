/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.Renderer
 *  com.mbridge.msdk.playercommon.exoplayer2.RenderersFactory
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto
 *  com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecSelector
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataRenderer
 *  com.mbridge.msdk.playercommon.exoplayer2.text.TextOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.text.TextRenderer
 *  com.mbridge.msdk.playercommon.exoplayer2.video.MediaCodecVideoRenderer
 *  com.mbridge.msdk.playercommon.exoplayer2.video.VideoRendererEventListener
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 *  java.lang.reflect.Constructor
 *  java.util.ArrayList
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.Renderer;
import com.mbridge.msdk.playercommon.exoplayer2.RenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecSelector;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataOutput;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.text.TextOutput;
import com.mbridge.msdk.playercommon.exoplayer2.text.TextRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.video.MediaCodecVideoRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.video.VideoRendererEventListener;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

public class DefaultRenderersFactory
implements RenderersFactory {
    public static final long DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS = 5000L;
    public static final int EXTENSION_RENDERER_MODE_OFF = 0;
    public static final int EXTENSION_RENDERER_MODE_ON = 1;
    public static final int EXTENSION_RENDERER_MODE_PREFER = 2;
    protected static final int MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY = 50;
    private static final String TAG = "DefaultRenderersFactory";
    private final long allowedVideoJoiningTimeMs;
    private final Context context;
    private final DrmSessionManager<FrameworkMediaCrypto> drmSessionManager;
    private final int extensionRendererMode;

    public DefaultRenderersFactory(Context context) {
        this(context, 0);
    }

    public DefaultRenderersFactory(Context context, int n2) {
        this(context, null, n2, 5000L);
    }

    public DefaultRenderersFactory(Context context, int n2, long l2) {
        this(context, null, n2, l2);
    }

    public DefaultRenderersFactory(Context context, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager) {
        this(context, drmSessionManager, 0);
    }

    public DefaultRenderersFactory(Context context, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, int n2) {
        this(context, drmSessionManager, n2, 5000L);
    }

    public DefaultRenderersFactory(Context context, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, int n2, long l2) {
        this.context = context;
        this.extensionRendererMode = n2;
        this.allowedVideoJoiningTimeMs = l2;
        this.drmSessionManager = drmSessionManager;
    }

    protected AudioProcessor[] buildAudioProcessors() {
        return new AudioProcessor[0];
    }

    /*
     * Exception decompiling
     */
    protected void buildAudioRenderers(Context var1, DrmSessionManager<FrameworkMediaCrypto> var2, AudioProcessor[] var3, Handler var4, AudioRendererEventListener var5, int var6, ArrayList<Renderer> var7) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl146 : FAKE_TRY : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    protected void buildMetadataRenderers(Context context, MetadataOutput metadataOutput, Looper looper, int n2, ArrayList<Renderer> arrayList) {
        arrayList.add((Object)new MetadataRenderer(metadataOutput, looper));
    }

    protected void buildMiscellaneousRenderers(Context context, Handler handler, int n2, ArrayList<Renderer> arrayList) {
    }

    protected void buildTextRenderers(Context context, TextOutput textOutput, Looper looper, int n2, ArrayList<Renderer> arrayList) {
        arrayList.add((Object)new TextRenderer(textOutput, looper));
    }

    protected void buildVideoRenderers(Context context, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, long l2, Handler handler, VideoRendererEventListener videoRendererEventListener, int n2, ArrayList<Renderer> arrayList) {
        MediaCodecVideoRenderer mediaCodecVideoRenderer = new MediaCodecVideoRenderer(context, MediaCodecSelector.DEFAULT, l2, drmSessionManager, false, handler, videoRendererEventListener, 50);
        arrayList.add((Object)mediaCodecVideoRenderer);
        if (n2 == 0) {
            return;
        }
        int n3 = arrayList.size();
        if (n2 == 2) {
            --n3;
        }
        try {
            Class class_ = Class.forName((String)"com.mbridge.msdk.playercommon.exoplayer2.ext.vp9.LibvpxVideoRenderer");
            Class[] arrclass = new Class[]{Boolean.TYPE, Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE};
            Constructor constructor = class_.getConstructor(arrclass);
            Object[] arrobject = new Object[]{true, l2, handler, videoRendererEventListener, 50};
            arrayList.add(n3, (Object)((Renderer)constructor.newInstance(arrobject)));
            Log.i((String)TAG, (String)"Loaded LibvpxVideoRenderer.");
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException("Error instantiating VP9 extension", (Throwable)exception);
        }
        catch (ClassNotFoundException classNotFoundException) {
            return;
        }
    }

    public Renderer[] createRenderers(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager) {
        DrmSessionManager<FrameworkMediaCrypto> drmSessionManager2 = drmSessionManager == null ? this.drmSessionManager : drmSessionManager;
        ArrayList arrayList = new ArrayList();
        Context context = this.context;
        long l2 = this.allowedVideoJoiningTimeMs;
        int n2 = this.extensionRendererMode;
        DrmSessionManager<FrameworkMediaCrypto> drmSessionManager3 = drmSessionManager2;
        this.buildVideoRenderers(context, drmSessionManager3, l2, handler, videoRendererEventListener, n2, (ArrayList<Renderer>)arrayList);
        this.buildAudioRenderers(this.context, drmSessionManager3, this.buildAudioProcessors(), handler, audioRendererEventListener, this.extensionRendererMode, (ArrayList<Renderer>)arrayList);
        this.buildTextRenderers(this.context, textOutput, handler.getLooper(), this.extensionRendererMode, (ArrayList<Renderer>)arrayList);
        this.buildMetadataRenderers(this.context, metadataOutput, handler.getLooper(), this.extensionRendererMode, (ArrayList<Renderer>)arrayList);
        this.buildMiscellaneousRenderers(this.context, handler, this.extensionRendererMode, (ArrayList<Renderer>)arrayList);
        return (Renderer[])arrayList.toArray((Object[])new Renderer[arrayList.size()]);
    }

    public static @interface ExtensionRendererMode {
    }

}

