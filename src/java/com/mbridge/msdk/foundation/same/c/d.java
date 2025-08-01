/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.download.DownloadError
 *  com.mbridge.msdk.foundation.download.DownloadMessage
 *  com.mbridge.msdk.foundation.download.DownloadPriority
 *  com.mbridge.msdk.foundation.download.DownloadResourceType
 *  com.mbridge.msdk.foundation.download.MBDownloadManager
 *  com.mbridge.msdk.foundation.download.OnDownloadStateListener
 *  com.mbridge.msdk.foundation.download.OnProgressStateListener
 *  com.mbridge.msdk.foundation.download.core.DownloadRequest
 *  com.mbridge.msdk.foundation.download.core.DownloadRequestBuilder
 *  com.mbridge.msdk.foundation.download.core.RequestBuilder
 *  com.mbridge.msdk.foundation.same.b.c
 *  com.mbridge.msdk.foundation.same.b.e
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.y
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.concurrent.ThreadPoolExecutor
 */
package com.mbridge.msdk.foundation.same.c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.core.DownloadRequestBuilder;
import com.mbridge.msdk.foundation.download.core.RequestBuilder;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.same.c.c;
import com.mbridge.msdk.foundation.same.c.g;
import com.mbridge.msdk.foundation.same.c.h;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.y;
import java.io.File;
import java.util.concurrent.ThreadPoolExecutor;

public final class d {
    private final String a;
    private final ThreadPoolExecutor b;
    private final Handler c = new Handler(Looper.getMainLooper());

