/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.ClipData
 *  android.content.ClipboardManager
 *  android.content.ContentValues
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteConstraintException
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Matrix
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.AsyncTask
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.text.Html
 *  android.util.Log
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnLongClickListener
 *  android.view.Window
 *  android.widget.Button
 *  android.widget.TextView
 *  android.widget.Toast
 *  com.google.android.gms.tasks.OnCompleteListener
 *  com.google.android.gms.tasks.Task
 *  com.google.firebase.analytics.FirebaseAnalytics
 *  com.google.firebase.remoteconfig.FirebaseRemoteConfig
 *  com.google.zxing.BarcodeFormat
 *  com.google.zxing.MultiFormatWriter
 *  com.google.zxing.WriterException
 *  com.google.zxing.common.BitMatrix
 *  java.io.BufferedInputStream
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.PrintStream
 *  java.io.UnsupportedEncodingException
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.net.MalformedURLException
 *  java.net.URL
 *  java.net.URLDecoder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Calendar
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.Date
 *  java.util.LinkedHashMap
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 *  mate.bluetoothprint.Overview
 *  org.json.JSONObject
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mate.bluetoothprint.Bluetooth;
import mate.bluetoothprint.BrowserPrint;
import mate.bluetoothprint.Overview;
import mate.bluetoothprint.background.CodePagesCount;
import mate.bluetoothprint.background.PlainPrint;
import mate.bluetoothprint.constants.CodePages;
import mate.bluetoothprint.helpers.Advertisement;
import mate.bluetoothprint.helpers.Application;
import mate.bluetoothprint.helpers.MyBitmaps;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AdStatus;
import mate.bluetoothprint.interfaces.PrinterConnection;
import org.json.JSONObject;

