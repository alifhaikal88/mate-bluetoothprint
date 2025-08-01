/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.unity3d.services.core.device.VolumeChange
 *  com.unity3d.services.core.device.VolumeChangeListener
 *  com.unity3d.services.core.device.VolumeChangeMonitor$registerVolumeChangeListener
 *  com.unity3d.services.core.device.VolumeChangeMonitor$registerVolumeChangeListener$listener
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.device;

import android.util.SparseArray;
import com.unity3d.services.core.device.VolumeChange;
import com.unity3d.services.core.device.VolumeChangeListener;
import com.unity3d.services.core.device.VolumeChangeMonitor;
import com.unity3d.services.core.webview.bridge.IEventSender;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/unity3d/services/core/device/VolumeChangeMonitor;", "", "eventSender", "Lcom/unity3d/services/core/webview/bridge/IEventSender;", "volumeChange", "Lcom/unity3d/services/core/device/VolumeChange;", "(Lcom/unity3d/services/core/webview/bridge/IEventSender;Lcom/unity3d/services/core/device/VolumeChange;)V", "volumeChangeListeners", "Landroid/util/SparseArray;", "Lcom/unity3d/services/core/device/VolumeChangeListener;", "registerVolumeChangeListener", "", "streamType", "", "unregisterVolumeChangeListener", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class VolumeChangeMonitor {
    private final IEventSender eventSender;
    private final VolumeChange volumeChange;
    private final SparseArray<VolumeChangeListener> volumeChangeListeners;

    public VolumeChangeMonitor(IEventSender iEventSender, VolumeChange volumeChange) {
        Intrinsics.checkNotNullParameter((Object)iEventSender, (String)"eventSender");
        Intrinsics.checkNotNullParameter((Object)volumeChange, (String)"volumeChange");
        this.eventSender = iEventSender;
        this.volumeChange = volumeChange;
        this.volumeChangeListeners = new SparseArray();
    }

    public static final /* synthetic */ IEventSender access$getEventSender$p(VolumeChangeMonitor volumeChangeMonitor) {
        return volumeChangeMonitor.eventSender;
    }

    public final void registerVolumeChangeListener(int n2) {
        if (this.volumeChangeListeners.get(n2) == null) {
            VolumeChangeListener volumeChangeListener = new VolumeChangeListener(this, n2){
                final /* synthetic */ int $streamType;
                final /* synthetic */ VolumeChangeMonitor this$0;
                {
                    this.this$0 = volumeChangeMonitor;
                    this.$streamType = n2;
                }

                public int getStreamType() {
                    return this.$streamType;
                }

                public void onVolumeChanged(int n2) {
                    IEventSender iEventSender = VolumeChangeMonitor.access$getEventSender$p(this.this$0);
                    java.lang.Enum enum_ = (java.lang.Enum)com.unity3d.services.core.webview.WebViewEventCategory.DEVICEINFO;
                    java.lang.Enum enum_2 = (java.lang.Enum)com.unity3d.services.core.device.DeviceInfoEvent.VOLUME_CHANGED;
                    Object[] arrobject = new Object[]{this.getStreamType(), n2, com.unity3d.services.core.device.Device.getStreamMaxVolume(this.$streamType)};
                    iEventSender.sendEvent(enum_, enum_2, arrobject);
                }
            };
            this.volumeChangeListeners.append(n2, (Object)volumeChangeListener);
            this.volumeChange.registerListener(volumeChangeListener);
        }
    }

    public final void unregisterVolumeChangeListener(int n2) {
        if (this.volumeChangeListeners.get(n2) != null) {
            VolumeChangeListener volumeChangeListener = (VolumeChangeListener)this.volumeChangeListeners.get(n2);
            VolumeChange volumeChange = this.volumeChange;
            Intrinsics.checkNotNullExpressionValue((Object)volumeChangeListener, (String)"listener");
            volumeChange.unregisterListener(volumeChangeListener);
            this.volumeChangeListeners.remove(n2);
        }
    }
}

