/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.safedk.android.internal.partials.MintegralFilesBridge
 *  java.io.File
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.util.Log;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public final class AtomicFile {
    private static final String TAG = "AtomicFile";
    private final File backupName;
    private final File baseName;

    public AtomicFile(File file) {
        this.baseName = file;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getPath());
        stringBuilder.append(".bak");
        this.backupName = new File(stringBuilder.toString());
    }

    private void restoreBackup() {
        if (this.backupName.exists()) {
            this.baseName.delete();
            this.backupName.renameTo(this.baseName);
        }
    }

    public final void delete() {
        this.baseName.delete();
        this.backupName.delete();
    }

    public final void endWrite(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.backupName.delete();
    }

    public final InputStream openRead() throws FileNotFoundException {
        this.restoreBackup();
        return new FileInputStream(this.baseName);
    }

    public final OutputStream startWrite() throws IOException {
        if (this.baseName.exists()) {
            if (!this.backupName.exists()) {
                if (!this.baseName.renameTo(this.backupName)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Couldn't rename file ");
                    stringBuilder.append((Object)this.baseName);
                    stringBuilder.append(" to backup file ");
                    stringBuilder.append((Object)this.backupName);
                    Log.w((String)TAG, (String)stringBuilder.toString());
                }
            } else {
                this.baseName.delete();
            }
        }
        try {
            AtomicFileOutputStream atomicFileOutputStream = new AtomicFileOutputStream(this.baseName);
            return atomicFileOutputStream;
        }
        catch (FileNotFoundException fileNotFoundException) {
            if (this.baseName.getParentFile().mkdirs()) {
                try {
                    AtomicFileOutputStream atomicFileOutputStream = new AtomicFileOutputStream(this.baseName);
                    return atomicFileOutputStream;
                }
                catch (FileNotFoundException fileNotFoundException2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Couldn't create ");
                    stringBuilder.append((Object)this.baseName);
                    throw new IOException(stringBuilder.toString(), (Throwable)fileNotFoundException2);
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Couldn't create directory ");
            stringBuilder.append((Object)this.baseName);
            throw new IOException(stringBuilder.toString(), (Throwable)fileNotFoundException);
        }
    }

    private static final class AtomicFileOutputStream
    extends OutputStream {
        private boolean closed = false;
        private final FileOutputStream fileOutputStream;

        public AtomicFileOutputStream(File file) throws FileNotFoundException {
            this.fileOutputStream = MintegralFilesBridge.fileOutputStreamCtor((File)file);
        }

        public final void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.flush();
            try {
                this.fileOutputStream.getFD().sync();
            }
            catch (IOException iOException) {
                Log.w((String)AtomicFile.TAG, (String)"Failed to sync file descriptor:", (Throwable)iOException);
            }
            this.fileOutputStream.close();
        }

        public final void flush() throws IOException {
            this.fileOutputStream.flush();
        }

        public final void write(int n2) throws IOException {
            this.fileOutputStream.write(n2);
        }

        public final void write(byte[] arrby) throws IOException {
            this.fileOutputStream.write(arrby);
        }

        public final void write(byte[] arrby, int n2, int n3) throws IOException {
            this.fileOutputStream.write(arrby, n2, n3);
        }
    }

}

