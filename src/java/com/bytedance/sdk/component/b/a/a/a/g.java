/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedReader
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.Exception
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.net.HttpURLConnection
 */
package com.bytedance.sdk.component.b.a.a.a;

import com.bytedance.sdk.component.b.a.a.a.e;
import com.bytedance.sdk.component.b.a.o;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;

public class g
extends o {
    HttpURLConnection a;
    InputStream b;

    g(HttpURLConnection httpURLConnection) throws IOException {
        this.a = httpURLConnection;
        this.b = new e(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override
    public long a() {
        int n2;
        try {
            n2 = this.a.getContentLength();
        }
        catch (Exception exception) {
            return 0L;
        }
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b() {
        try {
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(this.b));
            StringBuffer stringBuffer = new StringBuffer();
            do {
                String string;
                if ((string = bufferedReader.readLine()) == null) {
                    String string2 = stringBuffer.toString();
                    this.close();
                    return string2;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("\n");
                stringBuffer.append(stringBuilder.toString());
            } while (true);
        }
        catch (Exception exception) {
            return "";
        }
    }

    @Override
    public InputStream c() {
        return this.b;
    }

    @Override
    public void close() {
        try {
            this.b.close();
            this.a.disconnect();
        }
        catch (Exception exception) {}
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public byte[] d() {
        try {
            byte[] arrby = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            do {
                int n2;
                if ((n2 = this.b.read(arrby)) == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(arrby, 0, n2);
            } while (true);
        }
        catch (Exception exception) {
            return new byte[0];
        }
    }
}

