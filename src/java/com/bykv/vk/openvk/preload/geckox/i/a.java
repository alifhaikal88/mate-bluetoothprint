/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  org.json.JSONObject
 */
package com.bykv.vk.openvk.preload.geckox.i;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.d.c;
import com.bykv.vk.openvk.preload.geckox.d.f;
import com.bykv.vk.openvk.preload.geckox.d.i;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

public final class a {
    public static com.bykv.vk.openvk.preload.b.b.a a(final b b2) {
        return new com.bykv.vk.openvk.preload.b.b.a(){

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b22, d d2) {
                super.a(b22, d2);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onStart");
                    jSONObject.put(stringBuilder.toString(), (Object)"");
                }
                catch (Throwable throwable) {}
            }

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b22, d d2, Throwable throwable) {
                super.a(b22, d2, throwable);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onException");
                    jSONObject.put(stringBuilder.toString(), (Object)throwable.toString());
                }
                catch (Throwable throwable2) {}
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b22, d d2) {
                super.b(b22, d2);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onEnd");
                    jSONObject.put(stringBuilder.toString(), (Object)"");
                }
                catch (Throwable throwable) {}
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b22, d d2, Throwable throwable) {
                super.b(b22, d2, throwable);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onChainException");
                    jSONObject.put(stringBuilder.toString(), (Object)throwable.toString());
                }
                catch (Throwable throwable2) {}
            }
        };
    }

    public static com.bykv.vk.openvk.preload.b.b.a a(final com.bykv.vk.openvk.preload.geckox.e.a a2) {
        if (a2 == null) {
            return null;
        }
        return new com.bykv.vk.openvk.preload.b.b.a(){

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, d d2, Throwable throwable) {
                super.a(b2, d2, throwable);
                b2.a((T)com.bykv.vk.openvk.preload.geckox.d.b.class);
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, d d2) {
                super.b(b2, d2);
                b2.b(com.bykv.vk.openvk.preload.geckox.d.b.class);
            }
        };
    }

    public static com.bykv.vk.openvk.preload.b.b.a a(final com.bykv.vk.openvk.preload.geckox.e.a a2, final b b2) {
        return new com.bykv.vk.openvk.preload.b.b.a(){

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b22, d d2) {
                super.a(b22, d2);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onStart");
                    jSONObject.put(stringBuilder.toString(), (Object)"");
                }
                catch (Throwable throwable) {}
            }

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b22, d d2, Throwable throwable) {
                super.a(b22, d2, throwable);
                if (a2 != null) {
                    b22.a((T)com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onException");
                    jSONObject.put(stringBuilder.toString(), (Object)throwable.toString());
                }
                catch (Throwable throwable2) {}
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b22, d d2) {
                super.b(b22, d2);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onEnd");
                    jSONObject.put(stringBuilder.toString(), (Object)"");
                }
                catch (Throwable throwable) {}
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b22, d d2, Throwable throwable) {
                super.b(b22, d2, throwable);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onChainException");
                    jSONObject.put(stringBuilder.toString(), (Object)throwable.toString());
                }
                catch (Throwable throwable2) {}
            }
        };
    }

    public static com.bykv.vk.openvk.preload.b.b.a b(final com.bykv.vk.openvk.preload.geckox.e.a a2, final b b2) {
        return new com.bykv.vk.openvk.preload.b.b.a(){

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b22, d d2) {
                super.a(b22, d2);
                if (a2 != null) {
                    b22.a((T)com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onStart");
                    jSONObject.put(stringBuilder.toString(), (Object)"");
                }
                catch (Throwable throwable) {}
            }

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b22, d d2, Throwable throwable) {
                super.a(b22, d2, throwable);
                if (a2 != null) {
                    b22.a((T)com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onException");
                    jSONObject.put(stringBuilder.toString(), (Object)throwable.toString());
                }
                catch (Throwable throwable2) {}
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b22, d d2) {
                super.b(b22, d2);
                if (a2 != null) {
                    b22.b(com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onEnd");
                    jSONObject.put(stringBuilder.toString(), (Object)"");
                }
                catch (Throwable throwable) {}
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b22, d d2, Throwable throwable) {
                super.b(b22, d2, throwable);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onChainException");
                    jSONObject.put(stringBuilder.toString(), (Object)throwable.toString());
                }
                catch (Throwable throwable2) {}
            }
        };
    }

}

