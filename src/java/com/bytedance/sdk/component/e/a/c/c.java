/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.bytedance.sdk.component.e.a.f
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.component.e.a.c;

import android.util.Log;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;

public class c {
    public static void a(String string) {
        block4 : {
            String string2;
            block5 : {
                f f2 = i.e().m();
                if (f2 == null) break block4;
                if (!f2.b()) break block4;
                string2 = f2.c();
                if (string2 != null) break block5;
                string2 = "";
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("-log");
                Log.d((String)stringBuilder.toString(), (String)string);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void a(String string, String string2) {
        block4 : {
            String string3;
            block5 : {
                f f2 = i.e().m();
                if (f2 == null) break block4;
                if (!f2.b()) break block4;
                string3 = f2.c();
                if (string3 != null) break block5;
                string3 = "";
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append("-log");
                String string4 = stringBuilder.toString();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string4);
                stringBuilder2.append(string);
                Log.d((String)stringBuilder2.toString(), (String)string2);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void b(String string) {
        block4 : {
            String string2;
            block5 : {
                f f2 = i.e().m();
                if (f2 == null) break block4;
                if (!f2.b()) break block4;
                string2 = f2.c();
                if (string2 != null) break block5;
                string2 = "";
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("-log");
                Log.i((String)stringBuilder.toString(), (String)string);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void b(String string, String string2) {
        block4 : {
            String string3;
            block5 : {
                f f2 = i.e().m();
                if (f2 == null) break block4;
                if (!f2.b()) break block4;
                string3 = f2.c();
                if (string3 != null) break block5;
                string3 = "";
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append("-log");
                String string4 = stringBuilder.toString();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string4);
                stringBuilder2.append(string);
                Log.i((String)stringBuilder2.toString(), (String)string2);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void c(String string) {
        block4 : {
            String string2;
            block5 : {
                f f2 = i.e().m();
                if (f2 == null) break block4;
                if (!f2.b()) break block4;
                string2 = f2.c();
                if (string2 != null) break block5;
                string2 = "";
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("-log");
                Log.w((String)stringBuilder.toString(), (String)string);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void c(String string, String string2) {
        block4 : {
            String string3;
            block5 : {
                f f2 = i.e().m();
                if (f2 == null) break block4;
                if (!f2.b()) break block4;
                string3 = f2.c();
                if (string3 != null) break block5;
                string3 = "";
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append("-log");
                String string4 = stringBuilder.toString();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string4);
                stringBuilder2.append(string);
                Log.w((String)stringBuilder2.toString(), (String)string2);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void d(String string) {
        block4 : {
            String string2;
            block5 : {
                f f2 = i.e().m();
                if (f2 == null) break block4;
                if (!f2.b()) break block4;
                string2 = f2.c();
                if (string2 != null) break block5;
                string2 = "";
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("-log");
                Log.e((String)stringBuilder.toString(), (String)string);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}

