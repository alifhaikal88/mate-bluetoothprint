/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.download.DownloadMessage
 *  com.mbridge.msdk.foundation.download.DownloadProgress
 *  com.mbridge.msdk.foundation.download.DownloadResourceType
 *  com.mbridge.msdk.foundation.download.DownloadResponse
 *  com.mbridge.msdk.foundation.download.DownloadStatus
 *  com.mbridge.msdk.foundation.download.core.DownloadRequest
 *  com.mbridge.msdk.foundation.download.core.GlobalComponent
 *  com.mbridge.msdk.foundation.download.core.IDownloadTask
 *  com.mbridge.msdk.foundation.download.database.DownloadModel
 *  com.mbridge.msdk.foundation.download.database.IDatabaseHelper
 *  com.mbridge.msdk.foundation.download.resource.MBResourceManager
 *  com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream
 *  com.mbridge.msdk.foundation.download.utils.ILogger
 *  com.mbridge.msdk.foundation.download.utils.Objects
 *  com.mbridge.msdk.foundation.download.utils.Utils
 *  com.mbridge.msdk.foundation.tools.ac
 *  com.mbridge.msdk.thrid.okhttp.CacheControl
 *  com.mbridge.msdk.thrid.okhttp.CacheControl$Builder
 *  com.mbridge.msdk.thrid.okhttp.Call
 *  com.mbridge.msdk.thrid.okhttp.HttpUrl
 *  com.mbridge.msdk.thrid.okhttp.OkHttpClient
 *  com.mbridge.msdk.thrid.okhttp.OkHttpClient$Builder
 *  com.mbridge.msdk.thrid.okhttp.Request
 *  com.mbridge.msdk.thrid.okhttp.Request$Builder
 *  com.mbridge.msdk.thrid.okhttp.Response
 *  com.mbridge.msdk.thrid.okhttp.ResponseBody
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Locale
 *  java.util.concurrent.TimeUnit
 */
package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.DownloadResponse;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.core.DownloaderReporter;
import com.mbridge.msdk.foundation.download.core.GlobalComponent;
import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.thrid.okhttp.CacheControl;
import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.HttpUrl;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okhttp.ResponseBody;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

