/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ParcelFileDescriptor
 *  android.os.ParcelFileDescriptor$AutoCloseInputStream
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.channels.FileChannel
 *  org.chromium.net.UploadDataProvider
 *  org.chromium.net.UploadDataSink
 */
package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(final ParcelFileDescriptor parcelFileDescriptor) {
        return new FileUploadProvider(new FileChannelProvider(){

            @Override
            public FileChannel getChannel() throws IOException {
                if (parcelFileDescriptor.getStatSize() != -1L) {
                    return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
                }
                parcelFileDescriptor.close();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Not a file: ");
                stringBuilder.append((Object)parcelFileDescriptor);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        });
    }

    public static UploadDataProvider create(final File file) {
        return new FileUploadProvider(new FileChannelProvider(){

            @Override
            public FileChannel getChannel() throws IOException {
                return new FileInputStream(file).getChannel();
            }
        });
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return new ByteBufferUploadProvider(byteBuffer.slice());
    }

    public static UploadDataProvider create(byte[] arrby) {
        return UploadDataProviders.create(arrby, 0, arrby.length);
    }

    public static UploadDataProvider create(byte[] arrby, int n2, int n3) {
        return new ByteBufferUploadProvider(ByteBuffer.wrap((byte[])arrby, (int)n2, (int)n3).slice());
    }

    private static final class ByteBufferUploadProvider
    extends UploadDataProvider {
        private final ByteBuffer mUploadBuffer;

        private ByteBufferUploadProvider(ByteBuffer byteBuffer) {
            this.mUploadBuffer = byteBuffer;
        }

        public long getLength() {
            return this.mUploadBuffer.limit();
        }

        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
            if (byteBuffer.hasRemaining()) {
                if (byteBuffer.remaining() >= this.mUploadBuffer.remaining()) {
                    byteBuffer.put(this.mUploadBuffer);
                } else {
                    int n2 = this.mUploadBuffer.limit();
                    ByteBuffer byteBuffer2 = this.mUploadBuffer;
                    byteBuffer2.limit(byteBuffer2.position() + byteBuffer.remaining());
                    byteBuffer.put(this.mUploadBuffer);
                    this.mUploadBuffer.limit(n2);
                }
                uploadDataSink.onReadSucceeded(false);
                return;
            }
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
        }

        public void rewind(UploadDataSink uploadDataSink) {
            this.mUploadBuffer.position(0);
            uploadDataSink.onRewindSucceeded();
        }
    }

    private static interface FileChannelProvider {
        public FileChannel getChannel() throws IOException;
    }

    private static final class FileUploadProvider
    extends UploadDataProvider {
        private volatile FileChannel mChannel;
        private final Object mLock = new Object();
        private final FileChannelProvider mProvider;

        private FileUploadProvider(FileChannelProvider fileChannelProvider) {
            this.mProvider = fileChannelProvider;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        private FileChannel getChannel() throws IOException {
            Object object;
            if (this.mChannel != null) return this.mChannel;
            Object object2 = object = this.mLock;
            synchronized (object2) {
                if (this.mChannel != null) return this.mChannel;
                this.mChannel = this.mProvider.getChannel();
                return this.mChannel;
            }
        }

        public void close() throws IOException {
            FileChannel fileChannel = this.mChannel;
            if (fileChannel != null) {
                fileChannel.close();
            }
        }

        public long getLength() throws IOException {
            return this.getChannel().size();
        }

        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
            IllegalStateException illegalStateException;
            if (byteBuffer.hasRemaining()) {
                int n2;
                FileChannel fileChannel = this.getChannel();
                for (int i2 = 0; i2 == 0 && (n2 = fileChannel.read(byteBuffer)) != -1; i2 += n2) {
                }
                uploadDataSink.onReadSucceeded(false);
                return;
            }
            illegalStateException = new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            throw illegalStateException;
        }

        public void rewind(UploadDataSink uploadDataSink) throws IOException {
            this.getChannel().position(0L);
            uploadDataSink.onRewindSucceeded();
        }
    }

}

