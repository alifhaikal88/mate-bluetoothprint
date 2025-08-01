/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.safedk.android.utils.Logger;

public final class AudioCapabilitiesReceiver {
    AudioCapabilities audioCapabilities;
    private final Context context;
    private final Listener listener;
    private final BroadcastReceiver receiver;

    public AudioCapabilitiesReceiver(Context context, Listener listener) {
        this.context = (Context)Assertions.checkNotNull((Object)context);
        this.listener = (Listener)Assertions.checkNotNull((Object)listener);
        int n2 = Util.SDK_INT;
        HdmiAudioPlugBroadcastReceiver hdmiAudioPlugBroadcastReceiver = null;
        if (n2 >= 21) {
            hdmiAudioPlugBroadcastReceiver = new HdmiAudioPlugBroadcastReceiver();
        }
        this.receiver = hdmiAudioPlugBroadcastReceiver;
    }

    public final AudioCapabilities register() {
        AudioCapabilities audioCapabilities;
        BroadcastReceiver broadcastReceiver = this.receiver;
        Intent intent = broadcastReceiver == null ? null : this.context.registerReceiver(broadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        this.audioCapabilities = audioCapabilities = AudioCapabilities.getCapabilities(intent);
        return audioCapabilities;
    }

    public final void unregister() {
        BroadcastReceiver broadcastReceiver = this.receiver;
        if (broadcastReceiver != null) {
            this.context.unregisterReceiver(broadcastReceiver);
        }
    }

    private final class HdmiAudioPlugBroadcastReceiver
    extends BroadcastReceiver {
        private HdmiAudioPlugBroadcastReceiver() {
        }

        public final void onReceive(Context context, Intent intent) {
            Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/playercommon/exoplayer2/audio/AudioCapabilitiesReceiver$HdmiAudioPlugBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            this.safedk_AudioCapabilitiesReceiver$HdmiAudioPlugBroadcastReceiver_onReceive_bd8c99cdf8bbe21b6a6a948585ccec60(context, intent);
        }

        public void safedk_AudioCapabilitiesReceiver$HdmiAudioPlugBroadcastReceiver_onReceive_bd8c99cdf8bbe21b6a6a948585ccec60(Context context, Intent intent) {
            AudioCapabilities audioCapabilities;
            if (!this.isInitialStickyBroadcast() && !(audioCapabilities = AudioCapabilities.getCapabilities((Intent)intent)).equals((Object)AudioCapabilitiesReceiver.this.audioCapabilities)) {
                AudioCapabilitiesReceiver.this.audioCapabilities = audioCapabilities;
                AudioCapabilitiesReceiver.this.listener.onAudioCapabilitiesChanged(audioCapabilities);
            }
        }
    }

    public static interface Listener {
        public void onAudioCapabilitiesChanged(AudioCapabilities var1);
    }

}

