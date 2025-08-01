/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache$CacheException
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.ReusableBufferedOutputStream
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  com.safedk.android.internal.partials.MintegralFilesBridge
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileDescriptor
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ReusableBufferedOutputStream;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class CacheDataSink
implements DataSink {
    public static final int DEFAULT_BUFFER_SIZE = 20480;
    private final int bufferSize;
    private ReusableBufferedOutputStream bufferedOutputStream;
    private final Cache cache;
    private DataSpec dataSpec;
    private long dataSpecBytesWritten;
    private File file;
    private final long maxCacheFileSize;
    private OutputStream outputStream;
    private long outputStreamBytesWritten;
    private final boolean syncFileDescriptor;
    private FileOutputStream underlyingFileOutputStream;

    public CacheDataSink(Cache cache, long l2) {
        this(cache, l2, 20480, true);
    }

    public CacheDataSink(Cache cache, long l2, int n2) {
        this(cache, l2, n2, true);
    }

    public CacheDataSink(Cache cache, long l2, int n2, boolean bl) {
        this.cache = (Cache)Assertions.checkNotNull((Object)cache);
        this.maxCacheFileSize = l2;
        this.bufferSize = n2;
        this.syncFileDescriptor = bl;
    }

    public CacheDataSink(Cache cache, long l2, boolean bl) {
        this(cache, l2, 20480, bl);
    }

    private void closeCurrentOutputStream() throws IOException {
        block3 : {
            OutputStream outputStream = this.outputStream;
            if (outputStream == null) {
                return;
            }
            try {
                outputStream.flush();
                if (!this.syncFileDescriptor) break block3;
                this.underlyingFileOutputStream.getFD().sync();
            }
            catch (Throwable throwable) {
                Util.closeQuietly((Closeable)this.outputStream);
                this.outputStream = null;
                File file = this.file;
                this.file = null;
                file.delete();
                throw throwable;
            }
        }
        Util.closeQuietly((Closeable)this.outputStream);
        this.outputStream = null;
        File file = this.file;
        this.file = null;
        this.cache.commitFile(file);
    }

    private void openNextOutputStream() throws IOException {
        FileOutputStream fileOutputStream;
        long l2 = this.dataSpec.length == -1L ? this.maxCacheFileSize : Math.min((long)(this.dataSpec.length - this.dataSpecBytesWritten), (long)this.maxCacheFileSize);
        long l3 = l2;
        this.file = this.cache.startFile(this.dataSpec.key, this.dataSpec.absoluteStreamPosition + this.dataSpecBytesWritten, l3);
        this.underlyingFileOutputStream = fileOutputStream = MintegralFilesBridge.fileOutputStreamCtor((File)this.file);
        if (this.bufferSize > 0) {
            ReusableBufferedOutputStream reusableBufferedOutputStream = this.bufferedOutputStream;
            if (reusableBufferedOutputStream == null) {
                this.bufferedOutputStream = new ReusableBufferedOutputStream((OutputStream)this.underlyingFileOutputStream, this.bufferSize);
            } else {
                reusableBufferedOutputStream.reset((OutputStream)fileOutputStream);
            }
            this.outputStream = this.bufferedOutputStream;
        } else {
            this.outputStream = fileOutputStream;
        }
        this.outputStreamBytesWritten = 0L;
    }

    public final void close() throws CacheDataSinkException {
        if (this.dataSpec == null) {
            return;
        }
        try {
            this.closeCurrentOutputStream();
            return;
        }
        catch (IOException iOException) {
            throw new CacheDataSinkException(iOException);
        }
    }

    public final void open(DataSpec dataSpec) throws CacheDataSinkException {
        if (dataSpec.length == -1L && !dataSpec.isFlagSet(2)) {
            this.dataSpec = null;
            return;
        }
        this.dataSpec = dataSpec;
        this.dataSpecBytesWritten = 0L;
        try {
            this.openNextOutputStream();
            return;
        }
        catch (IOException iOException) {
            throw new CacheDataSinkException(iOException);
        }
    }

    public final void write(byte[] arrby, int n2, int n3) throws CacheDataSinkException {
        int n4;
        if (this.dataSpec == null) {
            return;
        }
        for (int i2 = 0; i2 < n3; i2 += n4) {
            try {
                if (this.outputStreamBytesWritten == this.maxCacheFileSize) {
                    this.closeCurrentOutputStream();
                    this.openNextOutputStream();
                }
                n4 = (int)Math.min((long)(n3 - i2), (long)(this.maxCacheFileSize - this.outputStreamBytesWritten));
                this.outputStream.write(arrby, n2 + i2, n4);
            }
            catch (IOException iOException) {
                throw new CacheDataSinkException(iOException);
            }
            long l2 = this.outputStreamBytesWritten;
            long l3 = n4;
            this.outputStreamBytesWritten = l2 + l3;
            this.dataSpecBytesWritten = l3 + this.dataSpecBytesWritten;
            continue;
        }
    }

    public static class CacheDataSinkException
    extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super((Throwable)iOException);
        }
    }

}

