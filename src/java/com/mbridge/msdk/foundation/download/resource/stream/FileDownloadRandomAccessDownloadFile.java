/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedOutputStream
 *  java.io.File
 *  java.io.FileDescriptor
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.io.RandomAccessFile
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download.resource.stream;

import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

public class FileDownloadRandomAccessDownloadFile
implements DownloadFileOutputStream {
    private final BufferedOutputStream bufferedOutputStream;
    private final FileDescriptor fileDescriptor;
    private final RandomAccessFile randomAccess;

    public FileDownloadRandomAccessDownloadFile(File file) throws IOException {
        RandomAccessFile randomAccessFile;
        this.randomAccess = randomAccessFile = new RandomAccessFile(file, "rw");
        this.fileDescriptor = randomAccessFile.getFD();
        this.bufferedOutputStream = new BufferedOutputStream((OutputStream)new FileOutputStream(randomAccessFile.getFD()));
    }

    public static DownloadFileOutputStream create(File file) throws IOException {
        return new FileDownloadRandomAccessDownloadFile(file);
    }

    @Override
    public void close() throws IOException {
        this.bufferedOutputStream.close();
        this.randomAccess.close();
    }

    @Override
    public void flushAndSync() throws IOException {
        this.bufferedOutputStream.flush();
        this.fileDescriptor.sync();
    }

    @Override
    public void seek(long l2) throws IOException {
        this.randomAccess.seek(l2);
    }

    @Override
    public void setLength(long l2) throws IOException {
        this.randomAccess.setLength(l2);
    }

    @Override
    public void write(byte[] arrby, int n2, int n3) throws IOException {
        this.bufferedOutputStream.write(arrby, n2, n3);
    }
}

