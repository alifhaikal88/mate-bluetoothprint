/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.apm.insight.c
 *  com.apm.insight.i
 *  com.apm.insight.l.f
 *  com.apm.insight.l.k
 *  java.io.BufferedReader
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileReader
 *  java.io.IOException
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONArray
 */
package com.apm.insight.runtime;

import android.text.TextUtils;
import com.apm.insight.c;
import com.apm.insight.i;
import com.apm.insight.l.f;
import com.apm.insight.runtime.j;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import org.json.JSONArray;

public class k {
    private static j a;

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static JSONArray a(String string) {
        void var4_10;
        BufferedReader bufferedReader;
        block11 : {
            BufferedReader bufferedReader2;
            block10 : {
                if (TextUtils.isEmpty((CharSequence)string)) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray();
                bufferedReader2 = new BufferedReader((Reader)new FileReader(string));
                try {
                    String string2;
                    File file = new File(string);
                    if (file.length() > 512000L) {
                        bufferedReader2.skip(file.length() - 512000L);
                    }
                    while ((string2 = bufferedReader2.readLine()) != null) {
                        jSONArray.put((Object)string2);
                    }
                }
                catch (IOException iOException) {
                    break block10;
                }
                com.apm.insight.l.k.a((Closeable)bufferedReader2);
                return jSONArray;
                catch (Throwable throwable) {
                    bufferedReader = null;
                    break block11;
                }
                catch (IOException iOException) {
                    bufferedReader2 = null;
                }
            }
            try {
                void var6_7;
                var6_7.printStackTrace();
            }
            catch (Throwable throwable) {
                bufferedReader = bufferedReader2;
            }
            com.apm.insight.l.k.a(bufferedReader2);
            return null;
        }
        com.apm.insight.l.k.a(bufferedReader);
        throw var4_10;
    }

    public static void a(j j2) {
        a = j2;
    }

    public static JSONArray b(String string) {
        if (a != null && i.f().equals((Object)string)) {
            try {
                JSONArray jSONArray = k.a(a.a());
                return jSONArray;
            }
            catch (Throwable throwable) {
                c.a().a("NPTH_CATCH", throwable);
            }
        }
        int n2 = i.i().getLogcatDumpCount();
        int n3 = i.i().getLogcatLevel();
        try {
            JSONArray jSONArray = k.a(f.a((String)string, (int)n2, (int)n3).getAbsolutePath());
            return jSONArray;
        }
        catch (Throwable throwable) {
            c.a().a("NPTH_CATCH", throwable);
            return null;
        }
    }
}

