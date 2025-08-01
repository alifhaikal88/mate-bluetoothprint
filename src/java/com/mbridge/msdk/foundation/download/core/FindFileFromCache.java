/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.DownloadMessage
 *  com.mbridge.msdk.foundation.download.DownloadResourceType
 *  com.mbridge.msdk.foundation.download.DownloadResponse
 *  com.mbridge.msdk.foundation.download.core.DownloadRequest
 *  com.mbridge.msdk.foundation.download.core.GlobalComponent
 *  com.mbridge.msdk.foundation.download.core.IDownloadTask
 *  com.mbridge.msdk.foundation.download.database.DownloadModel
 *  com.mbridge.msdk.foundation.download.database.IDatabaseHelper
 *  com.mbridge.msdk.foundation.download.resource.MBResourceManager
 *  com.mbridge.msdk.foundation.download.utils.ILogger
 *  com.mbridge.msdk.foundation.download.utils.Objects
 *  com.mbridge.msdk.foundation.download.utils.Utils
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.DownloadResponse;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.core.DownloaderReporter;
import com.mbridge.msdk.foundation.download.core.GlobalComponent;
import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import java.io.File;

class FindFileFromCache
implements IDownloadTask {
    private final IDatabaseHelper _databaseHelper;
    private final String _downloadId;
    private DownloadMessage _downloadMessage;
    private final DownloadModel _downloadModel;
    private DownloaderReporter.Builder _downloaderReporter;
    private final DownloadRequest _request;

    private FindFileFromCache(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, String string2, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        this._request = downloadRequest;
        this._downloadModel = downloadModel;
        this._databaseHelper = iDatabaseHelper;
        this._downloadId = string2;
        this._downloadMessage = downloadMessage;
        this._downloaderReporter = builder;
    }

    private boolean checkDownloadReadyRate(long l2) {
        return Utils.getDownloadRate((long)this._downloadModel.getTotalBytes(), (long)l2) >= this._downloadMessage.getDownloadRate();
    }

    /*
     * Exception decompiling
     */
    private boolean checkUseFileResume() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl17 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    static IDownloadTask create(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, String string2, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        if (Objects.isNull((Object)builder)) {
            builder = new DownloaderReporter.Builder("2000116");
        }
        DownloaderReporter.Builder builder2 = builder;
        FindFileFromCache findFileFromCache = new FindFileFromCache(downloadRequest, downloadModel, iDatabaseHelper, string2, downloadMessage, builder2);
        return findFileFromCache;
    }

    private void resumeDownloadAndDeleteFile(DownloadResponse downloadResponse, File file) {
        this._request.setDownloadedBytes(0L);
        this._request.setTotalBytes(0L);
        this._databaseHelper.remove(this._downloadId);
        MBResourceManager.getInstance().deleteFile(file);
        downloadResponse.setSuccessful(false);
    }

    private void resumeDownloadFromFile(DownloadResponse downloadResponse, long l2) {
        this._request.setTotalBytes(this._downloadModel.getTotalBytes());
        this._request.setDownloadedBytes(l2);
        DownloadModel downloadModel = DownloadModel.create((String)this._downloadModel.getDownloadId(), (String)this._downloadModel.getDownloadUrl(), (String)this._downloadModel.getResourceUrl(), (String)this._downloadModel.getEtag(), (String)this._downloadModel.getSaveDirectorPath(), (String)this._downloadModel.getSaveFileName(), (long)this._downloadModel.getTotalBytes(), (long)l2, (int)this._downloadModel.getDownloadRate(), (int)this._downloadModel.getUsageCounter(), (DownloadResourceType)this._downloadModel.getDownloadResourceType());
        GlobalComponent.getInstance().getDatabaseHelper().update(downloadModel, this._request.getCacheDirectoryPath());
        downloadResponse.setSuccessful(this.checkDownloadReadyRate(l2));
    }

    public DownloadResponse run() {
        if (Objects.isNull((Object)this._downloadModel)) {
            return null;
        }
        DownloadResponse downloadResponse = new DownloadResponse();
        String string2 = this._request.getCacheDirectoryPath();
        String string3 = this._downloadMessage.getSaveFileName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(string3);
        File file = new File(stringBuilder.toString());
        if (!Objects.exists((File)file, (String)string2, (String)string3)) {
            this._downloaderReporter.add("ffr", "d");
            this._request.setDownloadedBytes(0L);
            this._databaseHelper.remove(this._downloadId);
            downloadResponse.setSuccessful(false);
            return downloadResponse;
        }
        long l2 = MBResourceManager.getInstance().getFileSize(file, string2, string3);
        this._downloaderReporter.add("ffs", String.valueOf((long)l2));
        this._downloaderReporter.add("fts", String.valueOf((long)this._downloadModel.getTotalBytes()));
        this._downloaderReporter.add("fds", String.valueOf((long)this._downloadModel.getDownloadedBytes()));
        if (l2 != this._downloadModel.getDownloadedBytes()) {
            boolean bl = this.checkUseFileResume();
            ILogger iLogger = GlobalComponent.getInstance().getLogger();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("\u6570\u636e\u5e93\u8bb0\u5f55\u548c\u6587\u4ef6\u5927\u5c0f\u4e0d\u4e00\u81f4\uff0c\u662f\u5426\u4ee5\u6587\u4ef6\u5927\u5c0f\u4e3a\u57fa\u51c6\u8fdb\u884c\u65ad\u70b9\u7eed\u4f20\uff1a ");
            stringBuilder2.append(bl);
            iLogger.log("DownloadTask", stringBuilder2.toString());
            if (bl) {
                this.resumeDownloadFromFile(downloadResponse, l2);
                return downloadResponse;
            }
            this.resumeDownloadAndDeleteFile(downloadResponse, file);
            return downloadResponse;
        }
        this._request.setTotalBytes(this._downloadModel.getTotalBytes());
        this._request.setDownloadedBytes(this._downloadModel.getDownloadedBytes());
        if (this.checkDownloadReadyRate(this._downloadModel.getDownloadedBytes())) {
            this._downloaderReporter.add("ffr", "a");
            downloadResponse.setSuccessful(true);
            return downloadResponse;
        }
        this._downloaderReporter.add("ffr", "b");
        downloadResponse.setSuccessful(false);
        return downloadResponse;
    }
}

