/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.safedk.android.internal.partials.UnityCoreNetworkBridge
 *  com.unity3d.services.core.request.IWebRequestProgressListener
 *  com.unity3d.services.core.request.NetworkIOException
 *  java.io.BufferedInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.MalformedURLException
 *  java.net.ProtocolException
 *  java.net.URL
 *  java.net.URLConnection
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  javax.net.ssl.HttpsURLConnection
 */
package com.unity3d.services.core.request;

import com.safedk.android.internal.partials.UnityCoreNetworkBridge;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.request.IWebRequestProgressListener;
import com.unity3d.services.core.request.NetworkIOException;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;

public class WebRequest {
    private ByteArrayOutputStream _baos;
    private byte[] _body;
    private boolean _canceled = false;
    private int _connectTimeout;
    private long _contentLength = -1L;
    private Map<String, List<String>> _headers;
    private IWebRequestProgressListener _progressListener;
    private int _readTimeout;
    private String _requestType;
    private int _responseCode = -1;
    private Map<String, List<String>> _responseHeaders;
    private URL _url;

    public WebRequest(String string, String string2) throws MalformedURLException {
        this(string, string2, null);
    }

    public WebRequest(String string, String string2, Map<String, List<String>> map) throws MalformedURLException {
        this(string, string2, map, 30000, 30000);
    }

