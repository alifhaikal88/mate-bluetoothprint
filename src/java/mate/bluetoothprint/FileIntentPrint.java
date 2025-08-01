/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.database.Cursor
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.graphics.BitmapFactory
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.ParcelFileDescriptor
 *  android.os.Parcelable
 *  android.preference.PreferenceManager
 *  android.util.DisplayMetrics
 *  android.webkit.MimeTypeMap
 *  android.widget.Toast
 *  androidx.core.app.ActivityCompat
 *  java.io.BufferedInputStream
 *  java.io.BufferedOutputStream
 *  java.io.File
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Locale
 *  mate.bluetoothprint.imageprocessing.ImageSelectActivity
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.preference.PreferenceManager;
import android.util.DisplayMetrics;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Locale;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.imageprocessing.ImageSelectActivity;

public class FileIntentPrint
extends Activity {
    private static SharedPreferences pref;
    int reqSetPermission = 0;

    private void checkPermissionsSet() {
        if (!this.hasRuntimePermission(this.getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
            this.requestRuntimePermission(this, "android.permission.READ_EXTERNAL_STORAGE", this.reqSetPermission);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 && !this.hasRuntimePermission((Context)this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            ActivityCompat.requestPermissions((Activity)this, (String[])new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, (int)this.reqSetPermission);
            return;
        }
        this.processIntent();
    }

    private Bitmap getBitmapFromUri(Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = this.getContentResolver().openFileDescriptor(uri, "r");
        Bitmap bitmap = BitmapFactory.decodeFileDescriptor((FileDescriptor)parcelFileDescriptor.getFileDescriptor());
        parcelFileDescriptor.close();
        return bitmap;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static String getDataColumn(Context context, Uri uri, String string2, String[] arrstring) {
        void var5_10;
        Cursor cursor;
        block8 : {
            block7 : {
                String[] arrstring2 = new String[]{"_data"};
                cursor = context.getContentResolver().query(uri, arrstring2, string2, arrstring, null);
                if (cursor == null) break block7;
                try {
                    boolean bl = cursor.moveToFirst();
                    if (bl) {
                        String string3;
                        try {
                            string3 = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                            if (cursor == null) return string3;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            if (cursor == null) return null;
                            cursor.close();
                            return null;
                        }
                        cursor.close();
                        return string3;
                    }
                }
                catch (Throwable throwable) {
                    break block8;
                }
            }
            if (cursor == null) return null;
            cursor.close();
            return null;
            catch (Throwable throwable) {
                cursor = null;
            }
        }
        if (cursor == null) throw var5_10;
        cursor.close();
        throw var5_10;
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    public static String getFilePath(Context context, Uri uri) {
        void var5_10;
        Cursor cursor;
        block11 : {
            block12 : {
                block13 : {
                    block10 : {
                        block8 : {
                            String string2;
                            block9 : {
                                String[] arrstring = new String[]{"_display_name"};
                                cursor = context.getContentResolver().query(uri, arrstring, null, null, null);
                                if (cursor == null) break block8;
                                try {
                                    if (!cursor.moveToFirst()) break block8;
                                    string2 = cursor.getString(cursor.getColumnIndexOrThrow("_display_name"));
                                    if (cursor == null) break block9;
                                }
                                catch (Exception exception) {
                                    break block10;
                                }
                                cursor.close();
                            }
                            return string2;
                        }
                        if (cursor == null) break block12;
                        break block13;
                        catch (Throwable throwable) {
                            cursor = null;
                            break block11;
                        }
                        catch (Exception exception) {
                            cursor = null;
                        }
                    }
                    try {
                        void var3_7;
                        var3_7.printStackTrace();
                        if (cursor == null) break block12;
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                cursor.close();
            }
            return null;
        }
        if (cursor != null) {
            cursor.close();
        }
        throw var5_10;
    }

    public static String getMimeType(Context context, Uri uri) {
        if (MyHelper.getValue(uri.getScheme()).equals((Object)"content")) {
            return MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        }
        return MimeTypeMap.getFileExtensionFromUrl((String)Uri.fromFile((File)new File(uri.getPath())).toString());
    }

    /*
     * Exception decompiling
     */
    public static String getPath(Context var0, Uri var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl147.1 : IINC : trying to set 1 previously set to 0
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

    private boolean hasRuntimePermission(Context context, String string2) {
        int n = Build.VERSION.SDK_INT;
        boolean bl = true;
        if (n >= 23) {
            if (this.checkSelfPermission(string2) == 0) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals((Object)uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals((Object)uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals((Object)uri.getAuthority());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void processIntent() {
        Uri uri;
        Intent intent = this.getIntent();
        if ("android.intent.action.SEND".equals((Object)intent.getAction()) && (uri = (Uri)intent.getParcelableExtra("android.intent.extra.STREAM")) != null) {
            Object[] arrobject = new String[]{"png", "jpg", "jpeg", "JPEG", "bmp", "PNG", "JPG", "BMP"};
            Object[] arrobject2 = new String[]{"pdf", "PDF"};
            String string2 = MyHelper.getValue(FileIntentPrint.getMimeType((Context)this, uri));
            if (Arrays.asList((Object[])arrobject).contains((Object)string2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(MyHelper.getRandomString(8));
                stringBuilder.append(".jpg");
                String string3 = stringBuilder.toString();
                File file = new File(this.getExternalFilesDir("Temp"), string3);
                try {
                    Bitmap bitmap = MyHelper.getBitmapFromUri((Context)this, uri);
                    if (bitmap == null) {
                        bitmap = this.getBitmapFromUri(uri);
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, (OutputStream)fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    bitmap.recycle();
                    if (file.exists()) {
                        Intent intent2 = new Intent((Context)this, ImageSelectActivity.class);
                        intent2.putExtra("selected_file_path", file.getAbsolutePath());
                        intent2.putExtra("img_select_category", 2);
                        this.startActivity(intent2);
                    }
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
                this.finish();
                return;
            }
            if (Arrays.asList((Object[])arrobject2).contains((Object)string2)) {
                if (!MyHelper.isDFMInstalled((Context)this, "dfm_pdf")) {
                    MyHelper.requestInstallDFM((Context)this, "dfm_pdf");
                    MyHelper.showDialog((Context)this, "", "App is downloading required program.<br /><br />Please try later");
                    new Handler().postDelayed(new Runnable(){

                        public void run() {
                            FileIntentPrint.this.finish();
                        }
                    }, 5000L);
                    return;
                }
                try {
                    InputStream inputStream = this.getContentResolver().openInputStream(uri);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(MyHelper.getRandomString(8));
                    stringBuilder.append(".pdf");
                    String string4 = stringBuilder.toString();
                    File file = new File(this.getExternalFilesDir("Temp"), string4);
                    MyHelper.copyInputStreamToFile(inputStream, file);
                    if (file.exists()) {
                        Intent intent3 = new Intent((Context)this, Class.forName((String)"bprint.dfm_pdf.PDFViewerActivity"));
                        intent3.putExtra("selected_file_path", file.getAbsolutePath());
                        intent3.putExtra("pdf_viewer_category", 1);
                        this.startActivity(intent3);
                    }
                }
                catch (FileNotFoundException fileNotFoundException) {
                    fileNotFoundException.printStackTrace();
                }
                catch (ClassNotFoundException classNotFoundException) {
                    classNotFoundException.printStackTrace();
                }
                this.finish();
                return;
            }
            this.finish();
        }
    }

    private void requestRuntimePermission(Activity activity, String string2, int n) {
        this.requestPermissions(new String[]{string2}, n);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void savefile(Uri var0, File var1_1) {
        block19 : {
            block17 : {
                block20 : {
                    block18 : {
                        var2_2 = var0.getPath();
                        var3_3 = null;
                        var4_4 = new BufferedInputStream((InputStream)new FileInputStream(var2_2));
                        var5_5 = new BufferedOutputStream((OutputStream)new FileOutputStream(var1_1, false));
                        var11_6 = new byte[1024];
                        var4_4.read(var11_6);
                        do {
                            var5_5.write(var11_6);
                        } while ((var13_7 = var4_4.read(var11_6)) != -1);
                        try {
                            var4_4.close();
                            var5_5.close();
                            return;
                        }
                        catch (IOException var10_18) {}
                        catch (Throwable var7_8) {
                            break block17;
                        }
                        catch (IOException var6_13) {
                            break block18;
                        }
                        catch (Throwable var7_9) {
                            var8_17 = null;
                            break block19;
                        }
                        catch (IOException var6_14) {
                            var5_5 = null;
                        }
                    }
                    var3_3 = var4_4;
                    break block20;
                    catch (Throwable var7_10) {
                        var8_17 = null;
                        var4_4 = null;
                        break block19;
                    }
                    catch (IOException var6_16) {
                        var5_5 = null;
                    }
                }
                var6_15.printStackTrace();
                if (var3_3 == null) ** GOTO lbl42
                var3_3.close();
lbl42: // 2 sources:
                if (var5_5 == null) return;
                var5_5.close();
                return;
                catch (Throwable var7_11) {
                    var4_4 = var3_3;
                }
            }
            var8_17 = var5_5;
        }
        if (var4_4 == null) ** GOTO lbl53
        try {
            var4_4.close();
lbl53: // 2 sources:
            if (var8_17 == null) throw var7_12;
            var8_17.close();
            throw var7_12;
        }
        catch (IOException var9_19) {}
        var10_18.printStackTrace();
        return;
        var9_19.printStackTrace();
        throw var7_12;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.requestWindowFeature(1);
        pref = PreferenceManager.getDefaultSharedPreferences((Context)this);
        Locale locale = new Locale(pref.getString("languagecode", "en"));
        Locale.setDefault((Locale)locale);
        Configuration configuration = new Configuration();
        configuration.locale = locale;
        this.getBaseContext().getResources().updateConfiguration(configuration, this.getBaseContext().getResources().getDisplayMetrics());
        this.setContentView(2131558525);
        this.setFinishOnTouchOutside(false);
        this.checkPermissionsSet();
    }

    public void onRequestPermissionsResult(int n, String[] arrstring, int[] arrn) {
        if (n == this.reqSetPermission) {
            if (arrn[0] == 0) {
                this.processIntent();
                return;
            }
            Toast.makeText((Context)this.getApplicationContext(), (CharSequence)this.getString(2131820983), (int)0).show();
        }
    }

}

