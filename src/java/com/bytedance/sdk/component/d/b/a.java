/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.bytedance.sdk.component.d.d
 *  com.bytedance.sdk.component.d.e
 *  com.bytedance.sdk.component.d.f
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.MalformedURLException
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.bytedance.sdk.component.d.b;

import android.util.Log;
import com.bytedance.sdk.component.d.c.c.b;
import com.bytedance.sdk.component.d.d;
import com.bytedance.sdk.component.d.e;
import com.bytedance.sdk.component.d.f;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class a
implements d<com.bytedance.sdk.component.d.b.d> {
    private Map<String, String> a(HttpURLConnection httpURLConnection) {
        HashMap hashMap = new HashMap();
        Map map = httpURLConnection.getHeaderFields();
        for (String string2 : map.keySet()) {
            List list = (List)map.get((Object)string2);
            if (list == null || list.size() <= 0) continue;
            hashMap.put((Object)string2, list.get(0));
        }
        return hashMap;
    }

    public /* synthetic */ f a(e e2) {
        return this.b(e2);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public com.bytedance.sdk.component.d.b.d<byte[]> b(e e2) {
        InputStream inputStream;
        Map<String, String> map;
        int n2;
        String string2;
        byte[] arrby;
        ByteArrayOutputStream byteArrayOutputStream;
        block25 : {
            void var4_21;
            block20 : {
                block23 : {
                    void var9_26;
                    InputStream inputStream2;
                    block24 : {
                        block21 : {
                            block19 : {
                                block22 : {
                                    block18 : {
                                        n2 = 0;
                                        map = null;
                                        HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(e2.a()).openConnection();
                                        httpURLConnection.setRequestMethod("GET");
                                        httpURLConnection.setConnectTimeout(5000);
                                        httpURLConnection.setReadTimeout(5000);
                                        httpURLConnection.connect();
                                        inputStream = httpURLConnection.getInputStream();
                                        byte[] arrby2 = new byte[1024];
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        do {
                                            int n3 = inputStream.read(arrby2);
                                            n2 = 0;
                                            if (n3 == -1) break;
                                            byteArrayOutputStream.write(arrby2, 0, n3);
                                        } while (true);
                                        n2 = 200;
                                        arrby = byteArrayOutputStream.toByteArray();
                                        try {
                                            Map<String, String> map2;
                                            boolean bl = e2.b();
                                            map = null;
                                            if (!bl) break block18;
                                            map = map2 = this.a(httpURLConnection);
                                        }
                                        catch (IOException iOException) {
                                            break block19;
                                        }
                                        catch (MalformedURLException malformedURLException) {
                                            break block20;
                                        }
                                    }
                                    b.a((Closeable)inputStream);
                                    b.a((Closeable)byteArrayOutputStream);
                                    string2 = "success";
                                    return new com.bytedance.sdk.component.d.b.d<Object>(n2, arrby, string2, map);
                                    catch (IOException iOException) {
                                        arrby = null;
                                        break block19;
                                    }
                                    catch (MalformedURLException malformedURLException) {
                                        arrby = null;
                                        break block20;
                                    }
                                    catch (Throwable throwable) {
                                        byteArrayOutputStream = null;
                                        break block21;
                                    }
                                    catch (IOException iOException) {
                                        arrby = null;
                                        break block22;
                                    }
                                    catch (MalformedURLException malformedURLException) {
                                        break block23;
                                    }
                                    catch (Throwable throwable) {
                                        inputStream2 = null;
                                        byteArrayOutputStream = null;
                                        break block24;
                                    }
                                    catch (IOException iOException) {
                                        inputStream = null;
                                        arrby = null;
                                    }
                                }
                                byteArrayOutputStream = null;
                            }
                            try {
                                void var15_17;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("IOException:");
                                stringBuilder.append(var15_17.getMessage());
                                Log.w((String)"InternalHttpClient", (String)stringBuilder.toString());
                                string2 = var15_17.getMessage();
                                break block25;
                            }
                            catch (Throwable throwable) {
                                // empty catch block
                            }
                        }
                        inputStream2 = inputStream;
                    }
                    b.a(inputStream2);
                    b.a(byteArrayOutputStream);
                    throw var9_26;
                    catch (MalformedURLException malformedURLException) {
                        inputStream = null;
                    }
                }
                n2 = 0;
                arrby = null;
                byteArrayOutputStream = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MalformedURLException:");
            stringBuilder.append(var4_21.getMessage());
            Log.w((String)"InternalHttpClient", (String)stringBuilder.toString());
            string2 = var4_21.getMessage();
        }
        b.a((Closeable)inputStream);
        b.a((Closeable)byteArrayOutputStream);
        return new com.bytedance.sdk.component.d.b.d<Object>(n2, arrby, string2, map);
    }
}