public class BrowserPrint
extends Activity
implements PrinterConnection,
AdStatus {
    private static SharedPreferences pref;
    int REQUEST_CONNECT_DEVICE = 6;
    int REQUEST_ENABLE_BT = 4;
    String TABLE = "WEBPRINT";
    String TAG = "BrwPrint";
    boolean activityRunning = false;
    boolean appPurchased = false;
    boolean bitmapsInitialized = false;
    int browsePrintType = 2;
    boolean browserPrintEnabled = true;
    String charSet = "cp437";
    int codePageOption = 2;
    ArrayList<CodePagesCount> codePagesCounts = new ArrayList();
    int connectionType = 0;
    String country = "";
    String errMsg = "";
    String failResponseMsg = "";
    int interstialgap = 180;
    boolean isLocalHostUrl = false;
    boolean loadedAdsRequested = false;
    String localHostUrl = "";
    private FirebaseAnalytics mFirebaseAnalytics;
    SQLiteDatabase myDatabase = null;
    ArrayList<Entries> myEntries = new ArrayList();
    int paperWidth = 48;
    PlainPrint pp;
    boolean proceed2DownloadResponse = false;
    Dialog progressBarDialog;
    String queryParameters = "";
    int requestSaveData = 1;
    String respUrl = "";
    String separator = "ht3BDh";
    long templateId = -1L;
    int textSpecialEntries = 0;

    static /* synthetic */ void access$300(BrowserPrint browserPrint) {
        browserPrint.rateDialogExit();
    }

    private void addCodePageCount4Char(String string2, String string3, String string4) {
        if (string2.contains((CharSequence)string4)) {
            boolean bl;
            block3 : {
                for (int i = 0; i < this.codePagesCounts.size(); ++i) {
                    if (!((CodePagesCount)this.codePagesCounts.get((int)i)).code.equals((Object)string3)) continue;
                    int n = ((CodePagesCount)this.codePagesCounts.get((int)i)).count;
                    this.codePagesCounts.set(i, (Object)new CodePagesCount(string3, n + 1, false));
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            if (!bl) {
                this.codePagesCounts.add((Object)new CodePagesCount(string3, 1, false));
            }
            Collections.sort(this.codePagesCounts, (Comparator)new Comparator<CodePagesCount>(this){
                final /* synthetic */ BrowserPrint this$0;
                {
                    this.this$0 = browserPrint;
                }

                public int compare(CodePagesCount codePagesCount, CodePagesCount codePagesCount2) {
                    return codePagesCount2.count - codePagesCount.count;
                }
            });
        }
    }

    private void checkCodePage(long l, String string2) {
        String string3 = CodePages.remove437(string2);
        if (string3.trim().length() > 0 && l != -1L) {
            if (string3.length() > 10) {
                string3 = string3.substring(0, 9);
            }
            int n = string3.length();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" ");
            stringBuilder.append(n);
            Log.v((String)"CodePages", (String)stringBuilder.toString());
            for (int i = 0; i < n; ++i) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string3.charAt(i));
                stringBuilder2.append("");
                String string4 = stringBuilder2.toString();
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00f0\u00d0\u00ca\u00cb\u00c8\u0131\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00fe\u00de\u00da\u00db\u00d9\u00fd\u00dd\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp850", string4);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e3\u00e0\u00c1\u00e7\u00ea\u00ca\u00e8\u00cd\u00d4\u00ec\u00c3\u00c2\u00c9\u00c0\u00c8\u00f4\u00f5\u00f2\u00da\u00f9\u00cc\u00d5\u00dc\u00a2\u00a3\u00d9\u20a7\u00d3\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00d2\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp860", string4);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00c2\u00e0\u00b6\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u2017\u00c0\u00a7\u00c9\u00c8\u00ca\u00f4\u00cb\u00cf\u00fb\u00f9\u00a4\u00d4\u00dc\u00a2\u00a3\u00d9\u00db\u0192\u00a6\u00b4\u00f3\u00fa\u00a8\u00b8\u00b3\u00af\u00ce\u2310\u00ac\u00bd\u00bc\u00be\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp863", string4);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00a4\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp865", string4);
                this.addCodePageCount4Char("{|}~DEL\u20ac\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0160\u2039\u0152\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0161\u203a\u0153\u0178NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "cp1252", string4);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u016f\u0107\u00e7\u0142\u00eb\u0150\u0151\u00ee\u0179\u00c4\u0106\u00c9\u0139\u013a\u00f4\u00f6\u013d\u013e\u015a\u015b\u00d6\u00dc\u0164\u0165\u0141\u00d7\u010d\u00e1\u00ed\u00f3\u00fa\u0104\u0105\u017d\u017e\u0118\u0119\u00ac\u017a\u010c\u015f\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u011a\u015e\u2563\u2551\u2557\u255d\u017b\u017c\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u0102\u0103\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u0111\u0110\u010e\u00cb\u010f\u0147\u00cd\u00ce\u011b\u2518\u250c\u2588\u2584\u0162\u016e\u2580\u00d3\u00df\u00d4\u0143\u0144\u0148\u0160\u0161\u0154\u00da\u0155\u0170\u00fd\u00dd\u0163\u00b4\u02dd\u02db\u02c7\u02d8\u00a7\u00f7\u00b8\u00b0\u00a8\u02d9\u0171\u0158\u0159\u25a0", "cp852", string4);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00f0\u00d0\u00ca\u00cb\u00c8\u20ac\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00fe\u00de\u00da\u00db\u00d9\u00fd\u00dd\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp858", string4);
                this.addCodePageCount4Char("\u0402\u0403\u201a\u0453\u201e\u2026\u2020\u2021\u20ac\u2030\u0409\u2039\u040a\u040c\u040b\u040f\u0452\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u0459\u203a\u045a\u045c\u045b\u045fNBSP\u040e\u045e\u0408\u00a4\u0490\u00a6\u00a7\u0401\u00a9\u0404\u00ab\u00ac\u00ae\u0407\u00b0\u00b1\u0406\u0456\u0491\u00b5\u00b6\u00b7\u0451\u2116\u0454\u00bb\u0458\u0405\u0455\u0457\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f", "cp1251", string4);
                this.addCodePageCount4Char("\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f\u0401\u0451\u0404\u0454\u0407\u0457\u040e\u045e\u00b0\u2219\u00b7\u221a\u2116\u00a4\u25a0", "cp866", string4);
                this.addCodePageCount4Char("\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u00a2\u00a3\u00a5\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u05d0\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "cp862", string4);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u2030\u2039\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u203a\u0385\u0386\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00ab\u00ac\u00ae\u2015\u00b0\u00b1\u00b2\u00b3\u0384\u00b5\u00b6\u00b7\u0388\u0389\u038a\u00bb\u038c\u00bd\u038e\u038f\u0390\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03aa\u03ab\u03ac\u03ad\u03ae\u03af\u03b0\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c2\u03c3\u03c4\u03c5\u03c6\u03c7\u03c8\u03c9\u03ca\u03cb\u03cc\u03cd\u03ce", "cp1253", string4);
                this.addCodePageCount4Char("\u2302\u00b0\u00b7\u2219\u221a\u2592\u2500\u2502\u253c\u2524\u252c\u251c\u2534\u2510\u250c\u2514\u2518\u03b2\u221e\u03c6\u00b1\u00bd\u00bc\u2248\u00ab\u00bb\ufef7\ufef8\ufefb\ufefc\ufe82\u00a3\u00a4\ufe84\u20ac\ufe8e\ufe8f\ufe95\ufe99\u060c\ufe9d\ufea1\ufea5\u0660\u0661\u0662\u0663\u0664\u0665\u0666\u0667\u0668\u0669\ufed1\u061b\ufeb1\ufeb5\ufeb9\u061f\u00a2\ufe80\ufe81\ufe83\ufe85\ufeca\ufe8b\ufe8d\ufe91\ufe93\ufe97\ufe9b\ufe9f\ufea3\ufea7\ufea9\ufeab\ufead\ufeaf\ufeb3\ufeb7\ufebb\ufebf\ufec1\ufec5\ufecb\ufecf\u00a6\u00ac\u00f7\u00d7\ufec9\u0640\ufed3\ufed7\ufedb\ufedf\ufee3\ufee7\ufeeb\ufeed\ufeef\ufef3\ufebd\ufecc\ufece\ufecd\ufee1\ufe7d_\u0651\ufee5\ufee9\ufeec\ufef0\ufef2\ufed0\ufed5\ufef5\ufef6\ufedd\ufed9\ufef1\u25a0", "cp864", string4);
                this.addCodePageCount4Char("\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u03c5\u03c6\u03c7\u03c8\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03c9\u03ac\u03ad\u03ae\u03ca\u03af\u03cc\u03cd\u03cb\u03ce\u0386\u0388\u0389\u038a\u038c\u038e\u038f\u00b1\u2265\u2264\u03aa\u03ab\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp737", string4);
                this.addCodePageCount4Char("\u0106\u00fc\u00e9\u0101\u00e4\u0123\u00e5\u0107\u0142\u0113\u0156\u0157\u012b\u0179\u00c4\u00c5\u00c9\u00e6\u00c6\u014d\u00f6\u0122\u00a2\u015a\u015b\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u00a4\u0100\u012a\u00f3\u017b\u017c\u017a\u201d\u00a6\u00a9\u00ae\u00ac\u00bd\u00bc\u0141\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u0104\u010c\u0118\u0116\u2563\u2551\u2557\u255d\u012e\u0160\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u0172\u016a\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u017d\u0105\u010d\u0119\u0117\u012f\u0161\u0173\u016b\u017e\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u00d3\u00df\u014c\u0143\u00f5\u00d5\u00b5\u0144\u0136\u0137\u013b\u013c\u0146\u0112\u0145\u2019\u00b1\u201c\u00be\u00b6\u00a7\u00f7\u201e\u00b0\u2219\u00b7\u00b9\u00b3\u00b2\u25a0", "cp775", string4);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u0386\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u0388\u00c4\u0389\u038a\u038c\u00f4\u00f6\u038e\u00fb\u00f9\u038f\u00d6\u00dc\u03ac\u00a3\u03ad\u03ae\u03af\u03ca\u0390\u03cc\u03cd\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u00bd\u0398\u0399\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u039a\u039b\u039c\u039d\u2563\u2551\u2557\u255d\u039e\u039f\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u03a0\u03a1\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u2518\u250c\u2588\u2584\u03b4\u03b5\u2580\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u0384\u00b1\u03c5\u03c6\u03c7\u00a7\u03c8\u0385\u00b0\u00a8\u03c9\u03cb\u03b0\u03ce\u25a0", "cp851", string4);
                this.addCodePageCount4Char("\u0452\u0402\u0453\u0403\u0451\u0401\u0454\u0404\u0455\u0405\u0456\u0406\u0457\u0407\u0458\u0408\u0459\u0409\u045a\u040a\u045b\u040b\u045c\u040c\u045e\u040e\u045f\u040f\u044e\u042e\u044a\u042a\u0430\u0410\u0431\u0411\u0446\u0426\u0434\u0414\u0435\u0415\u0444\u0424\u0433\u0413\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u0445\u0425\u0438\u0418\u2563\u2551\u2557\u255d\u0439\u0419\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u043a\u041a\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u043b\u041b\u043c\u041c\u043d\u041d\u043e\u041e\u043f\u2518\u250c\u2588\u2584\u041f\u044f\u2580\u042f\u0440\u0420\u0441\u0421\u0442\u0422\u0443\u0423\u0436\u0416\u0432\u0412\u044c\u042c\u2116\u044b\u042b\u0437\u0417\u0448\u0428\u044d\u042d\u0449\u0429\u0447\u0427\u00a7\u25a0", "cp855", string4);
                this.addCodePageCount4Char("\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea\u00a3\u00d7\u20aa\u00ae\u00ac\u00bd\u00bc\u20ac\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u2518\u250c\u2588\u00a6\u2590\u2580\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u2022\u00b9\u00b3\u00b2\u25a0", "cp856", string4);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u0131\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u0130\u00d6\u00dc\u00f8\u00a3\u00d8\u015e\u015f\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u011e\u011f\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00ba\u00aa\u00ca\u00cb\u00c8\u20ac\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00d7\u00da\u00db\u00d9\u00ec\u00ff\u00af\u00b4\u00b1\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp857", string4);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00d0\u00f0\u00de\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00fe\u00fb\u00dd\u00fd\u00d6\u00dc\u00f8\u00a3\u00d8\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00c1\u00cd\u00d3\u00da\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp861", string4);
                this.addCodePageCount4Char("\u0386\u20ac\u00b7\u00ac\u00a6\u2018\u2019\u0388\u2015\u0389\u038a\u03aa\u038c\u038e\u03ab\u00a9\u038f\u00b2\u00b3\u03ac\u00a3\u03ad\u03ae\u03af\u03ca\u0390\u03cc\u03cd\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u00bd\u0398\u0399\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u039a\u039b\u039c\u039d\u2563\u2551\u2557\u255d\u039e\u039f\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u03a0\u03a1\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u2518\u250c\u2588\u2584\u03b4\u03b5\u2580\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u0384\u00b1\u03c5\u03c6\u03c7\u00a7\u03c8\u0385\u00b0\u00a8\u03c9\u03cb\u03b0\u03ce\u25a0", "cp869", string4);
                this.addCodePageCount4Char("\u0e01\u0e02\u0e03\u0159\u0e05\u0e06\u0e07\u0e08\u0e09\u0e0a\u0e0b\u0e0c\u0e0d\u0e0e\u0e0f\u0e10\u0e11\u0e12\u0e13\u0e14\u0e15\u0e16\u0e17\u0e18\u0e19\u0e1a\u0e1b\u0e1c\u0e1d\u0e1e\u0e1f\u0e20\u0e21\u0e22\u0e23\u0e24\u0e25\u0e26\u0e27\u0e28\u0e29\u0e2a\u0e2b\u0e2c\u0e2d\u0e2e\u0e2f\u0e30\u25cc\u0e31\u0e32\u0e33\u25cc\u0e34\u25cc\u0e35\u25cc\u0e36\u25cc\u0e37\u25cc\u0e38\u25cc\u0e39\u25cc\u0e3a\u25cc\u0e49\ufe00\u25cc\u0e4a\ufe00\u25cc\u0e4b\ufe00\u25cc\u0e4c\ufe00\u0e3f\u0e40\u0e41\u0e42\u0e43\u0e44\u0e45\u0e46\u25cc\u0e47\u25cc\u0e48\u25cc\u0e49\u25cc\u0e4a\u25cc\u0e4b\u25cc\u0e4c\u25cc\u0e4d\u25cc\u0e4e\u0e4f\u0e50\u0e51\u0e52\u0e53\u0e54\u0e55\u0e56\u0e57\u0e58\u0e59\u0e5a\u0e5b\u00a2\u00ac\u00a6", "cp874", string4);
                this.addCodePageCount4Char("\u20ac\u201a\u201e\u2026\u2020\u2021\u2030\u0160\u2039\u015a\u0164\u017d\u0179\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u0161\u203a\u015b\u0165\u017e\u017aNBSP\u02c7\u02d8\u0141\u00a4\u0104\u00a6\u00a7\u00a8\u00a9\u015e\u00ab\u00ac\u00ae\u017b\u00b0\u00b1\u02db\u0142\u00b4\u00b5\u00b6\u00b7\u00b8\u0105\u015f\u00bb\u013d\u02dd\u013e\u017c\u0154\u00c1\u00c2\u0102\u00c4\u0139\u0106\u00c7\u010c\u00c9\u0118\u00cb\u011a\u00cd\u00ce\u010e\u0110\u0143\u0147\u00d3\u00d4\u0150\u00d6\u00d7\u0158\u016e\u00da\u0170\u00dc\u00dd\u0162\u00df\u0155\u00e1\u00e2\u0103\u00e4\u013a\u0107\u00e7\u010d\u00e9\u0119\u00eb\u011b\u00ed\u00ee\u010f\u0111\u0144\u0148\u00f3\u00f4\u0151\u00f6\u00f7\u0159\u016f\u00fa\u0171\u00fc\u00fd\u0163\u02d9", "cp1250", string4);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0160\u2039\u0152\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0161\u203a\u0153\u0178NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u011e\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u0130\u015e\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u011f\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u0131\u015f\u00ff", "cp1254", string4);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u2039\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u203aNBSP\u00a1\u00a2\u00a3\u20aa\u00a5\u00a6\u00a7\u00a8\u00a9\u00d7\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00f7\u00bb\u00bc\u00bd\u00be\u00bf \u05b0 \u05b1 \u05b2 \u05b3 \u05b4 \u05b5 \u05b6 \u05b7 \u05b8 \u05b9 \u05ba \u05bb \u05bc \u05bd\u05be \u05bf \u05c0 \u05c1 \u05c2\u05c3\u05f0\u05f1\u05f2\u05f3\u05f4\u05d0\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "cp1255", string4);
                this.addCodePageCount4Char("\u20ac\u067e\u201a\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0679\u2039\u0152\u0686\u0698\u0688\u06af\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u06a9\u2122\u0691\u203a\u0153ZWNJZWJ\u06baNBSP\u060c\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u06be\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u061b\u00bb\u00bc\u00bd\u00be\u061f\u06c1\u0621\u0622\u0623\u0624\u0625\u0626\u0627\u0628\u0629\u062a\u062b\u062c\u062d\u062e\u062f\u0630\u0631\u0632\u0633\u0634\u0635\u0636\u00d7\u0637\u0638\u0639\u063a\u0640\u0641\u0642\u0643\u00e0\u0644\u00e2\u0645\u0646\u0647\u0648\u00e7\u00e8\u00e9\u00ea\u00eb\u0649\u064a\u00ee\u00ef\u064d \u064e\u00f4\u0650\u00f7\u0651\u00f9\u0652\u00fb\u00fc", "cp1256", string4);
                this.addCodePageCount4Char("\u20ac\u201a\u201e\u2026\u2020\u2021\u2030\u2039\u00a8\u02c7\u00b8\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u203a\u00af\u02dbNBSP\u00a2\u00a3\u00a4\u00a7\u00d8\u00a9\u0156\u00ab\u00ac\u00ae\u00c6\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00f8\u00b9\u0157\u00bb\u00bc\u00bd\u00be\u00e6\u0104\u012e\u0100\u0106\u00c4\u00c5\u0118\u0112\u010c\u00c9\u0179\u0116\u0122\u0136\u012a\u013b\u0160\u0143\u0145\u00d3\u014c\u00d5\u00d6\u00d7\u0172\u0141\u015a\u016a\u00dc\u017b\u017d\u00df\u0105\u012f\u0101\u0107\u00e4\u00e5\u0119\u0113\u010d\u00e9\u017a\u0117\u0123\u0137\u012b\u013c\u0161\u0144\u0146\u00f3\u014d\u00f5\u00f6\u00f7\u0173\u0142\u015b\u016b\u00fc\u017c\u017e", "cp1257", string4);
                this.addCodePageCount4Char("\u20ac\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0152\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0153NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u0102\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cd\u00ce\u00cf\u0110\u00d1\u00d3\u00d4\u01a0\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u01af\u00df\u00e0\u00e1\u00e2\u0103\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ed\u00ee\u00ef\u0111\u00f1\u00f3\u00f4\u01a1\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u01b0\u20ab\u00ff", "cp1258", string4);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "ISO-8859-1", string4);
                this.addCodePageCount4Char("\u0104\u02d8\u0141\u00a4\u013d\u015a\u00a7\u00a8\u0160\u015e\u0164\u0179\u017d\u017b\u00b0\u0105\u02db\u0142\u00b4\u013e\u015b\u02c7\u00b8\u0161\u015f\u0165\u017a\u02dd\u017e\u017c\u0154\u00c1\u00c2\u0102\u00c4\u0139\u0106\u00c7\u010c\u00c9\u0118\u00cb\u011a\u00cd\u00ce\u010e\u0110\u0143\u0147\u00d3\u00d4\u0150\u00d6\u00d7\u0158\u016e\u00da\u0170\u00dc\u00dd\u0162\u00df\u0155\u00e1\u00e2\u0103\u00e4\u013a\u0107\u00e7\u010d\u00e9\u0119\u00eb\u011b\u00ed\u00ee\u010f\u0111\u0144\u0148\u00f3\u00f4\u0151\u00f6\u00f7\u0159\u016f\u00fa\u0171\u00fc\u00fd\u0163", "ISO-8859-2", string4);
                this.addCodePageCount4Char("\u0126\u02d8\u00a3\u00a4\u00a7\u00a8\u0130\u015e\u011e\u0134\u00b0\u0127\u00b2\u00b3\u00b4\u00b5\u0125\u00b7\u00b8\u0131\u015f\u011f\u0135\u00bd\u00c0\u00c1\u00c2\u010a\u0108\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d2\u00d3\u00d4\u0120\u00d6\u00d7\u011c\u00d9\u00da\u00db\u00dc\u016c\u015c\u00df\u00e0\u00e1\u00e2\u010b\u0109\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f2\u00f3\u00f4\u0121\u00f6\u00f7\u011d\u00f9\u00fa\u00fb\u00fc\u016d\u015d", "ISO-8859-3", string4);
                this.addCodePageCount4Char("\u0104\u0138\u0156\u00a4\u0128\u013b\u00a7\u00a8\u0160\u0112\u0122\u0166\u017d\u00af\u00b0\u0105\u02db\u0157\u00b4\u0129\u013c\u02c7\u00b8\u0161\u0113\u0123\u0167\u014a\u017e\u014b\u0100\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u012e\u010c\u00c9\u0118\u00cb\u0116\u00cd\u00ce\u012a\u0110\u0145\u014c\u0136\u00d4\u00d5\u00d6\u00d7\u00d8\u0172\u00da\u00db\u00dc\u0168\u016a\u00df\u0101\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u012f\u010d\u00e9\u0119\u00eb\u0117\u00ed\u00ee\u012b\u0111\u0146\u014d\u0137\u00f4\u00f5\u00f6\u00f7\u00f8\u0173\u00fa\u00fb\u00fc\u0169\u016b\u02d9", "ISO-8859-4", string4);
                this.addCodePageCount4Char(" \u0401\u0402\u0403\u0404\u0405\u0406\u0407\u0408\u0409\u040a\u040b\u040c\u040e\u040f\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f\u2116\u0451\u0452\u0453\u0454\u0455\u0456\u0457\u0458\u0459\u045a\u045b\u045c\u00a7\u045e\u045f", "ISO-8859-5", string4);
                this.addCodePageCount4Char("\u0660\u0661\u0662\u0663\u0664\u0665\u0666\u0667\u0668\u0669\u00a4\u061b\u061f\u0622\u0623\u0624\u0625\u0626\u0627\u0628\u0629\u062a\u062b\u062c\u062d\u062e\u062f\u0630\u0631\u0632\u0633\u0634\u0635\u0636\u0637\u0638\u0639\u063a\u0640\u0641\u0642\u0643\u0644\u0645\u0646\u0647\u0648\u0649\u064a\u25cc\u064b\u25cc\u064c\u25cc\u064d\u25cc\u064e\u25cc\u064f\u25cc\u0650\u25cc\u0651\u25cc\u0652", "ISO-8859-6", string4);
                this.addCodePageCount4Char("\u00a3\u20ac\u20af\u00a6\u00a7\u00a8\u00a9\u037a\u00ab\u00ac\u2015\u00b0\u00b1\u00b2\u00b3\u0384\u0385\u0386\u00b7\u0388\u0389\u038a\u00bb\u038c\u00bd\u038e\u038f\u0390\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03aa\u03ab\u03ac\u03ad\u03ae\u03af\u03b0\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c2\u03c3\u03c4\u03c5\u03c6\u03c7\u03c8\u03c9\u03ca\u03cb\u03cc\u03cd\u03ce", "ISO-8859-7", string4);
                this.addCodePageCount4Char("\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00d7\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00f7\u00bb\u00bc\u00bd\u00be\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "ISO-8859-8", string4);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u011e\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u0130\u015e\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u011f\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u0131\u015f\u00ff", "ISO-8859-9", string4);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u20ac\u00a5\u0160\u00a7\u0161\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u017d\u00b5\u00b6\u00b7\u017e\u00b9\u00ba\u00bb\u0152\u0153\u0178\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "ISO-8859-15", string4);
            }
            String string5 = this.codePagesCounts.size() > 0 ? ((CodePagesCount)this.codePagesCounts.get((int)0)).code : "cp437";
            if (string5.equals((Object)"cp850")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder3.append(2);
                stringBuilder3.append(",enocding='");
                stringBuilder3.append(string5);
                stringBuilder3.append("' WHERE _id=");
                stringBuilder3.append(l);
                sQLiteDatabase.execSQL(stringBuilder3.toString());
                return;
            }
            if (string5.equals((Object)"cp860")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder4.append(3);
                stringBuilder4.append(",enocding='");
                stringBuilder4.append(string5);
                stringBuilder4.append("' WHERE _id=");
                stringBuilder4.append(l);
                sQLiteDatabase.execSQL(stringBuilder4.toString());
                return;
            }
            if (string5.equals((Object)"cp863")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder5.append(4);
                stringBuilder5.append(",enocding='");
                stringBuilder5.append(string5);
                stringBuilder5.append("' WHERE _id=");
                stringBuilder5.append(l);
                sQLiteDatabase.execSQL(stringBuilder5.toString());
                return;
            }
            if (string5.equals((Object)"cp865")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder6.append(5);
                stringBuilder6.append(",enocding='");
                stringBuilder6.append(string5);
                stringBuilder6.append("' WHERE _id=");
                stringBuilder6.append(l);
                sQLiteDatabase.execSQL(stringBuilder6.toString());
                return;
            }
            if (string5.equals((Object)"cp1252")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder7.append(16);
                stringBuilder7.append(",enocding='");
                stringBuilder7.append(string5);
                stringBuilder7.append("' WHERE _id=");
                stringBuilder7.append(l);
                sQLiteDatabase.execSQL(stringBuilder7.toString());
                return;
            }
            if (string5.equals((Object)"cp852")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder8.append(18);
                stringBuilder8.append(",enocding='");
                stringBuilder8.append(string5);
                stringBuilder8.append("' WHERE _id=");
                stringBuilder8.append(l);
                sQLiteDatabase.execSQL(stringBuilder8.toString());
                return;
            }
            if (string5.equals((Object)"cp858")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder9.append(19);
                stringBuilder9.append(",enocding='");
                stringBuilder9.append(string5);
                stringBuilder9.append("' WHERE _id=");
                stringBuilder9.append(l);
                sQLiteDatabase.execSQL(stringBuilder9.toString());
                return;
            }
            if (!this.country.equals((Object)"CN") && !this.country.equals((Object)"CHN")) {
                this.checkUncommonEncoding(string3, l, true);
            }
        }
    }

    private void checkCountryInfo(String string2, String string3) {
        String string4 = pref.getString("country", "");
        String string5 = pref.getString("countryinfo", "");
        String string6 = pref.getString("countryinforparam", "");
        if (!string5.equals((Object)string2) || !string6.equals((Object)string3) || string4.equals((Object)"")) {
            new Thread(new Runnable(this, string2, string3){
                final /* synthetic */ BrowserPrint this$0;
                final /* synthetic */ String val$countryinfo;
                final /* synthetic */ String val$countryinforparam;
                {
                    this.this$0 = browserPrint;
                    this.val$countryinfo = string2;
                    this.val$countryinforparam = string3;
                }

                public void run() {
                    JSONObject jSONObject = new mate.bluetoothprint.background.ServerConnection().connectGet(this.val$countryinfo);
                    if (jSONObject != null && jSONObject.has(this.val$countryinforparam)) {
                        try {
                            SharedPreferences.Editor editor = BrowserPrint.access$000().edit();
                            editor.putString("country", jSONObject.getString(this.val$countryinforparam));
                            editor.putString("countryinfo", this.val$countryinfo);
                            editor.putString("countryinforparam", this.val$countryinforparam);
                            editor.apply();
                            return;
                        }
                        catch (org.json.JSONException jSONException) {
                            jSONException.printStackTrace();
                        }
                    }
                }
            }).start();
        }
    }

    private void checkUncommonEncoding(String string2, long l, boolean bl) {
        for (int i = 0; i < this.codePagesCounts.size(); ++i) {
            if (((CodePagesCount)this.codePagesCounts.get((int)i)).checked) continue;
            String string3 = ((CodePagesCount)this.codePagesCounts.get((int)i)).code;
            int n = ((CodePagesCount)this.codePagesCounts.get((int)i)).count;
            SharedPreferences sharedPreferences = pref;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("enc-");
            stringBuilder.append(string3);
            int n2 = sharedPreferences.getInt(stringBuilder.toString(), 0);
            if (n2 == 10000) {
                this.codePagesCounts.set(i, (Object)new CodePagesCount(string3, n, true));
                continue;
            }
            if (n2 <= 0) continue;
            this.codePagesCounts.set(i, (Object)new CodePagesCount(string3, n, true));
            SQLiteDatabase sQLiteDatabase = this.myDatabase;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UPDATE savedentries SET codepagenumber=");
            stringBuilder2.append(n2);
            stringBuilder2.append(",enocding='");
            stringBuilder2.append(string3);
            stringBuilder2.append("' WHERE _id=");
            stringBuilder2.append(l);
            sQLiteDatabase.execSQL(stringBuilder2.toString());
            return;
        }
    }

    private Bitmap createBarcodeBitmap(String string2, int n, int n2) throws WriterException {
        BitMatrix bitMatrix = new MultiFormatWriter().encode(Uri.encode((String)string2), BarcodeFormat.CODE_128, n, 1);
        int n3 = bitMatrix.getWidth();
        Bitmap bitmap = Bitmap.createBitmap((int)n3, (int)n2, (Bitmap.Config)Bitmap.Config.ARGB_8888);
        for (int i = 0; i < n3; ++i) {
            int[] arrn = new int[n2];
            int n4 = bitMatrix.get(i, 0) ? -16777216 : -1;
            Arrays.fill((int[])arrn, (int)n4);
            bitmap.setPixels(arrn, 0, 1, i, 0, 1, n2);
        }
        return bitmap;
    }

    private long getTemplateId() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.TABLE);
        try {
            long l = this.myDatabase.insertOrThrow("savedlist", null, contentValues);
            return l;
        }
        catch (SQLiteConstraintException sQLiteConstraintException) {
            return -1L;
        }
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

    private void loadAdvertisement() {
        this.loadedAdsRequested = true;
        if (pref.getString("bradtype", "0").equals((Object)"2")) {
            Advertisement.checkRefreshAds(this);
        }
        this.createProgressDialog();
    }

    private void rateDialogExit() {
        int n = pref.getInt("appasked2ratecount", 0);
        long l = pref.getLong("lastshowed2ratetime", 0L);
        long l2 = new Date().getTime() - l;
        Calendar calendar = Calendar.getInstance();
        int n2 = calendar.get(5);
        int n3 = 1 + calendar.get(2);
        int n4 = calendar.get(1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n4);
        stringBuilder.append("-");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n3));
        stringBuilder.append("-");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n2));
        String string2 = stringBuilder.toString();
        boolean bl = n < 5 && (l == 0L || l2 > 1692000000L) && !pref.getString("lastshowed2ratedate", "").equals((Object)string2);
        if (bl) {
            SharedPreferences.Editor editor = pref.edit();
            editor.putInt("appasked2ratecount", n + 1);
            editor.putString("lastshowed2ratedate", string2);
            editor.putLong("lastshowed2ratetime", new Date().getTime());
            editor.apply();
            MyHelper.rateApp(this, "BrowserPrint", this.mFirebaseAnalytics);
            return;
        }
        this.finish();
    }

    private void requestRuntimePermission(String string2, int n) {
        this.requestPermissions(new String[]{string2}, n);
    }

    private void setLoadingInterStitial() {
        long l = pref.getLong("lastadsrefreshed", 0L);
        if (l == 0L) {
            Advertisement.loadInterstitialAd(true);
            return;
        }
        if (new Date().getTime() - l > (long)(1000 * Application.getInterstitialGap())) {
            Advertisement.loadInterstitialAd(true);
        }
    }

    public static Map<String, List<String>> splitQuery(URL uRL) throws UnsupportedEncodingException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String string2 : uRL.getQuery().split("&")) {
            int n;
            int n2;
            int n3 = string2.indexOf("=");
            String string3 = n3 > 0 ? URLDecoder.decode((String)string2.substring(0, n3), (String)"UTF-8") : string2;
            if (!linkedHashMap.containsKey((Object)string3)) {
                linkedHashMap.put((Object)string3, (Object)new LinkedList());
            }
            String string4 = n3 > 0 && (n = string2.length()) > (n2 = n3 + 1) ? URLDecoder.decode((String)string2.substring(n2), (String)"UTF-8") : null;
            ((List)linkedHashMap.get((Object)string3)).add(string4);
        }
        return linkedHashMap;
    }

    @Override
    public void adsRefreshed(boolean bl) {
        if (pref.getString("bradtype", "0").equals((Object)"2")) {
            this.setLoadingInterStitial();
        }
    }

    @Override
    public void connected(boolean bl) {
        if (bl) {
            this.printData();
            return;
        }
        Bluetooth.disconnect();
        if (this.activityRunning) {
            this.finish();
        }
    }

    protected void createProgressDialog() {
        if (this.progressBarDialog == null) {
            Dialog dialog = new Dialog((Context)this);
            dialog.getWindow().requestFeature(1);
            dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
            dialog.setContentView(2131558525);
            dialog.setCancelable(false);
            this.progressBarDialog = dialog;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    boolean downloadFile(String string2, File file) throws IOException {
        void var7_12;
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        block20 : {
            FileOutputStream fileOutputStream2;
            block17 : {
                block25 : {
                    block22 : {
                        BufferedInputStream bufferedInputStream2;
                        block24 : {
                            block21 : {
                                void var9_15;
                                block23 : {
                                    block19 : {
                                        block18 : {
                                            bufferedInputStream2 = null;
                                            bufferedInputStream = new BufferedInputStream(new URL(string2).openStream());
                                            fileOutputStream2 = new FileOutputStream(file);
                                            try {
                                                int n;
                                                byte[] arrby = new byte[1024];
                                                while ((n = bufferedInputStream.read(arrby, 0, 1024)) != -1) {
                                                    fileOutputStream2.write(arrby, 0, n);
                                                    System.out.println(n);
                                                }
                                            }
                                            catch (Throwable throwable) {
                                                break block17;
                                            }
                                            catch (IOException iOException) {
                                                break block18;
                                            }
                                            catch (MalformedURLException malformedURLException) {
                                                break block19;
                                            }
                                            bufferedInputStream.close();
                                            fileOutputStream2.close();
                                            return true;
                                            catch (Throwable throwable) {
                                                fileOutputStream = null;
                                                break block20;
                                            }
                                            catch (IOException iOException) {
                                                fileOutputStream2 = null;
                                            }
                                        }
                                        bufferedInputStream2 = bufferedInputStream;
                                        break block23;
                                        catch (MalformedURLException malformedURLException) {
                                            fileOutputStream2 = null;
                                        }
                                    }
                                    bufferedInputStream2 = bufferedInputStream;
                                    break block24;
                                    catch (Throwable throwable) {
                                        fileOutputStream = null;
                                        bufferedInputStream = null;
                                        break block20;
                                    }
                                    catch (IOException iOException) {
                                        fileOutputStream2 = null;
                                    }
                                }
                                var9_15.printStackTrace();
                                if (bufferedInputStream2 == null) break block21;
                                bufferedInputStream2.close();
                            }
                            if (fileOutputStream2 == null) return false;
                            break block25;
                            catch (MalformedURLException malformedURLException) {
                                fileOutputStream2 = null;
                            }
                        }
                        try {
                            void var6_19;
                            var6_19.printStackTrace();
                            if (bufferedInputStream2 == null) break block22;
                        }
                        catch (Throwable throwable) {
                            bufferedInputStream = bufferedInputStream2;
                        }
                        bufferedInputStream2.close();
                    }
                    if (fileOutputStream2 == null) return false;
                }
                fileOutputStream2.close();
                return false;
            }
            fileOutputStream = fileOutputStream2;
        }
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        if (fileOutputStream == null) throw var7_12;
        fileOutputStream.close();
        throw var7_12;
    }

    public String getRTLContent(int n) {
        SQLiteDatabase sQLiteDatabase = this.myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT content FROM rtltoltrcontent WHERE entriesid=");
        stringBuilder.append(n);
        Cursor cursor = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
        String string2 = cursor.moveToFirst() ? cursor.getString(cursor.getColumnIndex("content")) : "";
        cursor.close();
        return string2;
    }

    public Bitmap getResizedBitmap(Bitmap bitmap) {
        int n = Math.round((float)(8 * this.paperWidth));
        int n2 = bitmap.getWidth();
        int n3 = bitmap.getHeight();
        if (n2 == n) {
            return bitmap;
        }
        if (n2 < n && n2 > 16) {
            int n4 = n2 % 8;
            if (n4 != 0) {
                int n5 = n2 - n4;
                int n6 = n5 * n3 / n2;
                float f2 = (float)n5 / (float)n2;
                float f3 = (float)n6 / (float)n3;
                Matrix matrix = new Matrix();
                matrix.postScale(f2, f3);
                Bitmap bitmap2 = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n2, (int)n3, (Matrix)matrix, (boolean)false);
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return bitmap2;
            }
        } else if (n2 > 16) {
            int n7 = n * n3 / n2;
            float f4 = (float)n / (float)n2;
            float f5 = (float)n7 / (float)n3;
            Matrix matrix = new Matrix();
            matrix.postScale(f4, f5);
            Bitmap bitmap3 = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n2, (int)n3, (Matrix)matrix, (boolean)false);
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return bitmap3;
        }
        return bitmap;
    }

    /*
     * Exception decompiling
     */
    protected void onActivityResult(int var1, int var2, Intent var3) {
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

    /*
     * Exception decompiling
     */
    protected void onCreate(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl235.1 : LDC_W : trying to set 1 previously set to 0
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

    public void onDestroy() {
        super.onDestroy();
    }

    protected void onPause() {
        super.onPause();
        this.activityRunning = false;
    }

    public void onRequestPermissionsResult(int n, String[] arrstring, int[] arrn) {
        super.onRequestPermissionsResult(n, arrstring, arrn);
        if (arrn.length > 0) {
            if (arrn[0] == 0) {
                if (n == this.requestSaveData) {
                    new AsyncTask<String, Void, Boolean>(this.respUrl){
                        String failResponse = "";
                        JSONObject myjsonResponse;
                        String responseUrl = "";
                        {
                            this.responseUrl = string2;
                            BrowserPrint.this.myEntries.clear();
                        }

                        /*
                         * Exception decompiling
                         */
                        protected /* varargs */ Boolean doInBackground(String ... var1) {
                            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl823 : ICONST_0 : trying to set 1 previously set to 0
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

                        protected void onPostExecute(Boolean bl) {
                            if (bl.booleanValue() && BrowserPrint.this.activityRunning) {
                                if (BrowserPrint.this.myEntries.size() == 0) {
                                    BrowserPrint browserPrint = BrowserPrint.this;
                                    browserPrint.showDialog(browserPrint.getString(2131820735), BrowserPrint.this.getString(2131820963), true);
                                    return;
                                }
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("DELETE FROM savedlist WHERE name='");
                                stringBuilder.append(BrowserPrint.this.TABLE);
                                stringBuilder.append("'");
                                String string2 = stringBuilder.toString();
                                BrowserPrint.this.myDatabase.execSQL(string2);
                                BrowserPrint browserPrint = BrowserPrint.this;
                                browserPrint.saveEntriesNOpen(browserPrint.myEntries);
                                if (BrowserPrint.this.textSpecialEntries > 0) {
                                    MyBitmaps.setBitmaps();
                                }
                                if (BrowserPrint.this.browsePrintType == 2) {
                                    new Handler().postDelayed(new Runnable(){

                                        public void run() {
                                            BrowserPrint.this.printData();
                                        }
                                    }, (long)(2000 * BrowserPrint.this.textSpecialEntries));
                                    return;
                                }
                                Intent intent = new Intent((Context)BrowserPrint.this, Overview.class);
                                intent.putExtra("actcode", "9");
                                intent.putExtra("listid", BrowserPrint.this.templateId);
                                BrowserPrint.this.startActivity(intent);
                                new Handler().postDelayed(new Runnable(){

                                    public void run() {
                                        BrowserPrint.this.finish();
                                    }
                                }, (long)(2000 * BrowserPrint.this.textSpecialEntries));
                                return;
                            }
                            if (BrowserPrint.this.activityRunning) {
                                final Dialog dialog = new Dialog((Context)BrowserPrint.this);
                                dialog.getWindow().requestFeature(1);
                                dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                                dialog.setContentView(2131558467);
                                TextView textView = (TextView)dialog.findViewById(2131362829);
                                TextView textView2 = (TextView)dialog.findViewById(2131362828);
                                textView.setText((CharSequence)BrowserPrint.this.getString(2131820735));
                                String string3 = BrowserPrint.this.failResponseMsg.trim().length() == 0 ? BrowserPrint.this.getString(2131821099) : BrowserPrint.this.failResponseMsg;
                                textView2.setText((CharSequence)Html.fromHtml((String)string3));
                                textView2.setOnLongClickListener(new View.OnLongClickListener(){

                                    public boolean onLongClick(View view) {
                                        if (GetResponseFromServer.this.myjsonResponse != null) {
                                            GetResponseFromServer.this.myjsonResponse.toString();
                                        }
                                        ClipboardManager clipboardManager = (ClipboardManager)BrowserPrint.this.getSystemService("clipboard");
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append(GetResponseFromServer.this.failResponse);
                                        stringBuilder.append("\n");
                                        stringBuilder.append(BrowserPrint.this.errMsg);
                                        clipboardManager.setPrimaryClip(ClipData.newPlainText((CharSequence)"Dev Assist", (CharSequence)stringBuilder.toString()));
                                        Toast.makeText((Context)BrowserPrint.this, (CharSequence)"Error response copied", (int)0).show();
                                        return false;
                                    }
                                });
                                Button button = (Button)dialog.findViewById(2131361943);
                                button.setText((CharSequence)"Close");
                                Button button2 = (Button)dialog.findViewById(2131361942);
                                button.setOnClickListener(new View.OnClickListener(){

                                    public void onClick(View view) {
                                        dialog.dismiss();
                                        BrowserPrint.this.finish();
                                    }
                                });
                                button2.setVisibility(8);
                                button2.setOnClickListener(new View.OnClickListener(){

                                    public void onClick(View view) {
                                        dialog.dismiss();
                                    }
                                });
                                dialog.show();
                            }
                        }

                        protected void onPreExecute() {
                        }

                        protected /* varargs */ void onProgressUpdate(Void ... arrvoid) {
                        }

                    }.execute((Object[])new String[0]);
                    return;
                }
            } else {
                Toast.makeText((Context)this.getApplicationContext(), (CharSequence)this.getString(2131820983), (int)0).show();
            }
        }
    }

    protected void onResume() {
        super.onResume();
        this.activityRunning = true;
    }

    /*
     * Exception decompiling
     */
    protected void printData() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl689 : ALOAD : trying to set 1 previously set to 0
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
     * Exception decompiling
     */
    String run(String var1) throws IOException {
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

    /*
     * Exception decompiling
     */
    public void saveEntriesNOpen(ArrayList<Entries> var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl653.1 : IINC : trying to set 1 previously set to 0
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

    protected void showDialog(String string2, String string3, boolean bl) {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558467);
        TextView textView = (TextView)dialog.findViewById(2131362829);
        TextView textView2 = (TextView)dialog.findViewById(2131362828);
        textView.setText((CharSequence)string2);
        textView2.setText((CharSequence)Html.fromHtml((String)string3));
        Button button = (Button)dialog.findViewById(2131361943);
        button.setText((CharSequence)"Close");
        Button button2 = (Button)dialog.findViewById(2131361942);
        button.setOnClickListener(new View.OnClickListener(this, dialog, bl){
            final /* synthetic */ BrowserPrint this$0;
            final /* synthetic */ Dialog val$dialog;
            final /* synthetic */ boolean val$exitAfterShowing;
            {
                this.this$0 = browserPrint;
                this.val$dialog = dialog;
                this.val$exitAfterShowing = bl;
            }

            public void onClick(View view) {
                this.val$dialog.dismiss();
                if (this.val$exitAfterShowing) {
                    this.this$0.finish();
                }
            }
        });
        button2.setVisibility(8);
        button2.setOnClickListener(new View.OnClickListener(this, dialog){
            final /* synthetic */ BrowserPrint this$0;
            final /* synthetic */ Dialog val$dialog;
            {
                this.this$0 = browserPrint;
                this.val$dialog = dialog;
            }

            public void onClick(View view) {
                this.val$dialog.dismiss();
            }
        });
        dialog.show();
    }

}

