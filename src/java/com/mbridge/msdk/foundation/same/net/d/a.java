/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.RandomAccessFile
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.util.List
 *  java.util.zip.GZIPInputStream
 */
package com.mbridge.msdk.foundation.same.net.d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e.b;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.zip.GZIPInputStream;

public class a
extends i<Void> {
    private static final String c = "a";
    private File d;
    private File e;

    public a(File file, String string2) {
        super(0, string2);
        this.d = file;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)file);
        stringBuilder.append(".tmp");
        this.e = new File(stringBuilder.toString());
    }

    @Override
    protected final k<Void> a(com.mbridge.msdk.foundation.same.net.e.c c2) {
        if (!this.c()) {
            if (this.e.canRead() && this.e.length() > 0L) {
                if (this.e.renameTo(this.d)) {
                    return k.a(null, c2);
                }
                return k.a(new com.mbridge.msdk.foundation.same.net.a.a(4, c2));
            }
            return k.a(new com.mbridge.msdk.foundation.same.net.a.a(4, c2));
        }
        return k.a(new com.mbridge.msdk.foundation.same.net.a.a(-2, c2));
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public final byte[] a(b b2, c c2) throws IOException {
        InputStream inputStream;
        RandomAccessFile randomAccessFile;
        Throwable throwable;
        block17 : {
            InputStream inputStream2;
            void var14_12;
            block16 : {
                long l2;
                int n2;
                block15 : {
                    long l3;
                    String string2 = com.mbridge.msdk.foundation.same.net.f.b.a(b2.b(), "Content-Length");
                    boolean bl = TextUtils.isEmpty((CharSequence)string2);
                    l2 = !bl ? Long.valueOf((String)string2) : l3;
                    if (l2 <= (l3 = 0L)) {
                        aa.b(c, "Response doesn't present Content-Length!");
                    }
                    inputStream = null;
                    if (l2 > l3 && this.d.length() == l2) {
                        this.d.renameTo(this.e);
                        c2.a(this, l2, l2);
                        return null;
                    }
                    randomAccessFile = new RandomAccessFile(this.e.getAbsolutePath(), "rw");
                    randomAccessFile.setLength(l3);
                    inputStream2 = b2.c();
                    if (com.mbridge.msdk.foundation.same.net.f.b.b(b2.b()) && !(inputStream2 instanceof GZIPInputStream)) {
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream2);
                        break block15;
                    }
                    InputStream inputStream3 = inputStream2;
                }
                byte[] arrby = new byte[6144];
                while ((n2 = var14_12.read(arrby)) != -1) {
                    randomAccessFile.write(arrby, 0, n2);
                    c2.a(this, l2, l3 += (long)n2);
                    if (!this.c()) continue;
                    c2.b(this);
                    break;
                }
                if (var14_12 == null) break block16;
                try {
                    var14_12.close();
                }
                catch (Exception exception) {
                    aa.d(c, exception.getMessage());
                }
            }
            randomAccessFile.close();
            return null;
            catch (Throwable throwable2) {
                inputStream = var14_12;
                throwable = throwable2;
            }
            break block17;
            catch (Throwable throwable3) {
                inputStream = inputStream2;
            }
            break block17;
            catch (Throwable throwable4) {
                // empty catch block
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            }
            catch (Exception exception) {
                aa.d(c, exception.getMessage());
            }
        }
        randomAccessFile.close();
        throw throwable;
    }

    @Override
    public final int g() {
        return 1;
    }
}

