/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.server.a
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.z
 *  com.ironsource.mediationsdk.z$a
 *  com.safedk.android.internal.partials.IronSourceNetworkBridge
 *  java.io.BufferedReader
 *  java.io.BufferedWriter
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 */
package com.ironsource.mediationsdk.server;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.server.a;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.z;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class HttpFunctions {
    public static final String ERROR_PREFIX = "ERROR:";
    private static final ExecutorService a = Executors.newSingleThreadExecutor();

    public static String getStringFromURL(String string2) {
        return HttpFunctions.getStringFromURL(string2, null);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static String getStringFromURL(String string2, z.a a2) {
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader;
        block19 : {
            Exception exception2;
            Throwable throwable;
            HttpURLConnection httpURLConnection2;
            BufferedReader bufferedReader2;
            block18 : {
                String string3;
                block16 : {
                    block17 : {
                        block15 : {
                            httpURLConnection2 = null;
                            httpURLConnection = (HttpURLConnection)new URL(string2).openConnection();
                            httpURLConnection.setReadTimeout(15000);
                            httpURLConnection.setConnectTimeout(15000);
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.setDoInput(true);
                            httpURLConnection.connect();
                            if (IronSourceNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection) != 400) break block15;
                            if (a2 != null) {
                                a2.a("Bad Request - 400");
                            }
                            if (httpURLConnection == null) return null;
                            IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                            return null;
                        }
                        bufferedReader = new BufferedReader((Reader)new InputStreamReader(IronSourceNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection)));
                        try {
                            String string4;
                            StringBuilder stringBuilder = new StringBuilder();
                            while ((string4 = bufferedReader.readLine()) != null) {
                                stringBuilder.append(string4);
                            }
                            string3 = stringBuilder.toString();
                            boolean bl = TextUtils.isEmpty((CharSequence)string3);
                            if (!bl) break block16;
                            if (httpURLConnection == null) break block17;
                        }
                        catch (Throwable throwable2) {
                            httpURLConnection2 = httpURLConnection;
                            bufferedReader2 = bufferedReader;
                            throwable = throwable2;
                            break block18;
                        }
                        catch (Exception exception2) {
                            break block19;
                        }
                        IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                    }
                    bufferedReader.close();
                    return null;
                }
                if (httpURLConnection != null) {
                    IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                }
                bufferedReader.close();
                return string3;
                catch (Throwable throwable3) {
                    httpURLConnection2 = httpURLConnection;
                    bufferedReader2 = null;
                    break block18;
                }
                catch (Exception exception2) {
                    bufferedReader = null;
                    break block19;
                }
                catch (Throwable throwable4) {
                    bufferedReader2 = null;
                }
            }
            if (httpURLConnection2 != null) {
                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
            }
            if (bufferedReader2 == null) throw throwable;
            bufferedReader2.close();
            throw throwable;
            catch (Exception exception2) {
                httpURLConnection = null;
                bufferedReader = null;
            }
        }
        if (httpURLConnection != null) {
            IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
        }
        if (bufferedReader == null) return null;
        bufferedReader.close();
        return null;
    }

    public static void sendPostRequest(String string2, String string3, a a2) {
        HttpFunctions.sendPostRequestWithAutho(string2, string3, null, null, a2);
    }

    public static void sendPostRequestWithAutho(String string2, String string3, String string4, String string5, a a2) {
        ExecutorService executorService = a;
        Runnable runnable = new Runnable(string2, string4, string5, string3, a2){
            private /* synthetic */ String a;
            private /* synthetic */ String b;
            private /* synthetic */ String c;
            private /* synthetic */ String d;
            private /* synthetic */ a e;
            {
                this.a = string2;
                this.b = string3;
                this.c = string4;
                this.d = string5;
                this.e = a2;
            }

            /*
             * Unable to fully structure code
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final void run() {
                block19 : {
                    block22 : {
                        block23 : {
                            block21 : {
                                outputStream = null;
                                uRL = new URL(this.a);
                                string3 = this.b;
                                if (string3 == null) ** GOTO lbl11
                                string2 = this.c;
                                if (string2 == null) ** GOTO lbl11
                                null.setRequestProperty("Authorization", IronSourceUtils.getBase64Auth((String)string3, (String)string2));
lbl11: // 3 sources:
                                httpURLConnection = (HttpURLConnection)uRL.openConnection();
                                httpURLConnection.setReadTimeout(15000);
                                httpURLConnection.setConnectTimeout(15000);
                                httpURLConnection.setRequestMethod("POST");
                                bl = true;
                                httpURLConnection.setDoInput(bl);
                                httpURLConnection.setDoOutput(bl);
                                outputStream = IronSourceNetworkBridge.urlConnectionGetOutputStream((URLConnection)httpURLConnection);
                                bufferedWriter = new BufferedWriter((Writer)new OutputStreamWriter(outputStream, "UTF-8"));
                                bufferedWriter.write(this.d);
                                bufferedWriter.flush();
                                bufferedWriter.close();
                                n2 = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
                                if (n2 != 200) break block19;
lbl27: // 2 sources:
                                do {
                                    block20 : {
                                        if (bl) ** GOTO lbl35
                                        ironLog = IronLog.INTERNAL;
                                        stringBuilder = new StringBuilder("invalid response code ");
                                        stringBuilder.append(n2);
                                        stringBuilder.append(" sending request");
                                        ironLog.error(stringBuilder.toString());
lbl35: // 2 sources:
                                        this.e.a(bl);
                                        if (outputStream == null) break block20;
                                        try {
                                            outputStream.close();
                                        }
                                        catch (IOException iOException) {
                                            iOException.printStackTrace();
                                        }
                                    }
                                    if (httpURLConnection == null) return;
                                    IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                                    return;
                                    catch (Exception exception2) {
                                        break block21;
                                    }
                                    break;
                                } while (true);
                                catch (Throwable throwable) {
                                    outputStream = null;
                                    httpURLConnection = null;
                                    break block22;
                                }
                                catch (Exception exception3) {
                                    exception = exception3;
                                    httpURLConnection = null;
                                }
                            }
                            exception.printStackTrace();
                            ironLog = IronLog.INTERNAL;
                            stringBuilder = new StringBuilder("exception while sending request ");
                            stringBuilder.append(exception.getMessage());
                            ironLog.error(stringBuilder.toString());
                            this.e.a(false);
                            if (outputStream == null) break block23;
                            try {
                                outputStream.close();
                            }
                            catch (IOException iOException) {
                                iOException.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) return;
                        IronSourceNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                        return;
                        catch (Throwable throwable) {
                            // empty catch block
                        }
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        }
                        catch (IOException iOException) {
                            iOException.printStackTrace();
                        }
                    }
                    if (httpURLConnection == null) throw var6_16;
                    IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                    throw var6_16;
                }
                bl = false;
                ** while (true)
            }
        };
        executorService.submit(runnable);
    }

}

