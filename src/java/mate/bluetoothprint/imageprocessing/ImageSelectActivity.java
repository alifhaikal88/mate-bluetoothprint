/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.Matrix
 *  android.graphics.Paint
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.Rect
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.text.Editable
 *  android.text.InputFilter
 *  android.text.InputFilter$LengthFilter
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.Button
 *  android.widget.CheckBox
 *  android.widget.EditText
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.RadioButton
 *  android.widget.RadioGroup
 *  android.widget.RelativeLayout
 *  android.widget.SeekBar
 *  android.widget.SeekBar$OnSeekBarChangeListener
 *  android.widget.TextView
 *  androidx.appcompat.widget.AppCompatImageButton
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.core.content.ContextCompat
 *  com.google.android.gms.tasks.Continuation
 *  com.google.android.gms.tasks.OnFailureListener
 *  com.google.android.gms.tasks.OnSuccessListener
 *  com.google.android.gms.tasks.Task
 *  com.google.firebase.analytics.FirebaseAnalytics
 *  com.google.firebase.functions.FirebaseFunctions
 *  com.google.firebase.functions.HttpsCallableReference
 *  com.google.firebase.functions.HttpsCallableResult
 *  com.google.firebase.remoteconfig.FirebaseRemoteConfig
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParser
 *  com.google.mlkit.vision.text.Text
 *  com.google.mlkit.vision.text.Text$Element
 *  com.google.mlkit.vision.text.Text$Line
 *  com.google.mlkit.vision.text.Text$TextBlock
 *  com.google.mlkit.vision.text.TextRecognition
 *  com.safedk.android.utils.Logger
 *  com.zj.btsdk.BluetoothService
 *  java.io.ByteArrayInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.Date
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  mate.bluetoothprint.Bluetooth
 *  mate.bluetoothprint.MainActivity
 *  mate.bluetoothprint.PRO
 *  mate.bluetoothprint.background.CodePagesCount
 *  mate.bluetoothprint.background.ServerConnection
 *  mate.bluetoothprint.constants.MyParams
 *  mate.bluetoothprint.model.TextOCRTableColumns
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint.imageprocessing;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.functions.FirebaseFunctions;
import com.google.firebase.functions.HttpsCallableReference;
import com.google.firebase.functions.HttpsCallableResult;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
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
import com.zj.btsdk.BluetoothService;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mate.bluetoothprint.Bluetooth;
import mate.bluetoothprint.MainActivity;
import mate.bluetoothprint.PRO;
import mate.bluetoothprint.Settings;
import mate.bluetoothprint.adapters.EffectsAdapter;
import mate.bluetoothprint.adapters.SharedTemplatesAdapter;
import mate.bluetoothprint.background.CodePagesCount;
import mate.bluetoothprint.background.ServerConnection;
import mate.bluetoothprint.constants.CodePages;
import mate.bluetoothprint.constants.MyParams;
import mate.bluetoothprint.helpers.AdMediation;
import mate.bluetoothprint.helpers.Application;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.helpers.PrintService;
import mate.bluetoothprint.imageprocessing.ImageFilter;
import mate.bluetoothprint.interfaces.PrinterConnection;
import mate.bluetoothprint.model.Effects;
import mate.bluetoothprint.model.Templates;
import mate.bluetoothprint.model.TextOCR;
import mate.bluetoothprint.model.TextOCRTableColumns;
import org.json.JSONException;
import org.json.JSONObject;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class ImageSelectActivity
extends Activity
implements PrinterConnection {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static String csvMChars = "csvminchars";
    static String csvencoding = "csvencoding";
    static String csvfirstrowbold = "csvfirstrowbold";
    static String csvlastcolumnrightalign = "csvlastcolumnrightalign";
    private static SharedPreferences pref;
    public static Comparator<TextOCRTableColumns> tableLeftSorting;
    public static Comparator<TextOCR> topSorting;
    int REQUEST_CONNECT_DEVICE = 6;
    int REQUEST_ENABLE_BT = 4;
    String TAG = "IMGSLT";
    boolean activityRunning = false;
    boolean addBarcodeNumber = true;
    ArrayList<String> analyticsEvents = new ArrayList();
    boolean appPurchased = false;
    Button cbText;
    String charSet = "cp437";
    int codePageOption = 2;
    ArrayList<CodePagesCount> codePagesCounts = new ArrayList();
    int connectionType = 0;
    String country = "";
    boolean createdBitmap = false;
    int currentAlign = 0;
    Bitmap currentBWBitmap;
    int currentBWValue = 100;
    int currentCompressValue = 100;
    int currentEffect = 1;
    int currentMode = 0;
    int currentResizeValue = 100;
    long entryId;
    EditText etTextView;
    String imageContents = "";
    int imageSelectCategory = 0;
    AppCompatImageButton imgFeedLine;
    String imgPath;
    AppCompatImageView imgPrint;
    AppCompatImageView imgProceed;
    AppCompatImageButton imgSelectTemplate;
    AppCompatImageButton imgSettings;
    boolean installModuleRequestSent = false;
    int interstialgap = 180;
    long listId = -1L;
    LinearLayout lloutAlign;
    LinearLayout lloutCompress;
    LinearLayout lloutEdit;
    LinearLayout lloutEffects;
    LinearLayout lloutResize;
    boolean loadedAdsRequested = false;
    private FirebaseAnalytics mFirebaseAnalytics;
    private FirebaseFunctions mFunctions;
    SQLiteDatabase myDatabase = null;
    boolean printButtonClicked = false;
    int printWidth = 48;
    boolean printedToday = false;
    Dialog progressBarDialog;
    int reqSettings = 1;
    int requestCropProcess = 2;
    int requestEditImage = 0;
    LinearLayout rloutAlign;
    RelativeLayout rloutCompress;
    RelativeLayout rloutResize;
    RelativeLayout rloutTextPrintSettings;
    RelativeLayout rloutTop;
    int selectedTemplate = -1;
    int selectedTextRecognizeOption = 0;
    int selectedTextRecognizeType = 0;
    String separator = "ht3BDh";
    String sharedText = "";
    private Bitmap sourceBitmap;
    ImageView sourceImageView;
    String sourceImgPath;
    int textPossibleCodePageNumber = 0;
    String textPossibleEncoding = "";
    boolean tryNewEffect = true;

    static {
        topSorting = new Comparator<TextOCR>(){

            public int compare(TextOCR textOCR, TextOCR textOCR2) {
                return (textOCR.topMin + textOCR.topMax) / 2 - (textOCR2.topMin + textOCR2.topMax) / 2;
            }
        };
        tableLeftSorting = new Comparator<TextOCRTableColumns>(){

            public int compare(TextOCRTableColumns textOCRTableColumns, TextOCRTableColumns textOCRTableColumns2) {
                return textOCRTableColumns.left - textOCRTableColumns2.left;
            }
        };
    }

    static /* synthetic */ FirebaseAnalytics access$1100(ImageSelectActivity imageSelectActivity) {
        return imageSelectActivity.mFirebaseAnalytics;
    }

    static /* synthetic */ void access$1300(ImageSelectActivity imageSelectActivity, String string, long l) {
        imageSelectActivity.check4CodePage(string, l);
    }

    private void addCodePageCount4Char(String string, String string2, String string3) {
        if (string.contains((CharSequence)string3)) {
            boolean bl;
            block3 : {
                for (int i = 0; i < this.codePagesCounts.size(); ++i) {
                    if (!((CodePagesCount)this.codePagesCounts.get((int)i)).code.equals((Object)string2)) continue;
                    int n = ((CodePagesCount)this.codePagesCounts.get((int)i)).count;
                    this.codePagesCounts.set(i, (Object)new CodePagesCount(string2, n + 1, false));
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            if (!bl) {
                this.codePagesCounts.add((Object)new CodePagesCount(string2, 1, false));
            }
            Collections.sort(this.codePagesCounts, (Comparator)new Comparator<CodePagesCount>(){

                public int compare(CodePagesCount codePagesCount, CodePagesCount codePagesCount2) {
                    return codePagesCount2.count - codePagesCount.count;
                }
            });
        }
    }

    private Task<JsonElement> annotateImage(Map<String, String> map) {
        return this.mFunctions.getHttpsCallable("annotateImage").call(map).continueWith((Continuation)new Continuation<HttpsCallableResult, JsonElement>(){

            public JsonElement then(Task<HttpsCallableResult> task) {
                return JsonParser.parseString((String)new Gson().toJson(((HttpsCallableResult)task.getResult()).getData()));
            }
        });
    }

    private void applyEffect() {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558474);
        dialog.setCancelable(true);
        dialog.show();
        ((TextView)dialog.findViewById(2131363154)).setText((CharSequence)"Black & White");
        LinearLayout linearLayout = (LinearLayout)dialog.findViewById(2131362456);
        LinearLayout linearLayout2 = (LinearLayout)dialog.findViewById(2131362454);
        LinearLayout linearLayout3 = (LinearLayout)dialog.findViewById(2131362455);
        LinearLayout linearLayout4 = (LinearLayout)dialog.findViewById(2131362453);
        ((AppCompatImageView)dialog.findViewById(2131362150)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362359);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362360);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView)dialog.findViewById(2131362361);
        AppCompatImageView appCompatImageView4 = (AppCompatImageView)dialog.findViewById(2131362362);
        int n = this.currentEffect;
        if (n == 0) {
            appCompatImageView4.setVisibility(0);
        } else if (n == 1) {
            appCompatImageView2.setVisibility(0);
        } else if (n == 3) {
            appCompatImageView3.setVisibility(0);
        } else if (n == 2) {
            appCompatImageView.setVisibility(0);
        }
        linearLayout.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
                ImageSelectActivity.this.currentEffect = 0;
                ImageSelectActivity.this.recreateBitmap();
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
                ImageSelectActivity.this.currentEffect = 1;
                ImageSelectActivity.this.recreateBitmap();
            }
        });
        linearLayout3.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
                ImageSelectActivity.this.currentEffect = 3;
                ImageSelectActivity.this.recreateBitmap();
            }
        });
        linearLayout4.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
                ImageSelectActivity.this.setBlackWhiteEffect();
            }
        });
    }

    private void bitmapPrint(final PrintService printService, final String string, final Bundle bundle) {
        if (!this.activityRunning) {
            return;
        }
        if (MyHelper.getPlatformVersion() > 21) {
            WebView.enableSlowWholeDocumentDraw();
        }
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558687);
        dialog.setCancelable(true);
        dialog.show();
        final WebView webView = (WebView)dialog.findViewById(2131362784);
        int n = pref.getInt("multilingualfontsize", 8);
        webView.getSettings().setDefaultFontSize(n);
        if (Build.VERSION.SDK_INT >= 19) {
            webView.setLayerType(1, null);
        }
        WebViewClient webViewClient = new WebViewClient(){

            public void onPageFinished(final WebView webView2, String string2) {
                ImageSelectActivity imageSelectActivity = ImageSelectActivity.this;
                imageSelectActivity.createdBitmap = false;
                int n = 500;
                for (int i = 0; i < 6; ++i) {
                    new Handler().postDelayed(new Runnable(){

                        public void run() {
                            if (!ImageSelectActivity.this.createdBitmap && webView.getWidth() > 0 && webView.getHeight() > 0) {
                                ImageSelectActivity.this.createdBitmap = true;
                                ImageSelectActivity.this.runOnUiThread(new Runnable(){

                                    public void run() {
                                        ImageSelectActivity.this.makeBitmap(printService, webView, webView2, dialog, string, bundle);
                                    }
                                });
                            }
                            if (i == 5 && dialog.isShowing()) {
                                dialog.dismiss();
                            }
                        }

                    }, (long)(n += 500));
                }
            }

        };
        webView.setWebViewClient(webViewClient);
        webView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(Math.round((float)(8 * pref.getInt("pwidth", 48))), -2));
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setBuiltInZoomControls(false);
        webView.loadDataWithBaseURL(null, string, "text/html", "UTF-8", null);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void check4CodePage(String var1_1, long var2_2) {
        block23 : {
            var4_3 = CodePages.remove437(var1_1);
            if (var4_3.trim().length() <= 0) return;
            if (var4_3.length() > 10) {
                var4_3 = var4_3.substring(0, 9);
            }
            var5_4 = var4_3.length();
            for (var6_5 = 0; var6_5 < var5_4; ++var6_5) {
                var7_6 = new StringBuilder();
                var7_6.append(var4_3.charAt(var6_5));
                var7_6.append("");
                var10_7 = var7_6.toString();
                this.addCodePageCount4Char("\u02c8\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00f0\u00d0\u00ca\u00cb\u00c8\u0131\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00fe\u00de\u00da\u00db\u00d9\u00fd\u00dd\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp850", var10_7);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e3\u00e0\u00c1\u00e7\u00ea\u00ca\u00e8\u00cd\u00d4\u00ec\u00c3\u00c2\u00c9\u00c0\u00c8\u00f4\u00f5\u00f2\u00da\u00f9\u00cc\u00d5\u00dc\u00a2\u00a3\u00d9\u20a7\u00d3\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00d2\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp860", var10_7);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00c2\u00e0\u00b6\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u2017\u00c0\u00a7\u00c9\u00c8\u00ca\u00f4\u00cb\u00cf\u00fb\u00f9\u00a4\u00d4\u00dc\u00a2\u00a3\u00d9\u00db\u0192\u00a6\u00b4\u00f3\u00fa\u00a8\u00b8\u00b3\u00af\u00ce\u2310\u00ac\u00bd\u00bc\u00be\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp863", var10_7);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00a4\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp865", var10_7);
                this.addCodePageCount4Char("{|}~DEL\u20ac\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0160\u2039\u0152\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0161\u203a\u0153\u0178NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "cp1252", var10_7);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u016f\u0107\u00e7\u0142\u00eb\u0150\u0151\u00ee\u0179\u00c4\u0106\u00c9\u0139\u013a\u00f4\u00f6\u013d\u013e\u015a\u015b\u00d6\u00dc\u0164\u0165\u0141\u00d7\u010d\u00e1\u00ed\u00f3\u00fa\u0104\u0105\u017d\u017e\u0118\u0119\u00ac\u017a\u010c\u015f\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u011a\u015e\u2563\u2551\u2557\u255d\u017b\u017c\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u0102\u0103\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u0111\u0110\u010e\u00cb\u010f\u0147\u00cd\u00ce\u011b\u2518\u250c\u2588\u2584\u0162\u016e\u2580\u00d3\u00df\u00d4\u0143\u0144\u0148\u0160\u0161\u0154\u00da\u0155\u0170\u00fd\u00dd\u0163\u00b4\u02dd\u02db\u02c7\u02d8\u00a7\u00f7\u00b8\u00b0\u00a8\u02d9\u0171\u0158\u0159\u25a0", "cp852", var10_7);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00f0\u00d0\u00ca\u00cb\u00c8\u20ac\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00fe\u00de\u00da\u00db\u00d9\u00fd\u00dd\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp858", var10_7);
                this.addCodePageCount4Char("\u0402\u0403\u201a\u0453\u201e\u2026\u2020\u2021\u20ac\u2030\u0409\u2039\u040a\u040c\u040b\u040f\u0452\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u0459\u203a\u045a\u045c\u045b\u045fNBSP\u040e\u045e\u0408\u00a4\u0490\u00a6\u00a7\u0401\u00a9\u0404\u00ab\u00ac\u00ae\u0407\u00b0\u00b1\u0406\u0456\u0491\u00b5\u00b6\u00b7\u0451\u2116\u0454\u00bb\u0458\u0405\u0455\u0457\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f", "cp1251", var10_7);
                this.addCodePageCount4Char("\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f\u0401\u0451\u0404\u0454\u0407\u0457\u040e\u045e\u00b0\u2219\u00b7\u221a\u2116\u00a4\u25a0", "cp866", var10_7);
                this.addCodePageCount4Char("\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u00a2\u00a3\u00a5\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u05d0\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "cp862", var10_7);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u2030\u2039\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u203a\u0385\u0386\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00ab\u00ac\u00ae\u2015\u00b0\u00b1\u00b2\u00b3\u0384\u00b5\u00b6\u00b7\u0388\u0389\u038a\u00bb\u038c\u00bd\u038e\u038f\u0390\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03aa\u03ab\u03ac\u03ad\u03ae\u03af\u03b0\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c2\u03c3\u03c4\u03c5\u03c6\u03c7\u03c8\u03c9\u03ca\u03cb\u03cc\u03cd\u03ce", "cp1253", var10_7);
                this.addCodePageCount4Char("\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u03c5\u03c6\u03c7\u03c8\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03c9\u03ac\u03ad\u03ae\u03ca\u03af\u03cc\u03cd\u03cb\u03ce\u0386\u0388\u0389\u038a\u038c\u038e\u038f\u00b1\u2265\u2264\u03aa\u03ab\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp737", var10_7);
                this.addCodePageCount4Char("\u0106\u00fc\u00e9\u0101\u00e4\u0123\u00e5\u0107\u0142\u0113\u0156\u0157\u012b\u0179\u00c4\u00c5\u00c9\u00e6\u00c6\u014d\u00f6\u0122\u00a2\u015a\u015b\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u00a4\u0100\u012a\u00f3\u017b\u017c\u017a\u201d\u00a6\u00a9\u00ae\u00ac\u00bd\u00bc\u0141\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u0104\u010c\u0118\u0116\u2563\u2551\u2557\u255d\u012e\u0160\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u0172\u016a\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u017d\u0105\u010d\u0119\u0117\u012f\u0161\u0173\u016b\u017e\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u00d3\u00df\u014c\u0143\u00f5\u00d5\u00b5\u0144\u0136\u0137\u013b\u013c\u0146\u0112\u0145\u2019\u00b1\u201c\u00be\u00b6\u00a7\u00f7\u201e\u00b0\u2219\u00b7\u00b9\u00b3\u00b2\u25a0", "cp775", var10_7);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u0386\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u0388\u00c4\u0389\u038a\u038c\u00f4\u00f6\u038e\u00fb\u00f9\u038f\u00d6\u00dc\u03ac\u00a3\u03ad\u03ae\u03af\u03ca\u0390\u03cc\u03cd\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u00bd\u0398\u0399\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u039a\u039b\u039c\u039d\u2563\u2551\u2557\u255d\u039e\u039f\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u03a0\u03a1\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u2518\u250c\u2588\u2584\u03b4\u03b5\u2580\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u0384\u00b1\u03c5\u03c6\u03c7\u00a7\u03c8\u0385\u00b0\u00a8\u03c9\u03cb\u03b0\u03ce\u25a0", "cp851", var10_7);
                this.addCodePageCount4Char("\u0452\u0402\u0453\u0403\u0451\u0401\u0454\u0404\u0455\u0405\u0456\u0406\u0457\u0407\u0458\u0408\u0459\u0409\u045a\u040a\u045b\u040b\u045c\u040c\u045e\u040e\u045f\u040f\u044e\u042e\u044a\u042a\u0430\u0410\u0431\u0411\u0446\u0426\u0434\u0414\u0435\u0415\u0444\u0424\u0433\u0413\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u0445\u0425\u0438\u0418\u2563\u2551\u2557\u255d\u0439\u0419\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u043a\u041a\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u043b\u041b\u043c\u041c\u043d\u041d\u043e\u041e\u043f\u2518\u250c\u2588\u2584\u041f\u044f\u2580\u042f\u0440\u0420\u0441\u0421\u0442\u0422\u0443\u0423\u0436\u0416\u0432\u0412\u044c\u042c\u2116\u044b\u042b\u0437\u0417\u0448\u0428\u044d\u042d\u0449\u0429\u0447\u0427\u00a7\u25a0", "cp855", var10_7);
                this.addCodePageCount4Char("\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea\u00a3\u00d7\u20aa\u00ae\u00ac\u00bd\u00bc\u20ac\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u2518\u250c\u2588\u00a6\u2590\u2580\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u2022\u00b9\u00b3\u00b2\u25a0", "cp856", var10_7);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u0131\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u0130\u00d6\u00dc\u00f8\u00a3\u00d8\u015e\u015f\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u011e\u011f\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00ba\u00aa\u00ca\u00cb\u00c8\u20ac\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00d7\u00da\u00db\u00d9\u00ec\u00ff\u00af\u00b4\u00b1\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp857", var10_7);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00d0\u00f0\u00de\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00fe\u00fb\u00dd\u00fd\u00d6\u00dc\u00f8\u00a3\u00d8\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00c1\u00cd\u00d3\u00da\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp861", var10_7);
                this.addCodePageCount4Char("\u0386\u20ac\u00b7\u00ac\u00a6\u2018\u2019\u0388\u2015\u0389\u038a\u03aa\u038c\u038e\u03ab\u00a9\u038f\u00b2\u00b3\u03ac\u00a3\u03ad\u03ae\u03af\u03ca\u0390\u03cc\u03cd\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u00bd\u0398\u0399\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u039a\u039b\u039c\u039d\u2563\u2551\u2557\u255d\u039e\u039f\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u03a0\u03a1\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u2518\u250c\u2588\u2584\u03b4\u03b5\u2580\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u0384\u00b1\u03c5\u03c6\u03c7\u00a7\u03c8\u0385\u00b0\u00a8\u03c9\u03cb\u03b0\u03ce\u25a0", "cp869", var10_7);
                this.addCodePageCount4Char("\u0e01\u0e02\u0e03\u0159\u0e05\u0e06\u0e07\u0e08\u0e09\u0e0a\u0e0b\u0e0c\u0e0d\u0e0e\u0e0f\u0e10\u0e11\u0e12\u0e13\u0e14\u0e15\u0e16\u0e17\u0e18\u0e19\u0e1a\u0e1b\u0e1c\u0e1d\u0e1e\u0e1f\u0e20\u0e21\u0e22\u0e23\u0e24\u0e25\u0e26\u0e27\u0e28\u0e29\u0e2a\u0e2b\u0e2c\u0e2d\u0e2e\u0e2f\u0e30\u25cc\u0e31\u0e32\u0e33\u25cc\u0e34\u25cc\u0e35\u25cc\u0e36\u25cc\u0e37\u25cc\u0e38\u25cc\u0e39\u25cc\u0e3a\u25cc\u0e49\ufe00\u25cc\u0e4a\ufe00\u25cc\u0e4b\ufe00\u25cc\u0e4c\ufe00\u0e3f\u0e40\u0e41\u0e42\u0e43\u0e44\u0e45\u0e46\u25cc\u0e47\u25cc\u0e48\u25cc\u0e49\u25cc\u0e4a\u25cc\u0e4b\u25cc\u0e4c\u25cc\u0e4d\u25cc\u0e4e\u0e4f\u0e50\u0e51\u0e52\u0e53\u0e54\u0e55\u0e56\u0e57\u0e58\u0e59\u0e5a\u0e5b\u00a2\u00ac\u00a6", "cp874", var10_7);
                this.addCodePageCount4Char("\u20ac\u201a\u201e\u2026\u2020\u2021\u2030\u0160\u2039\u015a\u0164\u017d\u0179\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u0161\u203a\u015b\u0165\u017e\u017aNBSP\u02c7\u02d8\u0141\u00a4\u0104\u00a6\u00a7\u00a8\u00a9\u015e\u00ab\u00ac\u00ae\u017b\u00b0\u00b1\u02db\u0142\u00b4\u00b5\u00b6\u00b7\u00b8\u0105\u015f\u00bb\u013d\u02dd\u013e\u017c\u0154\u00c1\u00c2\u0102\u00c4\u0139\u0106\u00c7\u010c\u00c9\u0118\u00cb\u011a\u00cd\u00ce\u010e\u0110\u0143\u0147\u00d3\u00d4\u0150\u00d6\u00d7\u0158\u016e\u00da\u0170\u00dc\u00dd\u0162\u00df\u0155\u00e1\u00e2\u0103\u00e4\u013a\u0107\u00e7\u010d\u00e9\u0119\u00eb\u011b\u00ed\u00ee\u010f\u0111\u0144\u0148\u00f3\u00f4\u0151\u00f6\u00f7\u0159\u016f\u00fa\u0171\u00fc\u00fd\u0163\u02d9", "cp1250", var10_7);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0160\u2039\u0152\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0161\u203a\u0153\u0178NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u011e\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u0130\u015e\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u011f\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u0131\u015f\u00ff", "cp1254", var10_7);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u2039\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u203aNBSP\u00a1\u00a2\u00a3\u20aa\u00a5\u00a6\u00a7\u00a8\u00a9\u00d7\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00f7\u00bb\u00bc\u00bd\u00be\u00bf \u05b0 \u05b1 \u05b2 \u05b3 \u05b4 \u05b5 \u05b6 \u05b7 \u05b8 \u05b9 \u05ba \u05bb \u05bc \u05bd\u05be \u05bf \u05c0 \u05c1 \u05c2\u05c3\u05f0\u05f1\u05f2\u05f3\u05f4\u05d0\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "cp1255", var10_7);
                this.addCodePageCount4Char("\u20ac\u201a\u201e\u2026\u2020\u2021\u2030\u2039\u00a8\u02c7\u00b8\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u203a\u00af\u02dbNBSP\u00a2\u00a3\u00a4\u00a7\u00d8\u00a9\u0156\u00ab\u00ac\u00ae\u00c6\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00f8\u00b9\u0157\u00bb\u00bc\u00bd\u00be\u00e6\u0104\u012e\u0100\u0106\u00c4\u00c5\u0118\u0112\u010c\u00c9\u0179\u0116\u0122\u0136\u012a\u013b\u0160\u0143\u0145\u00d3\u014c\u00d5\u00d6\u00d7\u0172\u0141\u015a\u016a\u00dc\u017b\u017d\u00df\u0105\u012f\u0101\u0107\u00e4\u00e5\u0119\u0113\u010d\u00e9\u017a\u0117\u0123\u0137\u012b\u013c\u0161\u0144\u0146\u00f3\u014d\u00f5\u00f6\u00f7\u0173\u0142\u015b\u016b\u00fc\u017c\u017e", "cp1257", var10_7);
                this.addCodePageCount4Char("\u20ac\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0152\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0153NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u0102\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cd\u00ce\u00cf\u0110\u00d1\u00d3\u00d4\u01a0\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u01af\u00df\u00e0\u00e1\u00e2\u0103\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ed\u00ee\u00ef\u0111\u00f1\u00f3\u00f4\u01a1\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u01b0\u20ab\u00ff", "cp1258", var10_7);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "ISO-8859-1", var10_7);
                this.addCodePageCount4Char("\u0104\u02d8\u0141\u00a4\u013d\u015a\u00a7\u00a8\u0160\u015e\u0164\u0179\u017d\u017b\u00b0\u0105\u02db\u0142\u00b4\u013e\u015b\u02c7\u00b8\u0161\u015f\u0165\u017a\u02dd\u017e\u017c\u0154\u00c1\u00c2\u0102\u00c4\u0139\u0106\u00c7\u010c\u00c9\u0118\u00cb\u011a\u00cd\u00ce\u010e\u0110\u0143\u0147\u00d3\u00d4\u0150\u00d6\u00d7\u0158\u016e\u00da\u0170\u00dc\u00dd\u0162\u00df\u0155\u00e1\u00e2\u0103\u00e4\u013a\u0107\u00e7\u010d\u00e9\u0119\u00eb\u011b\u00ed\u00ee\u010f\u0111\u0144\u0148\u00f3\u00f4\u0151\u00f6\u00f7\u0159\u016f\u00fa\u0171\u00fc\u00fd\u0163", "ISO-8859-2", var10_7);
                this.addCodePageCount4Char("\u0126\u02d8\u00a3\u00a4\u00a7\u00a8\u0130\u015e\u011e\u0134\u00b0\u0127\u00b2\u00b3\u00b4\u00b5\u0125\u00b7\u00b8\u0131\u015f\u011f\u0135\u00bd\u00c0\u00c1\u00c2\u010a\u0108\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d2\u00d3\u00d4\u0120\u00d6\u00d7\u011c\u00d9\u00da\u00db\u00dc\u016c\u015c\u00df\u00e0\u00e1\u00e2\u010b\u0109\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f2\u00f3\u00f4\u0121\u00f6\u00f7\u011d\u00f9\u00fa\u00fb\u00fc\u016d\u015d", "ISO-8859-3", var10_7);
                this.addCodePageCount4Char("\u0104\u0138\u0156\u00a4\u0128\u013b\u00a7\u00a8\u0160\u0112\u0122\u0166\u017d\u00af\u00b0\u0105\u02db\u0157\u00b4\u0129\u013c\u02c7\u00b8\u0161\u0113\u0123\u0167\u014a\u017e\u014b\u0100\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u012e\u010c\u00c9\u0118\u00cb\u0116\u00cd\u00ce\u012a\u0110\u0145\u014c\u0136\u00d4\u00d5\u00d6\u00d7\u00d8\u0172\u00da\u00db\u00dc\u0168\u016a\u00df\u0101\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u012f\u010d\u00e9\u0119\u00eb\u0117\u00ed\u00ee\u012b\u0111\u0146\u014d\u0137\u00f4\u00f5\u00f6\u00f7\u00f8\u0173\u00fa\u00fb\u00fc\u0169\u016b\u02d9", "ISO-8859-4", var10_7);
                this.addCodePageCount4Char(" \u0401\u0402\u0403\u0404\u0405\u0406\u0407\u0408\u0409\u040a\u040b\u040c\u040e\u040f\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f\u2116\u0451\u0452\u0453\u0454\u0455\u0456\u0457\u0458\u0459\u045a\u045b\u045c\u00a7\u045e\u045f", "ISO-8859-5", var10_7);
                this.addCodePageCount4Char("\u00a3\u20ac\u20af\u00a6\u00a7\u00a8\u00a9\u037a\u00ab\u00ac\u2015\u00b0\u00b1\u00b2\u00b3\u0384\u0385\u0386\u00b7\u0388\u0389\u038a\u00bb\u038c\u00bd\u038e\u038f\u0390\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03aa\u03ab\u03ac\u03ad\u03ae\u03af\u03b0\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c2\u03c3\u03c4\u03c5\u03c6\u03c7\u03c8\u03c9\u03ca\u03cb\u03cc\u03cd\u03ce", "ISO-8859-7", var10_7);
                this.addCodePageCount4Char("\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00d7\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00f7\u00bb\u00bc\u00bd\u00be\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "ISO-8859-8", var10_7);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u011e\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u0130\u015e\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u011f\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u0131\u015f\u00ff", "ISO-8859-9", var10_7);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u20ac\u00a5\u0160\u00a7\u0161\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u017d\u00b5\u00b6\u00b7\u017e\u00b9\u00ba\u00bb\u0152\u0153\u0178\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "ISO-8859-15", var10_7);
            }
            var11_8 = this.codePagesCounts.size() > 0 ? ((CodePagesCount)this.codePagesCounts.get((int)0)).code : "cp437";
            this.textPossibleEncoding = var11_8;
            var11_8.hashCode();
            switch (var11_8.hashCode()) {
                case 94820714: {
                    if (!var11_8.equals((Object)"cp865")) break;
                    var13_9 = 6;
                    ** break;
                }
                case 94820712: {
                    if (!var11_8.equals((Object)"cp863")) break;
                    var13_9 = 5;
                    ** break;
                }
                case 94820709: {
                    if (!var11_8.equals((Object)"cp860")) break;
                    var13_9 = 4;
                    ** break;
                }
                case 94820686: {
                    if (!var11_8.equals((Object)"cp858")) break;
                    var13_9 = 3;
                    ** break;
                }
                case 94820680: {
                    if (!var11_8.equals((Object)"cp852")) break;
                    var13_9 = 2;
                    ** break;
                }
                case 94820678: {
                    if (!var11_8.equals((Object)"cp850")) break;
                    var13_9 = 1;
                    ** break;
                }
                case -1355737493: {
                    if (var11_8.equals((Object)"cp1252")) break block23;
                }
            }
            var13_9 = -1;
            ** break;
        }
        var13_9 = 0;
