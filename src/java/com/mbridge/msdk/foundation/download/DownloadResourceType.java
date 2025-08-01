/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download;

public final class DownloadResourceType
extends Enum<DownloadResourceType> {
    private static final /* synthetic */ DownloadResourceType[] $VALUES;
    public static final /* enum */ DownloadResourceType DOWNLOAD_RESOURCE_TYPE_HTML;
    public static final /* enum */ DownloadResourceType DOWNLOAD_RESOURCE_TYPE_IMAGE;
    public static final /* enum */ DownloadResourceType DOWNLOAD_RESOURCE_TYPE_OTHER;
    public static final /* enum */ DownloadResourceType DOWNLOAD_RESOURCE_TYPE_VIDEO;
    public static final /* enum */ DownloadResourceType DOWNLOAD_RESOURCE_TYPE_ZIP;
    public int resourceType;

    static {
        DownloadResourceType downloadResourceType;
        DownloadResourceType downloadResourceType2;
        DownloadResourceType downloadResourceType3;
        DownloadResourceType downloadResourceType4;
        DownloadResourceType downloadResourceType5;
        DOWNLOAD_RESOURCE_TYPE_VIDEO = downloadResourceType3 = new DownloadResourceType(0);
        DOWNLOAD_RESOURCE_TYPE_ZIP = downloadResourceType2 = new DownloadResourceType(1);
        DOWNLOAD_RESOURCE_TYPE_IMAGE = downloadResourceType5 = new DownloadResourceType(2);
        DOWNLOAD_RESOURCE_TYPE_HTML = downloadResourceType4 = new DownloadResourceType(3);
        DOWNLOAD_RESOURCE_TYPE_OTHER = downloadResourceType = new DownloadResourceType(4);
        $VALUES = new DownloadResourceType[]{downloadResourceType3, downloadResourceType2, downloadResourceType5, downloadResourceType4, downloadResourceType};
    }

    private DownloadResourceType(int n3) {
        this.resourceType = n3;
    }

    public static DownloadResourceType getDownloadResourceType(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            return null;
                        }
                        return DOWNLOAD_RESOURCE_TYPE_OTHER;
                    }
                    return DOWNLOAD_RESOURCE_TYPE_HTML;
                }
                return DOWNLOAD_RESOURCE_TYPE_IMAGE;
            }
            return DOWNLOAD_RESOURCE_TYPE_ZIP;
        }
        return DOWNLOAD_RESOURCE_TYPE_VIDEO;
    }

    public static DownloadResourceType valueOf(String string) {
        return (DownloadResourceType)Enum.valueOf(DownloadResourceType.class, (String)string);
    }

    public static DownloadResourceType[] values() {
        return (DownloadResourceType[])$VALUES.clone();
    }
}

