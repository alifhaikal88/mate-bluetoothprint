/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadException
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloaderConstructorHelper
 *  java.io.ByteArrayOutputStream
 *  java.io.DataInputStream
 *  java.io.DataOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Class
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadException;
import com.mbridge.msdk.playercommon.exoplayer2.offline.Downloader;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloaderConstructorHelper;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

public abstract class DownloadAction {
    public final byte[] data;
    public final boolean isRemoveAction;
    public final String type;
    public final Uri uri;
    public final int version;

    protected DownloadAction(String string, int n2, Uri uri, boolean bl, byte[] arrby) {
        this.type = string;
        this.version = n2;
        this.uri = uri;
        this.isRemoveAction = bl;
        if (arrby == null) {
            arrby = new byte[]{};
        }
        this.data = arrby;
    }

    public static DownloadAction deserializeFromStream(Deserializer[] arrdeserializer, InputStream inputStream) throws IOException {
        DownloadException downloadException;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        String string = dataInputStream.readUTF();
        int n2 = dataInputStream.readInt();
        for (Deserializer deserializer : arrdeserializer) {
            if (!string.equals((Object)deserializer.type) || deserializer.version < n2) continue;
            return deserializer.readFromStream(n2, dataInputStream);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No deserializer found for:");
        stringBuilder.append(string);
        stringBuilder.append(", ");
        stringBuilder.append(n2);
        downloadException = new DownloadException(stringBuilder.toString());
        throw downloadException;
    }

    public static void serializeToStream(DownloadAction downloadAction, OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(downloadAction.type);
        dataOutputStream.writeInt(downloadAction.version);
        downloadAction.writeToStream(dataOutputStream);
        dataOutputStream.flush();
    }

    protected abstract Downloader createDownloader(DownloaderConstructorHelper var1);

    public boolean equals(Object object) {
        boolean bl = false;
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            DownloadAction downloadAction = (DownloadAction)object;
            boolean bl2 = this.type.equals((Object)downloadAction.type);
            bl = false;
            if (bl2) {
                int n2 = this.version;
                int n3 = downloadAction.version;
                bl = false;
                if (n2 == n3) {
                    boolean bl3 = this.uri.equals((Object)downloadAction.uri);
                    bl = false;
                    if (bl3) {
                        boolean bl4 = this.isRemoveAction;
                        boolean bl5 = downloadAction.isRemoveAction;
                        bl = false;
                        if (bl4 == bl5) {
                            boolean bl6 = Arrays.equals((byte[])this.data, (byte[])downloadAction.data);
                            bl = false;
                            if (bl6) {
                                bl = true;
                            }
                        }
                    }
                }
            }
        }
        return bl;
    }

    public int hashCode() {
        return 31 * (31 * this.uri.hashCode() + this.isRemoveAction) + Arrays.hashCode((byte[])this.data);
    }

    public boolean isSameMedia(DownloadAction downloadAction) {
        return this.uri.equals((Object)downloadAction.uri);
    }

    public final byte[] toByteArray() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DownloadAction.serializeToStream(this, (OutputStream)byteArrayOutputStream);
        }
        catch (IOException iOException) {
            throw new IllegalStateException();
        }
        return byteArrayOutputStream.toByteArray();
    }

    protected abstract void writeToStream(DataOutputStream var1) throws IOException;

    public static abstract class Deserializer {
        public final String type;
        public final int version;

        public Deserializer(String string, int n2) {
            this.type = string;
            this.version = n2;
        }

        public abstract DownloadAction readFromStream(int var1, DataInputStream var2) throws IOException;
    }

}

