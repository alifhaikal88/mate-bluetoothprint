/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.AssetFileDescriptor
 *  android.content.res.Resources
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  java.io.EOFException
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.TransferListener;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class RawResourceDataSource
implements DataSource {
    public static final String RAW_RESOURCE_SCHEME = "rawresource";
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private InputStream inputStream;
    private final TransferListener<? super RawResourceDataSource> listener;
    private boolean opened;
    private final Resources resources;
    private Uri uri;

    public RawResourceDataSource(Context context) {
        this(context, null);
    }

    public RawResourceDataSource(Context context, TransferListener<? super RawResourceDataSource> transferListener) {
        this.resources = context.getResources();
        this.listener = transferListener;
    }

    public static Uri buildRawResourceUri(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("rawresource:///");
        stringBuilder.append(n2);
        return Uri.parse((String)stringBuilder.toString());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public final void close() throws RawResourceDataSourceException {
        Throwable throwable4222;
        Throwable throwable22222;
        block14 : {
            Throwable throwable32222;
            block13 : {
                block12 : {
                    this.uri = null;
                    InputStream inputStream = this.inputStream;
                    if (inputStream == null) break block12;
                    inputStream.close();
                }
                this.inputStream = null;
                AssetFileDescriptor assetFileDescriptor = this.assetFileDescriptor;
                if (assetFileDescriptor == null) break block13;
                assetFileDescriptor.close();
            }
            this.assetFileDescriptor = null;
            if (!this.opened) return;
            this.opened = false;
            TransferListener<? super RawResourceDataSource> transferListener = this.listener;
            if (transferListener == null) return;
            transferListener.onTransferEnd(this);
            return;
            {
                catch (Throwable throwable32222) {
                }
                catch (IOException iOException) {}
                {
                    throw new RawResourceDataSourceException(iOException);
                }
            }
            this.assetFileDescriptor = null;
            if (!this.opened) throw throwable32222;
            this.opened = false;
            transferListener = this.listener;
            if (transferListener == null) throw throwable32222;
            transferListener.onTransferEnd(this);
            throw throwable32222;
            {
                catch (Throwable throwable4222) {
                }
                catch (IOException iOException) {}
                {
                    throw new RawResourceDataSourceException(iOException);
                }
            }
            this.inputStream = null;
            AssetFileDescriptor assetFileDescriptor = this.assetFileDescriptor;
            if (assetFileDescriptor == null) break block14;
            assetFileDescriptor.close();
        }
        this.assetFileDescriptor = null;
        if (!this.opened) throw throwable4222;
        this.opened = false;
        TransferListener<? super RawResourceDataSource> transferListener = this.listener;
        if (transferListener == null) throw throwable4222;
        transferListener.onTransferEnd(this);
        throw throwable4222;
        {
            catch (Throwable throwable22222) {
            }
            catch (IOException iOException) {}
            {
                throw new RawResourceDataSourceException(iOException);
            }
        }
        this.assetFileDescriptor = null;
        if (!this.opened) throw throwable22222;
        this.opened = false;
        transferListener = this.listener;
        if (transferListener == null) throw throwable22222;
        transferListener.onTransferEnd(this);
        throw throwable22222;
    }

    @Override
    public final Uri getUri() {
        return this.uri;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public final long open(DataSpec dataSpec) throws RawResourceDataSourceException {
        try {
            Uri uri;
            this.uri = uri = dataSpec.uri;
            boolean bl = TextUtils.equals((CharSequence)RAW_RESOURCE_SCHEME, (CharSequence)uri.getScheme());
            if (!bl) throw new RawResourceDataSourceException("URI must use scheme rawresource");
            int n2 = Integer.parseInt((String)this.uri.getLastPathSegment());
            {
                catch (NumberFormatException numberFormatException) {
                    throw new RawResourceDataSourceException("Resource identifier must be an integer.");
                }
            }
            this.assetFileDescriptor = this.resources.openRawResourceFd(n2);
            FileInputStream fileInputStream = new FileInputStream(this.assetFileDescriptor.getFileDescriptor());
            this.inputStream = fileInputStream;
            fileInputStream.skip(this.assetFileDescriptor.getStartOffset());
            if (this.inputStream.skip(dataSpec.position) >= dataSpec.position) {
                long l2 = dataSpec.length;
                long l3 = -1L;
                if (l2 != l3) {
                    this.bytesRemaining = dataSpec.length;
                } else {
                    long l4 = this.assetFileDescriptor.getLength();
                    if (l4 != l3) {
                        l3 = l4 - dataSpec.position;
                    }
                    this.bytesRemaining = l3;
                }
                this.opened = true;
                TransferListener<? super RawResourceDataSource> transferListener = this.listener;
                if (transferListener == null) return this.bytesRemaining;
                transferListener.onTransferStart(this, dataSpec);
                return this.bytesRemaining;
            }
            throw new EOFException();
        }
        catch (IOException iOException) {
            throw new RawResourceDataSourceException(iOException);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public final int read(byte[] var1_1, int var2_2, int var3_3) throws RawResourceDataSourceException {
        block5 : {
            if (var3_3 == 0) {
                return 0;
            }
            var4_4 = this.bytesRemaining;
            if (var4_4 == 0L) {
                return -1;
            }
            if (var4_4 == -1L) ** GOTO lbl10
            var6_5 = var3_3;
            try {
                var3_3 = (int)Math.min((long)var4_4, (long)var6_5);
lbl10: // 2 sources:
                var9_6 = this.inputStream.read(var1_1, var2_2, var3_3);
                if (var9_6 != -1) break block5;
                if (this.bytesRemaining != -1L) throw new RawResourceDataSourceException((IOException)new EOFException());
                return -1;
            }
            catch (IOException var8_9) {
                throw new RawResourceDataSourceException(var8_9);
            }
        }
        var10_7 = this.bytesRemaining;
        if (var10_7 != -1L) {
            this.bytesRemaining = var10_7 - (long)var9_6;
        }
        if ((var12_8 = this.listener) == null) return var9_6;
        var12_8.onBytesTransferred(this, var9_6);
        return var9_6;
    }

    public static class RawResourceDataSourceException
    extends IOException {
        public RawResourceDataSourceException(IOException iOException) {
            super((Throwable)iOException);
        }

        public RawResourceDataSourceException(String string) {
            super(string);
        }
    }

}