class OkHTTPFileDownloadTask
implements IDownloadTask {
    private static final String CLOSE = "close";
    private static final String CONNECTION = "Connection";
    private static final String FORMAT_RANGE = "bytes=%d-";
    private static final String RESPONSE_BODY_IS_NULL = "response body is null";
    private static final String RESPONSE_CODE = "responseCode ";
    private static final String RESPONSE_CONTENT_LENGTH_IS_NULL = "response content length is null";
    private static final String RESPONSE_INPUTSTREAM_IS_NULL = "response inputStream is null";
    private static final String RESPONSE_IS_NULL = "response is null";
    private final IDatabaseHelper _databaseHelper;
    private volatile DownloadMessage _downloadMessage;
    private DownloadModel _downloadModel;
    private final DownloadRequest _downloadRequest;
    private DownloadResponse _downloadResponse;
    private DownloaderReporter.Builder _downloaderReporter;
    private String _etag = "";
    private InputStream _inputStream;
    private DownloadFileOutputStream _outputStream;
    private ResponseBody _responseBody;

    private OkHTTPFileDownloadTask(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        this._downloadRequest = downloadRequest;
        this._downloadModel = downloadModel;
        this._databaseHelper = iDatabaseHelper;
        this._downloadMessage = downloadMessage;
        this._downloaderReporter = builder;
    }

    public static IDownloadTask create(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        if (Objects.isNull((Object)builder)) {
            builder = new DownloaderReporter.Builder("2000116");
        }
        DownloaderReporter.Builder builder2 = builder;
        OkHTTPFileDownloadTask okHTTPFileDownloadTask = new OkHTTPFileDownloadTask(downloadRequest, downloadModel, iDatabaseHelper, downloadMessage, builder2);
        return okHTTPFileDownloadTask;
    }

    private DownloadResponse handleInputStream(String string2, String string3, String string4, String string5) throws IOException, IllegalAccessException {
        DownloadResponse downloadResponse;
        String string6;
        block5 : {
            DownloadFileOutputStream downloadFileOutputStream;
            int n2;
            String string7 = string3;
            DownloadResponse downloadResponse2 = new DownloadResponse();
            if (Objects.isNull((Object)this._downloadModel)) {
                DownloadModel downloadModel;
                this._downloadModel = downloadModel = DownloadModel.create((String)this._downloadRequest.getDownloadId(), (String)this._downloadMessage.getDownloadUrl(), (String)this._downloadMessage.getResourceUrl(), (String)string5, (String)string3, (String)this._downloadMessage.getSaveFileName(), (long)this._downloadRequest.getTotalBytes(), (long)0L, (int)this._downloadMessage.getDownloadRate(), (int)1, (DownloadResourceType)this._downloadMessage.getDownloadResourceType());
                this._databaseHelper.insert(downloadModel);
            } else {
                DownloadModel downloadModel;
                this._downloadModel = downloadModel = DownloadModel.create((String)this._downloadModel.getDownloadId(), (String)this._downloadModel.getDownloadUrl(), (String)this._downloadMessage.getResourceUrl(), (String)this._downloadModel.getEtag(), (String)this._downloadModel.getSaveDirectorPath(), (String)this._downloadModel.getSaveFileName(), (long)this._downloadRequest.getTotalBytes(), (long)this._downloadModel.getDownloadedBytes(), (int)this._downloadMessage.getDownloadRate(), (int)(1 + this._downloadModel.getUsageCounter()), (DownloadResourceType)this._downloadMessage.getDownloadResourceType());
                this._databaseHelper.update(downloadModel, string7);
            }
            this._outputStream = downloadFileOutputStream = MBResourceManager.getInstance().getDownloadFileOutputStream(new File(string7, string2));
            downloadFileOutputStream.seek(this._downloadRequest.getDownloadedBytes());
            byte[] arrby = new byte[GlobalComponent.getInstance().getByteBufferSize()];
            while ((n2 = this._inputStream.read(arrby)) != -1) {
                this._outputStream.write(arrby, 0, n2);
                DownloadRequest downloadRequest = this._downloadRequest;
                downloadRequest.setDownloadedBytes(downloadRequest.getDownloadedBytes() + (long)n2);
                this._outputStream.flushAndSync();
                int n3 = Utils.getDownloadRate((long)this._downloadRequest.getTotalBytes(), (long)this._downloadRequest.getDownloadedBytes());
                DownloadRequest downloadRequest2 = this._downloadRequest;
                DownloadMessage downloadMessage = this._downloadMessage;
                long l2 = this._downloadRequest.getDownloadedBytes();
                long l3 = this._downloadRequest.getTotalBytes();
                downloadResponse = downloadResponse2;
                string6 = string7;
                this.sendProgress(downloadRequest2, downloadMessage, l2, l3, n3);
                if (this._downloadMessage.getDownloadRate() != 100 && n3 >= this._downloadMessage.getDownloadRate()) break block5;
                if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
                    downloadResponse.setCancelled(true);
                    break block5;
                }
                string7 = string6;
                downloadResponse2 = downloadResponse;
            }
            downloadResponse = downloadResponse2;
            string6 = string7;
        }
        IDatabaseHelper iDatabaseHelper = GlobalComponent.getInstance().getDatabaseHelper();
        String string8 = this._downloadMessage.getDownloadUrl();
        String string9 = this._downloadMessage.getResourceUrl();
        String string10 = this._downloadMessage.getSaveFileName();
        long l4 = this._downloadRequest.getTotalBytes();
        long l5 = this._downloadRequest.getDownloadedBytes();
        int n4 = this._downloadMessage.getDownloadRate();
        int n5 = this._downloadModel.getUsageCounter();
        DownloadResourceType downloadResourceType = this._downloadMessage.getDownloadResourceType();
        String string11 = string6;
        DownloadResponse downloadResponse3 = downloadResponse;
        iDatabaseHelper.updateProgress(string4, string11, DownloadModel.create((String)string4, (String)string8, (String)string9, (String)string5, (String)string3, (String)string10, (long)l4, (long)l5, (int)n4, (int)n5, (DownloadResourceType)downloadResourceType));
        if (!downloadResponse3.isCancelled()) {
            downloadResponse3.setSuccessful(true);
        }
        return downloadResponse3;
    }

    private void handlerException(String string2, String string3, String string4, Exception exception) {
        try {
            if (Objects.isNotNull((Object)this._databaseHelper) && Objects.isNotNull((Object)this._downloadRequest)) {
                if (!ac.a().a("r_f_s_d_e", true)) {
                    this._databaseHelper.remove(string4, string3);
                    MBResourceManager mBResourceManager = MBResourceManager.getInstance();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this._downloadRequest.getCacheDirectoryPath());
                    stringBuilder.append(this._downloadMessage.getSaveFileName());
                    mBResourceManager.deleteFile(new File(stringBuilder.toString()));
                }
                this._downloadRequest.setDownloadedBytes(0L);
                this._downloadRequest.setTotalBytes(0L);
            }
        }
        catch (Exception exception2) {
            GlobalComponent.getInstance().getLogger().log("DownloadTask", exception2.getMessage());
        }
        this._downloadResponse.setError(exception);
    }

    private DownloadResponse handlerRequestSuccessful(String string2, String string3, String string4, Response response, int n2) throws IOException, IllegalAccessException {
        InputStream inputStream;
        ResponseBody responseBody;
        DownloadResponse downloadResponse = new DownloadResponse();
        boolean bl = this.isSupportResume(n2, this._downloadModel);
        boolean bl2 = true;
        boolean bl3 = bl ^ bl2;
        if (response == null || this._downloadRequest == null || n2 != 206 || response.body() == null || this._downloadRequest.getTotalBytes() <= 0L || response.body().contentLength() == this._downloadRequest.getTotalBytes() - this._downloadRequest.getDownloadedBytes()) {
            bl2 = false;
        }
        if (bl3 && bl2) {
            this._downloadRequest.setDownloadedBytes(0L);
            this._downloadRequest.setTotalBytes(0L);
            if (Objects.isNotNull((Object)this._databaseHelper)) {
                this._databaseHelper.remove(string4, string3);
            }
            this._downloadModel = null;
            MBResourceManager mBResourceManager = MBResourceManager.getInstance();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this._downloadRequest.getCacheDirectoryPath());
            stringBuilder.append(this._downloadMessage.getSaveFileName());
            mBResourceManager.deleteFile(new File(stringBuilder.toString()));
        }
        this._responseBody = responseBody = response.body();
        if (Objects.isNull((Object)responseBody)) {
            downloadResponse.setError((Exception)((Object)new IOException(RESPONSE_BODY_IS_NULL)));
            this._downloadRequest.setTotalBytes(0L);
            this._downloadRequest.setDownloadedBytes(0L);
            return downloadResponse;
        }
        long l2 = this._responseBody.contentLength();
        if (l2 <= 0L) {
            downloadResponse.setError((Exception)((Object)new IOException(RESPONSE_CONTENT_LENGTH_IS_NULL)));
            return downloadResponse;
        }
        if (this._downloadRequest.getTotalBytes() == 0L) {
            this._downloadRequest.setTotalBytes(l2);
        }
        this._inputStream = inputStream = this._responseBody.byteStream();
        if (Objects.isNull((Object)inputStream)) {
            downloadResponse.setError((Exception)((Object)new IOException(RESPONSE_INPUTSTREAM_IS_NULL)));
            return downloadResponse;
        }
        return this.handleInputStream(string2, string3, string4, this._etag);
    }

    private boolean isSupportResume(int n2, DownloadModel downloadModel) {
        return n2 == 206 && !TextUtils.isEmpty((CharSequence)this._etag) && (downloadModel == null || TextUtils.equals((CharSequence)this._etag, (CharSequence)downloadModel.getEtag()));
    }

    private void reportDownloadMessage() {
        boolean bl = this._downloadResponse.isSuccessful();
        this._downloaderReporter.add("su", Boolean.toString((boolean)bl));
        boolean bl2 = this._downloadResponse.isCancelled();
        this._downloaderReporter.add("ca", Boolean.toString((boolean)bl2));
        int n2 = Utils.getDownloadRate((long)this._downloadRequest.getTotalBytes(), (long)this._downloadRequest.getDownloadedBytes());
        this._downloaderReporter.add("dr", String.valueOf((int)n2));
        if (!bl && !bl2) {
            this._downloaderReporter.add("re", this._downloadResponse.getErrorMessage());
        }
        this._downloaderReporter.build().report();
    }

    private void sendProgress(DownloadRequest downloadRequest, DownloadMessage downloadMessage, long l2, long l3, int n2) {
        if (downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
            DownloadProgress downloadProgress = new DownloadProgress(l2, l3, n2);
            downloadRequest.handlerProcessEvent(downloadMessage, downloadProgress);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public DownloadResponse run() {
        Call call;
        Throwable throwable2222;
        Response response;
        block13 : {
            block14 : {
                block15 : {
                    String string4;
                    String string3;
                    String string2;
                    block11 : {
                        int n2;
                        block12 : {
                            this._downloadResponse = new DownloadResponse();
                            if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
                                this._downloadResponse.setCancelled(true);
                                return this._downloadResponse;
                            }
                            long l2 = this._downloadRequest.getTotalBytes();
                            long l3 = this._downloadRequest.getDownloadedBytes();
                            int n3 = Utils.getDownloadRate((long)l2, (long)l3);
                            this._downloaderReporter.add("dcr", String.valueOf((int)n3));
                            this._downloaderReporter.add("ddb", String.valueOf((long)l3));
                            this._downloaderReporter.add("dtb", String.valueOf((long)l2));
                            if (l2 != 0L && l3 != 0L && l2 == l3) {
                                this._downloaderReporter.add("de", "t=c");
                                this._downloaderReporter.build().report();
                                this._downloadResponse.setSuccessful(true);
                                return this._downloadResponse;
                            }
                            string3 = this._downloadMessage.getSaveFileName();
                            string4 = this._downloadRequest.getCacheDirectoryPath();
                            string2 = this._downloadRequest.getDownloadId();
                            String string5 = this._downloadMessage.getDownloadUrl();
                            OkHttpClient okHttpClient = GlobalComponent.getInstance().getOkHttpClient().newBuilder().connectTimeout(this._downloadRequest.getConnectTimeout(), TimeUnit.MILLISECONDS).readTimeout(this._downloadRequest.getReadTimeout(), TimeUnit.MILLISECONDS).writeTimeout(this._downloadRequest.getWriteTimeout(), TimeUnit.MILLISECONDS).callTimeout(this._downloadRequest.getTimeout(), TimeUnit.MILLISECONDS).retryOnConnectionFailure(true).build();
                            CacheControl cacheControl = new CacheControl.Builder().noCache().build();
                            Locale locale = Locale.ENGLISH;
                            Object[] arrobject = new Object[]{l3};
                            String string6 = String.format((Locale)locale, (String)FORMAT_RANGE, (Object[])arrobject);
                            Request request = new Request.Builder().url(string5).cacheControl(cacheControl).addHeader(CONNECTION, CLOSE).addHeader("Range", string6).removeHeader("User-Agent").addHeader("User-Agent", "okhttp/3.12.13/MAL_16.5.41").build();
                            this._downloaderReporter.add("ht", request.url().host());
                            this._downloaderReporter.add("url", string5);
                            call = okHttpClient.newCall(request);
                            response = null;
                            response = call.execute();
                            if (Objects.isNull((Object)response) || Objects.isNull((Object)response.body())) break block11;
                            n2 = response.code();
                            this._downloaderReporter.add("drc", String.valueOf((int)n2));
                            if (response.isSuccessful()) break block12;
                            DownloadResponse downloadResponse = this._downloadResponse;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(RESPONSE_CODE);
                            stringBuilder.append(n2);
                            stringBuilder.append("\n");
                            stringBuilder.append(response.body().string());
                            downloadResponse.setError((Exception)((Object)new IOException(stringBuilder.toString())));
                            DownloadResponse downloadResponse2 = this._downloadResponse;
                            Objects.closeInputStream((InputStream)this._inputStream);
                            Objects.closeOutputStream((DownloadFileOutputStream)this._outputStream);
                            Objects.closeResponse((Response)response);
                            Objects.closeResponseBody((ResponseBody)this._responseBody);
                            if (!call.isCanceled()) {
                                call.cancel();
                            }
                            this.reportDownloadMessage();
                            return downloadResponse2;
                        }
                        this._etag = response.header("ETag", "");
                        this._downloadResponse = this.handlerRequestSuccessful(string3, string4, string2, response, n2);
                        Objects.closeInputStream((InputStream)this._inputStream);
                        Objects.closeOutputStream((DownloadFileOutputStream)this._outputStream);
                        Objects.closeResponse((Response)response);
                        Objects.closeResponseBody((ResponseBody)this._responseBody);
                        if (call.isCanceled()) break block14;
                        break block15;
                    }
                    this._downloadResponse.setError((Exception)((Object)new IOException(RESPONSE_IS_NULL)));
                    DownloadResponse downloadResponse = this._downloadResponse;
                    Objects.closeInputStream((InputStream)this._inputStream);
                    Objects.closeOutputStream((DownloadFileOutputStream)this._outputStream);
                    Objects.closeResponse((Response)response);
                    Objects.closeResponseBody((ResponseBody)this._responseBody);
                    if (!call.isCanceled()) {
                        call.cancel();
                    }
                    this.reportDownloadMessage();
                    return downloadResponse;
                    {
                        catch (Throwable throwable2222) {
                            break block13;
                        }
                        catch (Exception exception) {}
                        {
                            this.handlerException(string3, string4, string2, exception);
                        }
                        Objects.closeInputStream((InputStream)this._inputStream);
                        Objects.closeOutputStream((DownloadFileOutputStream)this._outputStream);
                        Objects.closeResponse((Response)response);
                        Objects.closeResponseBody((ResponseBody)this._responseBody);
                        if (call.isCanceled()) break block14;
                    }
                }
                call.cancel();
            }
            this.reportDownloadMessage();
            return this._downloadResponse;
        }
        Objects.closeInputStream((InputStream)this._inputStream);
        Objects.closeOutputStream((DownloadFileOutputStream)this._outputStream);
        Objects.closeResponse((Response)response);
        Objects.closeResponseBody((ResponseBody)this._responseBody);
        if (!call.isCanceled()) {
            call.cancel();
        }
        this.reportDownloadMessage();
        throw throwable2222;
    }
}

