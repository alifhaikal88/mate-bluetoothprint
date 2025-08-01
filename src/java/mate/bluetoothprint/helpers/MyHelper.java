/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.ActivityNotFoundException
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.content.res.Resources
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.Matrix
 *  android.graphics.Paint
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.media.ExifInterface
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Environment
 *  android.os.Handler
 *  android.preference.PreferenceManager
 *  android.provider.Settings
 *  android.provider.Settings$Secure
 *  android.telephony.TelephonyManager
 *  android.text.Editable
 *  android.text.Html
 *  android.text.InputFilter
 *  android.text.InputFilter$LengthFilter
 *  android.util.Base64
 *  android.util.DisplayMetrics
 *  android.util.Log
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.webkit.MimeTypeMap
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.Button
 *  android.widget.EditText
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.RatingBar
 *  android.widget.RatingBar$OnRatingBarChangeListener
 *  android.widget.TextView
 *  android.widget.Toast
 *  androidx.appcompat.content.res.AppCompatResources
 *  androidx.appcompat.widget.AppCompatButton
 *  androidx.appcompat.widget.AppCompatImageView
 *  com.google.android.gms.tasks.OnFailureListener
 *  com.google.android.gms.tasks.OnSuccessListener
 *  com.google.android.gms.tasks.Task
 *  com.google.android.play.core.splitinstall.SplitInstallManager
 *  com.google.android.play.core.splitinstall.SplitInstallManagerFactory
 *  com.google.android.play.core.splitinstall.SplitInstallRequest
 *  com.google.android.play.core.splitinstall.SplitInstallRequest$Builder
 *  com.google.android.play.core.tasks.Task
 *  com.google.api.client.auth.oauth2.Credential
 *  com.google.firebase.analytics.FirebaseAnalytics
 *  com.google.mlkit.vision.text.Text
 *  com.google.mlkit.vision.text.Text$TextBlock
 *  com.google.mlkit.vision.text.TextRecognition
 *  com.safedk.android.utils.Logger
 *  java.io.BufferedReader
 *  java.io.ByteArrayOutputStream
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.nio.Buffer
 *  java.nio.IntBuffer
 *  java.text.ParseException
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Calendar
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Date
 *  java.util.GregorianCalendar
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Random
 *  java.util.Set
 *  java.util.UUID
 *  javax.xml.parsers.DocumentBuilder
 *  javax.xml.parsers.DocumentBuilderFactory
 *  javax.xml.parsers.ParserConfigurationException
 *  mate.bluetoothprint.adapters.MenuItemsAdapter
 *  mate.bluetoothprint.background.PlainPrint
 *  mate.bluetoothprint.helpers.MyHelper$
 *  mate.bluetoothprint.helpers.MyHelper$$ExternalSyntheticLambda0
 *  mate.bluetoothprint.helpers.MyHelper$$ExternalSyntheticLambda1
 *  mate.bluetoothprint.interfaces.AlertMagnatic
 *  mate.bluetoothprint.interfaces.TextBoxInputs
 *  mate.bluetoothprint.interfaces.TextOCRProcessed
 *  org.json.JSONException
 *  org.json.JSONObject
 *  org.w3c.dom.Document
 *  org.w3c.dom.Element
 *  org.w3c.dom.Node
 *  org.xml.sax.SAXException
 */
package mate.bluetoothprint.helpers;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.http.AbstractInputStreamContent;
import com.google.api.client.http.FileContent;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions;
import com.google.mlkit.vision.text.devanagari.DevanagariTextRecognizerOptions;
import com.google.mlkit.vision.text.japanese.JapaneseTextRecognizerOptions;
import com.google.mlkit.vision.text.korean.KoreanTextRecognizerOptions;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import com.safedk.android.utils.Logger;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import mate.bluetoothprint.adapters.MenuItemsAdapter;
import mate.bluetoothprint.background.PlainPrint;
import mate.bluetoothprint.constants.CodePages;
import mate.bluetoothprint.helpers.Application;
import mate.bluetoothprint.helpers.MyHelper$;
import mate.bluetoothprint.interfaces.AlertMagnatic;
import mate.bluetoothprint.interfaces.TextBoxInputs;
import mate.bluetoothprint.interfaces.TextOCRProcessed;
import mate.bluetoothprint.model.Effects;
import mate.bluetoothprint.model.LanguageFields;
import mate.bluetoothprint.model.TabularItems;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

public class MyHelper {
    private static String dayAlias = "";
    static SQLiteDatabase myDatabase;
    private static SharedPreferences pref;

    public static Bitmap ColorDodgeBlend(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmap3 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Bitmap bitmap4 = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
        IntBuffer intBuffer = IntBuffer.allocate((int)(bitmap3.getWidth() * bitmap3.getHeight()));
        bitmap3.copyPixelsToBuffer((Buffer)intBuffer);
        intBuffer.rewind();
        IntBuffer intBuffer2 = IntBuffer.allocate((int)(bitmap4.getWidth() * bitmap4.getHeight()));
        bitmap4.copyPixelsToBuffer((Buffer)intBuffer2);
        intBuffer2.rewind();
        IntBuffer intBuffer3 = IntBuffer.allocate((int)(bitmap3.getWidth() * bitmap3.getHeight()));
        intBuffer3.rewind();
        while (intBuffer3.position() < intBuffer3.limit()) {
            int n = intBuffer2.get();
            int n2 = intBuffer.get();
            int n3 = Color.red((int)n);
            int n4 = Color.green((int)n);
            int n5 = Color.blue((int)n);
            int n6 = Color.red((int)n2);
            int n7 = Color.green((int)n2);
            int n8 = Color.blue((int)n2);
            intBuffer3.put(Color.argb((int)255, (int)MyHelper.colordodge(n3, n6), (int)MyHelper.colordodge(n4, n7), (int)MyHelper.colordodge(n5, n8)));
        }
        intBuffer3.rewind();
        bitmap3.copyPixelsFromBuffer((Buffer)intBuffer3);
        bitmap4.recycle();
        return bitmap3;
    }

    private static int calculateInSampleSize(BitmapFactory.Options options, int n, int n2) {
        int n3;
        int n4 = options.outHeight;
        int n5 = options.outWidth;
        if (n4 <= n2 && n5 <= n) {
            return 1;
        }
        int n6 = Math.round((float)((float)n4 / (float)n2));
        if (n6 >= (n3 = Math.round((float)((float)n5 / (float)n)))) {
            n6 = n3;
        }
        float f = n5 * n4;
        float f2 = 2 * (n * n2);
        while (f / (float)(n6 * n6) > f2) {
            ++n6;
        }
        return n6;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void checkForAdBlocker(Context context) {
        try {
            String string;
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader((InputStream)new FileInputStream("/etc/hosts")));
            while ((string = bufferedReader.readLine()) != null) {
                if (!string.contains((CharSequence)"admob")) continue;
                Application.setAdBlockerFound(true);
                break;
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)"com.adguard.android.contentblocker");
        arrayList.add((Object)"com.spaceship.netprotect");
        arrayList.add((Object)"com.rucksack.adblock");
        arrayList.add((Object)"org.blokada.alarm.dnschanger");
        arrayList.add((Object)"com.myskipper.allineone.adblocker");
        arrayList.add((Object)"com.rocketshipapps.adblockfast");
        arrayList.add((Object)"com.myprog.arpguard");
        arrayList.add((Object)"org.adblockplus.adblockplussbrowser");
        arrayList.add((Object)"com.klmobile.maxvpn");
        arrayList.add((Object)"co.blocksite");
        arrayList.add((Object)"org.blokada.alarm.dnschanger");
        arrayList.add((Object)"dev.tuantv.android.dnschanger");
        arrayList.add((Object)"app.greyshirts.firewall");
        arrayList.add((Object)"app.greyshirts.firewall.beta");
        arrayList.add((Object)"eu.faircode.netguard");
        arrayList.add((Object)"com.noroot.android.firewall");
        arrayList.add((Object)"com.netspark.firewall");
        arrayList.add((Object)"com.incipientinfo.internetguard");
        arrayList.add((Object)"eu.sheikhsoft.internetguard");
        arrayList.add((Object)"com.opiumfive.protectnet");
        arrayList.add((Object)"eu.stargw.fok");
        arrayList.add((Object)"com.protoolapps.firewall");
        arrayList.add((Object)"co.netpatch.firewall");
        int n = 0;
        while (n < arrayList.size()) {
            if (MyHelper.isPackageInstalled((String)arrayList.get(n), packageManager)) {
                Application.setAdBlockerFound(true);
            }
            ++n;
        }
        return;
    }

    public static String clean(String string) {
        String string2 = MyHelper.getValue(string);
        if (string2.contains((CharSequence)"'")) {
            string2 = string2.replaceAll("'", "''");
        }
        return string2;
    }

    public static String clearQty(double d) {
        String[] arrstring;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(d);
        stringBuilder.append("");
        String string = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(d);
        stringBuilder2.append("");
        String string2 = stringBuilder2.toString();
        if (string.contains((CharSequence)".") && Float.parseFloat((String)(arrstring = string.split("\\."))[1]) == 0.0f) {
            string2 = arrstring[0];
        }
        return string2;
    }

    public static String clearQty(float f) {
        String[] arrstring;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(f);
        stringBuilder.append("");
        String string = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(f);
        stringBuilder2.append("");
        String string2 = stringBuilder2.toString();
        if (string.contains((CharSequence)".") && Float.parseFloat((String)(arrstring = string.split("\\."))[1]) == 0.0f) {
            string2 = arrstring[0];
        }
        return string2;
    }

    private static int colordodge(int n, int n2) {
        float f = n2;
        float f2 = n;
        if (f != 255.0f) {
            f = Math.min((float)255.0f, (float)((float)((long)f2 << 8) / (255.0f - f)));
        }
        return (int)f;
    }

