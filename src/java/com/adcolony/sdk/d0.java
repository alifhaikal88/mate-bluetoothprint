/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.safedk.android.internal.partials.AdColonyNetworkBridge
 *  java.io.DataOutputStream
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.nio.charset.Charset
 *  java.util.zip.GZIPOutputStream
 */
package com.adcolony.sdk;

import com.adcolony.sdk.h;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.zip.GZIPOutputStream;

class d0 {
    private URL a;

    d0(URL uRL) {
        this.a = uRL;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public int a(String string) throws IOException {
        GZIPOutputStream gZIPOutputStream;
        HttpURLConnection httpURLConnection;
        void var7_14;
        boolean bl;
        DataOutputStream dataOutputStream;
        block23 : {
            DataOutputStream dataOutputStream2;
            block21 : {
                HttpURLConnection httpURLConnection2;
                block24 : {
                    block25 : {
                        block22 : {
                            int n2;
                            httpURLConnection2 = null;
                            bl = false;
                            httpURLConnection = (HttpURLConnection)this.a.openConnection();
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                            httpURLConnection.setRequestProperty("Content-Type", "application/json");
                            httpURLConnection.setDoInput(true);
                            gZIPOutputStream = new GZIPOutputStream(AdColonyNetworkBridge.urlConnectionGetOutputStream((URLConnection)httpURLConnection));
                            dataOutputStream2 = new DataOutputStream((OutputStream)gZIPOutputStream);
                            dataOutputStream2.write(string.getBytes(h.a));
                            dataOutputStream2.close();
                            try {
                                n2 = AdColonyNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
                            }
                            catch (Throwable throwable) {
                                bl = true;
                                break block21;
                            }
                            catch (IOException iOException) {
                                bl = true;
                                break block22;
                            }
                            gZIPOutputStream.close();
                            if (AdColonyNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection) != null) {
                                AdColonyNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection).close();
                            }
                            AdColonyNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                            return n2;
                            catch (Throwable throwable) {
                                bl = false;
                                break block21;
                            }
                            catch (IOException iOException) {
                                bl = false;
                                break block22;
                            }
                            catch (Throwable throwable) {
                                dataOutputStream = null;
                                bl = false;
                                break block23;
                            }
                            catch (IOException iOException) {
                                bl = false;
                                dataOutputStream2 = null;
                                break block22;
                            }
                            catch (Throwable throwable) {
                                httpURLConnection2 = httpURLConnection;
                                bl = false;
                                gZIPOutputStream = null;
                                dataOutputStream2 = null;
                                break block24;
                            }
                            catch (IOException iOException) {
                                gZIPOutputStream = null;
                                dataOutputStream2 = null;
                            }
                        }
                        httpURLConnection2 = httpURLConnection;
                        break block25;
                        catch (Throwable throwable) {
                            httpURLConnection2 = null;
                            bl = false;
                            gZIPOutputStream = null;
                            dataOutputStream2 = null;
                            break block24;
                        }
                        catch (IOException iOException) {
                            gZIPOutputStream = null;
                            dataOutputStream2 = null;
                        }
                    }
                    try {
                        void var4_19;
                        throw var4_19;
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                httpURLConnection = httpURLConnection2;
            }
            dataOutputStream = dataOutputStream2;
        }
        if (dataOutputStream != null && !bl) {
            dataOutputStream.close();
        }
        if (gZIPOutputStream != null) {
            gZIPOutputStream.close();
        }
        if (httpURLConnection == null) throw var7_14;
        if (AdColonyNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection) != null) {
            AdColonyNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection).close();
        }
        AdColonyNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
        throw var7_14;
    }
}

