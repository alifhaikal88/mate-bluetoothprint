/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.res.AssetFileDescriptor
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  java.io.EOFException
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.channels.FileChannel
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.TransferListener;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

public final class ContentDataSource
implements DataSource {
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private FileInputStream inputStream;
    private final TransferListener<? super ContentDataSource> listener;
    private boolean opened;
    private final ContentResolver resolver;
    private Uri uri;

    public ContentDataSource(Context context) {
        this(context, null);
    }

    public ContentDataSource(Context context, TransferListener<? super ContentDataSource> transferListener) {
        this.resolver = context.getContentResolver();
        this.listener = transferListener;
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
    public final void close() throws ContentDataSourceException {
        Throwable throwable4222;
        Throwable throwable22222;
        block14 : {
            Throwable throwable32222;
            block13 : {
                block12 : {
                    this.uri = null;
                    FileInputStream fileInputStream = this.inputStream;
                    if (fileInputStream == null) break block12;
                    fileInputStream.close();
                }
                this.inputStream = null;
                AssetFileDescriptor assetFileDescriptor = this.assetFileDescriptor;
                if (assetFileDescriptor == null) break block13;
                assetFileDescriptor.close();
            }
            this.assetFileDescriptor = null;
            if (!this.opened) return;
            this.opened = false;
            TransferListener<? super ContentDataSource> transferListener = this.listener;
            if (transferListener == null) return;
            transferListener.onTransferEnd(this);
            return;
            {
                catch (Throwable throwable32222) {
                }
                catch (IOException iOException) {}
                {
                    throw new ContentDataSourceException(iOException);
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
                    throw new ContentDataSourceException(iOException);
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
        TransferListener<? super ContentDataSource> transferListener = this.listener;
        if (transferListener == null) throw throwable4222;
        transferListener.onTransferEnd(this);
        throw throwable4222;
        {
            catch (Throwable throwable22222) {
            }
            catch (IOException iOException) {}
            {
                throw new ContentDataSourceException(iOException);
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public final long open(DataSpec var1_1) throws ContentDataSourceException {
        block6 : {
            block7 : {
                try {
                    this.uri = var3_2 = var1_1.uri;
                    this.assetFileDescriptor = var4_3 = this.resolver.openAssetFileDescriptor(var3_2, "r");
                    if (var4_3 == null) ** GOTO lbl34
                    this.inputStream = new FileInputStream(this.assetFileDescriptor.getFileDescriptor());
                    var5_4 = this.assetFileDescriptor.getStartOffset();
                    var7_5 = this.inputStream.skip(var5_4 + var1_1.position) - var5_4;
                    if (var7_5 != var1_1.position) break block6;
                    var9_6 = var1_1.length;
                    var11_7 = -1L;
                    if (var9_6 != var11_7) {
                        this.bytesRemaining = var1_1.length;
                        break block7;
                    }
                    var14_8 = this.assetFileDescriptor.getLength();
                    if (var14_8 == var11_7) {
                        var16_9 = this.inputStream.getChannel();
                        var17_10 = var16_9.size();
                        if (var17_10 != 0L) {
                            var11_7 = var17_10 - var16_9.position();
                        }
                        this.bytesRemaining = var11_7;
                        break block7;
                    }
                    this.bytesRemaining = var14_8 - var7_5;
                }
                catch (IOException var2_13) {
                    throw new ContentDataSourceException(var2_13);
                }
            }
            this.opened = true;
            var13_11 = this.listener;
            if (var13_11 == null) return this.bytesRemaining;
            var13_11.onTransferStart(this, var1_1);
            return this.bytesRemaining;
        }
        throw new EOFException();
lbl34: // 1 sources:
        var19_12 = new StringBuilder();
        var19_12.append("Could not open file descriptor for: ");
        var19_12.append((Object)this.uri);
        throw new FileNotFoundException(var19_12.toString());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public final int read(byte[] var1_1, int var2_2, int var3_3) throws ContentDataSourceException {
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
                if (this.bytesRemaining != -1L) throw new ContentDataSourceException((IOException)new EOFException());
                return -1;
            }
            catch (IOException var8_9) {
                throw new ContentDataSourceException(var8_9);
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

    public static class ContentDataSourceException
    extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super((Throwable)iOException);
        }
    }

}

