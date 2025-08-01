/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.content.res.Resources
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.graphics.Bitmap$Config
 *  android.graphics.Canvas
 *  android.graphics.Matrix
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.os.Handler
 *  android.util.Base64
 *  android.util.DisplayMetrics
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.Window
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.LinearLayout
 *  android.widget.SeekBar
 *  android.widget.SeekBar$OnSeekBarChangeListener
 *  android.widget.TextView
 *  java.io.ByteArrayOutputStream
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.ArrayList
 *  java.util.Random
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Random;
import mate.bluetoothprint.background.UploadToServer;
import mate.bluetoothprint.helpers.MyHelper;
import org.json.JSONException;
import org.json.JSONObject;

public class Preview
extends Activity {
    private static SharedPreferences pref;
    private boolean activityRunning = false;
    boolean addBarcodeNumber = true;
    ArrayList<BitmapProperties> bitmapProperties = new ArrayList();
    int currentProgress = 34;
    float dWidthFontSize = 28.0f;
    float defFontSize = 34.0f;
    boolean enableShortCodes = false;
    ArrayList<FontSizesReplacement> fontSizesReplacements = new ArrayList();
    String fsizeDoubleWidth = "ndN34SK26Gsh";
    String fsizeNormal = "nd54GsM27h";
    String fsizePre = "ndN84Bwd326Gh";
    String fsizeSmall = "ndf37Gsd84w";
    Handler handler;
    String htmlPreviewContent = "";
    long listId = -1L;
    int lloutWidth = 200;
    SQLiteDatabase myDatabase = null;
    String mynoshortcode = "myno";
    float normalFontSize = 34.0f;
    float preFontSize = 15.5f;
    boolean previewCapture = false;
    int printWidth = 48;
    Dialog progressBarDialog;
    String separator = "ht3BDh";
    float smallFontSize = 10.5f;
    String widthCode = "whd63csg3msw";
    String widthCodeRightAlign = "whd63csg3ney";
    WebView wv;

    private Bitmap getFilteredBitmap(Bitmap bitmap, int n, int n2) {
        if (bitmap != null) {
            if (n == 3) {
                Bitmap bitmap2 = MyHelper.createInvertedBitmap(MyHelper.toGrayscale(bitmap));
                return MyHelper.ColorDodgeBlend(bitmap2, bitmap2);
            }
            if (n == 2) {
                int n3 = 10;
                if (n2 >= n3) {
                    n3 = n2;
                }
                if (n3 > 450) {
                    n3 = 450;
                }
                return MyHelper.createContrast(bitmap, n3);
            }
            bitmap = MyHelper.toGrayscale(bitmap);
        }
        return bitmap;
    }

    /*
     * Exception decompiling
     */
    private Bitmap getMyBitmap(String var1, String var2, int var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41 : ALOAD : trying to set 1 previously set to 0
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

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private String getRandmonShortCodes(String string2, String string3, String string4) {
        int n4;
        String string5;
        int n3;
        int n2;
        int n;
        block13 : {
            block12 : {
                int n5;
                void var9_17;
                block15 : {
                    void var27_14;
                    block14 : {
                        SharedPreferences sharedPreferences = pref;
                        string5 = "";
                        String string6 = sharedPreferences.getString(string3, string5);
                        n4 = 10;
                        JSONObject jSONObject = new JSONObject(string6);
                        if (jSONObject.has("sclength")) {
                            n4 = jSONObject.getInt("sclength");
                        }
                        n2 = jSONObject.has("sccapital") ? jSONObject.getInt("sccapital") : 1;
                        n3 = jSONObject.has("scsmall") ? jSONObject.getInt("scsmall") : 1;
                        try {
                            if (!jSONObject.has("scnumber")) break block12;
                            n = jSONObject.getInt("scnumber");
                            break block13;
                        }
                        catch (JSONException jSONException) {
                            break block14;
                        }
                        catch (JSONException jSONException) {
                            n3 = 1;
                        }
                    }
                    void var28_15 = var27_14;
                    n5 = n2;
                    var9_17 = var28_15;
                    break block15;
                    catch (JSONException jSONException) {
                        n5 = 1;
                        n3 = 1;
                    }
                }
                var9_17.printStackTrace();
                n2 = n5;
            }
            n = 1;
        }
        if (n2 == 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append("QWERTYUIOPASDFGHJKLZXCVBNM");
            string5 = stringBuilder.toString();
        }
        if (n3 == 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append("qwertyuiopasdfghjklzxcvbnm");
            string5 = stringBuilder.toString();
        }
        if (n == 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append("0123456789");
            string5 = stringBuilder.toString();
        }
        if (string5.trim().length() == 0) {
            string5 = "QWERTYUIOPASDFGHJKLZXCVBNMqwertyuiopasdfghjklzxcvbnm0123456789";
        }
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder(n4);
        int i = 0;
        while (i < n4) {
            stringBuilder.append(string5.charAt(random.nextInt(string5.length())));
            ++i;
        }
        return string2.replaceAll(string4, stringBuilder.toString());
    }

    private Bitmap getResizedBitmapForPreview(Bitmap bitmap) {
        int n = bitmap.getWidth();
        int n2 = bitmap.getHeight();
        double d2 = this.printWidth;
        Double.isNaN((double)d2);
        double d3 = d2 / 2.25;
        double d4 = this.normalFontSize;
        Double.isNaN((double)d4);
        int n3 = (int)(d3 * d4);
        return this.getResizedBitmap(bitmap, n3, n2 * n3 / n);
    }

    private void setPreviewContent() {
        String string2 = this.htmlPreviewContent;
        double d2 = this.printWidth;
        Double.isNaN((double)d2);
        double d3 = d2 / 2.2;
        double d4 = this.normalFontSize;
        Double.isNaN((double)d4);
        int n = (int)(d3 * d4);
        String string3 = this.fsizeNormal;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.normalFontSize);
        stringBuilder.append("");
        String string4 = string2.replaceAll(string3, stringBuilder.toString());
        String string5 = this.fsizeSmall;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.smallFontSize);
        stringBuilder2.append("");
        String string6 = string4.replaceAll(string5, stringBuilder2.toString());
        String string7 = this.fsizeDoubleWidth;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.dWidthFontSize);
        stringBuilder3.append("");
        String string8 = string6.replaceAll(string7, stringBuilder3.toString());
        String string9 = this.fsizePre;
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(this.preFontSize);
        stringBuilder4.append("");
        String string10 = string8.replaceAll(string9, stringBuilder4.toString());
        String string11 = this.widthCode;
        StringBuilder stringBuilder5 = new StringBuilder();
        double d5 = this.printWidth;
        Double.isNaN((double)d5);
        double d6 = d5 / 4.26;
        double d7 = this.normalFontSize;
        Double.isNaN((double)d7);
        stringBuilder5.append((int)(d6 * d7));
        stringBuilder5.append("px");
        String string12 = string10.replaceAll(string11, stringBuilder5.toString());
        String string13 = this.widthCodeRightAlign;
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append(n);
        stringBuilder6.append("px");
        String string14 = string12.replaceAll(string13, stringBuilder6.toString());
        for (int i = 0; i < this.fontSizesReplacements.size(); ++i) {
            float f2 = (float)((FontSizesReplacement)this.fontSizesReplacements.get((int)i)).fontSize * this.normalFontSize / 8.0f;
            String string15 = ((FontSizesReplacement)this.fontSizesReplacements.get((int)i)).key;
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append(f2 + (float)this.currentProgress);
            stringBuilder7.append("");
            string14 = string14.replaceAll(string15, stringBuilder7.toString());
        }
        String string16 = string14;
        for (int i = 0; i < this.bitmapProperties.size(); ++i) {
            String string17;
            String string18 = ((BitmapProperties)this.bitmapProperties.get((int)i)).code;
            Bitmap bitmap = this.getMyBitmap(((BitmapProperties)this.bitmapProperties.get((int)i)).filePath, ((BitmapProperties)this.bitmapProperties.get((int)i)).content, ((BitmapProperties)this.bitmapProperties.get((int)i)).align);
            if (bitmap == null) {
                string17 = string16.replace((CharSequence)string18, (CharSequence)"");
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, (OutputStream)byteArrayOutputStream);
                String string19 = Base64.encodeToString((byte[])byteArrayOutputStream.toByteArray(), (int)0);
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("data:image/png;base64,");
                stringBuilder8.append(string19);
                String string20 = stringBuilder8.toString();
                bitmap.recycle();
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append("<img src='");
                stringBuilder9.append(string20);
                stringBuilder9.append("' />");
                string17 = string16.replace((CharSequence)string18, (CharSequence)stringBuilder9.toString());
            }
            string16 = string17;
        }
        this.wv.loadDataWithBaseURL(null, string16, "text/html", "utf-8", null);
        if (this.previewCapture) {
            this.wv.setWebViewClient(new WebViewClient(){

                public void onPageFinished(WebView webView, String string2) {
                    new Handler().postDelayed(new Runnable(){

                        public void run() {
                            Preview.this.runOnUiThread(new Runnable(){

                                public void run() {
                                    Preview.this.makeBitmap(Preview.this.wv);
                                }
                            });
                        }

                    }, (long)500);
                }

            });
        }
    }

    /*
     * Exception decompiling
     */
    private void updateList() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // java.lang.UnsupportedOperationException
        // org.benf.cfr.reader.b.a.a.f.c(Op01WithProcessedDataAndByteJumps.java:77)
        // org.benf.cfr.reader.entities.e.f.a(ExceptionGroup.java:90)
        // org.benf.cfr.reader.entities.e.f.a(ExceptionGroup.java:67)
        // org.benf.cfr.reader.entities.e.b.a(ExceptionAggregator.java:360)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:273)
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

    protected void dismissProgressDialog() {
        Dialog dialog = this.progressBarDialog;
        if (dialog != null && this.activityRunning && dialog.isShowing()) {
            this.progressBarDialog.dismiss();
        }
    }

    public Bitmap getResizedBitmap(Bitmap bitmap, int n, int n2) {
        int n3 = bitmap.getWidth();
        int n4 = bitmap.getHeight();
        float f2 = (float)n / (float)n3;
        float f3 = (float)n2 / (float)n4;
        Matrix matrix = new Matrix();
        matrix.postScale(f2, f3);
        Bitmap bitmap2 = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n3, (int)n4, (Matrix)matrix, (boolean)false);
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmap2;
    }

    public void makeBitmap(WebView webView) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MyHelper.getRandomString(8));
        stringBuilder.append(".jpg");
        String string2 = stringBuilder.toString();
        final File file = new File(this.getExternalFilesDir("Temp"), string2);
        float f2 = this.getApplicationContext().getResources().getDisplayMetrics().density;
        int n = webView.getWidth();
        int n2 = (int)(f2 * (float)this.wv.getContentHeight());
        if (n > 0 && n2 > 0) {
            Handler handler;
            Bitmap bitmap = Bitmap.createBitmap((int)n, (int)n2, (Bitmap.Config)Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(-1);
            webView.draw(canvas);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, (OutputStream)fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                if (file.exists()) {
                    new Thread(new Runnable(){

                        public void run() {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file);
                                if (!new UploadToServer("https://www.matetech.in/myfiles/bprint/capture.php", file.getAbsolutePath()).doStart(fileInputStream).equals((Object)"error")) {
                                    String string2;
                                    int n = pref.getInt("capturedpreview", 0);
                                    String string3 = pref.getString("capturedpreviewid", "");
                                    SharedPreferences.Editor editor = pref.edit();
                                    editor.putInt("capturedpreview", n + 1);
                                    if (string3.trim().length() == 0) {
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append(Preview.this.listId);
                                        stringBuilder.append("");
                                        string2 = stringBuilder.toString();
                                    } else {
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append(string3);
                                        stringBuilder.append("s");
                                        stringBuilder.append(Preview.this.listId);
                                        string2 = stringBuilder.toString();
                                    }
                                    editor.putString("capturedpreviewid", string2);
                                    editor.apply();
                                    return;
                                }
                            }
                            catch (FileNotFoundException fileNotFoundException) {
                                fileNotFoundException.printStackTrace();
                            }
                        }
                    }).start();
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            if ((handler = this.handler) != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.finish();
        }
    }

    public void onBackPressed() {
        pref.edit().putFloat("nfontsize", this.normalFontSize).apply();
        this.finish();
    }

    /*
     * Exception decompiling
     */
    protected void onCreate(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl235 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void onPause() {
        super.onPause();
        this.activityRunning = false;
    }

    public void onResume() {
        super.onResume();
        this.activityRunning = true;
    }

    protected void showProgressDialog() {
        Dialog dialog = this.progressBarDialog;
        if (dialog == null) {
            Dialog dialog2 = new Dialog((Context)this);
            dialog2.getWindow().requestFeature(1);
            dialog2.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
            dialog2.setContentView(2131558525);
            dialog2.setCancelable(false);
            this.progressBarDialog = dialog2;
            this.progressBarDialog.show();
            return;
        }
        dialog.show();
    }

    private class BitmapProperties {
        int align;
        String code;
        String content;
        String filePath;

        private BitmapProperties(String string2, String string3, String string4, int n) {
            this.code = string2;
            this.filePath = string3;
            this.content = string4;
            this.align = n;
        }
    }

    private class FontSizesReplacement {
        int fontSize;
        String key;

        private FontSizesReplacement(String string2, int n) {
            this.key = string2;
            this.fontSize = n;
        }
    }

}

