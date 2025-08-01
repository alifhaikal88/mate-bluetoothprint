/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.opengl.EGL14
 *  android.opengl.EGLDisplay
 *  android.opengl.GLES20
 *  android.opengl.GLU
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.nio.FloatBuffer
 */
package com.applovin.exoplayer2.l;

import android.content.Context;
import android.content.pm.PackageManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public final class n {
    public static boolean a;

    public static int a(String string2, String string3) {
        int n2 = GLES20.glCreateProgram();
        n.b();
        n.a(35633, string2, n2);
        n.a(35632, string3, n2);
        GLES20.glLinkProgram((int)n2);
        int[] arrn = new int[]{0};
        GLES20.glGetProgramiv((int)n2, (int)35714, (int[])arrn, (int)0);
        if (arrn[0] != 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to link shader program: \n");
            stringBuilder.append(GLES20.glGetProgramInfoLog((int)n2));
            n.a(stringBuilder.toString());
        }
        n.b();
        return n2;
    }

    public static FloatBuffer a(int n2) {
        return ByteBuffer.allocateDirect((int)(n2 * 4)).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static FloatBuffer a(float[] arrf) {
        return (FloatBuffer)n.a(arrf.length).put(arrf).flip();
    }

    private static void a(int n2, String string2, int n3) {
        int n4 = GLES20.glCreateShader((int)n2);
        GLES20.glShaderSource((int)n4, (String)string2);
        GLES20.glCompileShader((int)n4);
        int[] arrn = new int[]{0};
        GLES20.glGetShaderiv((int)n4, (int)35713, (int[])arrn, (int)0);
        if (arrn[0] != 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(GLES20.glGetShaderInfoLog((int)n4));
            stringBuilder.append(", source: ");
            stringBuilder.append(string2);
            n.a(stringBuilder.toString());
        }
        GLES20.glAttachShader((int)n3, (int)n4);
        GLES20.glDeleteShader((int)n4);
        n.b();
    }

    private static void a(String string2) {
        q.d((String)"GlUtil", (String)string2);
        if (!a) {
            return;
        }
        throw new a(string2);
    }

    public static boolean a() {
        if (ai.a < 17) {
            return false;
        }
        String string2 = EGL14.eglQueryString((EGLDisplay)EGL14.eglGetDisplay((int)0), (int)12373);
        boolean bl = false;
        if (string2 != null) {
            boolean bl2 = string2.contains((CharSequence)"EGL_KHR_surfaceless_context");
            bl = false;
            if (bl2) {
                bl = true;
            }
        }
        return bl;
    }

    public static boolean a(Context context) {
        if (ai.a < 24) {
            return false;
        }
        if (ai.a < 26 && ("samsung".equals((Object)ai.c) || "XT1650".equals((Object)ai.d))) {
            return false;
        }
        if (ai.a < 26 && !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return false;
        }
        String string2 = EGL14.eglQueryString((EGLDisplay)EGL14.eglGetDisplay((int)0), (int)12373);
        boolean bl = false;
        if (string2 != null) {
            boolean bl2 = string2.contains((CharSequence)"EGL_EXT_protected_content");
            bl = false;
            if (bl2) {
                bl = true;
            }
        }
        return bl;
    }

    public static void b() {
        int n2;
        int n3 = 0;
        while ((n2 = GLES20.glGetError()) != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("glError ");
            stringBuilder.append(GLU.gluErrorString((int)n2));
            q.d((String)"GlUtil", (String)stringBuilder.toString());
            n3 = n2;
        }
        if (n3 != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("glError ");
            stringBuilder.append(GLU.gluErrorString((int)n3));
            n.a(stringBuilder.toString());
        }
    }

    public static final class a
    extends RuntimeException {
        public a(String string2) {
            super(string2);
        }
    }

}

