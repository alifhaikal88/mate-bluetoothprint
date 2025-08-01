/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.inmobi.media.c5$a$
 *  com.inmobi.media.c5$a$$ExternalSyntheticBackport0
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 */
package com.unity3d.ads.core.data.datasource;

import com.inmobi.media.c5$a$;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007"}, d2={"Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "", "()V", "MuteChange", "VolumeChange", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange$MuteChange;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange$VolumeChange;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public abstract class VolumeSettingsChange {
    private VolumeSettingsChange() {
    }

    public /* synthetic */ VolumeSettingsChange(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u00d6\u0003J\t\u0010\u000b\u001a\u00020\fH\u00d6\u0001J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005\u00a8\u0006\u000f"}, d2={"Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange$MuteChange;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "isMuted", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class MuteChange
    extends VolumeSettingsChange {
        private final boolean isMuted;

        public MuteChange(boolean bl) {
            super(null);
            this.isMuted = bl;
        }

        public static /* synthetic */ MuteChange copy$default(MuteChange muteChange, boolean bl, int n2, Object object) {
            if ((n2 & 1) != 0) {
                bl = muteChange.isMuted;
            }
            return muteChange.copy(bl);
        }

        public final boolean component1() {
            return this.isMuted;
        }

        public final MuteChange copy(boolean bl) {
            return new MuteChange(bl);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof MuteChange)) {
                return false;
            }
            MuteChange muteChange = (MuteChange)object;
            return this.isMuted == muteChange.isMuted;
        }

        public int hashCode() {
            int n2 = this.isMuted ? 1 : 0;
            if (n2 != 0) {
                n2 = 1;
            }
            return n2;
        }

        public final boolean isMuted() {
            return this.isMuted;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MuteChange(isMuted=");
            stringBuilder.append(this.isMuted);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
    }

    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange$VolumeChange;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "volume", "", "(D)V", "getVolume", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class VolumeChange
    extends VolumeSettingsChange {
        private final double volume;

        public VolumeChange(double d2) {
            super(null);
            this.volume = d2;
        }

        public static /* synthetic */ VolumeChange copy$default(VolumeChange volumeChange, double d2, int n2, Object object) {
            if ((n2 & 1) != 0) {
                d2 = volumeChange.volume;
            }
            return volumeChange.copy(d2);
        }

        public final double component1() {
            return this.volume;
        }

        public final VolumeChange copy(double d2) {
            return new VolumeChange(d2);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof VolumeChange)) {
                return false;
            }
            VolumeChange volumeChange = (VolumeChange)object;
            return Double.compare((double)this.volume, (double)volumeChange.volume) == 0;
        }

        public final double getVolume() {
            return this.volume;
        }

        public int hashCode() {
            return c5$a$.ExternalSyntheticBackport0.m((double)this.volume);
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("VolumeChange(volume=");
            stringBuilder.append(this.volume);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
    }

}