    private d() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.f));
        stringBuilder.append(File.separator);
        this.a = stringBuilder.toString();
        this.b = g.c();
    }

    private DownloadRequest<?> a(String string2, String string3, h h2, c c2) {
        try {
            DownloadMessage downloadMessage = new DownloadMessage(new Object(), string3, string2, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_IMAGE);
            RequestBuilder requestBuilder = MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(30000L).withConnectTimeout(30000L).withWriteTimeout(30000L).withDownloadPriority(DownloadPriority.LOW).withHttpRetryCounter(1).withDirectoryPathInternal(this.a);
            b b2 = new b(this.c, this.b, string3, this.a, string2, h2, c2);
            DownloadRequest downloadRequest = requestBuilder.withDownloadStateListener((OnDownloadStateListener)b2).withProgressStateListener(null).with("do_us_fi_re", Boolean.FALSE.toString()).build();
            return downloadRequest;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                aa.b((String)"CommonImageLoaderRefactor", (String)"createDownloadRequest error", (Throwable)exception);
            }
            return null;
        }
    }

    private static Bitmap d(String string2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile((String)string2, (BitmapFactory.Options)options);
        options.inJustDecodeBounds = false;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inDither = true;
        return BitmapFactory.decodeFile((String)string2, (BitmapFactory.Options)options);
    }

    public final Bitmap a(String string2) {
        block5 : {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("getImageBitmapByUrl imageUrl = ");
                stringBuilder.append(string2);
                aa.a((String)"CommonImageLoaderRefactor", (String)stringBuilder.toString());
            }
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return null;
            }
            String string3 = y.d((String)string2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append(string3);
            String string4 = stringBuilder.toString();
            File file = new File(string4);
            if (file.isFile() && file.exists()) {
                try {
                    Bitmap bitmap = d.d(string4);
                    return bitmap;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block5;
                    aa.b((String)"CommonImageLoaderRefactor", (String)"getImageBitmapByUrl error", (Throwable)exception);
                }
            }
        }
        return null;
    }

    public final void a(final String string2, final h h2, final c c2) {
        try {
            this.b.execute(new Runnable(){

                public final void run() {
                    String string22 = y.d((String)string2);
                    DownloadRequest downloadRequest = d.this.a(string22, string2, h2, c2);
                    if (downloadRequest == null) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d((String)"CommonImageLoaderRefactor", (String)"createDownloadRequest error");
                        }
                        if (c2 == null) {
                            return;
                        }
                        Runnable runnable = new Runnable(){

                            public final void run() {
                                c2.onFailedLoad("create download request error", string2);
                            }
                        };
                        d.this.c.post(runnable);
                        return;
                    }
                    downloadRequest.start();
                }

            });
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                aa.b((String)"CommonImageLoaderRefactor", (String)"loadImage error", (Throwable)exception);
            }
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final boolean b(String string2) {
        if (MBridgeConstans.DEBUG) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("isImageFileExists imageUrl = ");
            stringBuilder.append(string2);
            aa.a((String)"CommonImageLoaderRefactor", (String)stringBuilder.toString());
        }
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return false;
        }
        string3 = y.d((String)string2);
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        stringBuilder.append(string3);
        string4 = stringBuilder.toString();
        {
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG == false) return false;
                aa.b((String)"CommonImageLoaderRefactor", (String)"isImageFileExists error", (Throwable)exception);
                return false;
            }
        }
        try {
            file = file2 = new File(string4);
            ** GOTO lbl27
        }
        catch (Exception exception) {
            bl2 = MBridgeConstans.DEBUG;
            file = null;
            if (bl2) {
                aa.b((String)"CommonImageLoaderRefactor", (String)"isImageFileExists error", (Throwable)exception);
            }
lbl27: // 4 sources:
            bl = false;
            if (file == null) return bl;
            bl3 = file.isFile();
            bl = false;
            if (bl3 == false) return bl;
            bl4 = file.exists();
            bl = false;
            if (bl4 == false) return bl;
            return true;
        }
    }

    private static final class a {
        private static final d a = new d();

        static /* synthetic */ d a() {
            return a;
        }
    }

    private static final class b
    implements OnDownloadStateListener<Object> {
        private final Handler a;
        private final ThreadPoolExecutor b;
        private final String c;
        private final String d;
        private final String e;
        private final h f;
        private final c g;

        public b(Handler handler, ThreadPoolExecutor threadPoolExecutor, String string2, String string3, String string4, h h2, c c2) {
            this.a = handler;
            this.b = threadPoolExecutor;
            this.c = string2;
            this.d = string3;
            this.e = string4;
            this.f = h2;
            this.g = c2;
        }

        private Bitmap a(Bitmap bitmap, h h2) {
            if (h2 == null) {
                return bitmap;
            }
            try {
                Bitmap bitmap2 = h2.a(bitmap);
                return bitmap2;
            }
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG) {
                    aa.b((String)"CommonImageLoaderRefactor", (String)"handlerImageTransformation error", (Throwable)exception);
                }
                return bitmap;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        static /* synthetic */ void a(b b2) {
            if (b2.g == null) {
                return;
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(b2.d);
                stringBuilder.append(b2.e);
                Bitmap bitmap = d.d(stringBuilder.toString());
                if (bitmap == null) {
                    b2.a("bitmap decode failed");
                    return;
                }
                final Bitmap bitmap2 = b2.a(bitmap, b2.f);
                if (bitmap2 == null) {
                    b2.a("bitmap transformation failed");
                    return;
                }
                if (b2.g == null) {
                    return;
                }
                Runnable runnable = new Runnable(){

                    public final void run() {
                        try {
                            b.this.g.onSuccessLoad(bitmap2, b.this.c);
                            return;
                        }
                        catch (Exception exception) {
                            if (MBridgeConstans.DEBUG) {
                                aa.b((String)"CommonImageLoaderRefactor", (String)"callbackForSuccess error", (Throwable)exception);
                            }
                            return;
                        }
                    }
                };
                b2.a.post(runnable);
                return;
            }
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onDownloadComplete decodeBitmap error = ");
                    stringBuilder.append(exception.getLocalizedMessage());
                    aa.a((String)"CommonImageLoaderRefactor", (String)stringBuilder.toString());
                }
                b2.a("bitmap decode failed");
                return;
            }
        }

        private void a(final String string2) {
            if (this.g == null) {
                return;
            }
            Runnable runnable = new Runnable(){

                public final void run() {
                    try {
                        b.this.g.onFailedLoad(b.this.c, string2);
                        return;
                    }
                    catch (Exception exception) {
                        if (MBridgeConstans.DEBUG) {
                            aa.b((String)"CommonImageLoaderRefactor", (String)"callbackForFailed error", (Throwable)exception);
                        }
                        return;
                    }
                }
            };
            this.a.post(runnable);
        }

        public final void onDownloadComplete(DownloadMessage<Object> downloadMessage) {
            if (MBridgeConstans.DEBUG) {
                File file;
                block5 : {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onDownloadComplete imageUrl = ");
                    stringBuilder.append(this.c);
                    stringBuilder.append(" imagePath = ");
                    stringBuilder.append(this.d);
                    stringBuilder.append(this.e);
                    aa.a((String)"CommonImageLoaderRefactor", (String)stringBuilder.toString());
                    try {
                        File file2;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(this.d);
                        stringBuilder2.append(this.e);
                        file = file2 = new File(stringBuilder2.toString());
                    }
                    catch (Exception exception) {
                        boolean bl = MBridgeConstans.DEBUG;
                        file = null;
                        if (!bl) break block5;
                        aa.b((String)"CommonImageLoaderRefactor", (String)"onDownloadComplete error", (Throwable)exception);
                    }
                }
                if (file != null && file.isFile() && file.exists()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onDownloadComplete file size = ");
                    stringBuilder.append(file.length());
                    aa.a((String)"CommonImageLoaderRefactor", (String)stringBuilder.toString());
                } else {
                    aa.d((String)"CommonImageLoaderRefactor", (String)"onDownloadComplete file not exist");
                }
            }
            Runnable runnable = new Runnable(){

                public final void run() {
                    b.a(b.this);
                }
            };
            this.b.execute(runnable);
        }

        public final void onDownloadError(DownloadMessage<Object> downloadMessage, DownloadError downloadError) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onDownloadError imageUrl = ");
                stringBuilder.append(downloadError.getException().getLocalizedMessage());
                aa.a((String)"CommonImageLoaderRefactor", (String)stringBuilder.toString());
            }
            this.a(downloadError.getException().getLocalizedMessage());
        }

        public final void onDownloadStart(DownloadMessage<Object> downloadMessage) {
        }

    }

}

