/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download;

public final class DownloadPriority
extends Enum<DownloadPriority> {
    private static final /* synthetic */ DownloadPriority[] $VALUES;
    public static final /* enum */ DownloadPriority HIGH;
    public static final /* enum */ DownloadPriority IMMEDIATE;
    public static final /* enum */ DownloadPriority LOW;
    public static final /* enum */ DownloadPriority MEDIUM;

    static {
        DownloadPriority downloadPriority;
        DownloadPriority downloadPriority2;
        DownloadPriority downloadPriority3;
        DownloadPriority downloadPriority4;
        LOW = downloadPriority4 = new DownloadPriority();
        MEDIUM = downloadPriority2 = new DownloadPriority();
        HIGH = downloadPriority3 = new DownloadPriority();
        IMMEDIATE = downloadPriority = new DownloadPriority();
        $VALUES = new DownloadPriority[]{downloadPriority4, downloadPriority2, downloadPriority3, downloadPriority};
    }

    public static DownloadPriority valueOf(String string) {
        return (DownloadPriority)Enum.valueOf(DownloadPriority.class, (String)string);
    }

    public static DownloadPriority[] values() {
        return (DownloadPriority[])$VALUES.clone();
    }
}