lbl80: // 8 sources:
        switch (var13_9) {
            default: {
                this.textPossibleCodePageNumber = 1000;
                ** break;
            }
            case 6: {
                this.textPossibleCodePageNumber = 5;
                ** break;
            }
            case 5: {
                this.textPossibleCodePageNumber = 4;
                ** break;
            }
            case 4: {
                this.textPossibleCodePageNumber = 3;
                ** break;
            }
            case 3: {
                this.textPossibleCodePageNumber = 19;
                ** break;
            }
            case 2: {
                this.textPossibleCodePageNumber = 18;
                ** break;
            }
            case 1: {
                this.textPossibleCodePageNumber = 2;
                ** break;
            }
            case 0: 
        }
        this.textPossibleCodePageNumber = 16;
lbl104: // 8 sources:
        if (var2_2 == -1L) return;
        if (this.selectedTextRecognizeOption == 1) return;
        if (this.textPossibleCodePageNumber != 1000) {
            var26_14 = this.myDatabase;
            var27_15 = new StringBuilder();
            var27_15.append("UPDATE savedentries SET codepagenumber=");
            var27_15.append(this.textPossibleCodePageNumber);
            var27_15.append(",enocding='");
            var27_15.append(this.textPossibleEncoding);
            var27_15.append("' WHERE _id=");
            var27_15.append(var2_2);
            var26_14.execSQL(var27_15.toString());
            return;
        }
        var14_10 = new JSONObject();
        try {
            var14_10.put("1", 10);
            var14_10.put("2", (Object)"anonymous.ttf");
            var18_11 = this.myDatabase;
            var19_12 = new StringBuilder();
            var19_12.append("UPDATE savedentries SET type=14,htmlcontent='");
            var19_12.append(var14_10.toString());
            var19_12.append("',htmleditable=");
            var19_12.append(1);
            var19_12.append(" WHERE _id=");
            var19_12.append(var2_2);
            var18_11.execSQL(var19_12.toString());
            return;
        }
        catch (JSONException var15_13) {
            var15_13.printStackTrace();
            return;
        }
    }

    private void checkCountryInfo(final String string, final String string2) {
        String string3 = pref.getString("country", "");
        String string4 = pref.getString("countryinfo", "");
        String string5 = pref.getString("countryinforparam", "");
        if (!string4.equals((Object)string) || !string5.equals((Object)string2) || string3.equals((Object)"")) {
            new Thread(new Runnable(){

                public void run() {
                    JSONObject jSONObject = new ServerConnection().connectGet(string);
                    if (jSONObject != null && jSONObject.has(string2)) {
                        try {
                            SharedPreferences.Editor editor = pref.edit();
                            editor.putString("country", jSONObject.getString(string2));
                            editor.putString("countryinfo", string);
                            editor.putString("countryinforparam", string2);
                            editor.apply();
                            return;
                        }
                        catch (JSONException jSONException) {
                            jSONException.printStackTrace();
                        }
                    }
                }
            }).start();
        }
    }

    private void createSharedTemplate() {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558513);
        dialog.setCancelable(true);
        dialog.show();
        AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362150);
        TextView textView = (TextView)dialog.findViewById(2131363149);
        appCompatImageView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        final EditText editText = (EditText)dialog.findViewById(2131362255);
        editText.setHint((CharSequence)this.getString(2131821211));
        textView.setText((CharSequence)this.getString(2131821221));
        ((Button)dialog.findViewById(2131362009)).setOnClickListener(new View.OnClickListener(){

            public static void safedk_ImageSelectActivity_startActivity_dbe590e91a8ace62d681b32ef448c7bd(ImageSelectActivity imageSelectActivity, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/imageprocessing/ImageSelectActivity;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                imageSelectActivity.startActivity(intent);
            }

            /*
             * Exception decompiling
             */
            public void onClick(View var1) {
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
    }

    private Bitmap getFilteredBitmap() {
        Bitmap bitmap = this.sourceBitmap;
        if (bitmap != null) {
            int n = this.currentEffect;
            if (n == 1) {
                return MyHelper.toGrayscale(bitmap);
            }
            if (n == 3) {
                Bitmap bitmap2 = MyHelper.createInvertedBitmap(MyHelper.toGrayscale(bitmap));
                return MyHelper.ColorDodgeBlend(bitmap2, bitmap2);
            }
            if (n == 2) {
                Bitmap bitmap3 = this.currentBWBitmap;
                if (bitmap3 == null) {
                    Bitmap bitmap4;
                    if (this.currentBWValue < 10) {
                        this.currentBWValue = 10;
                    }
                    if (this.currentBWValue > 450) {
                        this.currentBWValue = 450;
                    }
                    this.currentBWBitmap = bitmap4 = MyHelper.createContrast(bitmap, this.currentBWValue);
                    return bitmap4;
                }
                bitmap = bitmap3;
            }
        }
        return bitmap;
    }

    private Bitmap getFilteredBitmap(Bitmap bitmap, int n, int n2) {
        if (bitmap != null) {
            if (n == 1) {
                return MyHelper.toGrayscale(bitmap);
            }
            if (n == 3) {
                Bitmap bitmap2 = MyHelper.createInvertedBitmap(MyHelper.toGrayscale(bitmap));
                return MyHelper.ColorDodgeBlend(bitmap2, bitmap2);
            }
            if (n == 2) {
                if (n2 < 10) {
                    n2 = 10;
                }
                if (n2 > 450) {
                    n2 = 450;
                }
                bitmap = MyHelper.createContrast(bitmap, n2);
            }
        }
        return bitmap;
    }

    /*
     * Exception decompiling
     */
    private Bitmap getMyBitmap(String var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : ICONST_0 : trying to set 1 previously set to 0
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

    private Bitmap getMyPrintableBitmap() {
        Bitmap bitmap = this.tryNewEffect && this.imageSelectCategory == 2 ? ImageFilter.getImageEffect((Context)this, this.sourceBitmap, this.currentEffect) : this.getFilteredBitmap();
        if (bitmap != null) {
            int n;
            int n2 = pref.getInt("pwidth", 48);
            int n3 = this.currentCompressValue;
            if (n3 == 100 && (n = this.currentResizeValue) < 100) {
                return MyHelper.getResizedBitmap(bitmap, n2, n);
            }
            int n4 = this.currentResizeValue;
            if (n4 == 100 && n3 < 100) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, this.currentResizeValue, (OutputStream)byteArrayOutputStream);
                return MyHelper.getResizedBitmap(BitmapFactory.decodeStream((InputStream)new ByteArrayInputStream(byteArrayOutputStream.toByteArray())), n2, 100);
            }
            if (n3 < 100 && n4 < 100) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, this.currentCompressValue, (OutputStream)byteArrayOutputStream);
                return MyHelper.getResizedBitmap(BitmapFactory.decodeStream((InputStream)new ByteArrayInputStream(byteArrayOutputStream.toByteArray())), n2, this.currentResizeValue);
            }
            bitmap = MyHelper.getResizedBitmap(bitmap, n2, 100);
        }
        return bitmap;
    }

    private void loadAdvertisement() {
        this.loadedAdsRequested = true;
        if (!this.appPurchased) {
            String string = pref.getString("imgad", "");
            if (string.equals((Object)"1")) {
                this.findViewById(2131362933).setVisibility(0);
                AdMediation.loadNativeSmallAd();
                AdMediation.showNativeSmallAd((RelativeLayout)this.findViewById(2131362934), new AdMediation.NSB(){

                    @Override
                    public void retry() {
                        if (ImageSelectActivity.this.activityRunning) {
                            AdMediation.showNativeSmallAd((RelativeLayout)ImageSelectActivity.this.findViewById(2131362934), null);
                        }
                    }
                });
            }
            if (this.imageSelectCategory == 2 && (string.equals((Object)"2") || string.equals((Object)"3"))) {
                this.setLoadingInterStitial();
            }
        }
    }

    private void onDeviceTextRecognize() {
        SQLiteDatabase sQLiteDatabase = this.myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DELETE FROM savedlist WHERE name='");
        stringBuilder.append(MyParams.TEXT_OCR_TABLE);
        stringBuilder.append("'");
        sQLiteDatabase.execSQL(stringBuilder.toString());
        Bitmap bitmap = MyHelper.toGrayscale(BitmapFactory.decodeFile((String)this.sourceImgPath));
        int n = this.selectedTextRecognizeOption;
        TextRecognizer textRecognizer = n != 1 ? (n != 3 ? (n != 4 ? (n != 5 ? TextRecognition.getClient((TextRecognizerOptionsInterface)TextRecognizerOptions.DEFAULT_OPTIONS) : TextRecognition.getClient((TextRecognizerOptionsInterface)new KoreanTextRecognizerOptions.Builder().build())) : TextRecognition.getClient((TextRecognizerOptionsInterface)new JapaneseTextRecognizerOptions.Builder().build())) : TextRecognition.getClient((TextRecognizerOptionsInterface)new DevanagariTextRecognizerOptions.Builder().build())) : TextRecognition.getClient((TextRecognizerOptionsInterface)new ChineseTextRecognizerOptions.Builder().build());
        if (bitmap == null) {
            MyHelper.showLongToast((Context)this, this.getString(2131821416));
            return;
        }
        textRecognizer.process(InputImage.fromBitmap(bitmap, 0)).addOnSuccessListener((OnSuccessListener)new OnSuccessListener<Text>(){

            public void onSuccess(Text text) {
                int n;
                int n2;
                int n3;
                int n4;
                ArrayList arrayList;
                block37 : {
                    int n5;
                    int n6;
                    int n7;
                    int n8;
                    block39 : {
                        block38 : {
                            arrayList = new ArrayList();
                            Iterator iterator = text.getTextBlocks().iterator();
                            int n9 = 0;
                            int n10 = 0;
                            while (iterator.hasNext()) {
                                for (Text.Line line : ((Text.TextBlock)iterator.next()).getLines()) {
                                    TextOCR textOCR = new TextOCR(line.getText());
                                    Iterator iterator2 = line.getElements().iterator();
                                    int n11 = 0;
                                    int n12 = 0;
                                    int n13 = 0;
                                    int n14 = 0;
                                    while (iterator2.hasNext()) {
                                        Rect rect = ((Text.Element)iterator2.next()).getBoundingBox();
                                        if (rect == null) continue;
                                        if (n11 == 0 || n11 > rect.top) {
                                            n11 = rect.top;
                                        }
                                        if (n12 == 0 || n12 < rect.top) {
                                            n12 = rect.top;
                                        }
                                        if (n13 == 0 || n13 > rect.left) {
                                            n13 = rect.left;
                                        }
                                        if (n14 != 0 && n14 >= rect.right) continue;
                                        n14 = rect.right;
                                    }
                                    textOCR.setParams(n11, n12, n13, n14);
                                    arrayList.add((Object)textOCR);
                                    if (n9 == 0 || n9 > n13) {
                                        n9 = n13;
                                    }
                                    if (n10 >= n14) continue;
                                    n10 = n14;
                                }
                            }
                            Collections.sort((List)arrayList, ImageSelectActivity.topSorting);
                            n8 = 0;
                            int n15 = 0;
                            int n16 = 1000;
                            int n17 = 0;
                            int n18 = 0;
                            int n19 = 0;
                            for (int i = 0; i < arrayList.size(); ++i) {
                                int n20;
                                int n21;
                                int n22;
                                boolean bl;
                                int n23;
                                int n24;
                                int n25;
                                int n26;
                                block31 : {
                                    int n27 = ((TextOCR)arrayList.get((int)i)).topMin;
                                    int n28 = ((TextOCR)arrayList.get((int)i)).topMax;
                                    n20 = ((TextOCR)arrayList.get((int)i)).left;
                                    n22 = ((TextOCR)arrayList.get((int)i)).right;
                                    for (int j = 0; j < arrayList.size(); ++j) {
                                        block33 : {
                                            block32 : {
                                                block35 : {
                                                    block36 : {
                                                        int n29;
                                                        String string;
                                                        int n30;
                                                        block34 : {
                                                            if (j == i) break block32;
                                                            int n31 = ((TextOCR)arrayList.get((int)j)).topMin;
                                                            Object object = arrayList.get(j);
                                                            n26 = n16;
                                                            int n32 = ((TextOCR)object).topMax;
                                                            Object object2 = arrayList.get(j);
                                                            n24 = n19;
                                                            n30 = ((TextOCR)object2).joinyCount;
                                                            Object object3 = arrayList.get(j);
                                                            n21 = n9;
                                                            n29 = ((TextOCR)object3).right;
                                                            Object object4 = arrayList.get(j);
                                                            n25 = n10;
                                                            string = ((TextOCR)object4).groupId;
                                                            if (n20 <= n29) break block33;
                                                            if (n31 == n27 || n32 == n28) break block34;
                                                            int n33 = n31 > n27 ? n31 - n27 : n27 - n31;
                                                            int n34 = n32 > n28 ? n32 - n28 : n28 - n32;
                                                            if (n33 >= 20 && n34 >= 20) break block33;
                                                            if (string.trim().length() == 0) {
                                                                string = MyHelper.getRandomString(6);
                                                                ((TextOCR)arrayList.get(j)).setGroupId(string);
                                                            }
                                                            ((TextOCR)arrayList.get(i)).joinGroup(string);
                                                            ((TextOCR)arrayList.get(j)).incrementJoinyCount();
                                                            if (n8 == 0 || n20 < n8) {
                                                                n8 = n20;
                                                            }
                                                            if (n15 == 0 || n20 > n15) {
                                                                n15 = n20;
                                                            }
                                                            if (n17 == 0 || n22 < n17) {
                                                                n17 = n22;
                                                            }
                                                            if (n18 != 0 && n22 <= n18) break block35;
                                                            break block36;
                                                        }
                                                        if (string.trim().length() == 0) {
                                                            string = MyHelper.getRandomString(6);
                                                            ((TextOCR)arrayList.get(j)).setGroupId(string);
                                                        }
                                                        ((TextOCR)arrayList.get(i)).joinGroup(string);
                                                        if (n30 == 0) {
                                                            ((TextOCR)arrayList.get(j)).incrementJoinyCount(n20, n22);
                                                        } else {
                                                            int n35 = ((TextOCR)arrayList.get((int)j)).left;
                                                            int n36 = n35 > n20 ? n35 - n20 : n20 - n35;
                                                            int n37 = n29 > n22 ? n29 - n22 : n22 - n29;
                                                            if (n36 > 20 && n37 > 20) {
                                                                ((TextOCR)arrayList.get(j)).incrementJoinyCount();
                                                            }
                                                        }
                                                        if (n8 == 0 || n20 < n8) {
                                                            n8 = n20;
                                                        }
                                                        if (n15 == 0 || n20 > n15) {
                                                            n15 = n20;
                                                        }
                                                        if (n17 == 0 || n22 < n17) {
                                                            n17 = n22;
                                                        }
                                                        if (n18 != 0 && n22 <= n18) break block35;
                                                    }
                                                    n18 = n22;
                                                }
                                                bl = true;
                                                break block31;
                                            }
                                            n26 = n16;
                                            n21 = n9;
                                            n25 = n10;
                                            n24 = n19;
                                        }
                                        n16 = n26;
                                        n19 = n24;
                                        n9 = n21;
                                        n10 = n25;
                                    }
                                    n26 = n16;
                                    n21 = n9;
                                    n25 = n10;
                                    n24 = n19;
                                    bl = false;
                                }
                                if (!bl) {
                                    int n38 = n20 - n21;
                                    int n39 = n25 - n22;
                                    int n40 = n38 > n39 ? n38 - n39 : n39 - n38;
                                    n23 = n25;
                                    double d = n23;
                                    Double.isNaN((double)d);
                                    int n41 = (int)(d * 0.0714);
                                    int n42 = n40 < 80 && n38 > n41 ? 1 : 0;
                                    int n43 = n42 == 0 && n38 > 50 && n39 < 30 ? 2 : n42;
                                    if (n43 != 0) {
                                        ((TextOCR)arrayList.get(i)).setAlign(n43);
                                    }
                                    int n44 = (((TextOCR)arrayList.get((int)i)).topMin + ((TextOCR)arrayList.get((int)i)).topMax) / 2;
                                    if (n24 == 0) {
                                        n19 = n44;
                                        n16 = n26;
                                    } else {
                                        int n45 = n44 - n24;
                                        int n46 = n26;
                                        if (n45 < n46) {
                                            n46 = n45;
                                        }
                                        ((TextOCR)arrayList.get(i)).setLastTopDifference(n45);
                                        n19 = n44;
                                        n16 = n46;
                                    }
                                } else {
                                    int n47 = n26;
                                    n23 = n25;
                                    n16 = n47;
                                    n19 = n24;
                                }
                                n10 = n23;
                                n9 = n21;
                            }
                            n = n9;
                            n3 = n10;
                            n2 = n16;
                            n4 = -1;
                            if (n8 <= 0 || n15 <= 0 || n17 <= 0 || n18 <= 0) break block37;
                            n5 = n18 - n17;
                            n7 = n15 - n8;
                            if (n5 > n7) break block38;
                            int n48 = n3 - n18;
                            n6 = 50;
                            if (n48 >= n6) break block39;
                            n4 = 2;
                            break block37;
                        }
                        n6 = 50;
                    }
                    if (n7 < n5 && n8 - n > n6) {
                        n4 = 0;
                    }
                }
                final Dialog dialog = new Dialog((Context)ImageSelectActivity.this);
                Window window = dialog.getWindow();
                boolean bl = true;
                window.requestFeature((int)bl);
                dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                dialog.setContentView(2131558699);
                dialog.setCancelable(false);
                dialog.show();
                ImageSelectActivity.this.dismissProgressDialog();
                final CheckBox checkBox = (CheckBox)dialog.findViewById(2131362104);
                final TextView textView = (TextView)dialog.findViewById(2131363165);
                AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362735);
                AppCompatImageView appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362848);
                Button button = (Button)dialog.findViewById(2131362012);
                Button button2 = (Button)dialog.findViewById(2131362013);
                if (n4 != 2) {
                    bl = false;
                }
                checkBox.setChecked(bl);
                textView.setText((CharSequence)"5");
                appCompatImageView.setOnClickListener(new View.OnClickListener(){

                    public void onClick(View view) {
                        int n = MyHelper.getValueInteger(textView.getText().toString());
                        if (n > 1) {
                            TextView textView2 = textView;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(n - 1);
                            stringBuilder.append("");
                            textView2.setText((CharSequence)stringBuilder.toString());
                        }
                    }
                });
                appCompatImageView2.setOnClickListener(new View.OnClickListener(){

                    public void onClick(View view) {
                        int n = MyHelper.getValueInteger(textView.getText().toString());
                        if (n < 10) {
                            TextView textView2 = textView;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(n + 1);
                            stringBuilder.append("");
                            textView2.setText((CharSequence)stringBuilder.toString());
                        }
                    }
                });
                View.OnClickListener onClickListener = new View.OnClickListener(){
                    final /* synthetic */ int val$finalMaxRight;
                    final /* synthetic */ int val$finalMinLeft;
                    final /* synthetic */ int val$originalLineSpacing;
                    final /* synthetic */ ArrayList val$textOCRS;
                    {
                        this.val$originalLineSpacing = n22;
                        this.val$textOCRS = arrayList;
                        this.val$finalMinLeft = n3;
                        this.val$finalMaxRight = n4;
                    }

                    public static void safedk_ImageSelectActivity_startActivity_dbe590e91a8ace62d681b32ef448c7bd(ImageSelectActivity imageSelectActivity, Intent intent) {
                        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/imageprocessing/ImageSelectActivity;->startActivity(Landroid/content/Intent;)V");
                        if (intent == null) {
                            return;
                        }
                        imageSelectActivity.startActivity(intent);
                    }

                    /*
                     * Exception decompiling
                     */
                    public void onClick(View var1) {
                        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl791 : ILOAD : trying to set 1 previously set to 0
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
                };
                button2.setOnClickListener(onClickListener);
                button.setOnClickListener(new View.OnClickListener(){

                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
            }

        }).addOnFailureListener(new OnFailureListener(){

            public void onFailure(Exception exception) {
                ImageSelectActivity.this.dismissProgressDialog();
            }
        });
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void prinContentForType13(PrintService var1_1, String var2_2, String var3_3, int var4_4) {
        if (var2_2.contains((CharSequence)"h4sFw8Uj") == false) return;
        var5_5 = new byte[]{27, 33, 0};
        var6_6 = new byte[]{27, 33, 0};
        var6_6[2] = (byte)(8 | var5_5[2]);
        var7_7 = new byte[]{27, 45, 2};
        var8_8 = new byte[]{27, 45, 0};
        var9_9 = new byte[]{27, 77, 1};
        var10_10 = new byte[]{27, 77, 0};
        var11_11 = new byte[]{27, 33, 0};
        var11_11[2] = (byte)(16 | var5_5[2]);
        var12_12 = new byte[]{27, 33, 0};
        var12_12[2] = (byte)(24 | var5_5[2]);
        var13_13 = new byte[]{27, 33, 0};
        var13_13[2] = (byte)(32 | var5_5[2]);
        var14_14 = new byte[]{27, 33, 0};
        var14_14[2] = (byte)(40 | var5_5[2]);
        var15_15 = var10_10;
        var16_16 = new byte[]{27, 33, 0};
        var16_16[2] = (byte)(48 | var5_5[2]);
        var17_17 = var8_8;
        var18_18 = new byte[]{27, 33, 0};
        var18_18[2] = (byte)(56 | var5_5[2]);
        var19_19 = new byte[]{27, 97, 0};
        var20_20 = var7_7;
        var21_21 = new byte[]{27, 97, 1};
        var22_22 = var9_9;
        var23_23 = new byte[]{27, 97, 2};
        var24_24 = var2_2.split("h4sFw8Uj");
        var1_1.write(var5_5);
        var25_25 = 1;
        if (var4_4 == var25_25) {
            var1_1.write(var21_21);
        } else if (var4_4 == 2) {
            var1_1.write(var23_23);
        } else {
            var1_1.write(var19_19);
        }
        var1_1.setNewLineForUSB();
        var26_26 = 0;
        while (var26_26 < var24_24.length) {
            block21 : {
                block22 : {
                    block20 : {
                        block35 : {
                            block19 : {
                                block18 : {
                                    block34 : {
                                        block31 : {
                                            block33 : {
                                                block32 : {
                                                    block30 : {
                                                        block24 : {
                                                            block29 : {
                                                                block28 : {
                                                                    block27 : {
                                                                        block26 : {
                                                                            block25 : {
                                                                                block23 : {
                                                                                    var27_27 = var24_24[var26_26];
                                                                                    if (!var27_27.contains((CharSequence)"h4tKD8Uj") || (var34_34 = var27_27.split("h4tKD8Uj")).length != 2) break block22;
                                                                                    var35_35 = var34_34[0];
                                                                                    var36_36 = var34_34[var25_25];
                                                                                    if (!MyHelper.isValueInteger(var35_35) || var35_35.length() != 3 && var35_35.length() != 4) break block22;
                                                                                    var37_37 = Integer.parseInt((String)var35_35.substring(0, 1));
                                                                                    var38_38 = Integer.parseInt((String)var35_35.substring(1, 2));
                                                                                    var39_39 = Integer.parseInt((String)var35_35.substring(2));
                                                                                    if (var39_39 != 0 || var37_37 != 0) break block23;
                                                                                    var1_1.write(var5_5);
                                                                                    break block24;
                                                                                }
                                                                                var40_40 = 1;
                                                                                if (var39_39 != 0 || var37_37 != var40_40) break block25;
                                                                                var1_1.write(var6_6);
                                                                                ** GOTO lbl-1000
                                                                            }
                                                                            if (var39_39 != var40_40 || var37_37 != 0) break block26;
                                                                            var1_1.write(var11_11);
                                                                            ** GOTO lbl-1000
                                                                        }
                                                                        if (var39_39 != var40_40 || var37_37 != var40_40) break block27;
                                                                        var1_1.write(var12_12);
                                                                        break block24;
                                                                    }
                                                                    if (var39_39 != 2 || var37_37 != 0) break block28;
                                                                    var1_1.write(var16_16);
                                                                    break block24;
                                                                }
                                                                if (var39_39 != 2 || var37_37 != 1) break block29;
                                                                var1_1.write(var18_18);
                                                                break block24;
                                                            }
                                                            if (var39_39 != 4 || var37_37 != 0) break block30;
                                                            var1_1.write(var13_13);
                                                        }
                                                        var31_31 = var22_22;
                                                        var40_40 = 1;
                                                        break block31;
                                                    }
                                                    if (var39_39 != 4) break block32;
                                                    var40_40 = 1;
                                                    if (var37_37 != var40_40) break block33;
                                                    var1_1.write(var14_14);
                                                    ** GOTO lbl-1000
                                                }
                                                var40_40 = 1;
                                            }
                                            if (var39_39 == 11) {
                                                var31_31 = var22_22;
                                                var1_1.write(var31_31);
                                            } else lbl-1000: // 4 sources:
                                            {
                                                var31_31 = var22_22;
                                            }
                                        }
                                        if (var38_38 == var40_40) {
                                            var30_30 = var20_20;
                                            var1_1.write(var30_30);
                                        } else {
                                            var30_30 = var20_20;
                                        }
                                        var33_33 = var5_5;
                                        if (var26_26 != -1 + var24_24.length) ** GOTO lbl110
                                        var42_46 = new StringBuilder();
                                        var42_46.append(var36_36);
                                        var42_46.append("\n");
                                        var45_47 = var42_46.toString();
                                        var1_1.write(var45_47.getBytes(var3_3));
                                        break block34;
lbl110: // 1 sources:
                                        var1_1.write(var36_36.getBytes(var3_3));
                                    }
                                    var32_32 = var24_24;
                                    if (var38_38 != 1) break block18;
                                    var29_29 = var17_17;
                                    try {
                                        var1_1.write(var29_29);
                                        break block19;
                                    }
                                    catch (UnsupportedEncodingException var41_42) {
                                        var28_28 = var15_15;
                                        break block20;
                                    }
                                }
                                var29_29 = var17_17;
                            }
                            if (var39_39 == 11) {
                                var28_28 = var15_15;
                                try {
                                    var1_1.write(var28_28);
                                    break block21;
                                }
                                catch (UnsupportedEncodingException var41_43) {
                                    break block20;
                                }
                            }
                            var28_28 = var15_15;
                            break block21;
                            catch (UnsupportedEncodingException var41_44) {}
                            break block35;
                            catch (UnsupportedEncodingException var41_45) {
                                // empty catch block
                            }
                        }
                        var32_32 = var24_24;
                        var28_28 = var15_15;
                        var29_29 = var17_17;
                    }
                    var41_41.printStackTrace();
                    break block21;
                }
                var28_28 = var15_15;
                var29_29 = var17_17;
                var30_30 = var20_20;
                var31_31 = var22_22;
                var32_32 = var24_24;
                var33_33 = var5_5;
            }
            ++var26_26;
            var15_15 = var28_28;
            var17_17 = var29_29;
            var5_5 = var33_33;
            var24_24 = var32_32;
            var25_25 = 1;
            var20_20 = var30_30;
            var22_22 = var31_31;
        }
    }

    private void printBitmap() {
        boolean bl;
        Bundle bundle;
        PrintService printService;
        block28 : {
            block27 : {
                int n;
                block25 : {
                    block26 : {
                        bundle = new Bundle();
                        printService = new PrintService(this, (Context)this, this.connectionType, -1L);
                        n = this.connectionType;
                        if (n != 0) break block25;
                        if (!Bluetooth.isPrinterConnected((Context)this, (Activity)this)) break block26;
                        printService.setBluetoothServiceInstance(Bluetooth.getServiceInstance());
                        bundle.putString("Connection", "Bluetooth");
                        break block27;
                    }
                    bl = false;
                    break block28;
                }
                if (n == 1) {
                    bundle.putString("Connection", "USB");
                }
            }
            bl = true;
        }
        String string = this.appPurchased ? "Yes" : "No";
        bundle.putString("Purchased", string);
        if (this.connectionType == 0 && !bl) {
            Bluetooth.connectPrinter((Context)this, (Activity)this, (int)0);
            Bluetooth.setPrinterConnectionListener((PrinterConnection)this);
        }
        if (bl) {
            String string2;
            this.printButtonClicked = false;
            this.printedToday = true;
            boolean bl2 = pref.getBoolean("cutpaper", false);
            int n = this.currentMode;
            if (n == 0) {
                Bitmap bitmap = this.getMyPrintableBitmap();
                if (bitmap != null) {
                    byte[] arrby = new byte[]{27, 33, 0};
                    byte[] arrby2 = new byte[]{27, 97, 0};
                    byte[] arrby3 = new byte[]{27, 97, 1};
                    byte[] arrby4 = new byte[]{27, 97, 2};
                    byte[] arrby5 = new byte[]{29, 86, 0};
                    printService.write(arrby);
                    int n2 = this.currentAlign;
                    if (n2 == 1) {
                        printService.write(arrby3);
                    } else if (n2 == 2) {
                        printService.write(arrby4);
                    } else {
                        printService.write(arrby2);
                    }
                    printService.write(arrby);
                    printService.writeBitmap(bitmap);
                    printService.write(arrby2);
                    printService.sendMessage("\n", "GBK");
                    if (bl2) {
                        printService.write(arrby5);
                    }
                    if (pref.getBoolean("opencashdrawer", false)) {
                        printService.write(new byte[]{27, 112, 48, 55, 121});
                    }
                    printService.sendPrint(true);
                    bundle.putString("PrintType", "ImageShareImage");
                    this.mFirebaseAnalytics.logEvent("print", bundle);
                    return;
                }
            } else if (n == 1 && (string2 = MyHelper.getValue(this.etTextView.getText().toString())).trim().length() != 0) {
                RadioButton radioButton = (RadioButton)this.findViewById(2131362863);
                CheckBox checkBox = (CheckBox)this.findViewById(2131362116);
                boolean bl3 = radioButton.isChecked();
                boolean bl4 = checkBox.isChecked();
                boolean bl5 = this.sharedText.trim().length() != 0;
                String string3 = bl5 ? "_Shared" : "";
                if (bl3) {
                    String string4;
                    if (bl4) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("<html><head><meta name='viewport' content='target-densityDpi=device-dpi'/><style>body{margin:0;padding:0;}</style></head><body>");
                        stringBuilder.append("<b>");
                        stringBuilder.append(string2.replaceAll("\n", "<br />"));
                        stringBuilder.append("</b>");
                        string4 = stringBuilder.toString();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("<html><head><meta name='viewport' content='target-densityDpi=device-dpi'/><style>body{margin:0;padding:0;}</style></head><body>");
                        stringBuilder.append(string2.replaceAll("\n", "<br />"));
                        string4 = stringBuilder.toString();
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string4);
                    stringBuilder.append("</body></html>");
                    String string5 = stringBuilder.toString();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("ImageShareTextImg");
                    stringBuilder2.append(string3);
                    bundle.putString("PrintType", stringBuilder2.toString());
                    this.bitmapPrint(printService, string5, bundle);
                    return;
                }
                this.codePagesCounts.clear();
                String string6 = string2.replaceAll("\u02c8", "'");
                this.textPossibleEncoding = "";
                this.textPossibleCodePageNumber = 0;
                if (this.codePageOption == 2) {
                    this.check4CodePage(string6, -1L);
                }
                byte[] arrby = new byte[]{27, 33, 0};
                byte[] arrby6 = new byte[]{27, 97, 0};
                byte[] arrby7 = new byte[]{29, 86, 0};
                byte[] arrby8 = new byte[]{27, 33, 0};
                arrby8[2] = (byte)(8 | arrby[2]);
                printService.write(arrby);
                printService.write(arrby6);
                if (bl4) {
                    printService.write(arrby8);
                }
                if (this.textPossibleEncoding.trim().length() == 0) {
                    printService.sendMessage(string6, this.charSet);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("ImageShareTextNoEncoding");
                    stringBuilder.append(string3);
                    bundle.putString("PrintType", stringBuilder.toString());
                } else {
                    byte[] arrby9 = new byte[]{27, 116, (byte)this.textPossibleCodePageNumber};
                    printService.write(arrby9);
                    try {
                        printService.write(string6.getBytes(this.textPossibleEncoding));
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("ImageShareTextEncoded");
                        stringBuilder.append(string3);
                        bundle.putString("PrintType", stringBuilder.toString());
                    }
                    catch (UnsupportedEncodingException unsupportedEncodingException) {
                        unsupportedEncodingException.printStackTrace();
                    }
                }
                printService.sendMessage("\n", this.charSet);
                if (bl2) {
                    printService.write(arrby7);
                }
                if (pref.getBoolean("opencashdrawer", false)) {
                    printService.write(new byte[]{27, 112, 48, 55, 121});
                }
                printService.sendPrint(true);
                this.mFirebaseAnalytics.logEvent("print", bundle);
                return;
            }
        } else {
            this.printButtonClicked = true;
        }
    }

    /*
     * Exception decompiling
     */
    private void printBitmapWithTemplate() {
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

    private void processTextOCR() {
        this.onDeviceTextRecognize();
    }

    private void rateAppDialog() {
        block5 : {
            boolean bl;
            int n;
            String string;
            block6 : {
                String string2;
                block7 : {
                    int n2;
                    if (!this.printedToday || (n2 = this.imageSelectCategory) != 2 && n2 != 3) break block5;
                    n = pref.getInt("appasked2ratecount", 0);
                    string2 = pref.getString("appshowed2ratedate", "");
                    string = MyHelper.getCurrentDate();
                    int n3 = string2.trim().length() != 0 ? MyHelper.getCountOfDays(string2, string) : 0;
                    bl = false;
                    if (n >= 4) break block6;
                    if (n3 == 0) break block7;
                    bl = false;
                    if (n3 <= 15) break block6;
                }
                boolean bl2 = string2.equals((Object)string);
                bl = false;
                if (!bl2) {
                    bl = true;
                }
            }
            if (bl) {
                SharedPreferences.Editor editor = pref.edit();
                editor.putInt("appasked2ratecount", n + 1);
                editor.putString("appshowed2ratedate", string);
                editor.apply();
                int n4 = this.imageSelectCategory;
                String string3 = n4 == 2 ? "ImageShare" : (n4 == 3 ? "ImageShareText" : "Image");
                MyHelper.rateApp(this, string3, this.mFirebaseAnalytics);
                return;
            }
            this.finish();
            return;
        }
        this.finish();
    }

    private void recreateBitmap() {
        this.showProgressDialog();
        new Handler().postDelayed(new Runnable(){

            public void run() {
                ImageSelectActivity.this.recreateBitmap1();
                ImageSelectActivity.this.dismissProgressDialog();
            }
        }, 100L);
    }

    private void recreateBitmap1() {
        Bitmap bitmap = this.tryNewEffect && this.imageSelectCategory == 2 ? ImageFilter.getImageEffect((Context)this, this.sourceBitmap, this.currentEffect) : this.getFilteredBitmap();
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                return;
            }
            int n = this.currentResizeValue;
            if (n == 100 && this.currentCompressValue == 100) {
                this.sourceImageView.setImageBitmap(bitmap);
                return;
            }
            if (this.currentCompressValue == 100) {
                int n2 = bitmap.getWidth();
                int n3 = bitmap.getHeight();
                int n4 = this.currentResizeValue;
                int n5 = n2 * n4 / 100;
                int n6 = n3 * n4 / 100;
                Bitmap bitmap2 = this.getResizedBitmap(bitmap.copy(bitmap.getConfig(), true), n5, n6);
                Bitmap bitmap3 = Bitmap.createBitmap((int)n2, (int)n6, (Bitmap.Config)Bitmap.Config.ARGB_8888);
                bitmap3.eraseColor(-1);
                Canvas canvas = new Canvas(bitmap3);
                int n7 = this.currentAlign;
                int n8 = n7 == 1 ? (n2 - bitmap2.getWidth()) / 2 : (n7 == 2 ? n2 - bitmap2.getWidth() : 0);
                canvas.drawBitmap(bitmap2, (float)n8, (float)false, null);
                this.sourceImageView.setImageBitmap(bitmap3);
                return;
            }
            if (n == 100) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, this.currentCompressValue, (OutputStream)byteArrayOutputStream);
                Bitmap bitmap4 = BitmapFactory.decodeStream((InputStream)new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                this.sourceImageView.setImageBitmap(bitmap4);
                return;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.currentCompressValue, (OutputStream)byteArrayOutputStream);
            Bitmap bitmap5 = BitmapFactory.decodeStream((InputStream)new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            int n9 = bitmap5.getWidth();
            int n10 = bitmap5.getHeight();
            int n11 = this.currentResizeValue;
            int n12 = n9 * n11 / 100;
            int n13 = n10 * n11 / 100;
            Bitmap bitmap6 = this.getResizedBitmap(bitmap5.copy(bitmap5.getConfig(), true), n12, n13);
            Bitmap bitmap7 = Bitmap.createBitmap((int)n9, (int)n13, (Bitmap.Config)Bitmap.Config.ARGB_8888);
            bitmap7.eraseColor(-1);
            Canvas canvas = new Canvas(bitmap7);
            int n14 = this.currentAlign;
            int n15 = n14 == 1 ? (n9 - bitmap6.getWidth()) / 2 : (n14 == 2 ? n9 - bitmap6.getWidth() : 0);
            canvas.drawBitmap(bitmap6, (float)n15, (float)false, null);
            this.sourceImageView.setImageBitmap(bitmap7);
        }
    }

    public static void safedk_ImageSelectActivity_startActivityForResult_bd212fa6f6766138ed26004fd38383b2(ImageSelectActivity imageSelectActivity, Intent intent, int n) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/imageprocessing/ImageSelectActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (intent == null) {
            return;
        }
        imageSelectActivity.startActivityForResult(intent, n);
    }

    private Bitmap scaleBitmapDown(Bitmap bitmap, int n) {
        int n2;
        int n3 = bitmap.getWidth();
        int n4 = bitmap.getHeight();
        if (n4 > n3) {
            int n5 = (int)((float)n * (float)n3 / (float)n4);
            n2 = n;
            n = n5;
        } else {
            n2 = n3 > n4 ? (int)((float)n * (float)n4 / (float)n3) : n;
        }
        return Bitmap.createScaledBitmap((Bitmap)bitmap, (int)n, (int)n2, (boolean)false);
    }

    private void setAlign() {
        this.rloutAlign.setVisibility(0);
        this.rloutResize.setVisibility(8);
        this.rloutCompress.setVisibility(8);
        final AppCompatImageView appCompatImageView = (AppCompatImageView)this.findViewById(2131362881);
        final AppCompatImageView appCompatImageView2 = (AppCompatImageView)this.findViewById(2131362873);
        final AppCompatImageView appCompatImageView3 = (AppCompatImageView)this.findViewById(2131362894);
        final TextView textView = (TextView)this.findViewById(2131363128);
        View.OnClickListener onClickListener = new View.OnClickListener(){

            public void onClick(View view) {
                ImageSelectActivity.this.currentAlign = 0;
                textView.setText((CharSequence)ImageSelectActivity.this.getString(2131820546));
                appCompatImageView.setColorFilter(Color.parseColor((String)"#0094FF"));
                appCompatImageView2.setColorFilter(Color.parseColor((String)"#666666"));
                appCompatImageView3.setColorFilter(Color.parseColor((String)"#666666"));
                ImageSelectActivity.this.recreateBitmap();
            }
        };
        appCompatImageView.setOnClickListener(onClickListener);
        View.OnClickListener onClickListener2 = new View.OnClickListener(){

            public void onClick(View view) {
                ImageSelectActivity.this.currentAlign = 1;
                textView.setText((CharSequence)ImageSelectActivity.this.getString(2131820544));
                appCompatImageView.setColorFilter(Color.parseColor((String)"#666666"));
                appCompatImageView2.setColorFilter(Color.parseColor((String)"#0094FF"));
                appCompatImageView3.setColorFilter(Color.parseColor((String)"#666666"));
                ImageSelectActivity.this.recreateBitmap();
            }
        };
        appCompatImageView2.setOnClickListener(onClickListener2);
        View.OnClickListener onClickListener3 = new View.OnClickListener(){

            public void onClick(View view) {
                ImageSelectActivity.this.currentAlign = 2;
                textView.setText((CharSequence)ImageSelectActivity.this.getString(2131820547));
                appCompatImageView.setColorFilter(Color.parseColor((String)"#666666"));
                appCompatImageView2.setColorFilter(Color.parseColor((String)"#666666"));
                appCompatImageView3.setColorFilter(Color.parseColor((String)"#0094FF"));
                ImageSelectActivity.this.recreateBitmap();
            }
        };
        appCompatImageView3.setOnClickListener(onClickListener3);
        int n = this.currentAlign;
        if (n == 0) {
            appCompatImageView.callOnClick();
            return;
        }
        if (n == 1) {
            appCompatImageView2.callOnClick();
            return;
        }
        if (n == 2) {
            appCompatImageView3.callOnClick();
        }
    }

    private void setBlackWhiteEffect() {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558674);
        dialog.show();
        TextView textView = (TextView)dialog.findViewById(2131363151);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        final EditText editText = (EditText)dialog.findViewById(2131362225);
        textView.setText((CharSequence)"Black & White Contrast");
        editText.setInputType(2);
        InputFilter[] arrinputFilter = new InputFilter[]{new InputFilter.LengthFilter(3)};
        editText.setFilters(arrinputFilter);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.currentBWValue);
        stringBuilder.append("");
        editText.setText((CharSequence)stringBuilder.toString());
        editText.requestFocus();
        editText.setEnabled(true);
        textView2.setVisibility(8);
        ((Button)dialog.findViewById(2131361984)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        ((Button)dialog.findViewById(2131362018)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
                ImageSelectActivity.this.showProgressDialog();
                new Handler().postDelayed(new Runnable(){

                    public void run() {
                        ImageSelectActivity.this.currentBWValue = MyHelper.getValueInteger(editText.getText().toString());
                        if (ImageSelectActivity.this.currentBWValue < 10) {
                            ImageSelectActivity.this.currentBWValue = 10;
                        }
                        if (ImageSelectActivity.this.currentBWValue > 450) {
                            ImageSelectActivity.this.currentBWValue = 450;
                        }
                        ImageSelectActivity.this.currentBWBitmap = MyHelper.createContrast(ImageSelectActivity.this.sourceBitmap, ImageSelectActivity.this.currentBWValue);
                        ImageSelectActivity.this.currentEffect = 2;
                        ImageSelectActivity.this.recreateBitmap();
                        ImageSelectActivity.this.dismissProgressDialog();
                    }
                }, 300L);
            }

        });
    }

    private void setCompress() {
        this.rloutAlign.setVisibility(8);
        this.rloutResize.setVisibility(8);
        this.rloutCompress.setVisibility(0);
        SeekBar seekBar = (SeekBar)this.findViewById(2131362991);
        final TextView textView = (TextView)this.findViewById(2131363137);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.currentCompressValue);
        stringBuilder.append("%");
        textView.setText((CharSequence)stringBuilder.toString());
        seekBar.setProgress(100 - this.currentCompressValue);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){

            public void onProgressChanged(SeekBar seekBar, int n, boolean bl) {
                ImageSelectActivity.this.currentCompressValue = 100 - n;
                TextView textView2 = textView;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(ImageSelectActivity.this.currentCompressValue);
                stringBuilder.append("%");
                textView2.setText((CharSequence)stringBuilder.toString());
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                ImageSelectActivity.this.recreateBitmap();
            }
        });
    }

    private void setDefaultTemplate() {
        this.imgSelectTemplate.setColorFilter(ContextCompat.getColor((Context)this, (int)2131099823), PorterDuff.Mode.SRC_IN);
        final ArrayList arrayList = new ArrayList();
        arrayList.add((Object)new Templates(-1, this.getString(2131821081)));
        Cursor cursor = this.myDatabase.rawQuery("SELECT _id,name FROM savedlist WHERE type=1", null);
        if (cursor.moveToFirst()) {
            do {
                arrayList.add((Object)new Templates(cursor.getInt(cursor.getColumnIndexOrThrow("_id")), MyHelper.getValue(cursor.getString(cursor.getColumnIndexOrThrow("name")))));
            } while (cursor.moveToNext());
        }
        cursor.close();
        this.imgSelectTemplate.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                final Dialog dialog = new Dialog((Context)ImageSelectActivity.this);
                dialog.getWindow().requestFeature(1);
                dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                dialog.setContentView(2131558656);
                dialog.setCancelable(true);
                dialog.show();
                dialog.getWindow().clearFlags(131080);
                if (Build.VERSION.SDK_INT >= 3) {
                    dialog.getWindow().setSoftInputMode(5);
                }
                ListView listView = (ListView)dialog.findViewById(2131362722);
                TextView textView = (TextView)dialog.findViewById(2131363174);
                arrayList.clear();
                arrayList.add((Object)new Templates(-1, ImageSelectActivity.this.getString(2131821081)));
                Cursor cursor = ImageSelectActivity.this.myDatabase.rawQuery("SELECT _id,name FROM savedlist WHERE type=1", null);
                if (cursor.moveToFirst()) {
                    do {
                        arrayList.add((Object)new Templates(cursor.getInt(cursor.getColumnIndexOrThrow("_id")), MyHelper.getValue(cursor.getString(cursor.getColumnIndexOrThrow("name")))));
                    } while (cursor.moveToNext());
                }
                cursor.close();
                textView.setText((CharSequence)ImageSelectActivity.this.getString(2131821220));
                ImageSelectActivity imageSelectActivity = ImageSelectActivity.this;
                SharedTemplatesAdapter sharedTemplatesAdapter = new SharedTemplatesAdapter((Context)imageSelectActivity, (ArrayList<Templates>)arrayList, imageSelectActivity.selectedTemplate);
                listView.setAdapter((ListAdapter)sharedTemplatesAdapter);
                sharedTemplatesAdapter.setListener(new SharedTemplatesAdapter.MyListener(){

                    public static void safedk_ImageSelectActivity_startActivity_dbe590e91a8ace62d681b32ef448c7bd(ImageSelectActivity imageSelectActivity, Intent intent) {
                        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/imageprocessing/ImageSelectActivity;->startActivity(Landroid/content/Intent;)V");
                        if (intent == null) {
                            return;
                        }
                        imageSelectActivity.startActivity(intent);
                    }

                    @Override
                    public void onEditTemplate(int n, String string) {
                        dialog.dismiss();
                        Intent intent = new Intent((Context)ImageSelectActivity.this, MainActivity.class);
                        intent.putExtra("listid", (long)n);
                        intent.putExtra("listtitle", string);
                        1.safedk_ImageSelectActivity_startActivity_dbe590e91a8ace62d681b32ef448c7bd(ImageSelectActivity.this, intent);
                    }

                    @Override
                    public void onSelectTemplate(int n, String string) {
                        dialog.dismiss();
                        ImageSelectActivity.this.selectedTemplate = n;
                        String string2 = ImageSelectActivity.this.imageSelectCategory == 3 ? "selected_templateid_text" : "selected_templateid_img";
                        pref.edit().putInt(string2, ImageSelectActivity.this.selectedTemplate).apply();
                        if (ImageSelectActivity.this.selectedTemplate == -1) {
                            ImageSelectActivity.this.imgSelectTemplate.setColorFilter(ContextCompat.getColor((Context)ImageSelectActivity.this, (int)2131099823), PorterDuff.Mode.SRC_IN);
                            return;
                        }
                        ImageSelectActivity.this.imgSelectTemplate.setColorFilter(ContextCompat.getColor((Context)ImageSelectActivity.this, (int)2131099826), PorterDuff.Mode.SRC_IN);
                    }
                });
                dialog.findViewById(2131362150).setVisibility(8);
                AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131361876);
                appCompatImageView.setVisibility(0);
                appCompatImageView.setOnClickListener(new View.OnClickListener(){

                    public void onClick(View view) {
                        dialog.dismiss();
                        ImageSelectActivity.this.createSharedTemplate();
                    }
                });
                if (arrayList.size() == 1) {
                    dialog.dismiss();
                    ImageSelectActivity.this.createSharedTemplate();
                }
            }

        });
        String string = this.imageSelectCategory == 3 ? "selected_templateid_text" : "selected_templateid_img";
        int n = pref.getInt(string, -1);
        if (n != -1) {
            for (int i = 0; i < arrayList.size(); ++i) {
                if (n != ((Templates)arrayList.get((int)i)).id) continue;
                this.selectedTemplate = n;
                this.imgSelectTemplate.setColorFilter(ContextCompat.getColor((Context)this, (int)2131099826), PorterDuff.Mode.SRC_IN);
                return;
            }
        }
    }

    private void setLoadingInterStitial() {
        long l = pref.getLong("lastadsrefreshed", 0L);
        if (l == 0L) {
            AdMediation.loadInterstitialAd();
            return;
        }
        if (new Date().getTime() - l > (long)(1000 * Application.getInterstitialGap())) {
            AdMediation.loadInterstitialAd();
        }
    }

    private void setResize() {
        this.rloutAlign.setVisibility(8);
        this.rloutResize.setVisibility(0);
        this.rloutCompress.setVisibility(8);
        SeekBar seekBar = (SeekBar)this.findViewById(2131362992);
        final TextView textView = (TextView)this.findViewById(2131363191);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.currentResizeValue);
        stringBuilder.append("%");
        textView.setText((CharSequence)stringBuilder.toString());
        seekBar.setProgress(100 - this.currentResizeValue);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){

            public void onProgressChanged(SeekBar seekBar, int n, boolean bl) {
                ImageSelectActivity.this.currentResizeValue = 100 - n;
                TextView textView2 = textView;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(ImageSelectActivity.this.currentResizeValue);
                stringBuilder.append("%");
                textView2.setText((CharSequence)stringBuilder.toString());
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                ImageSelectActivity.this.recreateBitmap();
            }
        });
    }

    private void showImageEffects() {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558656);
        dialog.setCancelable(true);
        dialog.show();
        ListView listView = (ListView)dialog.findViewById(2131362722);
        ((TextView)dialog.findViewById(2131363174)).setText((CharSequence)this.getString(2131820697));
        EffectsAdapter effectsAdapter = new EffectsAdapter((Context)this, MyHelper.getEffects(), this.currentEffect);
        listView.setAdapter((ListAdapter)effectsAdapter);
        effectsAdapter.setOnEffectsListener(new EffectsAdapter.OnEffectsListener(){

            @Override
            public void onEffectSelected(int n) {
                dialog.dismiss();
                ImageSelectActivity.this.currentEffect = n;
                ImageSelectActivity.this.recreateBitmap();
            }
        });
        ((AppCompatImageView)dialog.findViewById(2131362150)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
    }

    @Override
    public void connected(boolean bl) {
        if (bl && this.printButtonClicked) {
            if (this.selectedTemplate == -1) {
                this.printBitmap();
                return;
            }
            this.printBitmapWithTemplate();
        }
    }

    protected void dismissProgressDialog() {
        Dialog dialog = this.progressBarDialog;
        if (dialog != null && this.activityRunning && dialog.isShowing()) {
            this.progressBarDialog.dismiss();
        }
    }

    public String getRTLContent(int n) {
        SQLiteDatabase sQLiteDatabase = this.myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT content FROM rtltoltrcontent WHERE entriesid=");
        stringBuilder.append(n);
        Cursor cursor = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
        String string = cursor.moveToFirst() ? cursor.getString(cursor.getColumnIndexOrThrow("content")) : "";
        cursor.close();
        return string;
    }

    public Bitmap getResizedBitmap(Bitmap bitmap, int n) {
        int n2 = pref.getInt("pwidth", 48);
        int n3 = Math.round((float)(n2 * 8));
        if (n < 1 || n > 99) {
            n = 100;
        }
        if (n != 100) {
            n3 = Math.round((float)(8 * (n2 * n / 100)));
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
        return bitmap;
    }

    public Bitmap getResizedBitmap(Bitmap bitmap, int n, int n2) {
        int n3 = bitmap.getWidth();
        int n4 = bitmap.getHeight();
        float f = (float)n / (float)n3;
        float f2 = (float)n2 / (float)n4;
        Matrix matrix = new Matrix();
        matrix.postScale(f, f2);
        return Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n3, (int)n4, (Matrix)matrix, (boolean)false);
    }

    public String getShortCodeFormattedContent(String string) {
        if (pref.getBoolean("shortcodes", true)) {
            int n = pref.getInt("myno", 1);
            MyHelper.setDayAlias(pref.getString("dayalias", ""));
            String string2 = string.replaceAll("#day_no#", MyHelper.getShortCode(15)).replaceAll("#month#", MyHelper.getShortCode(16)).replaceAll("#year#", MyHelper.getShortCode(17)).replaceAll("#date1#", MyHelper.getShortCode(1)).replaceAll("#date2#", MyHelper.getShortCode(2)).replaceAll("#date3#", MyHelper.getShortCode(3)).replaceAll("#date4#", MyHelper.getShortCode(6)).replaceAll("#date5#", MyHelper.getShortCode(7)).replaceAll("#date6#", MyHelper.getShortCode(8)).replaceAll("#date7#", MyHelper.getShortCode(10)).replaceAll("#date8#", MyHelper.getShortCode(11)).replaceAll("#date9#", MyHelper.getShortCode(12)).replaceAll("#time12#", MyHelper.getShortCode(4)).replaceAll("#time24#", MyHelper.getShortCode(5)).replaceAll("#time1#", MyHelper.getShortCode(13)).replaceAll("#time2#", MyHelper.getShortCode(14)).replaceAll("#day#", MyHelper.getShortCode(9));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n);
            stringBuilder.append("");
            string = string2.replaceAll("#myno#", stringBuilder.toString());
        }
        return string;
    }

    public /* synthetic */ void lambda$onCreate$0$mate-bluetoothprint-imageprocessing-ImageSelectActivity(FirebaseRemoteConfig firebaseRemoteConfig, Task task) {
        if (task.isSuccessful()) {
            firebaseRemoteConfig.activate();
        }
        SharedPreferences.Editor editor = pref.edit();
        this.checkCountryInfo(firebaseRemoteConfig.getString("countryinfo"), firebaseRemoteConfig.getString("countryinforparam"));
        editor.putString("imgad", firebaseRemoteConfig.getString("imgad"));
        String string = firebaseRemoteConfig.getString("interstgap");
        if (MyHelper.isValueInteger(string)) {
            this.interstialgap = Integer.parseInt((String)string);
        }
        Application.setInterstitialGap(this.interstialgap);
        editor.putString("rating_desc", firebaseRemoteConfig.getString("rating_desc"));
        editor.apply();
        if (!this.loadedAdsRequested && !this.country.equals((Object)"")) {
            this.loadAdvertisement();
        }
    }

    /*
     * Exception decompiling
     */
    public void makeBitmap(PrintService var1, WebView var2, WebView var3, Dialog var4, String var5, Bundle var6) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl142 : ALOAD_1 : trying to set 1 previously set to 0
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

    public void onBackPressed() {
        if (!this.appPurchased) {
            String string = pref.getString("imgad", "");
            if (!string.equals((Object)"2") && !string.equals((Object)"3")) {
                this.rateAppDialog();
                return;
            }
            if (AdMediation.isInterstitialAdReady()) {
                this.showProgressDialog();
                new Handler().postDelayed(new Runnable(){

                    public void run() {
                        ImageSelectActivity.this.dismissProgressDialog();
                        AdMediation.showInterstitialAd();
                        pref.edit().putLong("lastadsrefreshed", new Date().getTime()).apply();
                        ImageSelectActivity.this.finish();
                    }
                }, 2000L);
                return;
            }
            this.rateAppDialog();
            return;
        }
        this.rateAppDialog();
    }

    /*
     * Exception decompiling
     */
    protected void onCreate(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl52 : ALOAD_0 : trying to set 1 previously set to 0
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
            dialog2.setContentView(2131558534);
            dialog2.setCancelable(false);
            this.progressBarDialog = dialog2;
            dialog2.show();
            return;
        }
        dialog.show();
    }

}

