/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.network.Counter
 *  java.io.BufferedReader
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.io.StringReader
 *  java.lang.Byte
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.List
 */
package com.splunk.mint.network.io;

import com.splunk.mint.network.Counter;
import com.splunk.mint.network.Metric;
import com.splunk.mint.network.MonitorRegistry;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public final class OutputStreamMonitor
extends OutputStream {
    private static final int MAX_POSSIBLE_HEADER_LENGTH = 50;
    public static final String OUT_POSTFIX = "-bytes-out";
    private StringBuffer body;
    private List<Byte> chars;
    private final Counter counter;
    private final OutputStream original;

    public OutputStreamMonitor(String string2, MonitorRegistry monitorRegistry, OutputStream outputStream) {
        this.original = outputStream;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(OUT_POSTFIX);
        this.counter = new Counter(stringBuilder.toString());
        monitorRegistry.add((Metric<?>)this.counter);
        this.chars = new ArrayList();
        this.body = new StringBuffer();
    }

    private void updateBody() {
        byte[] arrby = new byte[this.chars.size()];
        for (int i = 0; i < arrby.length; ++i) {
            arrby[i] = (Byte)this.chars.get(i);
        }
        this.chars.clear();
        this.body.append(new String(arrby));
    }

    public void close() throws IOException {
        this.original.close();
    }

    public HashMap<String, List<String>> getHeaders() {
        HashMap hashMap;
        block8 : {
            hashMap = new HashMap(1);
            StringBuffer stringBuffer = this.body;
            if (stringBuffer != null && stringBuffer.toString() != null && this.body.toString().length() > 50) {
                boolean bl;
                boolean bl2;
                BufferedReader bufferedReader;
                try {
                    bufferedReader = new BufferedReader((Reader)new StringReader(this.body.toString()));
                    bl2 = false;
                    bl = false;
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
                do {
                    String string2;
                    block9 : {
                        int n;
                        string2 = bufferedReader.readLine();
                        if (string2 == null) break block8;
                        if (bl2) break block9;
                        if (!string2.contains((CharSequence)":") || string2.length() >= 50 || (n = string2.indexOf(":")) <= -1) break block9;
                        String string3 = string2.substring(0, n).trim();
                        if (!string3.equals((Object)"Host")) break block9;
                        Object[] arrobject = new String[]{string2.substring(n + 1, string2.length()).trim()};
                        hashMap.put((Object)string3, (Object)Arrays.asList((Object[])arrobject));
                        bl2 = true;
                    }
                    if (bl) continue;
                    if (!string2.contains((CharSequence)"POST") && !string2.contains((CharSequence)"GET")) continue;
                    String[] arrstring = string2.split(" ");
                    Object[] arrobject = new String[]{arrstring[1].trim()};
                    hashMap.put((Object)"splk-host2", (Object)Arrays.asList((Object[])arrobject));
                    bl = true;
                } while (!bl2 || !bl);
                return hashMap;
            }
        }
        return hashMap;
    }

    public void write(int n) throws IOException {
        this.counter.inc();
        this.original.write(n);
        this.chars.add((Object)((byte)n));
        this.updateBody();
    }

    public void write(byte[] arrby) throws IOException {
        this.counter.inc((long)arrby.length);
        this.original.write(arrby);
        for (int i = 0; i < arrby.length; ++i) {
            this.chars.add((Object)arrby[i]);
        }
        this.updateBody();
    }

    public void write(byte[] arrby, int n, int n2) throws IOException {
        this.counter.inc((long)n2);
        this.original.write(arrby, n, n2);
        while (n < n2) {
            this.chars.add((Object)arrby[n]);
            ++n;
        }
        this.updateBody();
    }
}