    public static void contact(Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n\n\nMy Device Info:");
        stringBuilder.append("\n OS Version: ");
        stringBuilder.append(System.getProperty((String)"os.version"));
        stringBuilder.append("(");
        stringBuilder.append(Build.VERSION.INCREMENTAL);
        stringBuilder.append(")");
        String string = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string);
        stringBuilder2.append("\n OS API Level: ");
        stringBuilder2.append(Build.VERSION.SDK_INT);
        String string2 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(string2);
        stringBuilder3.append("\n Device: ");
        stringBuilder3.append(Build.DEVICE);
        String string3 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(string3);
        stringBuilder4.append("\n Model (and Product): ");
        stringBuilder4.append(Build.MODEL);
        stringBuilder4.append(" (");
        stringBuilder4.append(Build.PRODUCT);
        stringBuilder4.append(")");
        String string4 = stringBuilder4.toString();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("message/rfc822");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"tussharmate@gmail.com"});
        intent.putExtra("android.intent.extra.SUBJECT", "Bluetooth Print App");
        intent.putExtra("android.intent.extra.TEXT", string4);
        try {
            MyHelper.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, Intent.createChooser((Intent)intent, (CharSequence)"Send mail..."));
            return;
        }
        catch (ActivityNotFoundException activityNotFoundException) {
            Toast.makeText((Context)activity, (CharSequence)"There are no email clients installed.", (int)0).show();
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void copy(java.io.File var0, java.io.File var1_1) throws IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean copyFile(java.io.File file, java.io.File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            int n;
            byte[] arrby = new byte[1024];
            while ((n = fileInputStream.read(arrby)) > 0) {
                fileOutputStream.write(arrby, 0, n);
            }
        }
        catch (Throwable throwable) {
            fileOutputStream.close();
            throw throwable;
        }
        try {
            fileOutputStream.close();
            return true;
        }
        finally {
            fileInputStream.close();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static boolean copyInputStreamToFile(InputStream var0, java.io.File var1_1) {
        block13 : {
            var2_2 = false;
            var3_3 = null;
            var4_4 = new FileOutputStream(var1_1);
            var9_5 = new byte[1024];
            while ((var10_6 = var0.read(var9_5)) > 0) {
                var4_4.write(var9_5, 0, var10_6);
            }
            var2_2 = true;
            try {
                var4_4.close();
                var0.close();
                return var2_2;
            }
            catch (IOException var6_7) {
                var6_7.printStackTrace();
                return var2_2;
            }
            catch (Throwable var7_8) {
                var3_3 = var4_4;
                break block13;
            }
            catch (Exception var5_11) {
                var3_3 = var4_4;
                ** GOTO lbl-1000
            }
            catch (Throwable var7_9) {
                break block13;
            }
            catch (Exception var5_12) {
                // empty catch block
            }
lbl-1000: // 2 sources:
            {
                var5_13.printStackTrace();
                if (var3_3 == null) ** GOTO lbl31
            }
            {
                var3_3.close();
lbl31: // 2 sources:
                var0.close();
                return false;
            }
        }
        if (var3_3 == null) ** GOTO lbl37
        try {
            var3_3.close();
lbl37: // 2 sources:
            var0.close();
            throw var7_10;
        }
        catch (IOException var8_14) {
            var8_14.printStackTrace();
            throw var7_10;
        }
    }

    public static Bitmap createContrast(Bitmap bitmap, double d) {
        Bitmap bitmap2 = bitmap;
        if (bitmap2 != null && !bitmap.isRecycled()) {
            int n = bitmap.getWidth();
            int n2 = bitmap.getHeight();
            Bitmap bitmap3 = Bitmap.createBitmap((int)n, (int)n2, (Bitmap.Config)bitmap.getConfig());
            double d2 = Math.pow((double)((d + 100.0) / 100.0), (double)2.0);
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n2; ++j) {
                    int n3 = bitmap2.getPixel(i, j);
                    int n4 = Color.alpha((int)n3);
                    double d3 = Color.red((int)n3);
                    Double.isNaN((double)d3);
                    int n5 = (int)(255.0 * (0.5 + d2 * (d3 / 255.0 - 0.5)));
                    int n6 = 255;
                    if (n5 < 0) {
                        n5 = 0;
                    } else if (n5 > n6) {
                        n5 = 255;
                    }
                    int n7 = Color.red((int)n3);
                    int n8 = n;
                    double d4 = n7;
                    Double.isNaN((double)d4);
                    int n9 = (int)(255.0 * (0.5 + d2 * (d4 / 255.0 - 0.5)));
                    if (n9 < 0) {
                        n9 = 0;
                    } else if (n9 > n6) {
                        n9 = 255;
                    }
                    int n10 = Color.red((int)n3);
                    int n11 = n2;
                    double d5 = n10;
                    Double.isNaN((double)d5);
                    int n12 = (int)(255.0 * (0.5 + d2 * (d5 / 255.0 - 0.5)));
                    if (n12 < 0) {
                        n6 = 0;
                    } else if (n12 <= n6) {
                        n6 = n12;
                    }
                    bitmap3.setPixel(i, j, Color.argb((int)n4, (int)n5, (int)n9, (int)n6));
                    bitmap2 = bitmap;
                    n2 = n11;
                    n = n8;
                }
                bitmap2 = bitmap;
            }
            return bitmap3;
        }
        return null;
    }

    public static Bitmap createInvertedBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = Bitmap.createBitmap((int)bitmap.getWidth(), (int)bitmap.getHeight(), (Bitmap.Config)bitmap.getConfig());
        int n = bitmap.getHeight();
        int n2 = bitmap.getWidth();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n2; ++j) {
                int n3 = bitmap.getPixel(j, i);
                bitmap2.setPixel(j, i, Color.argb((int)Color.alpha((int)n3), (int)(255 - Color.red((int)n3)), (int)(255 - Color.green((int)n3)), (int)(255 - Color.blue((int)n3))));
            }
        }
        return bitmap2;
    }

    public static void deleteRecursive(java.io.File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            java.io.File[] arrfile = file.listFiles();
            int n = arrfile.length;
            for (int i = 0; i < n; ++i) {
                MyHelper.deleteRecursive(arrfile[i]);
            }
        }
        file.delete();
    }

    /*
     * Exception decompiling
     */
    public static void gDriveSync(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl74 : ALOAD : trying to set 1 previously set to 0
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getBase64(String string) {
        Bitmap bitmap;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmap2 = BitmapFactory.decodeFile((String)string, (BitmapFactory.Options)options);
        int n = options.outHeight;
        int n2 = options.outWidth;
        float f = n2 / n;
        float f2 = n;
        if (f2 > 816.0f || (float)n2 > 612.0f) {
            if (f < 0.75f) {
                n2 = (int)(816.0f / f2 * (float)n2);
                n = (int)816.0f;
            } else {
                n = f > 0.75f ? (int)(f2 * (612.0f / (float)n2)) : (int)816.0f;
                n2 = (int)612.0f;
            }
        }
        options.inSampleSize = MyHelper.calculateInSampleSize(options, n2, n);
        options.inJustDecodeBounds = false;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inTempStorage = new byte[16384];
        try {
            bitmap2 = BitmapFactory.decodeFile((String)string, (BitmapFactory.Options)options);
        }
        catch (OutOfMemoryError outOfMemoryError) {
            outOfMemoryError.printStackTrace();
        }
        try {
            bitmap = Bitmap.createBitmap((int)n2, (int)n, (Bitmap.Config)Bitmap.Config.ARGB_8888);
        }
        catch (OutOfMemoryError outOfMemoryError) {
            outOfMemoryError.printStackTrace();
            bitmap = null;
        }
        float f3 = n2;
        float f4 = f3 / (float)options.outWidth;
        float f5 = n;
        float f6 = f5 / (float)options.outHeight;
        float f7 = f3 / 2.0f;
        float f8 = f5 / 2.0f;
        Matrix matrix = new Matrix();
        matrix.setScale(f4, f6, f7, f8);
        Canvas canvas = new Canvas(bitmap);
        canvas.setMatrix(matrix);
        canvas.drawBitmap(bitmap2, f7 - (float)(bitmap2.getWidth() / 2), f8 - (float)(bitmap2.getHeight() / 2), new Paint(2));
        try {
            int n3 = new ExifInterface(string).getAttributeInt("Orientation", 0);
            Matrix matrix2 = new Matrix();
            if (n3 == 6) {
                matrix2.postRotate(90.0f);
            } else if (n3 == 3) {
                matrix2.postRotate(180.0f);
            } else if (n3 == 8) {
                matrix2.postRotate(270.0f);
            }
            int n4 = bitmap.getWidth();
            int n5 = bitmap.getHeight();
            bitmap = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n4, (int)n5, (Matrix)matrix2, (boolean)true);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 80, (OutputStream)byteArrayOutputStream);
            return Base64.encodeToString((byte[])byteArrayOutputStream.toByteArray(), (int)0);
        }
        return "";
    }

    public static void getBitmap(Activity activity, String string, int n, int n2, final java.io.File file) {
        if (MyHelper.getPlatformVersion() > 21) {
            WebView.enableSlowWholeDocumentDraw();
        }
        Dialog dialog = new Dialog((Context)activity);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558687);
        dialog.setCancelable(true);
        dialog.show();
        final WebView webView = (WebView)dialog.findViewById(2131362784);
        webView.getSettings().setDefaultFontSize(n2);
        webView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(Math.round((float)(n * 8)), -2));
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.loadDataWithBaseURL(null, string, "text/html", "utf-8", null);
        webView.setWebViewClient(new WebViewClient(){

            public void onPageFinished(final WebView webView2, String string) {
                super.onPageFinished(webView2, string);
                new Handler().postDelayed(new Runnable(){

                    public void run() {
                        Activity.this.runOnUiThread(new Runnable(){

                            public void run() {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Page finished, getting thumbnail ");
                                stringBuilder.append(webView.getWidth());
                                stringBuilder.append(" :: ");
                                stringBuilder.append(webView.getHeight());
                                Log.i((String)"MHIMG", (String)stringBuilder.toString());
                                float f = Activity.this.getResources().getDisplayMetrics().density;
                                int n = webView.getWidth();
                                int n2 = (int)(f * (float)webView2.getContentHeight());
                                if (n != 0 && n2 != 0) {
                                    Bitmap bitmap = Bitmap.createBitmap((int)n, (int)n2, (Bitmap.Config)Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(bitmap);
                                    canvas.drawColor(-1);
                                    webView.draw(canvas);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, (OutputStream)fileOutputStream);
                                        fileOutputStream.flush();
                                        fileOutputStream.close();
                                        return;
                                    }
                                    catch (Exception exception) {
                                        exception.printStackTrace();
                                    }
                                }
                            }
                        });
                    }

                }, 500L);
            }

            public void onReceivedError(WebView webView2, int n, String string, String string2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Recieved error from WebView, description: ");
                stringBuilder.append(string);
                stringBuilder.append(", Failing url: ");
                stringBuilder.append(string2);
                Log.w((String)"MHIMG", (String)stringBuilder.toString());
            }

        });
    }

    public static Bitmap getBitmapFromUri(Context context, Uri uri) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStream = context.getContentResolver().openInputStream(uri);
        BitmapFactory.decodeStream((InputStream)inputStream, null, (BitmapFactory.Options)options);
        inputStream.close();
        options.inSampleSize = MyHelper.calculateInSampleSize(options, 1024, 1024);
        options.inJustDecodeBounds = false;
        return MyHelper.rotateImageIfRequired(context, BitmapFactory.decodeStream((InputStream)context.getContentResolver().openInputStream(uri), null, (BitmapFactory.Options)options), uri);
    }

    public static ArrayList<String> getCharPerLineArray(String string, int n) {
        ArrayList arrayList = new ArrayList();
        if (string == null) {
            return arrayList;
        }
        String string2 = "";
        if (!string.equals((Object)string2) && !string.equals((Object)" ")) {
            boolean bl = string.contains((CharSequence)"\n");
            int n2 = 0;
            if (bl) {
                if (string.substring(-1 + string.length()).equals((Object)"\n")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("h463Dn393Jdf4Uj");
                    string = stringBuilder.toString();
                }
                String[] arrstring = string.split("\n");
                while (n2 < arrstring.length) {
                    arrayList.addAll(MyHelper.getCharPerLineArray(arrstring[n2].replaceAll("h463Dn393Jdf4Uj", string2), n));
                    ++n2;
                }
                return arrayList;
            }
            if (string.length() <= n) {
                arrayList.add((Object)string);
                return arrayList;
            }
            while (string.length() > n) {
                String string3 = string.substring(0, n);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(string3);
                stringBuilder.append("\n");
                string2 = stringBuilder.toString();
                string = string.substring(n);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string);
            arrayList.addAll(MyHelper.getCharPerLineArray(stringBuilder.toString(), n));
            return arrayList;
        }
        arrayList.add((Object)string);
        return arrayList;
    }

    private static String getCharPerLineString(String string, int n) {
        String string2 = "";
        if (string == null) {
            return string2;
        }
        if (!string.equals((Object)string2)) {
            if (string.equals((Object)" ")) {
                return string;
            }
            if (string.length() <= n) {
                return string;
            }
            boolean bl = string.contains((CharSequence)"\n");
            if (bl) {
                String[] arrstring = string.split("\n");
                for (int i = 0; i < arrstring.length; ++i) {
                    if (i == 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string2);
                        stringBuilder.append(MyHelper.getCharPerLineString(arrstring[i], n));
                        string2 = stringBuilder.toString();
                        continue;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append("\n");
                    stringBuilder.append(MyHelper.getCharPerLineString(arrstring[i], n));
                    string2 = stringBuilder.toString();
                }
                return string2;
            }
            while (string.length() > n - 1) {
                String string3 = string.substring(0, n);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(string3);
                stringBuilder.append("\n");
                string2 = stringBuilder.toString();
                string = string.substring(n);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string.substring(0));
            string = stringBuilder.toString();
        }
        return string;
    }

    public static void getConfirmDialog(Context context, String string, String string2, String string3, String string4, boolean bl, final AlertMagnatic alertMagnatic) {
        Dialog dialog = new Dialog(context);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558489);
        dialog.setCancelable(bl);
        TextView textView = (TextView)dialog.findViewById(2131363145);
        TextView textView2 = (TextView)dialog.findViewById(2131363144);
        textView.setText((CharSequence)string);
        textView2.setText((CharSequence)Html.fromHtml((String)string2));
        final Button button = (Button)dialog.findViewById(2131362013);
        button.setText((CharSequence)string4);
        final Button button2 = (Button)dialog.findViewById(2131362012);
        button2.setText((CharSequence)string3);
        button.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
                alertMagnatic.NegativeMethod(null, button.getId());
            }
        });
        button2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
                alertMagnatic.PositiveMethod(null, button2.getId());
            }
        });
        dialog.show();
    }

    public static void getConfirmDialogPlain(Context context, String string, String string2, String string3, String string4, boolean bl, final AlertMagnatic alertMagnatic) {
        Dialog dialog = new Dialog(context);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558489);
        dialog.setCancelable(bl);
        TextView textView = (TextView)dialog.findViewById(2131363145);
        TextView textView2 = (TextView)dialog.findViewById(2131363144);
        textView.setText((CharSequence)string);
        textView2.setText((CharSequence)string2);
        final Button button = (Button)dialog.findViewById(2131362013);
        button.setText((CharSequence)string4);
        final Button button2 = (Button)dialog.findViewById(2131362012);
        button2.setText((CharSequence)string3);
        button.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
                alertMagnatic.NegativeMethod(null, button.getId());
            }
        });
        button2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
                alertMagnatic.PositiveMethod(null, button2.getId());
            }
        });
        dialog.show();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String getContentRTL(Context context, String string) {
        int n;
        int n2 = string.trim().length();
        String string2 = "";
        if (n2 == 0) return string2;
        String[] arrstring = string.split(" ");
        ArrayList arrayList = new ArrayList();
        int n3 = 0;
        do {
            int n4 = arrstring.length;
            n = 1;
            if (n3 >= n4) break;
            if (CodePages.remove437(arrstring[n3]).trim().length() == 0) {
                n = 0;
            }
            arrayList.add((Object)new ArabicWording(arrstring[n3], (boolean)n));
            ++n3;
        } while (true);
        boolean bl = false;
        for (int i = 0; i < arrayList.size(); ++i) {
            boolean bl2 = ((ArabicWording)arrayList.get((int)i)).isArabic;
            if (i == 0) {
                string2 = ((ArabicWording)arrayList.get((int)i)).word;
            } else {
                if (((ArabicWording)arrayList.get((int)i)).word.trim().length() == 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(" ");
                    string2 = stringBuilder.toString();
                    continue;
                }
                if (bl && bl2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(" ");
                    stringBuilder.append(((ArabicWording)arrayList.get((int)i)).word);
                    string2 = stringBuilder.toString();
                } else if (bl && !bl2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append("h4sFw8Uj");
                    stringBuilder.append(((ArabicWording)arrayList.get((int)i)).word);
                    string2 = stringBuilder.toString();
                } else if (!bl && bl2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append("h4sFw8Uj");
                    stringBuilder.append(((ArabicWording)arrayList.get((int)i)).word);
                    string2 = stringBuilder.toString();
                } else if (!bl && !bl2) {
                    if (string2.contains((CharSequence)"h4sFw8Uj")) {
                        int n5 = string2.lastIndexOf("h4sFw8Uj");
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string2.substring(0, n5));
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("h4sFw8Uj");
                        stringBuilder2.append(((ArabicWording)arrayList.get((int)i)).word);
                        stringBuilder2.append(" ");
                        stringBuilder.append(stringBuilder2.toString());
                        stringBuilder.append(string2.substring(n5 + 8));
                        string2 = stringBuilder.toString();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string2);
                        stringBuilder.append(" ");
                        stringBuilder.append(((ArabicWording)arrayList.get((int)i)).word);
                        string2 = stringBuilder.toString();
                    }
                }
            }
            bl = bl2;
        }
        if (string2.contains((CharSequence)"h4sFw8Uj")) {
            PlainPrint plainPrint = new PlainPrint(context, n);
            plainPrint.startAddingContent4printFields();
            plainPrint.getTextRightAlignRTLWithSeparator(string2, false);
            return plainPrint.getContent4PrintFields();
        }
        if (!string2.contains((CharSequence)" ")) return string2;
        PlainPrint plainPrint = new PlainPrint(context, n);
        plainPrint.startAddingContent4printFields();
        plainPrint.getTextRightAlignRTL(string2, false);
        return plainPrint.getContent4PrintFields();
    }

    public static int getCountOfDays(String string, String string2) {
        long l;
        long l2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = simpleDateFormat.parse(string);
            Date date2 = simpleDateFormat.parse(string2);
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTime(date);
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
            gregorianCalendar2.setTime(date2);
            l = gregorianCalendar2.getTimeInMillis();
            l2 = gregorianCalendar.getTimeInMillis();
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
            return -1;
        }
        return (int)((float)(l - l2) / 8.64E7f);
    }

    public static int getCountOfDaysForDateTime(String string, String string2) {
        long l;
        long l2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd H:mm:ss");
        try {
            Date date = simpleDateFormat.parse(string);
            Date date2 = simpleDateFormat.parse(string2);
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTime(date);
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
            gregorianCalendar2.setTime(date2);
            l = gregorianCalendar2.getTimeInMillis();
            l2 = gregorianCalendar.getTimeInMillis();
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
            return -1;
        }
        return (int)((float)(l - l2) / 8.64E7f);
    }

    public static String getCurrentDate() {
        Date date = Calendar.getInstance().getTime();
        return new SimpleDateFormat("yyyy-MM-dd").format(date);
    }

    public static String getCurrentTimeStampForSync() {
        Date date = new Date();
        return new SimpleDateFormat("yyyy/MM/dd H:mm:ss", Locale.ENGLISH).format(date);
    }

    public static String getDefaultShortCodeFormattedContent(boolean bl, int n, String string) {
        if (bl) {
            String string2 = string.replaceAll("#date1#", MyHelper.getShortCode(1)).replaceAll("#date2#", MyHelper.getShortCode(2)).replaceAll("#date3#", MyHelper.getShortCode(3)).replaceAll("#date4#", MyHelper.getShortCode(6)).replaceAll("#date5#", MyHelper.getShortCode(7)).replaceAll("#date6#", MyHelper.getShortCode(8)).replaceAll("#date7#", MyHelper.getShortCode(10)).replaceAll("#date8#", MyHelper.getShortCode(11)).replaceAll("#date9#", MyHelper.getShortCode(12)).replaceAll("#time12#", MyHelper.getShortCode(4)).replaceAll("#time24#", MyHelper.getShortCode(5)).replaceAll("#time1#", MyHelper.getShortCode(13)).replaceAll("#time2#", MyHelper.getShortCode(14)).replaceAll("#day#", MyHelper.getShortCode(9));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n);
            stringBuilder.append("");
            return string2.replaceAll("#myno#", stringBuilder.toString());
        }
        return string;
    }

    public static String getDefaultTitle() {
        Calendar calendar = Calendar.getInstance();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(calendar.get(5));
        stringBuilder.append("");
        String string = stringBuilder.toString();
        int n = 1 + calendar.get(2);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(calendar.get(10));
        stringBuilder2.append("");
        String string2 = stringBuilder2.toString();
        int n2 = calendar.get(1);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(calendar.get(12));
        stringBuilder3.append("");
        String string3 = stringBuilder3.toString();
        int n3 = calendar.get(9);
        if (string.length() == 1) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("0");
            stringBuilder4.append(string);
            string = stringBuilder4.toString();
        }
        if (string2.length() == 1) {
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("0");
            stringBuilder5.append(string2);
            string2 = stringBuilder5.toString();
        }
        if (string3.length() == 1) {
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("0");
            stringBuilder6.append(string3);
            string3 = stringBuilder6.toString();
        }
        String string4 = n3 == 0 ? " AM" : " PM";
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append(string);
        stringBuilder7.append("-");
        stringBuilder7.append(MyHelper.getShortMonth(n));
        stringBuilder7.append("-");
        stringBuilder7.append(n2);
        stringBuilder7.append(" ");
        stringBuilder7.append(string2);
        stringBuilder7.append(":");
        stringBuilder7.append(string3);
        stringBuilder7.append(string4);
        return stringBuilder7.toString();
    }

    public static String getDeviceId(Context context) {
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)context);
        String string = sharedPreferences.getString("deviceid", "");
        if (string.equals((Object)"")) {
            string = Settings.Secure.getString((ContentResolver)context.getContentResolver(), (String)"android_id");
            if (string.equals((Object)"9774d56d682e549c")) {
                string = null;
            }
            if (string == null || string.equals((Object)"")) {
                string = MyHelper.getTelePhonyDeviceId(context);
            }
            if (string.equals((Object)"")) {
                int n = 10005 + new Random().nextInt(989994);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n);
                stringBuilder.append("aid");
                string = stringBuilder.toString();
            }
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("deviceid", string);
            editor.apply();
        }
        return string;
    }

    public static ArrayList<Effects> getEffects() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)new Effects(0, "None"));
        arrayList.add((Object)new Effects(1, "Gray Scale"));
        arrayList.add((Object)new Effects(4, "Black & White"));
        arrayList.add((Object)new Effects(5, "Dithering"));
        arrayList.add((Object)new Effects(6, "Bayer Matrix"));
        arrayList.add((Object)new Effects(7, "Sketch"));
        arrayList.add((Object)new Effects(8, "Atkinson"));
        arrayList.add((Object)new Effects(9, "Burkes"));
        arrayList.add((Object)new Effects(10, "Sierra"));
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    private static java.io.File getExportedDBFile(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl81.1 : ACONST_NULL : trying to set 0 previously set to 1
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

    public static long getFormatNumber(double d) {
        return Math.round((double)d);
    }

    public static String getFormatType1(double d) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(d);
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    public static String getFormatType2(double d) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MyHelper.round(d, 2));
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    public static String getFormatType3(double d) {
        double d2 = Math.round((float)MyHelper.round(d, 2));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(d2);
        String string = "";
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        if (string2.length() > 1) {
            if (string2.substring(string2.length() - 2, string2.length() - 1).equals((Object)".")) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string2);
                stringBuilder2.append("0");
                return stringBuilder2.toString();
            }
            string = string2;
        }
        return string;
    }

    /*
     * Exception decompiling
     */
    public static String getFormatType4(double var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl260 : ALOAD : trying to set 1 previously set to 0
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

    public static ArrayList<String> getGDPRCountriesCodes() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)"AT");
        arrayList.add((Object)"BE");
        arrayList.add((Object)"BG");
        arrayList.add((Object)"HR");
        arrayList.add((Object)"CY");
        arrayList.add((Object)"CZ");
        arrayList.add((Object)"DK");
        arrayList.add((Object)"EE");
        arrayList.add((Object)"FI");
        arrayList.add((Object)"FR");
        arrayList.add((Object)"DE");
        arrayList.add((Object)"GR");
        arrayList.add((Object)"HU");
        arrayList.add((Object)"IE");
        arrayList.add((Object)"IT");
        arrayList.add((Object)"LV");
        arrayList.add((Object)"LT");
        arrayList.add((Object)"LU");
        arrayList.add((Object)"MT");
        arrayList.add((Object)"NL");
        arrayList.add((Object)"PL");
        arrayList.add((Object)"PT");
        arrayList.add((Object)"RO");
        arrayList.add((Object)"SI");
        arrayList.add((Object)"SK");
        arrayList.add((Object)"ES");
        arrayList.add((Object)"SE");
        arrayList.add((Object)"GB");
        arrayList.add((Object)"GF");
        arrayList.add((Object)"GP");
        arrayList.add((Object)"MQ");
        arrayList.add((Object)"ME");
        arrayList.add((Object)"YT");
        arrayList.add((Object)"RE");
        arrayList.add((Object)"MF");
        arrayList.add((Object)"AX");
        arrayList.add((Object)"GI");
        arrayList.add((Object)"PM");
        arrayList.add((Object)"GL");
        arrayList.add((Object)"BL");
        arrayList.add((Object)"SX");
        arrayList.add((Object)"AW");
        arrayList.add((Object)"CW");
        arrayList.add((Object)"WF");
        arrayList.add((Object)"PF");
        arrayList.add((Object)"NC");
        arrayList.add((Object)"TF");
        arrayList.add((Object)"AI");
        arrayList.add((Object)"BM");
        arrayList.add((Object)"IO");
        arrayList.add((Object)"VG");
        arrayList.add((Object)"KY");
        arrayList.add((Object)"FK");
        arrayList.add((Object)"MS");
        arrayList.add((Object)"PN");
        arrayList.add((Object)"SH");
        arrayList.add((Object)"GS");
        arrayList.add((Object)"TC");
        arrayList.add((Object)"AD");
        arrayList.add((Object)"LI");
        arrayList.add((Object)"MC");
        arrayList.add((Object)"SM");
        arrayList.add((Object)"VA");
        arrayList.add((Object)"JE");
        arrayList.add((Object)"GG");
        arrayList.add((Object)"GI");
        arrayList.add((Object)"CH");
        return arrayList;
    }

    public static String getHRContent(int n, String string) {
        if (string.trim().length() == 0) {
            return " ";
        }
        String string2 = string.substring(0, 1);
        String string3 = "";
        for (int i = 0; i < n; ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string3 = stringBuilder.toString();
        }
        return string3;
    }

    public static void getInputDialog(Context context, String string, String string2, int n, int n2, String string3, String string4, String string5, boolean bl, final TextBoxInputs textBoxInputs) {
        Dialog dialog = new Dialog(context);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558674);
        dialog.show();
        TextView textView = (TextView)dialog.findViewById(2131363151);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        final EditText editText = (EditText)dialog.findViewById(2131362225);
        textView.setText((CharSequence)string);
        if (MyHelper.getValue(string2).trim().length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText((CharSequence)Html.fromHtml((String)string2));
        }
        if (n == 1) {
            editText.setInputType(2);
        }
        if (n == 2) {
            editText.setInputType(8194);
        }
        InputFilter[] arrinputFilter = new InputFilter[]{new InputFilter.LengthFilter(n2)};
        editText.setFilters(arrinputFilter);
        editText.setText((CharSequence)string3);
        ((Button)dialog.findViewById(2131361984)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
                textBoxInputs.NegativeMethod();
            }
        });
        ((Button)dialog.findViewById(2131362018)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
                String string = editText.getText().toString();
                if (string != null && string.trim().length() != 0) {
                    textBoxInputs.PositiveMethod(string);
                    return;
                }
                textBoxInputs.NegativeMethod();
            }
        });
    }

    public static ArrayList<LanguageFields> getLanguagesList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)new LanguageFields("en", "English (English)"));
        arrayList.add((Object)new LanguageFields("ar", "Arabic (\u0639\u0631\u0628\u0649)"));
        arrayList.add((Object)new LanguageFields("bn", "Bangla (\u09ac\u09be\u0982\u09b2\u09be)"));
        arrayList.add((Object)new LanguageFields("cns", "Chinese:Simplified (\u4e2d\u6587:\u7b80\u4f53\uff09"));
        arrayList.add((Object)new LanguageFields("cnt", "Chinese:Traditional (\u4e2d\u6587:\u7e41\u9ad4\uff09"));
        arrayList.add((Object)new LanguageFields("hr", "Croatian (Hrvatski)"));
        arrayList.add((Object)new LanguageFields("cs", "Czech (\u010de\u0161tina)"));
        arrayList.add((Object)new LanguageFields("nl", "Dutch (Nederlands)"));
        arrayList.add((Object)new LanguageFields("fil", "Filipino (Filipino)"));
        arrayList.add((Object)new LanguageFields("fr", "French (Fran\u00e7ais)"));
        arrayList.add((Object)new LanguageFields("de", "German (Deutsch)"));
        arrayList.add((Object)new LanguageFields("gu", "Gujarati (\u0a97\u0ac1\u0a9c\u0ab0\u0abe\u0aa4\u0ac0)"));
        arrayList.add((Object)new LanguageFields("hi", "Hindi (\u0939\u093f\u0902\u0926\u0940)"));
        arrayList.add((Object)new LanguageFields("hu", "Hungarian (Magyar)"));
        arrayList.add((Object)new LanguageFields("ind", "Indonesian (bahasa Indonesia)"));
        arrayList.add((Object)new LanguageFields("it", "Italian (Italiano)"));
        arrayList.add((Object)new LanguageFields("ja", "Japanese (\u65e5\u672c\u8a9e)"));
        arrayList.add((Object)new LanguageFields("jw", "Javanese (Basa Jawa)"));
        arrayList.add((Object)new LanguageFields("ko", "Korean (\ud55c\uad6d\uc5b4)"));
        arrayList.add((Object)new LanguageFields("ms", "Malay (Melayu)"));
        arrayList.add((Object)new LanguageFields("mr", "Marathi (\u092e\u0930\u093e\u0920\u0940)"));
        arrayList.add((Object)new LanguageFields("fa", "Persian (\u0641\u0627\u0631\u0633\u06cc)"));
        arrayList.add((Object)new LanguageFields("pl", "Polish (Polskie)"));
        arrayList.add((Object)new LanguageFields("pb", "Portuguese (BR) (Portugu\u00eas)"));
        arrayList.add((Object)new LanguageFields("pt", "Portuguese (PT) (Portugu\u00eas)"));
        arrayList.add((Object)new LanguageFields("ro", "Romanian (Rom\u00e2n\u0103)"));
        arrayList.add((Object)new LanguageFields("ru", "Russian (\u0440\u0443\u0441\u0441\u043a\u0438\u0439)"));
        arrayList.add((Object)new LanguageFields("sk", "Slovak (slovensk\u00fd)"));
        arrayList.add((Object)new LanguageFields("es", "Spanish (Espa\u00f1ol)"));
        arrayList.add((Object)new LanguageFields("su", "Sundanese (Urang Sunda)"));
        arrayList.add((Object)new LanguageFields("th", "Thai (\u0e44\u0e17\u0e22)"));
        arrayList.add((Object)new LanguageFields("tr", "Turkish (T\u00fcrk)"));
        arrayList.add((Object)new LanguageFields("vi", "Vietnamese (Ti\u1ebfng Vi\u1ec7t)"));
        return arrayList;
    }

    private static String getMContent(ArrayList<TabularItems.ColProperties> arrayList, ArrayList<TabularItems.RowContent> arrayList2, int n, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        if (arrayList2 == null) {
            stringBuilder = new StringBuilder(" ");
        } else if (n < arrayList.size() && n2 < arrayList.size()) {
            String string;
            ArrayList arrayList3 = new ArrayList();
            int n3 = n;
            do {
                int n4;
                boolean bl;
                int n5;
                int n6;
                block33 : {
                    string = "";
                    if (n3 > n2) break;
                    n4 = ((TabularItems.ColProperties)arrayList.get((int)n3)).align;
                    n5 = ((TabularItems.ColProperties)arrayList.get((int)n3)).noOfChars + ((TabularItems.ColProperties)arrayList.get((int)n3)).addChars;
                    for (int i = 0; i < arrayList2.size(); ++i) {
                        if (((TabularItems.RowContent)arrayList2.get((int)i)).colPosition != n3) continue;
                        string = MyHelper.getValue(((TabularItems.RowContent)arrayList2.get((int)i)).content);
                        bl = true;
                        break block33;
                    }
                    bl = false;
                }
                if (bl) {
                    int n7 = string.length();
                    if (n5 == n7) {
                        stringBuilder.append(string);
                    } else if (n7 > n5) {
                        String string2 = string.substring(0, n5);
                        String string3 = string.substring(n5);
                        stringBuilder.append(string2);
                        arrayList3.add((Object)new RowContent(n3, string3));
                    } else if (n4 == 1) {
                        int n8 = n5 - n7;
                        int n9 = n8 / 2;
                        int n10 = n8 - n9;
                        for (int i = 0; i < n9; ++i) {
                            stringBuilder.append(" ");
                        }
                        stringBuilder.append(string);
                        while (n6 < n10) {
                            stringBuilder.append(" ");
                            ++n6;
                        }
                    } else if (n4 == 2) {
                        int n11 = n5 - n7;
                        for (n6 = 0; n6 < n11; ++n6) {
                            stringBuilder.append(" ");
                        }
                        stringBuilder.append(string);
                    } else {
                        stringBuilder.append(string);
                        int n12 = n5 - n7;
                        while (n6 < n12) {
                            stringBuilder.append(" ");
                            ++n6;
                        }
                    }
                } else {
                    while (n6 < n5) {
                        stringBuilder.append(" ");
                        ++n6;
                    }
                }
                ++n3;
            } while (true);
            int n13 = 0;
            while (arrayList3.size() > 0 && n13 < 2) {
                stringBuilder.append("\n");
                ++n13;
                for (int i = n; i <= n2; ++i) {
                    boolean bl;
                    int n14;
                    int n15;
                    String string4;
                    block34 : {
                        n15 = ((TabularItems.ColProperties)arrayList.get((int)i)).align;
                        n14 = ((TabularItems.ColProperties)arrayList.get((int)i)).noOfChars;
                        for (int j = 0; j < arrayList3.size(); ++j) {
                            if (((RowContent)arrayList3.get((int)j)).colPosition != i) continue;
                            string4 = MyHelper.getValue(((RowContent)arrayList3.get((int)j)).content);
                            arrayList3.remove(j);
                            bl = true;
                            break block34;
                        }
                        string4 = string;
                        bl = false;
                    }
                    if (bl) {
                        int n16 = string4.length();
                        if (n14 == n16) {
                            stringBuilder.append(string4);
                            continue;
                        }
                        if (n16 > n14) {
                            String string5 = string4.substring(0, n14);
                            String string6 = string4.substring(n14);
                            stringBuilder.append(string5);
                            arrayList3.add((Object)new RowContent(i, string6));
                            continue;
                        }
                        if (n15 == 1) {
                            int n17 = n14 - n16;
                            int n18 = n17 / 2;
                            int n19 = n17 - n18;
                            for (int j = 0; j < n18; ++j) {
                                stringBuilder.append(" ");
                            }
                            stringBuilder.append(string4);
                            for (int j = 0; j < n19; ++j) {
                                stringBuilder.append(" ");
                            }
                            continue;
                        }
                        if (n15 == 2) {
                            int n20 = n14 - n16;
                            for (int j = 0; j < n20; ++j) {
                                stringBuilder.append(" ");
                            }
                            stringBuilder.append(string4);
                            continue;
                        }
                        stringBuilder.append(string4);
                        int n21 = n14 - n16;
                        for (int j = 0; j < n21; ++j) {
                            stringBuilder.append(" ");
                        }
                        continue;
                    }
                    for (int j = 0; j < n14; ++j) {
                        stringBuilder.append(" ");
                    }
                }
            }
        }
        return stringBuilder.toString();
    }

    public static String getMimeType(Context context, Uri uri) {
        if (uri.getScheme().equals((Object)"content")) {
            return MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        }
        return MimeTypeMap.getFileExtensionFromUrl((String)Uri.fromFile((java.io.File)new java.io.File(uri.getPath())).toString());
    }

    public static String getMimeType(String string) {
        String string2 = MimeTypeMap.getFileExtensionFromUrl((String)string);
        if (string2 != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(string2);
        }
        return null;
    }

    public static String getMonth(int n) {
        switch (n) {
            default: {
                return "";
            }
            case 12: {
                return "December";
            }
            case 11: {
                return "November";
            }
            case 10: {
                return "October";
            }
            case 9: {
                return "September";
            }
            case 8: {
                return "August";
            }
            case 7: {
                return "July";
            }
            case 6: {
                return "June";
            }
            case 5: {
                return "May";
            }
            case 4: {
                return "April";
            }
            case 3: {
                return "March";
            }
            case 2: {
                return "February";
            }
            case 1: 
        }
        return "January";
    }

    public static ArrayList<String> getMyFonts() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)"anonymous.ttf");
        arrayList.add((Object)"adine.ttf");
        arrayList.add((Object)"aika.ttf");
        arrayList.add((Object)"alexbrush.ttf");
        arrayList.add((Object)"arabella.ttf");
        arrayList.add((Object)"architex.ttf");
        arrayList.add((Object)"arizonia.ttf");
        arrayList.add((Object)"bangers.ttf");
        arrayList.add((Object)"cedarville.ttf");
        arrayList.add((Object)"chuck.ttf");
        arrayList.add((Object)"clickerscript.ttf");
        arrayList.add((Object)"cold-ocean.ttf");
        arrayList.add((Object)"cookie.ttf");
        arrayList.add((Object)"dacian.otf");
        arrayList.add((Object)"easy-print.ttf");
        arrayList.add((Object)"flaemische.ttf");
        arrayList.add((Object)"girassol.ttf");
        arrayList.add((Object)"halmera.ttf");
        arrayList.add((Object)"hey-you.otf");
        arrayList.add((Object)"honeyscript.ttf");
        arrayList.add((Object)"incosolata.ttf");
        arrayList.add((Object)"justins.otf");
        arrayList.add((Object)"latina.ttf");
        arrayList.add((Object)"layton.otf");
        arrayList.add((Object)"lovers.ttf");
        arrayList.add((Object)"majanan.ttf");
        arrayList.add((Object)"nick.ttf");
        arrayList.add((Object)"oswald.ttf");
        arrayList.add((Object)"pacifico.ttf");
        arrayList.add((Object)"parisienne.ttf");
        arrayList.add((Object)"picninc.ttf");
        arrayList.add((Object)"ruthie.ttf");
        arrayList.add((Object)"sansation.ttf");
        arrayList.add((Object)"ships-cargo.ttf");
        arrayList.add((Object)"stoicheion.ttf");
        return arrayList;
    }

    public static int getPlatformVersion() {
        try {
            Field field = Class.forName((String)"android.os.Build$VERSION").getField("SDK_INT");
            int n = field.getInt((Object)field);
            return n;
        }
        catch (Exception exception) {
            return 1;
        }
    }

    public static int getRandomNumber() {
        return 20 + new Random().nextInt(99999);
    }

    public static String getRandomString(int n) {
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder(n);
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("0123456789qwertyuiopasdfghjklzxcvbnm".charAt(random.nextInt(36)));
        }
        return stringBuilder.toString();
    }

    public static Bitmap getResizedBitmap(int n, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int n2 = Math.round((float)(n * 8));
        int n3 = bitmap.getWidth();
        int n4 = bitmap.getHeight();
        if (n3 == n2) {
            return bitmap;
        }
        if (n3 < n2 && n3 > 16) {
            int n5 = n3 % 8;
            if (n5 != 0) {
                int n6 = n3 - n5;
                int n7 = n6 * n4 / n3;
                float f = (float)n6 / (float)n3;
                float f2 = (float)n7 / (float)n4;
                Matrix matrix = new Matrix();
                matrix.postScale(f, f2);
                Bitmap bitmap2 = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n3, (int)n4, (Matrix)matrix, (boolean)false);
                bitmap.recycle();
                return bitmap2;
            }
        } else if (n3 > 16) {
            int n8 = n2 * n4 / n3;
            float f = (float)n2 / (float)n3;
            float f3 = (float)n8 / (float)n4;
            Matrix matrix = new Matrix();
            matrix.postScale(f, f3);
            Bitmap bitmap3 = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n3, (int)n4, (Matrix)matrix, (boolean)false);
            bitmap.recycle();
            return bitmap3;
        }
        return bitmap;
    }

    public static Bitmap getResizedBitmap(Bitmap bitmap, int n, int n2) {
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                return bitmap;
            }
            int n3 = Math.round((float)(n * 8));
            if (n2 < 1 || n2 > 99) {
                n2 = 100;
            }
            if (n2 != 100) {
                n3 = Math.round((float)(8 * (n * n2 / 100)));
            }
            int n4 = bitmap.getWidth();
            int n5 = bitmap.getHeight();
            if (n4 == n3) {
                return bitmap;
            }
            if (n4 < n3 && n4 > 16) {
                int n6 = n4 % 8;
                if (n6 != 0) {
                    int n7 = n4 - n6;
                    int n8 = n7 * n5 / n4;
                    float f = (float)n7 / (float)n4;
                    float f2 = (float)n8 / (float)n5;
                    Matrix matrix = new Matrix();
                    matrix.postScale(f, f2);
                    return Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n4, (int)n5, (Matrix)matrix, (boolean)false);
                }
            } else if (n4 > 16) {
                int n9 = n3 * n5 / n4;
                float f = (float)n3 / (float)n4;
                float f3 = (float)n9 / (float)n5;
                Matrix matrix = new Matrix();
                matrix.postScale(f, f3);
                bitmap = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n4, (int)n5, (Matrix)matrix, (boolean)false);
            }
        }
        return bitmap;
    }

    public static String getShortCode(int n) {
        String string;
        String string2;
        Calendar calendar = Calendar.getInstance();
        int n2 = calendar.get(5);
        int n3 = 1 + calendar.get(2);
        int n4 = calendar.get(1);
        int n5 = calendar.get(10);
        int n6 = calendar.get(12);
        int n7 = calendar.get(9);
        String string3 = " PM";
        if (n7 == 0) {
            string3 = " AM";
        } else if (n5 == 0) {
            n5 = 12;
        }
        if (n5 == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("12:");
            stringBuilder.append(MyHelper.getTwoDigitsNo(n6));
            stringBuilder.append(string3);
            string2 = stringBuilder.toString();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(MyHelper.getTwoDigitsNo(n5));
            stringBuilder.append(":");
            stringBuilder.append(MyHelper.getTwoDigitsNo(n6));
            stringBuilder.append(string3);
            string2 = stringBuilder.toString();
        }
        if (n7 == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(MyHelper.getTwoDigitsNo(n5));
            stringBuilder.append(":");
            stringBuilder.append(MyHelper.getTwoDigitsNo(n6));
            string = stringBuilder.toString();
        } else {
            if (n5 < 12) {
                n5 += 12;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(MyHelper.getTwoDigitsNo(n5));
            stringBuilder.append(":");
            stringBuilder.append(MyHelper.getTwoDigitsNo(n6));
            string = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MyHelper.getMonth(n3));
        stringBuilder.append(" ");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n2));
        stringBuilder.append(",");
        stringBuilder.append(n4);
        String string4 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(MyHelper.getTwoDigitsNo(n2));
        stringBuilder2.append("/");
        stringBuilder2.append(MyHelper.getTwoDigitsNo(n3));
        stringBuilder2.append("/");
        stringBuilder2.append(n4);
        String string5 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(MyHelper.getTwoDigitsNo(n3));
        stringBuilder3.append("/");
        stringBuilder3.append(MyHelper.getTwoDigitsNo(n2));
        stringBuilder3.append("/");
        stringBuilder3.append(n4);
        String string6 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(MyHelper.getTwoDigitsNo(n2));
        stringBuilder4.append(".");
        stringBuilder4.append(MyHelper.getTwoDigitsNo(n3));
        stringBuilder4.append(".");
        stringBuilder4.append(n4);
        String string7 = stringBuilder4.toString();
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(MyHelper.getTwoDigitsNo(n3));
        stringBuilder5.append(".");
        stringBuilder5.append(MyHelper.getTwoDigitsNo(n2));
        stringBuilder5.append(".");
        stringBuilder5.append(n4);
        String string8 = stringBuilder5.toString();
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append(MyHelper.getTwoDigitsNo(n2));
        stringBuilder6.append(" ");
        stringBuilder6.append(MyHelper.getMonth(n3));
        stringBuilder6.append(" ");
        stringBuilder6.append(n4);
        String string9 = stringBuilder6.toString();
        switch (n) {
            default: {
                return "";
            }
            case 17: {
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append(n4);
                stringBuilder7.append("");
                return stringBuilder7.toString();
            }
            case 16: {
                return MyHelper.getTwoDigitsNo(n3);
            }
            case 15: {
                return MyHelper.getTwoDigitsNo(n2);
            }
            case 14: {
                Date date = new Date();
                return new SimpleDateFormat("H:mm:ss", Locale.ENGLISH).format(date);
            }
            case 13: {
                Date date = new Date();
                return new SimpleDateFormat("H-mm-ss", Locale.ENGLISH).format(date);
            }
            case 12: {
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append(MyHelper.getTwoDigitsNo(n2));
                stringBuilder8.append("-");
                stringBuilder8.append(MyHelper.getMonth(n3));
                stringBuilder8.append("-");
                stringBuilder8.append(n4);
                return stringBuilder8.toString();
            }
            case 11: {
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append(MyHelper.getTwoDigitsNo(n3));
                stringBuilder9.append("-");
                stringBuilder9.append(MyHelper.getTwoDigitsNo(n2));
                stringBuilder9.append("-");
                stringBuilder9.append(n4);
                return stringBuilder9.toString();
            }
            case 10: {
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append(MyHelper.getTwoDigitsNo(n2));
                stringBuilder10.append("-");
                stringBuilder10.append(MyHelper.getTwoDigitsNo(n3));
                stringBuilder10.append("-");
                stringBuilder10.append(n4);
                return stringBuilder10.toString();
            }
            case 9: {
                return MyHelper.getToday(calendar.get(7));
            }
            case 8: {
                return string9;
            }
            case 7: {
                return string8;
            }
            case 6: {
                return string7;
            }
            case 5: {
                return string;
            }
            case 3: {
                return string6;
            }
            case 2: {
                return string5;
            }
            case 1: {
                string2 = string4;
            }
            case 4: 
        }
        return string2;
    }

    public static String getShortMonth(int n) {
        switch (n) {
            default: {
                return "";
            }
            case 12: {
                return "Dec";
            }
            case 11: {
                return "Nov";
            }
            case 10: {
                return "Oct";
            }
            case 9: {
                return "Sept";
            }
            case 8: {
                return "Aug";
            }
            case 7: {
                return "July";
            }
            case 6: {
                return "June";
            }
            case 5: {
                return "May";
            }
            case 4: {
                return "Apr";
            }
            case 3: {
                return "Mar";
            }
            case 2: {
                return "Feb";
            }
            case 1: 
        }
        return "Jan";
    }

    /*
     * Enabled aggressive block sorting
     */
    public static TabularItems getTabularContentFormatted(Context context, TabularItems tabularItems) {
        ArrayList<TabularItems.ColProperties> arrayList;
        int n;
        ArrayList<TabularItems.RowProperties> arrayList2;
        block17 : {
            int n2;
            block18 : {
                int n3;
                block16 : {
                    block15 : {
                        if (tabularItems == null) return tabularItems;
                        n = new PlainPrint(context, 1).getMaxChars();
                        boolean bl = tabularItems.addRemainingCharsLastColumn();
                        tabularItems.setMaxChars(n);
                        arrayList = tabularItems.getColProperties();
                        arrayList2 = tabularItems.getRowProperties();
                        n3 = -1;
                        int n4 = 0;
                        n2 = -1;
                        for (int i = 0; i < arrayList.size(); ++i) {
                            int n5 = ((TabularItems.ColProperties)arrayList.get((int)i)).noOfChars;
                            int n6 = n4 + n5;
                            if (n6 <= n) {
                                if (bl && i == arrayList.size() - 1) {
                                    ((TabularItems.ColProperties)arrayList.get(i)).addMoreChars(n - n6);
                                } else {
                                    ((TabularItems.ColProperties)arrayList.get(i)).addMoreChars(0);
                                }
                                n4 = n6;
                                continue;
                            }
                            if (n2 == -1) {
                                n2 = i;
                            } else {
                                if (n3 != -1) continue;
                                n3 = i;
                            }
                            n4 = n5;
                        }
                        if (n3 == -1) break block15;
                        break block16;
                    }
                    if (n2 == -1) break block17;
                    break block18;
                }
                for (int i = 0; i < arrayList2.size(); ++i) {
                    StringBuilder stringBuilder = new StringBuilder();
                    if (((TabularItems.RowProperties)arrayList2.get((int)i)).type == 1) {
                        stringBuilder = new StringBuilder(MyHelper.getHRContent(n, ((TabularItems.RowProperties)arrayList2.get((int)i)).horizontalLineChar));
                    } else {
                        ArrayList<TabularItems.RowContent> arrayList3 = ((TabularItems.RowProperties)arrayList2.get((int)i)).rowContents;
                        stringBuilder.append(MyHelper.getMContent(arrayList, arrayList3, 0, n2 - 1));
                        stringBuilder.append("\n");
                        stringBuilder.append(MyHelper.getMContent(arrayList, arrayList3, n2, n3 - 1));
                        stringBuilder.append("\n");
                        stringBuilder.append(MyHelper.getMContent(arrayList, arrayList3, n3, arrayList.size() - 1));
                    }
                    ((TabularItems.RowProperties)arrayList2.get(i)).setContent(stringBuilder.toString());
                }
                return tabularItems;
            }
            for (int i = 0; i < arrayList2.size(); ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                if (((TabularItems.RowProperties)arrayList2.get((int)i)).type == 1) {
                    stringBuilder = new StringBuilder(MyHelper.getHRContent(n, ((TabularItems.RowProperties)arrayList2.get((int)i)).horizontalLineChar));
                } else {
                    ArrayList<TabularItems.RowContent> arrayList4 = ((TabularItems.RowProperties)arrayList2.get((int)i)).rowContents;
                    stringBuilder.append(MyHelper.getMContent(arrayList, arrayList4, 0, n2 - 1));
                    stringBuilder.append("\n");
                    stringBuilder.append(MyHelper.getMContent(arrayList, arrayList4, n2, arrayList.size() - 1));
                }
                ((TabularItems.RowProperties)arrayList2.get(i)).setContent(stringBuilder.toString());
            }
            return tabularItems;
        }
        for (int i = 0; i < arrayList2.size(); ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            if (((TabularItems.RowProperties)arrayList2.get((int)i)).type == 1) {
                stringBuilder = new StringBuilder(MyHelper.getHRContent(n, ((TabularItems.RowProperties)arrayList2.get((int)i)).horizontalLineChar));
            } else {
                stringBuilder.append(MyHelper.getMContent(arrayList, ((TabularItems.RowProperties)arrayList2.get((int)i)).rowContents, 0, arrayList.size() - 1));
            }
            ((TabularItems.RowProperties)arrayList2.get(i)).setContent(stringBuilder.toString());
        }
        return tabularItems;
    }

    private static String getTelePhonyDeviceId(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager)context.getSystemService("phone");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(telephonyManager.getDeviceId());
        String string = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("");
        stringBuilder2.append(telephonyManager.getSimSerialNumber());
        String string2 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("");
        stringBuilder3.append(Settings.Secure.getString((ContentResolver)context.getContentResolver(), (String)"android_id"));
        return new UUID((long)stringBuilder3.toString().hashCode(), (long)string.hashCode() << 32 | (long)string2.hashCode()).toString();
    }

    public static void getTextRecognizerText(TextOCRProcessed textOCRProcessed, Bitmap bitmap, String string) {
        TextRecognizer textRecognizer;
        if (bitmap == null) {
            return;
        }
        string.hashCode();
        int n = -1;
        switch (string.hashCode()) {
            default: {
                break;
            }
            case 281363152: {
                if (!string.equals((Object)"Devanagari")) break;
                n = 3;
                break;
            }
            case -688086063: {
                if (!string.equals((Object)"Japanese")) break;
                n = 2;
                break;
            }
            case -1883983667: {
                if (!string.equals((Object)"Chinese")) break;
                n = 1;
                break;
            }
            case -2041773788: {
                if (!string.equals((Object)"Korean")) break;
                n = 0;
            }
        }
        switch (n) {
            default: {
                textRecognizer = TextRecognition.getClient((TextRecognizerOptionsInterface)TextRecognizerOptions.DEFAULT_OPTIONS);
                break;
            }
            case 3: {
                textRecognizer = TextRecognition.getClient((TextRecognizerOptionsInterface)new DevanagariTextRecognizerOptions.Builder().build());
                break;
            }
            case 2: {
                textRecognizer = TextRecognition.getClient((TextRecognizerOptionsInterface)new JapaneseTextRecognizerOptions.Builder().build());
                break;
            }
            case 1: {
                textRecognizer = TextRecognition.getClient((TextRecognizerOptionsInterface)new ChineseTextRecognizerOptions.Builder().build());
                break;
            }
            case 0: {
                textRecognizer = TextRecognition.getClient((TextRecognizerOptionsInterface)new KoreanTextRecognizerOptions.Builder().build());
            }
        }
        textRecognizer.process(InputImage.fromBitmap(bitmap, 0)).addOnSuccessListener((OnSuccessListener)new OnSuccessListener<Text>(){

            public void onSuccess(Text text) {
                text.getText();
                Iterator iterator = text.getTextBlocks().iterator();
                String string = "";
                boolean bl = true;
                while (iterator.hasNext()) {
                    String string2 = ((Text.TextBlock)iterator.next()).getText().replaceAll("\n", " ");
                    if (bl) {
                        string = string2;
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string);
                        stringBuilder.append("\n");
                        stringBuilder.append(string2);
                        string = stringBuilder.toString();
                    }
                    bl = false;
                }
                TextOCRProcessed textOCRProcessed = TextOCRProcessed.this;
                if (textOCRProcessed != null) {
                    textOCRProcessed.getResult(string);
                }
            }
        }).addOnFailureListener(new OnFailureListener(){

            public void onFailure(Exception exception) {
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String getToday(int n) {
        JSONObject jSONObject;
        String string;
        block11 : {
            string = "Unknown";
            try {
                jSONObject = dayAlias.trim().length() == 0 ? new JSONObject() : new JSONObject(dayAlias);
                break block11;
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
            return string;
        }
        switch (n) {
            String string2;
            case 7: {
                string = "Saturday";
                if (!jSONObject.has("6")) return string;
                string2 = jSONObject.getString("6");
                if (string2.trim().length() == 0) return string;
                return string2;
            }
            case 6: {
                string = "Friday";
                if (!jSONObject.has("5")) return string;
                string2 = jSONObject.getString("5");
                if (string2.trim().length() == 0) return string;
                return string2;
            }
            case 5: {
                string = "Thursday";
                if (!jSONObject.has("4")) return string;
                string2 = jSONObject.getString("4");
                if (string2.trim().length() == 0) return string;
                return string2;
            }
            case 4: {
                string = "Wednesday";
                if (!jSONObject.has("3")) return string;
                string2 = jSONObject.getString("3");
                if (string2.trim().length() == 0) return string;
                return string2;
            }
            case 3: {
                string = "Tuesday";
                if (!jSONObject.has("2")) return string;
                string2 = jSONObject.getString("2");
                if (string2.trim().length() == 0) return string;
                return string2;
            }
            case 2: {
                string = "Monday";
                if (!jSONObject.has("1")) return string;
                string2 = jSONObject.getString("1");
                if (string2.trim().length() == 0) return string;
                return string2;
            }
            case 1: {
                string = "Sunday";
                if (!jSONObject.has("0")) return string;
                string2 = jSONObject.getString("0");
                int n2 = string2.trim().length();
                if (n2 == 0) return string;
                return string2;
            }
        }
        return string;
    }

    public static String getTwoDigitsFloat2Str(double d) {
        Object[] arrobject = new Object[]{d};
        return String.format((String)"%.2f", (Object[])arrobject);
    }

    public static String getTwoDigitsNo(int n) {
        if (n < 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(n);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n);
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    public static String getTwoDigitsStr(int n) {
        if (n < 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(n);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n);
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    public static int getUserType() {
        return 1 + new Random().nextInt(4);
    }

    public static String getValue(String string) {
        if (string == null) {
            string = "";
        }
        return string;
    }

    public static double getValueDouble(String string) {
        double d;
        d = 0.0;
        if (string == null) {
            return d;
        }
        try {
            d = Double.parseDouble((String)string);
        }
        catch (Exception exception) {}
        return d;
    }

    public static float getValueFloat(String string) {
        try {
            float f = Float.parseFloat((String)string);
            return f;
        }
        catch (Exception exception) {
            return 0.0f;
        }
    }

    public static int getValueInteger(String string) {
        try {
            int n = Integer.parseInt((String)string);
            return n;
        }
        catch (Exception exception) {
            return 0;
        }
    }

    public static Bitmap handleSamplingAndRotationBitmap(Context context, String string) throws IOException {
        java.io.File file = new java.io.File(string);
        if (!file.exists()) {
            return null;
        }
        Uri uri = Uri.fromFile((java.io.File)file);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStream = context.getContentResolver().openInputStream(uri);
        BitmapFactory.decodeStream((InputStream)inputStream, null, (BitmapFactory.Options)options);
        inputStream.close();
        options.inSampleSize = MyHelper.calculateInSampleSize(options, 1024, 1024);
        options.inJustDecodeBounds = false;
        return MyHelper.rotateImageIfRequired(context, BitmapFactory.decodeStream((InputStream)context.getContentResolver().openInputStream(uri), null, (BitmapFactory.Options)options), uri);
    }

    public static boolean isDFMInstalled(Context context, String string) {
        return SplitInstallManagerFactory.create((Context)context).getInstalledModules().contains((Object)string);
    }

    public static boolean isExternalStorageWritable() {
        return Environment.getExternalStorageState().equals((Object)"mounted");
    }

    /*
     * Exception decompiling
     */
    public static boolean isJSONValid(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12 : ICONST_1 : trying to set 1 previously set to 0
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

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo networkInfo = ((ConnectivityManager)context.getSystemService("connectivity")).getActiveNetworkInfo();
        return networkInfo != null && networkInfo.isConnected();
    }

    public static boolean isNetworkConnected(Activity activity) {
        return ((ConnectivityManager)activity.getSystemService("connectivity")).getActiveNetworkInfo() != null;
    }

    private static boolean isPackageInstalled(String string, PackageManager packageManager) {
        try {
            packageManager.getPackageInfo(string, 0);
            return true;
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            return false;
        }
    }

    public static boolean isValueFloat(String string) {
        try {
            Float.parseFloat((String)string);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public static boolean isValueInteger(String string) {
        try {
            Integer.parseInt((String)string);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public static boolean isValueLong(String string) {
        try {
            Long.parseLong((String)string);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    /*
     * Exception decompiling
     */
    static /* synthetic */ void lambda$rateApp$0(Dialog var0, RatingBar var1, Activity var2, String var3, FirebaseAnalytics var4, View var5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl54 : NEW : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:885)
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static /* synthetic */ void lambda$upLoadFile$1(Drive.Builder var0, File var1_1, FileContent var2_2) {
        block10 : {
            var3_3 = "";
            var4_4 = null;
            try {
                do {
                    var8_5 = (FileList)var0.build().files().list().setQ("mimeType='application/vnd.google-apps.folder' and name = 'BluetoothPrint' and trashed = false").setSpaces("drive").setFields("nextPageToken, files(id, name)").setPageToken(var4_4).execute();
                    var9_6 = 0;
                    break block10;
                    break;
                } while (true);
            }
            catch (IOException var5_12) {
                var5_12.printStackTrace();
                var5_12 instanceof GoogleJsonResponseException;
                var5_12.getMessage();
            }
            return;
        }
        do {
            block12 : {
                block11 : {
                    if (var9_6 >= (var10_7 = var8_5.getFiles().size())) break block11;
                    if (!((File)var8_5.getFiles().get(var9_6)).getName().equals((Object)"BluetoothPrint")) break block12;
                    var3_3 = ((File)var8_5.getFiles().get(var9_6)).getId();
                }
                if ((var4_4 = var8_5.getNextPageToken()) != null) ** continue;
                var11_8 = var3_3.trim().length();
                if (var11_8 == 0) {
                    var14_9 = new File();
                    var14_9.setName("BluetoothPrint");
                    var14_9.setMimeType("application/vnd.google-apps.folder");
                    var17_10 = MyHelper.getValue(((File)var0.build().files().create(var14_9).setFields("id").execute()).getId());
                    if (var17_10.trim().length() != 0) {
                        var1_1.setParents((List<String>)Collections.singletonList((Object)var17_10));
                    }
                } else {
                    var1_1.setParents((List<String>)Collections.singletonList((Object)var3_3));
                }
                if ((var13_11 = (File)var0.build().files().create(var1_1, var2_2).setFields("id").execute()) == null) return;
                if (var13_11.getId() == null) return;
                MyHelper.pref.edit().putString("last_sync", MyHelper.getCurrentTimeStampForSync()).apply();
                return;
            }
            ++var9_6;
        } while (true);
    }

    public static void logOvrwExmptScreens(Context context) {
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt("other_scrden", 1 + sharedPreferences.getInt("other_scrden", 0)).apply();
        String string = sharedPreferences.getString("installed_date", "");
        int n = string.trim().length() != 0 && !string.equals((Object)MyHelper.getCurrentDate()) ? MyHelper.getCountOfDays(string, MyHelper.getCurrentDate()) : -1;
        int n2 = sharedPreferences.getInt("check_ovrw_screen_days", 1);
        if (n >= n2 && n2 < 15) {
            int n3;
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance((Context)context);
            int n4 = sharedPreferences.getInt("ovrw_scrden", 0);
            if ((float)(n4 * 100 / (n4 + (n3 = sharedPreferences.getInt("other_scrden", 0)))) < 90.0f) {
                firebaseAnalytics.logEvent("ovrw_exmpt", null);
                editor.putInt("check_ovrw_screen_days", 15).apply();
                return;
            }
            editor.putInt("check_ovrw_screen_days", n + 1).apply();
        }
    }

    public static void rateApp(final Activity activity, final String string, final FirebaseAnalytics firebaseAnalytics) {
        final Dialog dialog = new Dialog((Context)activity);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558512);
        RatingBar ratingBar = (RatingBar)dialog.findViewById(2131362859);
        TextView textView = (TextView)dialog.findViewById(2131363145);
        final TextView textView2 = (TextView)dialog.findViewById(2131363150);
        LinearLayout linearLayout = (LinearLayout)dialog.findViewById(2131362448);
        final String string2 = PreferenceManager.getDefaultSharedPreferences((Context)activity).getString("rating_desc", "");
        if (string2.trim().length() == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<center><big><b>");
            stringBuilder.append(activity.getString(2131820898));
            stringBuilder.append("</b></big></center>");
            textView.setText((CharSequence)Html.fromHtml((String)stringBuilder.toString()));
        } else {
            textView.setText((CharSequence)Html.fromHtml((String)string2));
        }
        RatingBar.OnRatingBarChangeListener onRatingBarChangeListener = new RatingBar.OnRatingBarChangeListener(){

            public void onRatingChanged(RatingBar ratingBar, float f, boolean bl) {
                float f2 = ratingBar.getRating();
                LinearLayout.this.setVisibility(0);
                if (f2 == 5.0f) {
                    textView2.setText((CharSequence)activity.getString(2131821148));
                    dialog.dismiss();
                    MyHelper.showRateNShareDialog(activity, string, string2, firebaseAnalytics, "");
                    return;
                }
                textView2.setText((CharSequence)activity.getString(2131821205));
            }
        };
        ratingBar.setOnRatingBarChangeListener(onRatingBarChangeListener);
        Button button = (Button)dialog.findViewById(2131362078);
        Button button2 = (Button)dialog.findViewById(2131362026);
        $ExternalSyntheticLambda0 externalSyntheticLambda0 = new $ExternalSyntheticLambda0(dialog, ratingBar, activity, string, firebaseAnalytics);
        button.setOnClickListener((View.OnClickListener)externalSyntheticLambda0);
        button2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
            }
        });
        dialog.show();
        Bundle bundle = new Bundle();
        bundle.putString("rating", "shown");
        firebaseAnalytics.logEvent("rating", bundle);
    }

    public static void requestInstallDFM(Context context, String string) {
        SplitInstallManager splitInstallManager = SplitInstallManagerFactory.create((Context)context);
        if (!splitInstallManager.getInstalledModules().contains((Object)string)) {
            splitInstallManager.startInstall(SplitInstallRequest.newBuilder().addModule(string).build());
        }
    }

    /*
     * Exception decompiling
     */
    public static void resetTablesForTemplates(SQLiteDatabase var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    private static Bitmap rotateImage(Bitmap bitmap, int n) {
        Matrix matrix = new Matrix();
        matrix.postRotate((float)n);
        Bitmap bitmap2 = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)bitmap.getWidth(), (int)bitmap.getHeight(), (Matrix)matrix, (boolean)true);
        bitmap.recycle();
        return bitmap2;
    }

    private static Bitmap rotateImageIfRequired(Context context, Bitmap bitmap, Uri uri) throws IOException {
        InputStream inputStream = context.getContentResolver().openInputStream(uri);
        ExifInterface exifInterface = Build.VERSION.SDK_INT > 23 ? new ExifInterface(inputStream) : new ExifInterface(uri.getPath());
        int n = exifInterface.getAttributeInt("Orientation", 1);
        if (n != 3) {
            if (n != 6) {
                if (n != 8) {
                    return bitmap;
                }
                return MyHelper.rotateImage(bitmap, 270);
            }
            return MyHelper.rotateImage(bitmap, 90);
        }
        return MyHelper.rotateImage(bitmap, 180);
    }

    public static float round(double d, int n) {
        float f = (float)d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(d);
        stringBuilder.append("");
        String string = stringBuilder.toString();
        if (string.contains((CharSequence)".") && string.split("\\.")[1].length() > 2) {
            f = (float)Math.round((double)(d * 100.0)) / 100.0f;
        }
        return f;
    }

    public static float round(float f, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(f);
        stringBuilder.append("");
        String string = stringBuilder.toString();
        if (string.contains((CharSequence)".") && string.split("\\.")[1].length() > 2) {
            f = (float)Math.round((float)(f * 100.0f)) / 100.0f;
        }
        return f;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity activity, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /*
     * Exception decompiling
     */
    private static void saveFileContents(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl133.1 : ALOAD : trying to set 1 previously set to 0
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

    public static void selectEncodingType(Activity activity, final Context context, final TextView textView) {
        Dialog dialog = new Dialog((Context)activity);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558656);
        ListView listView = (ListView)dialog.findViewById(2131362722);
        ((TextView)dialog.findViewById(2131363174)).setText((CharSequence)context.getString(2131820850));
        final ArrayList arrayList = new ArrayList();
        arrayList.add((Object)"cp437");
        arrayList.add((Object)"cp737");
        arrayList.add((Object)"cp850");
        arrayList.add((Object)"cp852");
        arrayList.add((Object)"cp857");
        arrayList.add((Object)"cp858");
        arrayList.add((Object)"cp860");
        arrayList.add((Object)"cp861");
        arrayList.add((Object)"cp862");
        arrayList.add((Object)"cp863");
        arrayList.add((Object)"cp864");
        arrayList.add((Object)"cp865");
        arrayList.add((Object)"cp866");
        arrayList.add((Object)"cp869");
        arrayList.add((Object)"cp1098");
        arrayList.add((Object)"cp1250");
        arrayList.add((Object)"cp1251");
        arrayList.add((Object)"cp1252");
        arrayList.add((Object)"cp1253");
        arrayList.add((Object)"cp1254");
        arrayList.add((Object)"cp1255");
        arrayList.add((Object)"cp1256");
        arrayList.add((Object)"cp1257");
        arrayList.add((Object)"cp1258");
        arrayList.add((Object)"ISO-8859-2");
        arrayList.add((Object)"ISO-8859-6");
        arrayList.add((Object)"ISO-8859-7");
        arrayList.add((Object)"ISO-8859-15");
        arrayList.add((Object)"Custom");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll((Collection)Arrays.asList((Object[])((String[])arrayList.toArray((Object[])new String[arrayList.size()]))));
        listView.setAdapter((ListAdapter)new MenuItemsAdapter(context, arrayList2));
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener(){

            public void onItemClick(AdapterView<?> adapterView, View view, int n, long l) {
                Dialog.this.dismiss();
                if (((String)arrayList.get(n)).equals((Object)"Custom")) {
                    Context context2 = context;
                    MyHelper.getInputDialog(context2, context2.getString(2131820800), context.getString(2131821212), 0, 15, "", context.getString(2131821107), context.getString(2131820727), true, new TextBoxInputs(){

                        public void NegativeMethod() {
                        }

                        /*
                         * Exception decompiling
                         */
                        public void PositiveMethod(String var1) {
                            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : ILOAD_2 : trying to set 1 previously set to 0
                            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                            // org.benf.cfr.reader.entities.g.p(Method.java:396)
                            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
                    });
                    return;
                }
                textView.setText((CharSequence)arrayList.get(n));
            }

        });
        dialog.show();
        ((AppCompatImageView)dialog.findViewById(2131362150)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
            }
        });
    }

    public static void setDayAlias(String string) {
        dayAlias = string;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected static boolean setPreferences2DB(Context context) {
        java.io.File file = context.getFilesDir();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("../shared_prefs/");
        stringBuilder.append(context.getPackageName());
        stringBuilder.append("_preferences.xml");
        java.io.File file2 = new java.io.File(file, stringBuilder.toString());
        if (myDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='preferences'", null).getCount() == 0) {
            myDatabase.execSQL("CREATE TABLE IF NOT EXISTS preferences (_id integer PRIMARY KEY AUTOINCREMENT,type integer,mykey VARCHAR,value text)");
        }
        try {
            int n;
            myDatabase.execSQL("DELETE FROM preferences");
            FileInputStream fileInputStream = new FileInputStream(file2);
            Node node = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse((InputStream)fileInputStream).getDocumentElement().getFirstChild();
            do {
                block14 : {
                    String string;
                    String string2;
                    block20 : {
                        Element element;
                        block15 : {
                            block16 : {
                                block19 : {
                                    block17 : {
                                        block18 : {
                                            n = 1;
                                            if (node == null) break;
                                            if (node.getNodeType() != n) break block14;
                                            element = (Element)node;
                                            string = "";
                                            String string3 = element.getNodeName();
                                            string2 = element.getAttribute("name");
                                            int n2 = -1;
                                            switch (string3.hashCode()) {
                                                case 97526364: {
                                                    if (!string3.equals((Object)"float")) break;
                                                    n2 = 3;
                                                    break;
                                                }
                                                case 64711720: {
                                                    if (!string3.equals((Object)"boolean")) break;
                                                    n2 = 1;
                                                    break;
                                                }
                                                case 3327612: {
                                                    if (!string3.equals((Object)"long")) break;
                                                    n2 = 4;
                                                    break;
                                                }
                                                case 104431: {
                                                    if (!string3.equals((Object)"int")) break;
                                                    n2 = 2;
                                                    break;
                                                }
                                                case -891985903: {
                                                    boolean bl = string3.equals((Object)"string");
                                                    if (!bl) break;
                                                    n2 = 0;
                                                    break;
                                                }
                                                default: {
                                                    break;
                                                }
                                            }
                                            if (n2 == 0) break block15;
                                            if (n2 == n) break block16;
                                            if (n2 == 2) break block17;
                                            if (n2 == 3) break block18;
                                            if (n2 != 4) break block19;
                                            string = element.getAttribute("value");
                                            n = 3;
                                            break block20;
                                        }
                                        string = element.getAttribute("value");
                                        break block20;
                                    }
                                    string = element.getAttribute("value");
                                }
                                n = 0;
                                break block20;
                            }
                            string = element.getAttribute("value");
                            n = 2;
                            break block20;
                        }
                        string = element.getTextContent();
                        n = 4;
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("INSERT INTO preferences(type,mykey,value) VALUES(");
                    stringBuilder2.append(n);
                    stringBuilder2.append(",'");
                    stringBuilder2.append(MyHelper.clean(string2));
                    stringBuilder2.append("','");
                    stringBuilder2.append(MyHelper.clean(string));
                    stringBuilder2.append("')");
                    String string4 = stringBuilder2.toString();
                    myDatabase.execSQL(string4);
                }
                node = node.getNextSibling();
            } while (true);
            return (boolean)n;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return false;
        }
        catch (SAXException sAXException) {
            sAXException.printStackTrace();
            return false;
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            return false;
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
            return false;
        }
    }

    public static void showDialog(Context context, String string, String string2) {
        Dialog dialog = new Dialog(context);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558489);
        TextView textView = (TextView)dialog.findViewById(2131363145);
        TextView textView2 = (TextView)dialog.findViewById(2131363144);
        textView.setText((CharSequence)string);
        textView2.setText((CharSequence)Html.fromHtml((String)string2));
        Button button = (Button)dialog.findViewById(2131362013);
        button.setText((CharSequence)context.getString(2131820750));
        Button button2 = (Button)dialog.findViewById(2131362012);
        button.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
            }
        });
        button2.setVisibility(8);
        button2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
            }
        });
        dialog.show();
    }

    public static void showLongToast(Context context, String string) {
        Toast.makeText((Context)context, (CharSequence)string, (int)1).show();
    }

    private static void showRateNShareDialog(final Activity activity, final String string, String string2, final FirebaseAnalytics firebaseAnalytics, String string3) {
        Dialog dialog = new Dialog((Context)activity);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558511);
        dialog.setCancelable(false);
        dialog.show();
        AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362351);
        TextView textView = (TextView)dialog.findViewById(2131363150);
        String string4 = string2.trim().length() != 0 ? "<big><b>Would you mind sharing your feeling with others?<b></big>" : "<big><b>Great satisfaction comes from sharing with others<b></big>";
        textView.setText((CharSequence)Html.fromHtml((String)string4));
        appCompatImageView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                Dialog.this.dismiss();
            }
        });
        AppCompatButton appCompatButton = (AppCompatButton)dialog.findViewById(2131362029);
        AppCompatButton appCompatButton2 = (AppCompatButton)dialog.findViewById(2131362049);
        appCompatButton.setText((CharSequence)activity.getString(2131821147));
        appCompatButton2.setText((CharSequence)activity.getString(2131821218));
        if (Build.VERSION.SDK_INT >= 21) {
            appCompatButton.setCompoundDrawablesWithIntrinsicBounds(AppCompatResources.getDrawable((Context)activity, (int)2131231100), null, null, null);
            appCompatButton2.setCompoundDrawablesWithIntrinsicBounds(AppCompatResources.getDrawable((Context)activity, (int)2131231098), null, null, null);
        }
        appCompatButton.setOnClickListener(new View.OnClickListener(){

            public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity activity, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                activity.startActivity(intent);
            }

            /*
             * Exception decompiling
             */
            public void onClick(View var1) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl54 : NEW : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        });
        appCompatButton2.setOnClickListener(new View.OnClickListener(){

            public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity activity2, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                activity2.startActivity(intent);
            }

            public void onClick(View view) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("https://play.google.com/store/apps/details?id=mate.bluetoothprint&referrer=utm_source%3Dshare%26utm_medium%3D");
                stringBuilder.append(String.this);
                String string = stringBuilder.toString();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("I make fully customized receipts to print on Bluetooth or USB Thermal Printer using this amazing app. Click below to download. \n\n");
                stringBuilder2.append(string);
                String string2 = stringBuilder2.toString();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.SUBJECT", "Bluetooth Print");
                intent.putExtra("android.intent.extra.TEXT", string2);
                18.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, Intent.createChooser((Intent)intent, null));
                Bundle bundle = new Bundle();
                bundle.putString("source", String.this);
                bundle.putString("rating", "share");
                Bundle bundle2 = new Bundle();
                bundle2.putInt("shared", 1);
                FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
                if (firebaseAnalytics2 != null) {
                    firebaseAnalytics2.logEvent("rating", bundle);
                    firebaseAnalytics.logEvent("rating_dialog", bundle2);
                }
            }
        });
    }

    public static void showShortToast(Context context, String string) {
        Toast.makeText((Context)context, (CharSequence)string, (int)0).show();
    }

    /*
     * Exception decompiling
     */
    public static Bitmap toGrayscale(Bitmap var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl52 : ALOAD_0 : trying to set 0 previously set to 1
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

    public static void upLoadFile(String string, String string2) {
        Calendar calendar = Calendar.getInstance();
        int n = calendar.get(5);
        int n2 = 1 + calendar.get(2);
        int n3 = calendar.get(10);
        int n4 = calendar.get(1);
        int n5 = calendar.get(12);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MyHelper.getMonth(n2));
        stringBuilder.append("_");
        stringBuilder.append(n);
        stringBuilder.append("_");
        stringBuilder.append(n4);
        stringBuilder.append("_");
        stringBuilder.append(n3);
        stringBuilder.append("_");
        stringBuilder.append(n5);
        stringBuilder.append(".db");
        String string3 = stringBuilder.toString();
        java.io.File file = new java.io.File(string);
        String string4 = MyHelper.getMimeType(string);
        File file2 = new File();
        file2.setName(string3);
        FileContent fileContent = new FileContent(string4, file);
        new Thread((Runnable)new $ExternalSyntheticLambda1((Drive.Builder)new Drive.Builder(new NetHttpTransport(), new JacksonFactory(), (HttpRequestInitializer)new GoogleCredential().setAccessToken(string2)).setApplicationName("BluetoothPrint"), file2, fileContent)).start();
    }

    public String getFilename() {
        java.io.File file = new java.io.File(Environment.getExternalStorageDirectory().getPath(), "MyFolder/Images");
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getAbsolutePath());
        stringBuilder.append("/");
        stringBuilder.append(System.currentTimeMillis());
        stringBuilder.append(".jpg");
        return stringBuilder.toString();
    }

    public static class ArabicWording {
        public boolean isArabic;
        public String word;

        public ArabicWording(String string, boolean bl) {
            this.word = string;
            this.isArabic = bl;
        }
    }

    private static class RTLContents {
        private String content;
        private long id;

        private RTLContents(long l, String string) {
            this.id = l;
            this.content = string;
        }

        static /* synthetic */ long access$200(RTLContents rTLContents) {
            return rTLContents.id;
        }

        static /* synthetic */ String access$300(RTLContents rTLContents) {
            return rTLContents.content;
        }
    }

    private static class RTLFields {
        private long newId;
        private long oldId;

        private RTLFields(long l, long l2) {
            this.oldId = l;
            this.newId = l2;
        }

        static /* synthetic */ long access$400(RTLFields rTLFields) {
            return rTLFields.oldId;
        }

        static /* synthetic */ long access$500(RTLFields rTLFields) {
            return rTLFields.newId;
        }
    }

    public static class RowContent {
        public int colPosition;
        public String content;

        public RowContent(int n, String string) {
            this.colPosition = n;
            this.content = string;
        }
    }

}

