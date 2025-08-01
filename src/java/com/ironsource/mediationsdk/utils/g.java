/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.io.BufferedReader
 *  java.io.ByteArrayInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.zip.Deflater
 *  java.util.zip.GZIPInputStream
 *  java.util.zip.GZIPOutputStream
 */
package com.ironsource.mediationsdk.utils;

import com.ironsource.mediationsdk.logger.IronLog;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class g {
    private boolean a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(byte[] arrby) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(arrby);
            GZIPInputStream gZIPInputStream = new GZIPInputStream((InputStream)byteArrayInputStream);
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader((InputStream)gZIPInputStream, "UTF-8"));
            StringBuilder stringBuilder = new StringBuilder();
            do {
                String string2;
                if ((string2 = bufferedReader.readLine()) == null) {
                    bufferedReader.close();
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return stringBuilder.toString();
                }
                stringBuilder.append(string2);
            } while (true);
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("exception while decompressing ");
            stringBuilder.append((Object)exception);
            ironLog.error(stringBuilder.toString());
            return null;
        }
    }

    public static byte[] a(String string2, int n2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(string2.length());
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream((OutputStream)byteArrayOutputStream, n2){
            private /* synthetic */ int a;
            {
                this.a = n2;
                super(outputStream);
                int n3 = this.a;
                if (n3 >= 0 && n3 <= 9) {
                    this.def.setLevel(this.a);
                }
            }
        };
        gZIPOutputStream.write(string2.getBytes());
        gZIPOutputStream.close();
        byte[] arrby = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return arrby;
    }

    public void a(boolean bl) {
        this.a = bl;
    }

    public boolean a() {
        return this.a;
    }

}

