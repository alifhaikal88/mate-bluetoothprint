/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  java.io.BufferedReader
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.bykv.vk.openvk.component.video.a.b;

import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class i {
    public final c a;
    public final List<b> b;
    public final a c;

    public i(c c2, List<b> list, a a2) {
        this.a = c2;
        this.b = list;
        this.c = a2;
    }

    public static i a(InputStream inputStream) throws IOException, d {
        d d2;
        String string;
        BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(inputStream, com.bykv.vk.openvk.component.video.a.c.a.a));
        ArrayList arrayList = new ArrayList();
        c c2 = null;
        while (!TextUtils.isEmpty((CharSequence)(string = bufferedReader.readLine()))) {
            String string2 = string.trim();
            if (c2 == null) {
                c2 = c.a(string2);
                continue;
            }
            arrayList.add((Object)b.a(string2));
        }
        if (c2 != null) {
            return new i(c2, (List<b>)arrayList, a.a(c2, (List<b>)arrayList));
        }
        d2 = new d("request line is null");
        throw d2;
    }

    static String a(String string, String string2, List<String> list) {
        StringBuilder stringBuilder = new StringBuilder(512);
        String string3 = null;
        do {
            if (string3 == null) continue;
            if (list.size() == 1) {
                return null;
            }
            list.remove(list.size() - 1);
        } while ((string3 = i.a(stringBuilder, string, string2, list)).length() > 3072);
        return string3;
    }

    private static String a(StringBuilder stringBuilder, String string, String string2, List<String> list) {
        int n2 = stringBuilder.length();
        stringBuilder.delete(0, n2);
        stringBuilder.append("rk");
        stringBuilder.append("=");
        stringBuilder.append(Uri.encode((String)string));
        stringBuilder.append("&");
        stringBuilder.append("k");
        stringBuilder.append("=");
        stringBuilder.append(Uri.encode((String)string2));
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            stringBuilder.append("&");
            stringBuilder.append("u");
            stringBuilder.append(i2);
            stringBuilder.append("=");
            stringBuilder.append(Uri.encode((String)((String)list.get(i2))));
        }
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request{requestLine=");
        stringBuilder.append((Object)this.a);
        stringBuilder.append(", headers=");
        stringBuilder.append(this.b);
        stringBuilder.append(", extra=");
        stringBuilder.append((Object)this.c);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    static final class a {
        final int a;
        final String b;
        final String c;
        final int d;
        final int e;
        final String f;
        final List<String> g;

        private a(int n2, String string, String string2, int n3, int n4, String string3, List<String> list) {
            this.a = n2;
            this.b = string;
            this.c = string2;
            this.d = n3;
            this.e = n4;
            this.f = string3;
            this.g = list;
        }

        static a a(c c2, List<b> list) throws d {
            d d2;
            int n2 = c2.b.indexOf("?");
            if (n2 != -1) {
                ArrayList arrayList = new ArrayList();
                String[] arrstring = c2.b.substring(n2 + 1).split("&");
                int n3 = arrstring.length;
                String string = null;
                String string2 = null;
                String string3 = null;
                int n4 = 0;
                for (int i2 = 0; i2 < n3; ++i2) {
                    String[] arrstring2 = arrstring[i2].split("=");
                    if (arrstring2.length != 2) continue;
                    if ("rk".equals((Object)arrstring2[0])) {
                        string2 = Uri.decode((String)arrstring2[1]);
                        continue;
                    }
                    if ("k".equals((Object)arrstring2[0])) {
                        string3 = Uri.decode((String)arrstring2[1]);
                        continue;
                    }
                    if (arrstring2[0].startsWith("u")) {
                        arrayList.add((Object)Uri.decode((String)arrstring2[1]));
                        continue;
                    }
                    if (!"f".equals((Object)arrstring2[0]) || com.bykv.vk.openvk.component.video.a.c.a.b(arrstring2[1]) != 1) continue;
                    n4 = 1;
                }
                if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                    int n5;
                    int n6;
                    String string4;
                    if (list != null) {
                        Iterator iterator = list.iterator();
                        n6 = 0;
                        int n7 = 0;
                        while (iterator.hasNext()) {
                            b b2 = (b)iterator.next();
                            if (b2 == null || !"Range".equalsIgnoreCase(b2.a)) continue;
                            int n8 = b2.b.indexOf("=");
                            if (n8 != -1) {
                                if ("bytes".equalsIgnoreCase(b2.b.substring(0, n8).trim())) {
                                    String string5 = b2.b.substring(n8 + 1);
                                    if (!string5.contains((CharSequence)",")) {
                                        int n9 = string5.indexOf("-");
                                        if (n9 != -1) {
                                            block18 : {
                                                String string6 = string5.substring(0, n9).trim();
                                                String string7 = string5.substring(n9 + 1).trim();
                                                try {
                                                    if (string6.length() > 0) {
                                                        n6 = Integer.parseInt((String)string6);
                                                    }
                                                    if (string7.length() <= 0 || n6 <= (n7 = Integer.parseInt((String)string7))) break block18;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    StringBuilder stringBuilder = new StringBuilder();
                                                    stringBuilder.append("Range format error, Range: ");
                                                    stringBuilder.append(b2.b);
                                                    throw new d(stringBuilder.toString());
                                                }
                                                StringBuilder stringBuilder = new StringBuilder();
                                                stringBuilder.append("Range format error, Range: ");
                                                stringBuilder.append(b2.b);
                                                throw new d(stringBuilder.toString());
                                            }
                                            string = b2.b;
                                            continue;
                                        }
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Range format error, Range: ");
                                        stringBuilder.append(b2.b);
                                        throw new d(stringBuilder.toString());
                                    }
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Range format error, Range: ");
                                    stringBuilder.append(b2.b);
                                    throw new d(stringBuilder.toString());
                                }
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Range format error, Range: ");
                                stringBuilder.append(b2.b);
                                throw new d(stringBuilder.toString());
                            }
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Range format error, Range: ");
                            stringBuilder.append(b2.b);
                            throw new d(stringBuilder.toString());
                        }
                        n5 = n7;
                        string4 = string;
                    } else {
                        string4 = null;
                        n5 = 0;
                        n6 = 0;
                    }
                    if (!arrayList.isEmpty()) {
                        a a2 = new a(n4, string2, string3, n6, n5, string4, (List<String>)arrayList);
                        return a2;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("no url found: path: ");
                    stringBuilder.append(c2.b);
                    throw new d(stringBuilder.toString());
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("rawKey or key is empty, path: ");
                stringBuilder.append(c2.b);
                throw new d(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("path format error, path: ");
            stringBuilder.append(c2.b);
            d2 = new d(stringBuilder.toString());
            throw d2;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Extra{flag=");
            stringBuilder.append(this.a);
            stringBuilder.append(", rawKey='");
            stringBuilder.append(this.b);
            stringBuilder.append('\'');
            stringBuilder.append(", key='");
            stringBuilder.append(this.c);
            stringBuilder.append('\'');
            stringBuilder.append(", from=");
            stringBuilder.append(this.d);
            stringBuilder.append(", to=");
            stringBuilder.append(this.e);
            stringBuilder.append(", urls=");
            stringBuilder.append(this.g);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public static final class b {
        public final String a;
        public final String b;

        public b(String string, String string2) {
            this.a = string;
            this.b = string2;
        }

        static b a(String string) throws d {
            int n2 = string.indexOf(":");
            if (n2 != -1) {
                String string2 = string.substring(0, n2).trim();
                String string3 = string.substring(n2 + 1).trim();
                if (string2.length() != 0 && string3.length() != 0) {
                    return new b(string2, string3);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("request header format error, header: ");
                stringBuilder.append(string);
                throw new d(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("request header format error, header: ");
            stringBuilder.append(string);
            throw new d(stringBuilder.toString());
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Header{name='");
            stringBuilder.append(this.a);
            stringBuilder.append('\'');
            stringBuilder.append(", value='");
            stringBuilder.append(this.b);
            stringBuilder.append('\'');
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    static final class c {
        final String a;
        final String b;
        final String c;

        private c(String string, String string2, String string3) {
            this.a = string;
            this.b = string2;
            this.c = string3;
        }

        static c a(String string) throws d {
            int n2 = string.indexOf(32);
            if (n2 != -1) {
                int n3 = string.lastIndexOf(32);
                if (n3 > n2) {
                    String string2 = string.substring(0, n2).trim();
                    String string3 = string.substring(n2 + 1, n3).trim();
                    String string4 = string.substring(n3 + 1).trim();
                    if (string2.length() != 0 && string3.length() != 0 && string4.length() != 0) {
                        return new c(string2, string3, string4);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("request line format error, line: ");
                    stringBuilder.append(string);
                    throw new d(stringBuilder.toString());
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("request line format error, line: ");
                stringBuilder.append(string);
                throw new d(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("request line format error, line: ");
            stringBuilder.append(string);
            throw new d(stringBuilder.toString());
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("RequestLine{method='");
            stringBuilder.append(this.a);
            stringBuilder.append('\'');
            stringBuilder.append(", path='");
            stringBuilder.append(this.b);
            stringBuilder.append('\'');
            stringBuilder.append(", version='");
            stringBuilder.append(this.c);
            stringBuilder.append('\'');
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    static final class d
    extends Exception {
        d(String string) {
            super(string);
        }
    }

}

