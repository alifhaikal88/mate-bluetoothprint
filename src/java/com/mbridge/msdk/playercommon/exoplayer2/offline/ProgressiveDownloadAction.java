/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction$Deserializer
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.Downloader
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloaderConstructorHelper
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.ProgressiveDownloader
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheUtil
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.DataInputStream
 *  java.io.DataOutputStream
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction;
import com.mbridge.msdk.playercommon.exoplayer2.offline.Downloader;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloaderConstructorHelper;
import com.mbridge.msdk.playercommon.exoplayer2.offline.ProgressiveDownloader;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ProgressiveDownloadAction
extends DownloadAction {
    public static final DownloadAction.Deserializer DESERIALIZER = new DownloadAction.Deserializer("progressive", 0){

        public final ProgressiveDownloadAction readFromStream(int n2, DataInputStream dataInputStream) throws IOException {
            Uri uri = Uri.parse((String)dataInputStream.readUTF());
            boolean bl = dataInputStream.readBoolean();
            byte[] arrby = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(arrby);
            String string = dataInputStream.readBoolean() ? dataInputStream.readUTF() : null;
            return new ProgressiveDownloadAction(uri, bl, arrby, string);
        }
    };
    private static final String TYPE = "progressive";
    private static final int VERSION;
    public final String customCacheKey;

    public ProgressiveDownloadAction(Uri uri, boolean bl, byte[] arrby, String string) {
        super(TYPE, 0, uri, bl, arrby);
        this.customCacheKey = string;
    }

    private String getCacheKey() {
        String string = this.customCacheKey;
        if (string != null) {
            return string;
        }
        return CacheUtil.generateKey((Uri)this.uri);
    }

    protected final ProgressiveDownloader createDownloader(DownloaderConstructorHelper downloaderConstructorHelper) {
        return new ProgressiveDownloader(this.uri, this.customCacheKey, downloaderConstructorHelper);
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!super.equals(object)) {
            return false;
        }
        ProgressiveDownloadAction progressiveDownloadAction = (ProgressiveDownloadAction)((Object)object);
        return Util.areEqual((Object)this.customCacheKey, (Object)progressiveDownloadAction.customCacheKey);
    }

    public final int hashCode() {
        int n2 = 31 * super.hashCode();
        String string = this.customCacheKey;
        int n3 = string != null ? string.hashCode() : 0;
        return n2 + n3;
    }

    public final boolean isSameMedia(DownloadAction downloadAction) {
        return downloadAction instanceof ProgressiveDownloadAction && this.getCacheKey().equals((Object)((ProgressiveDownloadAction)downloadAction).getCacheKey());
    }

    protected final void writeToStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeUTF(this.uri.toString());
        dataOutputStream.writeBoolean(this.isRemoveAction);
        dataOutputStream.writeInt(this.data.length);
        dataOutputStream.write(this.data);
        boolean bl = this.customCacheKey != null;
        dataOutputStream.writeBoolean(bl);
        if (bl) {
            dataOutputStream.writeUTF(this.customCacheKey);
        }
    }

}

