/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.database.ContentObserver
 *  android.net.Uri
 *  android.os.Handler
 *  android.os.Looper
 *  android.provider.Settings
 *  android.provider.Settings$System
 *  com.unity3d.services.core.device.Device
 *  com.unity3d.services.core.device.VolumeChange
 *  com.unity3d.services.core.device.VolumeChangeContentObserver$startObserving
 *  com.unity3d.services.core.device.VolumeChangeListener
 *  com.unity3d.services.core.properties.ClientProperties
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.device;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.VolumeChange;
import com.unity3d.services.core.device.VolumeChangeContentObserver;
import com.unity3d.services.core.device.VolumeChangeListener;
import com.unity3d.services.core.properties.ClientProperties;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/unity3d/services/core/device/VolumeChangeContentObserver;", "Lcom/unity3d/services/core/device/VolumeChange;", "()V", "contentObserver", "Landroid/database/ContentObserver;", "listeners", "", "Lcom/unity3d/services/core/device/VolumeChangeListener;", "clearAllListeners", "", "registerListener", "volumeChangeListener", "startObserving", "stopObserving", "triggerListeners", "unregisterListener", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class VolumeChangeContentObserver
implements VolumeChange {
    private ContentObserver contentObserver;
    private List<VolumeChangeListener> listeners = (List)new ArrayList();

    public static final /* synthetic */ void access$triggerListeners(VolumeChangeContentObserver volumeChangeContentObserver) {
        volumeChangeContentObserver.triggerListeners();
    }

    private final void triggerListeners() {
        VolumeChangeContentObserver volumeChangeContentObserver = this;
        synchronized (volumeChangeContentObserver) {
            try {
                for (VolumeChangeListener volumeChangeListener : this.listeners) {
                    volumeChangeListener.onVolumeChanged(Device.getStreamVolume((int)volumeChangeListener.getStreamType()));
                }
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    public void clearAllListeners() {
        VolumeChangeContentObserver volumeChangeContentObserver = this;
        synchronized (volumeChangeContentObserver) {
            this.listeners.clear();
            this.stopObserving();
            return;
        }
    }

    public void registerListener(VolumeChangeListener volumeChangeListener) {
        VolumeChangeContentObserver volumeChangeContentObserver = this;
        synchronized (volumeChangeContentObserver) {
            Intrinsics.checkNotNullParameter((Object)volumeChangeListener, (String)"volumeChangeListener");
            if (!this.listeners.contains((Object)volumeChangeListener)) {
                this.startObserving();
                this.listeners.add((Object)volumeChangeListener);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void startObserving() {
        VolumeChangeContentObserver volumeChangeContentObserver = this;
        synchronized (volumeChangeContentObserver) {
            ContentResolver contentResolver;
            ContentObserver contentObserver = this.contentObserver;
            if (contentObserver != null) {
                return;
            }
            this.contentObserver = new ContentObserver(this, new Handler(Looper.getMainLooper())){
                final /* synthetic */ VolumeChangeContentObserver this$0;
                {
                    this.this$0 = volumeChangeContentObserver;
                    super(handler);
                }

                public boolean deliverSelfNotifications() {
                    return false;
                }

                public void onChange(boolean bl, Uri uri) {
                    VolumeChangeContentObserver.access$triggerListeners(this.this$0);
                }
            };
            Context context = ClientProperties.getApplicationContext();
            if (context != null && (contentResolver = context.getContentResolver()) != null) {
                Uri uri = Settings.System.CONTENT_URI;
                ContentObserver contentObserver2 = this.contentObserver;
                Intrinsics.checkNotNull((Object)contentObserver2, (String)"null cannot be cast to non-null type android.database.ContentObserver");
                contentResolver.registerContentObserver(uri, true, contentObserver2);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void stopObserving() {
        VolumeChangeContentObserver volumeChangeContentObserver = this;
        synchronized (volumeChangeContentObserver) {
            ContentResolver contentResolver;
            ContentObserver contentObserver = this.contentObserver;
            if (contentObserver == null) {
                return;
            }
            Context context = ClientProperties.getApplicationContext();
            if (context != null && (contentResolver = context.getContentResolver()) != null) {
                ContentObserver contentObserver2 = this.contentObserver;
                Intrinsics.checkNotNull((Object)contentObserver2);
                contentResolver.unregisterContentObserver(contentObserver2);
            }
            this.contentObserver = null;
            return;
        }
    }

    public void unregisterListener(VolumeChangeListener volumeChangeListener) {
        VolumeChangeContentObserver volumeChangeContentObserver = this;
        synchronized (volumeChangeContentObserver) {
            Intrinsics.checkNotNullParameter((Object)volumeChangeListener, (String)"volumeChangeListener");
            this.listeners.remove((Object)volumeChangeListener);
            if (this.listeners.isEmpty()) {
                this.stopObserving();
            }
            return;
        }
    }
}