    public WebRequest(String string, String string2, Map<String, List<String>> map, int n, int n2) throws MalformedURLException {
        this._url = new URL(string);
        this._requestType = string2;
        this._headers = map;
        this._connectTimeout = n;
        this._readTimeout = n2;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private HttpURLConnection getHttpUrlConnectionWithHeaders() throws NetworkIOException, IllegalArgumentException {
        HttpsURLConnection httpsURLConnection;
        if (this.getUrl().toString().startsWith("https://")) {
            try {
                httpsURLConnection = (HttpsURLConnection)this.getUrl().openConnection();
            }
            catch (IOException iOException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Open HTTPS connection: ");
                stringBuilder.append(iOException.getMessage());
                throw new NetworkIOException(stringBuilder.toString());
            }
        } else {
            if (!this.getUrl().toString().startsWith("http://")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid url-protocol in url: ");
                stringBuilder.append(this.getUrl().toString());
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
                throw illegalArgumentException;
            }
            httpsURLConnection = (HttpURLConnection)this.getUrl().openConnection();
        }
        httpsURLConnection.setInstanceFollowRedirects(false);
        httpsURLConnection.setConnectTimeout(this.getConnectTimeout());
        httpsURLConnection.setReadTimeout(this.getReadTimeout());
        try {
            httpsURLConnection.setRequestMethod(this.getRequestType());
        }
        catch (ProtocolException protocolException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Set Request Method: ");
            stringBuilder.append(this.getRequestType());
            stringBuilder.append(", ");
            stringBuilder.append(protocolException.getMessage());
            throw new NetworkIOException(stringBuilder.toString());
        }
        if (this.getHeaders() == null) return httpsURLConnection;
        if (this.getHeaders().size() <= 0) return httpsURLConnection;
        Iterator iterator = this.getHeaders().keySet().iterator();
        block6 : do {
            if (!iterator.hasNext()) return httpsURLConnection;
            String string = (String)iterator.next();
            Iterator iterator2 = ((List)this.getHeaders().get((Object)string)).iterator();
            do {
                if (!iterator2.hasNext()) continue block6;
                String string2 = (String)iterator2.next();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Setting header: ");
                stringBuilder.append(string);
                stringBuilder.append("=");
                stringBuilder.append(string2);
                DeviceLog.debug(stringBuilder.toString());
                httpsURLConnection.setRequestProperty(string, string2);
            } while (true);
            break;
        } while (true);
        catch (IOException iOException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Open HTTP connection: ");
            stringBuilder.append(iOException.getMessage());
            throw new NetworkIOException(stringBuilder.toString());
        }
    }

    public void cancel() {
        this._canceled = true;
    }

    public byte[] getBody() {
        return this._body;
    }

    public int getConnectTimeout() {
        return this._connectTimeout;
    }

    public long getContentLength() {
        return this._contentLength;
    }

    public Map<String, List<String>> getHeaders() {
        return this._headers;
    }

    public String getQuery() {
        URL uRL = this._url;
        if (uRL != null) {
            return uRL.getQuery();
        }
        return null;
    }

    public int getReadTimeout() {
        return this._readTimeout;
    }

    public String getRequestType() {
        return this._requestType;
    }

    public int getResponseCode() {
        return this._responseCode;
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this._responseHeaders;
    }

    public URL getUrl() {
        return this._url;
    }

    public boolean isCanceled() {
        return this._canceled;
    }

    public String makeRequest() throws Exception {
        ByteArrayOutputStream byteArrayOutputStream;
        this._baos = byteArrayOutputStream = new ByteArrayOutputStream();
        this.makeStreamRequest((OutputStream)byteArrayOutputStream);
        return this._baos.toString("UTF-8");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public long makeStreamRequest(OutputStream outputStream) throws Exception {
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        OutputStream outputStream2;
        byte[] arrby;
        long l;
        int n;
        block27 : {
            OutputStream outputStream3;
            void var3_31;
            IOException iOException3222;
            Throwable throwable2222;
            block26 : {
                InputStream inputStream;
                long l2;
                block25 : {
                    httpURLConnection = this.getHttpUrlConnectionWithHeaders();
                    httpURLConnection.setDoInput(true);
                    if (this.getRequestType().equals((Object)RequestType.POST.name())) {
                        httpURLConnection.setDoOutput(true);
                        outputStream3 = null;
                        outputStream3 = UnityCoreNetworkBridge.urlConnectionGetOutputStream((URLConnection)httpURLConnection);
                        if (this.getBody() == null) {
                            String string = this.getQuery();
                            if (string != null) {
                                outputStream3.write(string.getBytes(StandardCharsets.UTF_8));
                            }
                        } else {
                            outputStream3.write(this.getBody());
                        }
                        outputStream3.flush();
                        if (outputStream3 == null) break block25;
                        try {
                            outputStream3.close();
                        }
                        catch (IOException iOException2) {
                            DeviceLog.exception("Error closing writer", (Exception)((Object)iOException2));
                        }
                    }
                }
                this._responseCode = UnityCoreNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
                this._contentLength = l2 = (long)httpURLConnection.getContentLength();
                if (l2 == -1L) {
                    this._contentLength = httpURLConnection.getHeaderFieldInt("X-OrigLength", -1);
                }
                ByteArrayOutputStream byteArrayOutputStream = this._baos;
                l = 0L;
                outputStream2 = outputStream;
                if (byteArrayOutputStream != null && byteArrayOutputStream == outputStream2 && this._contentLength > l) {
                    ByteArrayOutputStream byteArrayOutputStream2;
                    this._baos = byteArrayOutputStream2 = new ByteArrayOutputStream((int)this._contentLength);
                    outputStream2 = byteArrayOutputStream2;
                }
                if (httpURLConnection.getHeaderFields() != null) {
                    this._responseHeaders = httpURLConnection.getHeaderFields();
                }
                try {
                    inputStream = UnityCoreNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection);
                }
                catch (IOException iOException3222) {
                    inputStream = httpURLConnection.getErrorStream();
                    if (inputStream == null) break block26;
                }
                IWebRequestProgressListener iWebRequestProgressListener = this._progressListener;
                if (iWebRequestProgressListener != null) {
                    iWebRequestProgressListener.onRequestStart(this.getUrl().toString(), this._contentLength, this._responseCode, this._responseHeaders);
                }
                bufferedInputStream = new BufferedInputStream(inputStream);
                arrby = new byte[4096];
                n = 0;
                break block27;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't open error stream: ");
            stringBuilder.append(iOException3222.getMessage());
            throw new NetworkIOException(stringBuilder.toString());
            catch (RuntimeException runtimeException) {
            }
            catch (IOException iOException4) {
                // empty catch block
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Response code: ");
            stringBuilder2.append(var3_31.getMessage());
            NetworkIOException networkIOException = new NetworkIOException(stringBuilder2.toString());
            throw networkIOException;
            {
                catch (Throwable throwable2222) {
                }
                catch (IOException iOException5) {}
                {
                    DeviceLog.exception("Error while writing POST params", (Exception)((Object)iOException5));
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Error writing POST params: ");
                    stringBuilder3.append(iOException5.getMessage());
                    throw new NetworkIOException(stringBuilder3.toString());
                }
            }
            if (outputStream3 == null) throw throwable2222;
            try {
                outputStream3.close();
                throw throwable2222;
            }
            catch (IOException iOException6) {
                DeviceLog.exception("Error closing writer", (Exception)((Object)iOException6));
            }
            throw throwable2222;
        }
        while (!this.isCanceled() && n != -1) {
            try {
                n = bufferedInputStream.read(arrby);
                if (n <= 0) continue;
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown Exception: ");
                stringBuilder.append(exception.getMessage());
                throw new Exception(stringBuilder.toString());
            }
            catch (IOException iOException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Network exception: ");
                stringBuilder.append(iOException.getMessage());
                throw new NetworkIOException(stringBuilder.toString());
            }
            outputStream2.write(arrby, 0, n);
            l += (long)n;
            IWebRequestProgressListener iWebRequestProgressListener = this._progressListener;
            if (iWebRequestProgressListener == null) continue;
            String string = this.getUrl().toString();
            long l3 = this._contentLength;
            iWebRequestProgressListener.onRequestProgress(string, l, l3);
        }
        UnityCoreNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
        outputStream2.flush();
        return l;
    }

    public void setBody(String string) {
        this._body = string.getBytes(StandardCharsets.UTF_8);
    }

    public void setBody(byte[] arrby) {
        this._body = arrby;
    }

    public void setConnectTimeout(int n) {
        this._connectTimeout = n;
    }

    public void setProgressListener(IWebRequestProgressListener iWebRequestProgressListener) {
        this._progressListener = iWebRequestProgressListener;
    }

    public void setReadTimeout(int n) {
        this._readTimeout = n;
    }

    public static final class RequestType
    extends Enum<RequestType> {
        private static final /* synthetic */ RequestType[] $VALUES;
        public static final /* enum */ RequestType GET;
        public static final /* enum */ RequestType HEAD;
        public static final /* enum */ RequestType POST;

        static {
            RequestType requestType;
            RequestType requestType2;
            RequestType requestType3;
            POST = requestType2 = new RequestType();
            GET = requestType = new RequestType();
            HEAD = requestType3 = new RequestType();
            $VALUES = new RequestType[]{requestType2, requestType, requestType3};
        }

        public static RequestType valueOf(String string) {
            return (RequestType)Enum.valueOf(RequestType.class, (String)string);
        }

        public static RequestType[] values() {
            return (RequestType[])$VALUES.clone();
        }
    }

}

