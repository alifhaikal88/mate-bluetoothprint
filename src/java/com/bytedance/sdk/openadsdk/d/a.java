/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  java.io.BufferedInputStream
 *  java.io.Closeable
 *  java.io.InputStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.openadsdk.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.b.a.b;
import com.bytedance.sdk.component.b.a.e;
import com.bytedance.sdk.component.b.a.f;
import com.bytedance.sdk.component.b.a.i;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class a
implements INetWork {
    protected j a = new j.a().a(10L, TimeUnit.SECONDS).b(10L, TimeUnit.SECONDS).c(10L, TimeUnit.SECONDS).a();
    protected j b = new j.a().a(10L, TimeUnit.SECONDS).b(30L, TimeUnit.SECONDS).c(30L, TimeUnit.SECONDS).a();

    private Map<String, String> a(f f2) {
        if (f2 == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < f2.a(); ++i2) {
            hashMap.put((Object)f2.a(i2), (Object)f2.b(i2));
        }
        return hashMap;
    }

    @Override
    public Response doGet(String string2) throws Exception {
        l l2 = new l.a().a().a(string2).b();
        n n2 = this.a.a(l2).a();
        Map<String, String> map = this.a(n2.g());
        String string3 = n2.c() == 200 ? n2.f().b() : null;
        return new Response(map, string3, n2.c(), n2.e());
    }

    @Override
    public Response doPost(String string2, String string3) throws Exception {
        m m2 = m.a(i.a("application/json; charset=utf-8"), string3);
        l l2 = new l.a().a(string2).a(m2).b();
        n n2 = this.a.a(l2).a();
        Map<String, String> map = this.a(n2.g());
        String string4 = n2.c() == 200 ? n2.f().b() : null;
        return new Response(map, string4, n2.c(), n2.e());
    }

    @Override
    public Response doPost(String string2, List<Pair<String, String>> list) throws Exception {
        e.a a2 = new e.a();
        if (list != null) {
            for (Pair pair : list) {
                a2.a((String)pair.first, (String)pair.second);
            }
        }
        l l2 = new l.a().a(string2).a(a2.a()).b();
        n n2 = this.a.a(l2).a();
        Map<String, String> map = this.a(n2.g());
        String string3 = n2.c() == 200 ? n2.f().b() : null;
        return new Response(map, string3, n2.c(), n2.e());
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public void downloadFile(String string2, long l2, BufferOutputStream bufferOutputStream) throws Exception {
        void var16_13;
        BufferedInputStream bufferedInputStream;
        block11 : {
            bufferedInputStream = null;
            try {
                Exception exception;
                int n2;
                block12 : {
                    l l3 = new l.a().a().a(string2).b();
                    n n3 = this.b.a(l3).a();
                    n2 = n3.c();
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(n3.f().c());
                    try {
                        int n4;
                        byte[] arrby = new byte[2048];
                        while ((n4 = bufferedInputStream2.read(arrby, 0, 2048)) != -1) {
                            bufferOutputStream.write(arrby, 0, n4);
                        }
                    }
                    catch (Throwable throwable) {
                        bufferedInputStream = bufferedInputStream2;
                        break block11;
                    }
                    catch (Exception exception2) {
                        bufferedInputStream = bufferedInputStream2;
                        break block12;
                    }
                    CloseableUtils.close((Closeable)bufferedInputStream2);
                    return;
                    catch (Exception exception3) {
                        bufferedInputStream = null;
                        break block12;
                    }
                    catch (Exception exception4) {
                        exception = exception4;
                        n2 = 0;
                    }
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("downloadFile failed, code: ");
                stringBuilder.append(n2);
                stringBuilder.append(", url:");
                stringBuilder.append(string2);
                stringBuilder.append(", caused by:");
                stringBuilder.append(exception.getMessage());
                throw new RuntimeException(stringBuilder.toString(), (Throwable)exception);
            }
            catch (Throwable throwable) {}
        }
        CloseableUtils.close(bufferedInputStream);
        throw var16_13;
    }
}

