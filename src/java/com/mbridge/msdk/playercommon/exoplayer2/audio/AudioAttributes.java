/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.AudioAttributes
 *  android.media.AudioAttributes$Builder
 *  java.lang.Class
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.media.AudioAttributes;

public final class AudioAttributes {
    public static final AudioAttributes DEFAULT = new Builder().build();
    private android.media.AudioAttributes audioAttributesV21;
    public final int contentType;
    public final int flags;
    public final int usage;

    private AudioAttributes(int n2, int n3, int n4) {
        this.contentType = n2;
        this.flags = n3;
        this.usage = n4;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            AudioAttributes audioAttributes = (AudioAttributes)object;
            return this.contentType == audioAttributes.contentType && this.flags == audioAttributes.flags && this.usage == audioAttributes.usage;
        }
        return false;
    }

    final android.media.AudioAttributes getAudioAttributesV21() {
        if (this.audioAttributesV21 == null) {
            this.audioAttributesV21 = new AudioAttributes.Builder().setContentType(this.contentType).setFlags(this.flags).setUsage(this.usage).build();
        }
        return this.audioAttributesV21;
    }

    public final int hashCode() {
        return 31 * (31 * (527 + this.contentType) + this.flags) + this.usage;
    }

    public static final class Builder {
        private int contentType = 0;
        private int flags = 0;
        private int usage = 1;

        public final AudioAttributes build() {
            return new AudioAttributes(this.contentType, this.flags, this.usage);
        }

        public final Builder setContentType(int n2) {
            this.contentType = n2;
            return this;
        }

        public final Builder setFlags(int n2) {
            this.flags = n2;
            return this;
        }

        public final Builder setUsage(int n2) {
            this.usage = n2;
            return this;
        }
    }

}

