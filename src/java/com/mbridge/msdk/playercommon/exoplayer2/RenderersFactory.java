/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.mbridge.msdk.playercommon.exoplayer2.Renderer
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.Renderer;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataOutput;
import com.mbridge.msdk.playercommon.exoplayer2.text.TextOutput;
import com.mbridge.msdk.playercommon.exoplayer2.video.VideoRendererEventListener;

public interface RenderersFactory {
    public Renderer[] createRenderers(Handler var1, VideoRendererEventListener var2, AudioRendererEventListener var3, TextOutput var4, MetadataOutput var5, DrmSessionManager<FrameworkMediaCrypto> var6);
}

