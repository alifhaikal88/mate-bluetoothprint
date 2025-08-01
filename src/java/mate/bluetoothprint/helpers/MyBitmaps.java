/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.res.Resources
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.graphics.Bitmap$Config
 *  android.graphics.Canvas
 *  android.os.Handler
 *  android.util.Base64
 *  android.util.DisplayMetrics
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.LinearLayout
 *  androidx.multidex.MultiDexApplication
 *  java.io.ByteArrayOutputStream
 *  java.io.OutputStream
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint.helpers;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import androidx.multidex.MultiDexApplication;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import mate.bluetoothprint.helpers.MyHelper;
import org.json.JSONException;
import org.json.JSONObject;

public class MyBitmaps
extends MultiDexApplication {
    static String TAG;
    static boolean active;
    static Activity activity;
    static boolean activityRunning;
    static Dialog alertDialog;
    static Context context;
    static boolean dialogLoaded;
    static LinearLayout lloutWebView;
    static int maxChars;
    static ArrayList<MyBitmap> myBitmaps;
    static SQLiteDatabase myDatabase;
    static ArrayList<Integer> myRunnables;
    static int pageWidthInPixels;

    static {
        myBitmaps = new ArrayList();
        myRunnables = new ArrayList();
        pageWidthInPixels = 384;
        maxChars = 32;
        dialogLoaded = false;
        active = false;
        activityRunning = false;
        alertDialog = null;
        myDatabase = null;
        lloutWebView = null;
        TAG = "MYBMP";
    }

    public static void addEntry(int n, int n2, int n3, int n4, String string, String string2, int n5) {
        active = true;
        for (int i = 0; i < myBitmaps.size(); ++i) {
            if (n != ((MyBitmap)myBitmaps.get(i)).entryId) continue;
            myBitmaps.remove(i);
            break;
        }
        ArrayList<MyBitmap> arrayList = myBitmaps;
        MyBitmap myBitmap = new MyBitmap(n, n2, n3, n4, string, string2, n5);
        arrayList.add((Object)myBitmap);
    }

    public static int getBitmapsPending() {
        int n = 0;
        for (int i = 0; i < myBitmaps.size(); ++i) {
            if (((MyBitmap)myBitmaps.get(i)).created) continue;
            ++n;
        }
        return n;
    }

    public static void initialize(Activity activity, Context context, int n) {
        MyBitmaps.activity = activity;
        MyBitmaps.context = context;
        dialogLoaded = false;
        alertDialog = null;
        pageWidthInPixels = Math.round((float)(n * 8));
        double d = n;
        Double.isNaN((double)d);
        maxChars = (int)(d * 0.67);
        myBitmaps.clear();
        myRunnables.clear();
        activityRunning = true;
    }

    public static void makeBitmap(int n, WebView webView, int n2, int n3) {
        float f = MyBitmaps.activity.getResources().getDisplayMetrics().density;
        int n4 = webView.getContentHeight();
        if (n4 != 0) {
            n3 = n4;
        }
        Bitmap bitmap = Bitmap.createBitmap((int)n2, (int)((int)(f * (float)n3)), (Bitmap.Config)Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-1);
        webView.draw(canvas);
        for (int i = 0; i < myBitmaps.size(); ++i) {
            if (n != ((MyBitmap)myBitmaps.get(i)).entryId) continue;
            myBitmaps.set(i, (Object)new MyBitmap(n, true));
            if (myDatabase == null) break;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, (OutputStream)byteArrayOutputStream);
            String string = Base64.encodeToString((byte[])byteArrayOutputStream.toByteArray(), (int)0);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("tspecialmxchars", maxChars);
                jSONObject.put("tspecialimgcontent", (Object)string);
                SQLiteDatabase sQLiteDatabase = myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedentries SET imgcontent='");
                stringBuilder.append(MyHelper.clean(jSONObject.toString()));
                stringBuilder.append("' WHERE _id=");
                stringBuilder.append(n);
                sQLiteDatabase.execSQL(stringBuilder.toString());
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
            break;
        }
        MyBitmaps.setBitmaps();
    }

    /*
     * Exception decompiling
     */
    private static void openDialog() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43 : GETSTATIC : trying to set 1 previously set to 0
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

    public static void setActivityRunning(boolean bl) {
        activityRunning = bl;
    }

    /*
     * Exception decompiling
     */
    public static void setBitmaps() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [72[CATCHBLOCK]], but top level block is 77[CATCHBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public static void stopProcess() {
        active = false;
        Dialog dialog = alertDialog;
        if (dialog != null && dialog.isShowing()) {
            dialogLoaded = false;
            alertDialog.dismiss();
        }
    }

    private static class MyBitmap {
        private int align;
        private int bold;
        private String content;
        private boolean created;
        private int entryId;
        private String htmlContent;
        private int htmlEditable;
        private int underline;

        private MyBitmap(int n, int n2, int n3, int n4, String string, String string2, int n5) {
            this.entryId = n;
            this.bold = n2;
            this.underline = n3;
            this.align = n4;
            this.content = string;
            this.htmlContent = string2;
            this.htmlEditable = n5;
            this.created = false;
        }

        private MyBitmap(int n, boolean bl) {
            this.entryId = n;
            this.created = bl;
        }

        static /* synthetic */ String access$300(MyBitmap myBitmap) {
            return myBitmap.content;
        }

        static /* synthetic */ int access$400(MyBitmap myBitmap) {
            return myBitmap.bold;
        }

        static /* synthetic */ int access$500(MyBitmap myBitmap) {
            return myBitmap.underline;
        }

        static /* synthetic */ int access$600(MyBitmap myBitmap) {
            return myBitmap.align;
        }

        static /* synthetic */ int access$700(MyBitmap myBitmap) {
            return myBitmap.htmlEditable;
        }

        static /* synthetic */ String access$800(MyBitmap myBitmap) {
            return myBitmap.htmlContent;
        }
    }

}

