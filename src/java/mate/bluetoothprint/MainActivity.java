/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.ActivityNotFoundException
 *  android.content.ContentResolver
 *  android.content.ContentValues
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteConstraintException
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.graphics.Color
 *  android.graphics.Paint
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Environment
 *  android.os.Handler
 *  android.os.ParcelFileDescriptor
 *  android.text.Html
 *  android.text.InputFilter
 *  android.text.InputFilter$LengthFilter
 *  android.text.TextWatcher
 *  android.util.Log
 *  android.view.LayoutInflater
 *  android.view.Menu
 *  android.view.MenuInflater
 *  android.view.MenuItem
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnLongClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.ArrayAdapter
 *  android.widget.AutoCompleteTextView
 *  android.widget.Button
 *  android.widget.CheckBox
 *  android.widget.CompoundButton
 *  android.widget.CompoundButton$OnCheckedChangeListener
 *  android.widget.EditText
 *  android.widget.Filter
 *  android.widget.Filter$FilterResults
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.RadioButton
 *  android.widget.RelativeLayout
 *  android.widget.SeekBar
 *  android.widget.SeekBar$OnSeekBarChangeListener
 *  android.widget.TextView
 *  android.widget.Toast
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.content.res.AppCompatResources
 *  androidx.appcompat.widget.AppCompatButton
 *  androidx.appcompat.widget.AppCompatImageButton
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.core.app.ActivityCompat
 *  androidx.recyclerview.widget.ItemTouchHelper
 *  com.google.android.material.bottomsheet.BottomSheetBehavior
 *  com.google.android.material.bottomsheet.BottomSheetDialog
 *  com.google.android.material.floatingactionbutton.FloatingActionButton
 *  com.google.firebase.analytics.FirebaseAnalytics
 *  com.google.zxing.BarcodeFormat
 *  com.google.zxing.WriterException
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
 *  java.io.PrintStream
 *  java.io.Serializable
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Calendar
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.Date
 *  java.util.Locale
 *  java.util.Random
 *  java.util.regex.Pattern
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.text.Html;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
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
import java.io.PrintStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Pattern;
import mate.bluetoothprint.Bluetooth;
import mate.bluetoothprint.MainActivity;
import mate.bluetoothprint.Preview;
import mate.bluetoothprint.adapters.MenuItemsAdapter;
import mate.bluetoothprint.adapters.RecognitionLanguageSelectAdapter;
import mate.bluetoothprint.background.CodePagesCount;
import mate.bluetoothprint.background.FileDialog;
import mate.bluetoothprint.background.PlainPrint;
import mate.bluetoothprint.background.ThermalPrintService;
import mate.bluetoothprint.constants.CodePages;
import mate.bluetoothprint.constants.RecognitionLanguageCodes;
import mate.bluetoothprint.helpers.Advertisement;
import mate.bluetoothprint.helpers.Application;
import mate.bluetoothprint.helpers.MyBitmaps;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.helpers.PrintService;
import mate.bluetoothprint.imageprocessing.GalleryActivity;
import mate.bluetoothprint.interfaces.AlertMagnatic;
import mate.bluetoothprint.interfaces.PrinterConnection;
import mate.bluetoothprint.interfaces.RecycleViewEntries;
import mate.bluetoothprint.model.AutoSuggestFields;
import mate.bluetoothprint.model.LanguageFields;
import mate.bluetoothprint.model.RandomShortCodeFields;
import mate.bluetoothprint.model.RunTimeShortCodeFields;
import mate.bluetoothprint.model.ShortCodeEvents;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity
extends AppCompatActivity
implements PrinterConnection,
RecycleViewEntries {
    static String csvMChars = "csvminchars";
    static String csvencoding = "csvencoding";
    static String csvfirstrowbold = "csvfirstrowbold";
    static String csvlastcolumnrightalign = "csvlastcolumnrightalign";
    private static SharedPreferences pref;
    int REQUEST_CONNECT_DEVICE = 6;
    int REQUEST_ENABLE_BT = 4;
    String TAG = "BPRINT";
    ArrayList<RunTimeShortCodeFields> activeRunTimeShortCodes;
    boolean activityRunning = true;
    boolean addBarcodeNumber = true;
    boolean addimagewarningshow = true;
    boolean appPurchased = false;
    boolean autoUndefTextSpecial = true;
    boolean autoconnect = false;
    int barcodeType = 0;
    boolean blockRotateVisible = false;
    String bluetoothMacAddress = "";
    private View bottom_sheet;
    boolean browserPrintEnabled = false;
    boolean browserPrintIntent = false;
    boolean capturePreview = false;
    String charSet = "cp437";
    int codePageOption = 2;
    ArrayList<CodePagesCount> codePagesCounts = new ArrayList();
    int connectionType = 0;
    String country = "";
    boolean createdBitmap = false;
    String currentBorderProperties = "";
    String currentContent = "";
    String currentMarginProperties = "";
    String currentPhotoPath = "";
    int currentPosition = 0;
    int currentRotate = 0;
    int currentTextAlign = 0;
    long editImgId = -1L;
    boolean enableDragNDrop = true;
    boolean enableShortCodes = false;
    int entriesCount = 0;
    EditText etBarcodeType;
    EditText etBarcodeValue;
    EditText etMIC;
    EditText etSelectFont;
    RelativeLayout home_rlout;
    FloatingActionButton icPrint;
    AppCompatImageButton imgMore;
    AppCompatImageButton imgViewAllEntries;
    boolean installModuleRequestSent = false;
    int interType = 0;
    boolean languageSettingsShown = false;
    int largestSort = 0;
    long listId = -1L;
    String listTitle = "";
    private BottomSheetBehavior mBehavior;
    private BottomSheetDialog mBottomSheetDialog;
    private FirebaseAnalytics mFirebaseAnalytics;
    private ItemTouchHelper mItemTouchHelper;
    String mToday = "";
    Cursor myCursor;
    SQLiteDatabase myDatabase = null;
    String mynoshortcode = "myno";
    boolean openCashDrawer = false;
    PlainPrint pp;
    boolean printCommandSent = false;
    boolean printRequested = false;
    int printWidth = 48;
    ArrayList<RandomShortCodeFields> randomShortCodes;
    String recognitionLanguageCode = "";
    boolean refreshingFonts = false;
    int reqBorderProperties = 1014;
    int reqCodeSettings = 1015;
    int reqMICAddText = 1021;
    int reqPermSelectPDF = 1017;
    int reqSelectFontCodepageOption = 1012;
    int reqSelectFontSpecialText = 1013;
    int reqShortCodes = 1018;
    int reqTabularContent = 1019;
    int requestCameraAccess = 1020;
    int requestCaptureImageWithCamera = 8;
    int requestCodeTabularData = 1;
    int requestSAFSelectCSVFile = 10;
    int requestSAFSelectImage = 3;
    int requestSAFSelectNotepadFile = 9;
    int requestSAFSelectPDFFile = 11;
    int requestSelectImage = 2;
    int rqBarcodeScanCode = 1010;
    int rqPermEditImage = 1016;
    int rqPermSelectCSV = 1004;
    int rqPermSelectImage = 1001;
    int rqPermSelectNotepad = 1002;
    int rqPermSelectPDF = 1003;
    int rqPermSelectPDFAsImage = 1010;
    int rqQrScanCode = 1011;
    int rqStartMIC = 1006;
    ArrayList<RunTimeShortCodeFields> runTimeShortCodes;
    String selected_file = "";
    String separator = "ht3BDh";
    int shortCodesInputStatus = 0;
    boolean specialTextHTMLEditable = false;
    String tabContent = "";
    String textSpecialFont = "default";
    TextView txtBarcodeDescValue;

    static /* synthetic */ void access$000(MainActivity mainActivity) {
        mainActivity.showBottomSheetDialog();
    }

    static /* synthetic */ void access$100(MainActivity mainActivity) {
        mainActivity.printBtnClick();
    }

    static /* synthetic */ BottomSheetDialog access$1000(MainActivity mainActivity) {
        return mainActivity.mBottomSheetDialog;
    }

    static /* synthetic */ void access$1100(MainActivity mainActivity, boolean bl, int n) {
        mainActivity.addTextSpecial(bl, n);
    }

    static /* synthetic */ void access$1200(MainActivity mainActivity, Activity activity, String string2, int n) {
        mainActivity.requestRuntimePermission(activity, string2, n);
    }

    static /* synthetic */ void access$1300(MainActivity mainActivity) {
        mainActivity.addPDF();
    }

    static /* synthetic */ void access$1400(MainActivity mainActivity, String string2) {
        mainActivity.select_file_to_import(string2);
    }

    static /* synthetic */ void access$1500(MainActivity mainActivity) {
        mainActivity.enableAdvertisements();
    }

    static /* synthetic */ void access$1600(MainActivity mainActivity) {
        mainActivity.setLoadingInterstitial();
    }

    static /* synthetic */ int access$1700(MainActivity mainActivity) {
        return mainActivity.getTemplatesSize();
    }

    static /* synthetic */ FirebaseAnalytics access$1800(MainActivity mainActivity) {
        return mainActivity.mFirebaseAnalytics;
    }

    static /* synthetic */ boolean access$1900(MainActivity mainActivity, String string2, String string3) {
        return mainActivity.entryAlreayExists(string2, string3);
    }

    static /* synthetic */ void access$200(MainActivity mainActivity) {
        mainActivity.backpressCall();
    }

    static /* synthetic */ boolean access$2300(MainActivity mainActivity, String string2, String string3) {
        return mainActivity.isBarcodeValuesCorrect(string2, string3);
    }

    static /* synthetic */ void access$2400(MainActivity mainActivity) {
        mainActivity.captureImageWithCamera();
    }

    static /* synthetic */ String access$2500(MainActivity mainActivity) {
        return mainActivity.getPrintDesc();
    }

    static /* synthetic */ void access$2600(MainActivity mainActivity, String string2, long l, boolean bl) {
        mainActivity.check4CodePage(string2, l, bl);
    }

    static /* synthetic */ void access$2700(MainActivity mainActivity) {
        mainActivity.startMIC();
    }

    static /* synthetic */ void access$2800(MainActivity mainActivity) {
        mainActivity.setRecognitionLanguage();
    }

    static /* synthetic */ void access$2900(MainActivity mainActivity, String string2, String string3, int n) {
        mainActivity.logEventEncodingsSuccess(string2, string3, n);
    }

    static /* synthetic */ void access$300(MainActivity mainActivity) {
        mainActivity.editTitle();
    }

    static /* synthetic */ void access$3000(MainActivity mainActivity, String string2, long l, boolean bl, boolean bl2, boolean bl3) {
        mainActivity.checkUncommonEncoding(string2, l, bl, bl2, bl3);
    }

    static /* synthetic */ void access$3100(MainActivity mainActivity, String string2, String string3) {
        mainActivity.logEventEncodingsUnknown(string2, string3);
    }

    static /* synthetic */ ItemTouchHelper access$3200(MainActivity mainActivity) {
        return mainActivity.mItemTouchHelper;
    }

    static /* synthetic */ ItemTouchHelper access$3202(MainActivity mainActivity, ItemTouchHelper itemTouchHelper) {
        mainActivity.mItemTouchHelper = itemTouchHelper;
        return itemTouchHelper;
    }

    static /* synthetic */ void access$3300(MainActivity mainActivity, int n) {
        mainActivity.setMyBitmaps(n);
    }

    static /* synthetic */ void access$3400(MainActivity mainActivity) {
        mainActivity.checkActiveRunTimeShortCodes();
    }

    static /* synthetic */ void access$3500(MainActivity mainActivity, int n, int n2) {
        mainActivity.moveItemEntry(n, n2);
    }

    static /* synthetic */ void access$400(MainActivity mainActivity) {
        mainActivity.showSettings();
    }

    static /* synthetic */ SharedPreferences access$500() {
        return pref;
    }

    static /* synthetic */ void access$600(MainActivity mainActivity) {
        mainActivity.setUsageCount();
    }

    static /* synthetic */ void access$700(MainActivity mainActivity) {
        mainActivity.cloneTemplate();
    }

    static /* synthetic */ void access$800(MainActivity mainActivity) {
        mainActivity.deleteTemplate();
    }

    static /* synthetic */ void access$900(MainActivity mainActivity) {
        mainActivity.deleteTemplateConfirm();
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
                final /* synthetic */ MainActivity this$0;
                {
                    this.this$0 = mainActivity;
                }

                public int compare(CodePagesCount codePagesCount, CodePagesCount codePagesCount2) {
                    return codePagesCount2.count - codePagesCount.count;
                }
            });
        }
    }

    private void addPDF() {
        if (!this.hasRuntimePermission((Context)this, "android.permission.READ_EXTERNAL_STORAGE")) {
            ActivityCompat.requestPermissions((Activity)this, (String[])new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, (int)this.rqPermSelectPDF);
            return;
        }
        if (!this.hasRuntimePermission((Context)this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            ActivityCompat.requestPermissions((Activity)this, (String[])new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, (int)this.rqPermSelectPDF);
            return;
        }
        this.select_file_to_import("pdf");
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void addRandomShortCodes(String string2, String string3) {
        int n3;
        int n;
        int n2;
        int n4;
        block10 : {
            String string4 = pref.getString(string2, "");
            boolean bl = string4.equals((Object)"");
            n2 = 1;
            int n5 = 10;
            if (!bl) {
                void var14_17;
                int n7;
                int n6;
                block11 : {
                    JSONObject jSONObject = new JSONObject(string4);
                    if (jSONObject.has("sclength")) {
                        n5 = jSONObject.getInt("sclength");
                    }
                    n6 = jSONObject.has("sccapital") ? jSONObject.getInt("sccapital") : 1;
                    try {
                        n7 = jSONObject.has("scsmall") ? jSONObject.getInt("scsmall") : 1;
                    }
                    catch (JSONException jSONException) {
                        n7 = 1;
                        break block11;
                    }
                    try {
                        if (jSONObject.has("scnumber")) {
                            int n8;
                            n2 = n8 = jSONObject.getInt("scnumber");
                        }
                        n4 = n6;
                        n = n5;
                        n3 = n2;
                        n2 = n7;
                        break block10;
                    }
                    catch (JSONException jSONException) {
                        break block11;
                    }
                    catch (JSONException jSONException) {
                        n7 = 1;
                        n6 = 1;
                    }
                }
                var14_17.printStackTrace();
                n2 = n7;
                n4 = n6;
                n = n5;
            } else {
                n = 10;
                n4 = 1;
            }
            n3 = 1;
        }
        ArrayList<RandomShortCodeFields> arrayList = this.randomShortCodes;
        RandomShortCodeFields randomShortCodeFields = new RandomShortCodeFields(string3, n, n4, n2, n3);
        arrayList.add((Object)randomShortCodeFields);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void addTextSpecial(boolean bl, int n) {
        AppCompatImageView appCompatImageView;
        int n2;
        EditText editText2;
        AppCompatButton appCompatButton;
        SeekBar seekBar;
        CheckBox checkBox2;
        CheckBox checkBox;
        EditText editText;
        AppCompatImageButton appCompatImageButton;
        AppCompatButton appCompatButton3;
        AppCompatButton appCompatButton2;
        Dialog dialog;
        block24 : {
            block27 : {
                TextView textView;
                String string2;
                SeekBar seekBar2;
                TextView textView2;
                EditText editText4;
                EditText editText3;
                String string4;
                AppCompatImageView appCompatImageView2;
                String string3;
                AppCompatImageView appCompatImageView3;
                String string6;
                String string5;
                block26 : {
                    block25 : {
                        dialog = new Dialog((Context)this);
                        dialog.getWindow().requestFeature(1);
                        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                        dialog.setContentView(2131558654);
                        dialog.setCancelable(false);
                        TextView textView3 = (TextView)dialog.findViewById(2131362838);
                        TextView textView4 = (TextView)dialog.findViewById(2131362890);
                        textView4.setText((CharSequence)"WARNING: Short Codes do not work here");
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.getString(2131820588));
                        stringBuilder.append(" (");
                        stringBuilder.append(this.getString(2131821073));
                        stringBuilder.append(")");
                        textView3.setText((CharSequence)stringBuilder.toString());
                        AppCompatImageView appCompatImageView4 = (AppCompatImageView)dialog.findViewById(2131362068);
                        appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362305);
                        AppCompatImageView appCompatImageView5 = (AppCompatImageView)dialog.findViewById(2131362293);
                        AppCompatImageView appCompatImageView6 = (AppCompatImageView)dialog.findViewById(2131362266);
                        appCompatImageView4.setOnClickListener(new View.OnClickListener(this, dialog){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ Dialog val$dialog;
                            {
                                this.this$0 = mainActivity;
                                this.val$dialog = dialog;
                            }

                            public void onClick(View view) {
                                this.val$dialog.dismiss();
                            }
                        });
                        this.blockRotateVisible = false;
                        this.specialTextHTMLEditable = false;
                        this.currentRotate = 0;
                        this.currentMarginProperties = "";
                        this.currentBorderProperties = "";
                        checkBox2 = (CheckBox)dialog.findViewById(2131362032);
                        TextView textView5 = (TextView)dialog.findViewById(2131362815);
                        textView = (TextView)dialog.findViewById(2131362870);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(this.getString(2131821018));
                        stringBuilder2.append(" (in degrees)");
                        textView5.setText((CharSequence)stringBuilder2.toString());
                        AppCompatImageView appCompatImageView7 = (AppCompatImageView)dialog.findViewById(2131361918);
                        RelativeLayout relativeLayout = (RelativeLayout)dialog.findViewById(2131362655);
                        AppCompatImageButton appCompatImageButton2 = (AppCompatImageButton)dialog.findViewById(2131362297);
                        AppCompatImageButton appCompatImageButton3 = (AppCompatImageButton)dialog.findViewById(2131362302);
                        seekBar2 = (SeekBar)dialog.findViewById(2131362703);
                        string6 = "";
                        string4 = "5";
                        string2 = "4";
                        string5 = "2";
                        string3 = "1";
                        textView2 = textView3;
                        View.OnClickListener onClickListener = new View.OnClickListener(this, appCompatImageView7, textView, relativeLayout, appCompatImageView6){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ AppCompatImageView val$bt_blockexpand;
                            final /* synthetic */ AppCompatImageView val$imgBlockRotateMargin;
                            final /* synthetic */ RelativeLayout val$rloutBlockRotateSettings;
                            final /* synthetic */ TextView val$txtRotateAngle;
                            {
                                this.this$0 = mainActivity;
                                this.val$bt_blockexpand = appCompatImageView;
                                this.val$txtRotateAngle = textView;
                                this.val$rloutBlockRotateSettings = relativeLayout;
                                this.val$imgBlockRotateMargin = appCompatImageView2;
                            }

                            public void onClick(View view) {
                                if (this.this$0.blockRotateVisible) {
                                    this.this$0.blockRotateVisible = false;
                                    this.val$bt_blockexpand.animate().setDuration(200L).rotation(0.0f);
                                    this.val$txtRotateAngle.setVisibility(8);
                                    this.val$rloutBlockRotateSettings.setVisibility(8);
                                    this.val$imgBlockRotateMargin.setVisibility(8);
                                    return;
                                }
                                this.this$0.blockRotateVisible = true;
                                this.val$bt_blockexpand.animate().setDuration(200L).rotation(180.0f);
                                this.val$txtRotateAngle.setVisibility(0);
                                TextView textView = this.val$txtRotateAngle;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(this.this$0.currentRotate);
                                stringBuilder.append("");
                                textView.setText((CharSequence)stringBuilder.toString());
                                this.val$rloutBlockRotateSettings.setVisibility(0);
                                this.val$imgBlockRotateMargin.setVisibility(0);
                            }
                        };
                        textView5.setOnClickListener(onClickListener);
                        View.OnClickListener onClickListener2 = new View.OnClickListener(this, appCompatImageView7, textView, relativeLayout, appCompatImageView6){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ AppCompatImageView val$bt_blockexpand;
                            final /* synthetic */ AppCompatImageView val$imgBlockRotateMargin;
                            final /* synthetic */ RelativeLayout val$rloutBlockRotateSettings;
                            final /* synthetic */ TextView val$txtRotateAngle;
                            {
                                this.this$0 = mainActivity;
                                this.val$bt_blockexpand = appCompatImageView;
                                this.val$txtRotateAngle = textView;
                                this.val$rloutBlockRotateSettings = relativeLayout;
                                this.val$imgBlockRotateMargin = appCompatImageView2;
                            }

                            public void onClick(View view) {
                                if (this.this$0.blockRotateVisible) {
                                    this.this$0.blockRotateVisible = false;
                                    this.val$bt_blockexpand.animate().setDuration(200L).rotation(0.0f);
                                    this.val$txtRotateAngle.setVisibility(8);
                                    this.val$rloutBlockRotateSettings.setVisibility(8);
                                    this.val$imgBlockRotateMargin.setVisibility(8);
                                    return;
                                }
                                this.this$0.blockRotateVisible = true;
                                this.val$bt_blockexpand.animate().setDuration(200L).rotation(180.0f);
                                this.val$txtRotateAngle.setVisibility(0);
                                TextView textView = this.val$txtRotateAngle;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(this.this$0.currentRotate);
                                stringBuilder.append("");
                                textView.setText((CharSequence)stringBuilder.toString());
                                this.val$rloutBlockRotateSettings.setVisibility(0);
                                this.val$imgBlockRotateMargin.setVisibility(0);
                            }
                        };
                        appCompatImageView7.setOnClickListener(onClickListener2);
                        appCompatImageView6.setOnClickListener(new View.OnClickListener(this){
                            final /* synthetic */ MainActivity this$0;
                            {
                                this.this$0 = mainActivity;
                            }

                            /*
                             * Loose catch block
                             * Enabled aggressive block sorting
                             * Enabled unnecessary exception pruning
                             * Enabled aggressive exception aggregation
                             * Lifted jumps to return sites
                             */
                            public void onClick(View view) {
                                AppCompatImageView appCompatImageView2;
                                EditText editText3;
                                EditText editText;
                                Dialog dialog;
                                AppCompatImageView appCompatImageView;
                                EditText editText4;
                                EditText editText2;
                                block6 : {
                                    dialog = new Dialog((Context)this.this$0);
                                    dialog.getWindow().requestFeature(1);
                                    dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                                    dialog.setContentView(2131558620);
                                    dialog.show();
                                    TextView textView = (TextView)dialog.findViewById(2131362886);
                                    appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362269);
                                    appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362278);
                                    CheckBox checkBox = (CheckBox)dialog.findViewById(2131362031);
                                    LinearLayout linearLayout = (LinearLayout)dialog.findViewById(2131362385);
                                    (AppCompatImageButton)dialog.findViewById(2131362296);
                                    (EditText)dialog.findViewById(2131362152);
                                    (AppCompatImageButton)dialog.findViewById(2131362301);
                                    android.widget.TableLayout tableLayout = (android.widget.TableLayout)dialog.findViewById(2131362793);
                                    TextView textView2 = (TextView)dialog.findViewById(2131362889);
                                    editText3 = (EditText)dialog.findViewById(2131362145);
                                    editText = (EditText)dialog.findViewById(2131362159);
                                    editText4 = (EditText)dialog.findViewById(2131362149);
                                    EditText editText5 = (EditText)dialog.findViewById(2131362128);
                                    textView.setText((CharSequence)this.this$0.getString(2131820840));
                                    checkBox.setChecked(false);
                                    checkBox.setVisibility(8);
                                    textView2.setVisibility(8);
                                    linearLayout.setVisibility(8);
                                    tableLayout.setVisibility(0);
                                    if (this.this$0.currentMarginProperties.trim().length() != 0) {
                                        void var21_27;
                                        block7 : {
                                            JSONObject jSONObject = new JSONObject(this.this$0.currentMarginProperties);
                                            checkBox.setChecked(false);
                                            textView2.setVisibility(0);
                                            linearLayout.setVisibility(8);
                                            tableLayout.setVisibility(0);
                                            int n = jSONObject.has("2") ? jSONObject.getInt("2") : 0;
                                            int n2 = jSONObject.has("3") ? jSONObject.getInt("3") : 0;
                                            int n3 = jSONObject.has("4") ? jSONObject.getInt("4") : 0;
                                            int n4 = jSONObject.has("5") ? jSONObject.getInt("5") : 0;
                                            StringBuilder stringBuilder = new StringBuilder();
                                            stringBuilder.append(n);
                                            stringBuilder.append("");
                                            editText3.setText((CharSequence)stringBuilder.toString());
                                            StringBuilder stringBuilder2 = new StringBuilder();
                                            stringBuilder2.append(n2);
                                            stringBuilder2.append("");
                                            editText4.setText((CharSequence)stringBuilder2.toString());
                                            StringBuilder stringBuilder3 = new StringBuilder();
                                            stringBuilder3.append(n3);
                                            stringBuilder3.append("");
                                            editText.setText((CharSequence)stringBuilder3.toString());
                                            StringBuilder stringBuilder4 = new StringBuilder();
                                            stringBuilder4.append(n4);
                                            stringBuilder4.append("");
                                            String string2 = stringBuilder4.toString();
                                            editText2 = editText5;
                                            try {
                                                editText2.setText((CharSequence)string2);
                                                break block6;
                                            }
                                            catch (JSONException jSONException) {
                                                break block7;
                                            }
                                            catch (JSONException jSONException) {
                                                editText2 = editText5;
                                            }
                                        }
                                        var21_27.printStackTrace();
                                    } else {
                                        editText2 = editText5;
                                    }
                                }
                                appCompatImageView2.setOnClickListener(new View.OnClickListener(this, dialog){
                                    final /* synthetic */ 112 this$1;
                                    final /* synthetic */ Dialog val$dialog;
                                    {
                                        this.this$1 = var1_1;
                                        this.val$dialog = dialog;
                                    }

                                    public void onClick(View view) {
                                        this.val$dialog.dismiss();
                                    }
                                });
                                View.OnClickListener onClickListener = new View.OnClickListener(this, dialog, editText4, editText3, editText, editText2){
                                    final /* synthetic */ 112 this$1;
                                    final /* synthetic */ Dialog val$dialog;
                                    final /* synthetic */ EditText val$etBottom;
                                    final /* synthetic */ EditText val$etLeft;
                                    final /* synthetic */ EditText val$etRight;
                                    final /* synthetic */ EditText val$etTop;
                                    {
                                        this.this$1 = var1_1;
                                        this.val$dialog = dialog;
                                        this.val$etRight = editText;
                                        this.val$etLeft = editText2;
                                        this.val$etTop = editText3;
                                        this.val$etBottom = editText4;
                                    }

                                    public void onClick(View view) {
                                        this.val$dialog.dismiss();
                                        try {
                                            JSONObject jSONObject = new JSONObject();
                                            int n = MyHelper.getValueInteger(this.val$etRight.getText().toString());
                                            int n2 = MyHelper.getValueInteger(this.val$etLeft.getText().toString());
                                            int n3 = MyHelper.getValueInteger(this.val$etTop.getText().toString());
                                            int n4 = MyHelper.getValueInteger(this.val$etBottom.getText().toString());
                                            jSONObject.put("4", n3);
                                            jSONObject.put("2", n2);
                                            jSONObject.put("3", n);
                                            jSONObject.put("5", n4);
                                            this.this$1.this$0.currentMarginProperties = jSONObject.toString();
                                            return;
                                        }
                                        catch (JSONException jSONException) {
                                            jSONException.printStackTrace();
                                            return;
                                        }
                                    }
                                };
                                appCompatImageView.setOnClickListener(onClickListener);
                            }
                        });
                        appCompatImageButton2.setOnClickListener(new View.OnClickListener(this, seekBar2, textView){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ SeekBar val$seekbarRotate;
                            final /* synthetic */ TextView val$txtRotateAngle;
                            {
                                this.this$0 = mainActivity;
                                this.val$seekbarRotate = seekBar;
                                this.val$txtRotateAngle = textView;
                            }

                            public void onClick(View view) {
                                if (this.this$0.currentRotate > 0) {
                                    MainActivity mainActivity = this.this$0;
                                    mainActivity.currentRotate = -1 + mainActivity.currentRotate;
                                    this.val$seekbarRotate.setProgress(this.this$0.currentRotate);
                                    TextView textView = this.val$txtRotateAngle;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append(this.this$0.currentRotate);
                                    stringBuilder.append("");
                                    textView.setText((CharSequence)stringBuilder.toString());
                                }
                            }
                        });
                        appCompatImageButton3.setOnClickListener(new View.OnClickListener(this, seekBar2, textView){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ SeekBar val$seekbarRotate;
                            final /* synthetic */ TextView val$txtRotateAngle;
                            {
                                this.this$0 = mainActivity;
                                this.val$seekbarRotate = seekBar;
                                this.val$txtRotateAngle = textView;
                            }

                            public void onClick(View view) {
                                if (this.this$0.currentRotate < 359) {
                                    MainActivity mainActivity = this.this$0;
                                    mainActivity.currentRotate = 1 + mainActivity.currentRotate;
                                    this.val$seekbarRotate.setProgress(this.this$0.currentRotate);
                                    TextView textView = this.val$txtRotateAngle;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append(this.this$0.currentRotate);
                                    stringBuilder.append("");
                                    textView.setText((CharSequence)stringBuilder.toString());
                                }
                            }
                        });
                        seekBar2.setProgress(0);
                        seekBar2.setMax(359);
                        seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, textView){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ TextView val$txtRotateAngle;
                            {
                                this.this$0 = mainActivity;
                                this.val$txtRotateAngle = textView;
                            }

                            public void onProgressChanged(SeekBar seekBar, int n, boolean bl) {
                                this.this$0.currentRotate = n;
                                TextView textView = this.val$txtRotateAngle;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(this.this$0.currentRotate);
                                stringBuilder.append("");
                                textView.setText((CharSequence)stringBuilder.toString());
                            }

                            public void onStartTrackingTouch(SeekBar seekBar) {
                            }

                            public void onStopTrackingTouch(SeekBar seekBar) {
                            }
                        });
                        appCompatImageButton = (AppCompatImageButton)dialog.findViewById(2131362267);
                        AppCompatImageView appCompatImageView8 = (AppCompatImageView)dialog.findViewById(2131362614);
                        appCompatImageView3 = (AppCompatImageView)dialog.findViewById(2131362606);
                        AppCompatImageView appCompatImageView9 = (AppCompatImageView)dialog.findViewById(2131362627);
                        appCompatButton2 = (AppCompatButton)dialog.findViewById(2131361936);
                        appCompatButton3 = (AppCompatButton)dialog.findViewById(2131361999);
                        appCompatButton = (AppCompatButton)dialog.findViewById(2131361953);
                        appCompatButton2.setText((CharSequence)this.getString(2131820624));
                        appCompatButton3.setText((CharSequence)this.getString(2131821100));
                        appCompatImageView6.setVisibility(8);
                        textView.setVisibility(8);
                        checkBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this, checkBox2, appCompatImageButton){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ CheckBox val$cbSetBorder;
                            final /* synthetic */ AppCompatImageButton val$imgBorderSettings;
                            {
                                this.this$0 = mainActivity;
                                this.val$cbSetBorder = checkBox;
                                this.val$imgBorderSettings = appCompatImageButton;
                            }

                            public void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
                                if (this.val$cbSetBorder.isChecked()) {
                                    this.val$imgBorderSettings.setVisibility(0);
                                    return;
                                }
                                this.val$imgBorderSettings.setVisibility(8);
                            }
                        });
                        appCompatButton2.setOnClickListener(new View.OnClickListener(this, appCompatButton2){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ AppCompatButton val$btnBold;
                            {
                                this.this$0 = mainActivity;
                                this.val$btnBold = appCompatButton;
                            }

                            public void onClick(View view) {
                                if (this.val$btnBold.isSelected()) {
                                    this.val$btnBold.setTextColor(this.this$0.getResources().getColor(2131099805));
                                } else {
                                    this.val$btnBold.setTextColor(-1);
                                }
                                AppCompatButton appCompatButton = this.val$btnBold;
                                appCompatButton.setSelected(true ^ appCompatButton.isSelected());
                            }
                        });
                        appCompatButton3.setOnClickListener(new View.OnClickListener(this, appCompatButton3){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ AppCompatButton val$btnUnderline;
                            {
                                this.this$0 = mainActivity;
                                this.val$btnUnderline = appCompatButton;
                            }

                            public void onClick(View view) {
                                if (this.val$btnUnderline.isSelected()) {
                                    this.val$btnUnderline.setTextColor(this.this$0.getResources().getColor(2131099805));
                                } else {
                                    this.val$btnUnderline.setTextColor(-1);
                                }
                                AppCompatButton appCompatButton = this.val$btnUnderline;
                                appCompatButton.setSelected(true ^ appCompatButton.isSelected());
                            }
                        });
                        appCompatButton.setOnClickListener(new View.OnClickListener(this, appCompatButton){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ AppCompatButton val$btnItalic;
                            {
                                this.this$0 = mainActivity;
                                this.val$btnItalic = appCompatButton;
                            }

                            public void onClick(View view) {
                                if (this.val$btnItalic.isSelected()) {
                                    this.val$btnItalic.setTextColor(this.this$0.getResources().getColor(2131099805));
                                } else {
                                    this.val$btnItalic.setTextColor(-1);
                                }
                                AppCompatButton appCompatButton = this.val$btnItalic;
                                appCompatButton.setSelected(true ^ appCompatButton.isSelected());
                            }
                        });
                        TextView textView6 = (TextView)dialog.findViewById(2131362813);
                        this.currentTextAlign = 0;
                        textView6.setText((CharSequence)this.getString(2131820545));
                        appCompatImageView8.setColorFilter(Color.parseColor((String)"#0094FF"));
                        appCompatImageView8.setOnClickListener(new View.OnClickListener(this, textView6, appCompatImageView8, appCompatImageView3, appCompatImageView9){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ AppCompatImageView val$rdCenter;
                            final /* synthetic */ AppCompatImageView val$rdLeft;
                            final /* synthetic */ AppCompatImageView val$rdRight;
                            final /* synthetic */ TextView val$txtAlignDesc;
                            {
                                this.this$0 = mainActivity;
                                this.val$txtAlignDesc = textView;
                                this.val$rdLeft = appCompatImageView;
                                this.val$rdCenter = appCompatImageView2;
                                this.val$rdRight = appCompatImageView3;
                            }

                            public void onClick(View view) {
                                MainActivity mainActivity = this.this$0;
                                mainActivity.currentTextAlign = 0;
                                this.val$txtAlignDesc.setText((CharSequence)mainActivity.getString(2131820545));
                                this.val$rdLeft.setColorFilter(Color.parseColor((String)"#0094FF"));
                                this.val$rdCenter.setColorFilter(Color.parseColor((String)"#666666"));
                                this.val$rdRight.setColorFilter(Color.parseColor((String)"#666666"));
                            }
                        });
                        View.OnClickListener onClickListener3 = new View.OnClickListener(this, textView6, appCompatImageView8, appCompatImageView3, appCompatImageView9){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ AppCompatImageView val$rdCenter;
                            final /* synthetic */ AppCompatImageView val$rdLeft;
                            final /* synthetic */ AppCompatImageView val$rdRight;
                            final /* synthetic */ TextView val$txtAlignDesc;
                            {
                                this.this$0 = mainActivity;
                                this.val$txtAlignDesc = textView;
                                this.val$rdLeft = appCompatImageView;
                                this.val$rdCenter = appCompatImageView2;
                                this.val$rdRight = appCompatImageView3;
                            }

                            public void onClick(View view) {
                                MainActivity mainActivity = this.this$0;
                                mainActivity.currentTextAlign = 1;
                                this.val$txtAlignDesc.setText((CharSequence)mainActivity.getString(2131820544));
                                this.val$rdLeft.setColorFilter(Color.parseColor((String)"#666666"));
                                this.val$rdCenter.setColorFilter(Color.parseColor((String)"#0094FF"));
                                this.val$rdRight.setColorFilter(Color.parseColor((String)"#666666"));
                            }
                        };
                        appCompatImageView3.setOnClickListener(onClickListener3);
                        View.OnClickListener onClickListener4 = new View.OnClickListener(this, textView6, appCompatImageView8, appCompatImageView3, appCompatImageView9){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ AppCompatImageView val$rdCenter;
                            final /* synthetic */ AppCompatImageView val$rdLeft;
                            final /* synthetic */ AppCompatImageView val$rdRight;
                            final /* synthetic */ TextView val$txtAlignDesc;
                            {
                                this.this$0 = mainActivity;
                                this.val$txtAlignDesc = textView;
                                this.val$rdLeft = appCompatImageView;
                                this.val$rdCenter = appCompatImageView2;
                                this.val$rdRight = appCompatImageView3;
                            }

                            public void onClick(View view) {
                                MainActivity mainActivity = this.this$0;
                                mainActivity.currentTextAlign = 2;
                                this.val$txtAlignDesc.setText((CharSequence)mainActivity.getString(2131820546));
                                this.val$rdLeft.setColorFilter(Color.parseColor((String)"#666666"));
                                this.val$rdCenter.setColorFilter(Color.parseColor((String)"#666666"));
                                this.val$rdRight.setColorFilter(Color.parseColor((String)"#0094FF"));
                            }
                        };
                        appCompatImageView2 = appCompatImageView9;
                        appCompatImageView2.setOnClickListener(onClickListener4);
                        TextView textView7 = (TextView)dialog.findViewById(2131362875);
                        editText3 = (EditText)dialog.findViewById(2131362142);
                        editText4 = (EditText)dialog.findViewById(2131362134);
                        seekBar = (SeekBar)dialog.findViewById(2131362700);
                        RelativeLayout relativeLayout2 = (RelativeLayout)dialog.findViewById(2131362666);
                        LinearLayout linearLayout = (LinearLayout)dialog.findViewById(2131362354);
                        editText2 = (EditText)dialog.findViewById(2131362140);
                        appCompatImageView5.setOnClickListener(new View.OnClickListener(this, editText4){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ EditText val$etDialog;
                            {
                                this.this$0 = mainActivity;
                                this.val$etDialog = editText;
                            }

                            public void onClick(View view) {
                                MainActivity mainActivity = this.this$0;
                                mainActivity.etMIC = this.val$etDialog;
                                MainActivity.access$2700(mainActivity);
                            }
                        });
                        appCompatImageView5.setOnLongClickListener(new View.OnLongClickListener(this){
                            final /* synthetic */ MainActivity this$0;
                            {
                                this.this$0 = mainActivity;
                            }

                            public boolean onLongClick(View view) {
                                MainActivity.access$2800(this.this$0);
                                return false;
                            }
                        });
                        appCompatImageButton.setOnClickListener(new View.OnClickListener(this){
                            final /* synthetic */ MainActivity this$0;
                            {
                                this.this$0 = mainActivity;
                            }

                            public void onClick(View view) {
                                Intent intent = new Intent((Context)this.this$0, mate.bluetoothprint.BorderProperties.class);
                                intent.putExtra("properties", this.this$0.currentBorderProperties);
                                MainActivity mainActivity = this.this$0;
                                mainActivity.startActivityForResult(intent, mainActivity.reqBorderProperties);
                            }
                        });
                        if (MyHelper.getPlatformVersion() > 21) {
                            editText3.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 2131231033, 0);
                        }
                        editText3.setText((CharSequence)this.getString(2131820695));
                        this.etSelectFont = editText3;
                        this.textSpecialFont = "default";
                        editText2.setText((CharSequence)"8");
                        if (this.getPlatformVersion() >= 26) {
                            linearLayout.setVisibility(8);
                        } else {
                            relativeLayout2.setVisibility(8);
                        }
                        editText4.addTextChangedListener(new TextWatcher(this, textView4){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ TextView val$txtWarning;
                            {
                                this.this$0 = mainActivity;
                                this.val$txtWarning = textView;
                            }

                            public void afterTextChanged(android.text.Editable editable) {
                            }

                            public void beforeTextChanged(CharSequence charSequence, int n, int n2, int n3) {
                            }

                            public void onTextChanged(CharSequence charSequence, int n, int n2, int n3) {
                                if (charSequence.toString().contains((CharSequence)"#")) {
                                    this.val$txtWarning.setVisibility(0);
                                    return;
                                }
                                this.val$txtWarning.setVisibility(8);
                            }
                        });
                        editText3.setOnClickListener(new View.OnClickListener(this, editText4){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ EditText val$etDialog;
                            {
                                this.this$0 = mainActivity;
                                this.val$etDialog = editText;
                            }

                            public void onClick(View view) {
                                MainActivity mainActivity = this.this$0;
                                if (!mainActivity.hasRuntimePermission(mainActivity.getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
                                    MainActivity mainActivity2 = this.this$0;
                                    MainActivity.access$1200(mainActivity2, (Activity)mainActivity2, "android.permission.READ_EXTERNAL_STORAGE", 1223);
                                    return;
                                }
                                if (this.this$0.refreshingFonts) {
                                    MainActivity mainActivity3 = this.this$0;
                                    Toast.makeText((Context)mainActivity3, (CharSequence)mainActivity3.getString(2131820987), (int)1).show();
                                    return;
                                }
                                String string2 = this.val$etDialog.getText().toString() != null && this.val$etDialog.getText().toString().trim().length() != 0 ? this.val$etDialog.getText().toString() : "This is sample text";
                                if (MyHelper.isDFMInstalled((Context)this.this$0, "dfm_photoeditor")) {
                                    try {
                                        Intent intent = new Intent((Context)this.this$0, Class.forName((String)"bprint.dfm_photoeditor.SelectFont"));
                                        intent.putExtra("type", "select");
                                        intent.putExtra("set", this.this$0.textSpecialFont);
                                        intent.putExtra("text", string2);
                                        intent.putExtra("callback", true);
                                        this.this$0.startActivityForResult(intent, this.this$0.reqSelectFontSpecialText);
                                        return;
                                    }
                                    catch (java.lang.ClassNotFoundException classNotFoundException) {
                                        classNotFoundException.printStackTrace();
                                    }
                                }
                            }
                        });
                        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, textView7){
                            final /* synthetic */ MainActivity this$0;
                            final /* synthetic */ TextView val$txtSize;
                            {
                                this.this$0 = mainActivity;
                                this.val$txtSize = textView;
                            }

                            public void onProgressChanged(SeekBar seekBar, int n, boolean bl) {
                                int n2 = n + 8;
                                TextView textView = this.val$txtSize;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(n2);
                                stringBuilder.append("");
                                textView.setText((CharSequence)stringBuilder.toString());
                            }

                            public void onStartTrackingTouch(SeekBar seekBar) {
                            }

                            public void onStopTrackingTouch(SeekBar seekBar) {
                            }
                        });
                        if (!bl) break block25;
                        if (this.myCursor.moveToFirst()) break block26;
                        editText = editText4;
                        break block27;
                    }
                    editText = editText4;
                    this.currentBorderProperties = string6;
                    break block27;
                }
                do {
                    block28 : {
                        String string7;
                        int n6;
                        AppCompatImageView appCompatImageView10;
                        int n4;
                        EditText editText5;
                        int n5;
                        int n3;
                        block22 : {
                            String string8;
                            block29 : {
                                void var88_89;
                                block23 : {
                                    Cursor cursor;
                                    if (n != (cursor = this.myCursor).getInt(cursor.getColumnIndex("_id"))) break block28;
                                    String string9 = this.getString(2131820711);
                                    textView2.setText((CharSequence)string9);
                                    Cursor cursor2 = this.myCursor;
                                    string8 = cursor2.getString(cursor2.getColumnIndex("content"));
                                    Cursor cursor3 = this.myCursor;
                                    n5 = cursor3.getInt(cursor3.getColumnIndex("boldstatus"));
                                    Cursor cursor4 = this.myCursor;
                                    n3 = cursor4.getInt(cursor4.getColumnIndex("underlinestatus"));
                                    Cursor cursor5 = this.myCursor;
                                    n4 = cursor5.getInt(cursor5.getColumnIndex("align"));
                                    Cursor cursor6 = this.myCursor;
                                    n6 = cursor6.getInt(cursor6.getColumnIndex("sort"));
                                    Cursor cursor7 = this.myCursor;
                                    String string10 = MyHelper.getValue(cursor7.getString(cursor7.getColumnIndex("htmlcontent")));
                                    Cursor cursor8 = this.myCursor;
                                    editText5 = editText4;
                                    if (cursor8.getInt(cursor8.getColumnIndexOrThrow("htmleditable")) != 1) break block29;
                                    this.specialTextHTMLEditable = true;
                                    JSONObject jSONObject = new JSONObject(string10);
                                    int n7 = jSONObject.has("0") ? jSONObject.getInt("0") : 0;
                                    String string11 = string3;
                                    int n8 = jSONObject.has(string11) ? jSONObject.getInt(string11) : 8;
                                    string7 = string8;
                                    String string12 = string5;
                                    String string13 = jSONObject.has(string12) ? MyHelper.getValue(jSONObject.getString(string12)) : "default";
                                    appCompatImageView10 = appCompatImageView2;
                                    String string14 = string2;
                                    try {
                                        String string15;
                                        String string16 = jSONObject.has(string14) ? MyHelper.getValue(jSONObject.getString(string14)) : string6;
                                        this.currentBorderProperties = string16;
                                        String string17 = string4;
                                        String string18 = jSONObject.has(string17) ? MyHelper.getValue(jSONObject.getString(string17)) : string6;
                                        this.currentMarginProperties = string18;
                                        int n9 = jSONObject.has("3") ? jSONObject.getInt("3") : 0;
                                        this.currentRotate = n9;
                                        if (n7 == 1) {
                                            appCompatButton.callOnClick();
                                        }
                                        if (this.getPlatformVersion() >= 26) {
                                            seekBar.setProgress(n8 - 8);
                                            string15 = string6;
                                        } else {
                                            StringBuilder stringBuilder = new StringBuilder();
                                            stringBuilder.append(n8);
                                            string15 = string6;
                                            stringBuilder.append(string15);
                                            editText2.setText((CharSequence)stringBuilder.toString());
                                        }
                                        if (string13.equals((Object)"default")) {
                                            editText3.setText((CharSequence)this.getString(2131820695));
                                        } else {
                                            editText3.setText((CharSequence)this.getString(2131820689));
                                        }
                                        this.textSpecialFont = string13;
                                        seekBar2.setProgress(this.currentRotate);
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append(this.currentRotate);
                                        stringBuilder.append(string15);
                                        textView.setText((CharSequence)stringBuilder.toString());
                                        break block22;
                                    }
                                    catch (JSONException jSONException) {
                                        break block23;
                                    }
                                    catch (JSONException jSONException) {
                                        appCompatImageView10 = appCompatImageView2;
                                    }
                                    break block23;
                                    catch (JSONException jSONException) {
                                        appCompatImageView10 = appCompatImageView2;
                                        string7 = string8;
                                    }
                                }
                                var88_89.printStackTrace();
                                break block22;
                            }
                            appCompatImageView10 = appCompatImageView2;
                            string7 = string8;
                        }
                        if (n5 == 1) {
                            appCompatButton2.callOnClick();
                        }
                        if (n3 == 1) {
                            appCompatButton3.callOnClick();
                        }
                        if (n4 == 1) {
                            appCompatImageView3.callOnClick();
                        } else if (n4 == 2) {
                            appCompatImageView10.callOnClick();
                        }
                        String string19 = string7;
                        editText = editText5;
                        editText.setText((CharSequence)string19);
                        n2 = n6;
                        break block24;
                    }
                    editText = editText4;
                    String string20 = string5;
                    String string21 = string6;
                    String string22 = string4;
                    String string23 = string3;
                    TextView textView8 = textView2;
                    AppCompatImageView appCompatImageView11 = appCompatImageView2;
                    String string24 = string2;
                    if (!this.myCursor.moveToNext()) break;
                    string2 = string24;
                    string6 = string21;
                    editText4 = editText;
                    textView2 = textView8;
                    string4 = string22;
                    string3 = string23;
                    appCompatImageView2 = appCompatImageView11;
                    string5 = string20;
                } while (true);
            }
            n2 = 0;
        }
        if (this.currentBorderProperties.trim().length() == 0) {
            checkBox = checkBox2;
            checkBox.setChecked(false);
            appCompatImageButton.setVisibility(8);
        } else {
            checkBox = checkBox2;
            checkBox.setChecked(true);
            appCompatImageButton.setVisibility(0);
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this, editText, dialog, appCompatButton2, appCompatButton3, appCompatButton, seekBar, editText2, checkBox, bl, n2, n){
            final /* synthetic */ MainActivity this$0;
            final /* synthetic */ AppCompatButton val$btnBold;
            final /* synthetic */ AppCompatButton val$btnItalic;
            final /* synthetic */ AppCompatButton val$btnUnderline;
            final /* synthetic */ CheckBox val$cbSetBorder;
            final /* synthetic */ Dialog val$dialog;
            final /* synthetic */ EditText val$etDialog;
            final /* synthetic */ EditText val$etFontSize1;
            final /* synthetic */ int val$id;
            final /* synthetic */ SeekBar val$seekbar;
            final /* synthetic */ int val$sortingRank;
            final /* synthetic */ boolean val$toEditText;
            {
                this.this$0 = mainActivity;
                this.val$etDialog = editText;
                this.val$dialog = dialog;
                this.val$btnBold = appCompatButton;
                this.val$btnUnderline = appCompatButton2;
                this.val$btnItalic = appCompatButton3;
                this.val$seekbar = seekBar;
                this.val$etFontSize1 = editText2;
                this.val$cbSetBorder = checkBox;
                this.val$toEditText = bl;
                this.val$sortingRank = n;
                this.val$id = n2;
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void onClick(View view) {
                int n;
                int n2;
                int n3;
                String string2;
                int n4;
                Bundle bundle;
                block30 : {
                    int n5;
                    block29 : {
                        block27 : {
                            block28 : {
                                string2 = this.val$etDialog.getText().toString();
                                if (string2.trim().length() == 0) {
                                    Toast.makeText((Context)this.this$0.getApplicationContext(), (CharSequence)this.this$0.getString(2131820824), (int)0).show();
                                    return;
                                }
                                this.val$dialog.dismiss();
                                bundle = new Bundle();
                                if (this.val$btnBold.isSelected()) {
                                    bundle.putString("bold", "Yes");
                                    n4 = 1;
                                } else {
                                    bundle.putString("bold", "No");
                                    n4 = 0;
                                }
                                if (this.val$btnUnderline.isSelected()) {
                                    bundle.putString("underline", "Yes");
                                    n3 = 1;
                                } else {
                                    bundle.putString("underline", "No");
                                    n3 = 0;
                                }
                                if (this.val$btnItalic.isSelected()) {
                                    bundle.putString("italic", "Yes");
                                    n = 1;
                                } else {
                                    bundle.putString("italic", "No");
                                    n = 0;
                                }
                                int n6 = this.this$0.getPlatformVersion();
                                n2 = 33;
                                if (n6 < 26) break block27;
                                int n7 = this.val$seekbar.getProgress();
                                if (n7 < 0 || n7 >= 26) break block28;
                                n5 = n7 + 8;
                                break block29;
                            }
                            n2 = 8;
                            break block30;
                        }
                        String string3 = this.val$etFontSize1.getText().toString();
                        n5 = MyHelper.isValueInteger(string3) ? Integer.parseInt((String)string3) : 8;
                        if (n5 < 8) {
                            n5 = 8;
                        }
                        if (n5 > n2) break block30;
                    }
                    n2 = n5;
                }
                if (n2 > 8) {
                    bundle.putString("textsize", "Yes");
                } else {
                    bundle.putString("textsize", "No");
                }
                if (!this.this$0.textSpecialFont.equals((Object)"default") && !this.this$0.textSpecialFont.equals((Object)"")) {
                    bundle.putString("font", "Custom");
                } else {
                    bundle.putString("font", "Default");
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("0", n);
                    jSONObject.put("1", n2);
                    jSONObject.put("2", (Object)this.this$0.textSpecialFont);
                    boolean bl = this.val$cbSetBorder.isChecked();
                    if (bl && this.this$0.currentBorderProperties.trim().length() != 0) {
                        jSONObject.put("4", (Object)this.this$0.currentBorderProperties);
                        bundle.putString("border", "Yes");
                    } else {
                        bundle.putString("border", "No");
                    }
                    if (this.this$0.currentMarginProperties.trim().length() != 0) {
                        jSONObject.put("5", (Object)this.this$0.currentMarginProperties);
                        bundle.putString("margin", "Yes");
                    } else {
                        bundle.putString("margin", "No");
                    }
                    if (this.this$0.currentRotate > 0) {
                        jSONObject.put("3", this.this$0.currentRotate);
                        bundle.putString("rotate", "Yes");
                    } else {
                        bundle.putString("rotate", "No");
                    }
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("boldstatus", Integer.valueOf((int)n4));
                contentValues.put("underlinestatus", Integer.valueOf((int)n3));
                contentValues.put("type", Integer.valueOf((int)14));
                contentValues.put("align", Integer.valueOf((int)this.this$0.currentTextAlign));
                contentValues.put("htmlcontent", jSONObject.toString());
                contentValues.put("htmleditable", Integer.valueOf((int)1));
                contentValues.put("content", string2);
                contentValues.put("imgcontent", "");
                contentValues.put("savedlistid", Long.valueOf((long)this.this$0.listId));
                if (this.val$toEditText) {
                    contentValues.put("sort", Integer.valueOf((int)this.val$sortingRank));
                    SQLiteDatabase sQLiteDatabase = this.this$0.myDatabase;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("DELETE FROM savedentries WHERE _id=");
                    stringBuilder.append(this.val$id);
                    sQLiteDatabase.execSQL(stringBuilder.toString());
                } else {
                    contentValues.put("sort", Integer.valueOf((int)0));
                    MainActivity.access$1800(this.this$0).logEvent("textspecial", bundle);
                }
                try {
                    this.this$0.myDatabase.insertOrThrow("savedentries", null, contentValues);
                    this.this$0.updateListing();
                    return;
                }
                catch (SQLiteConstraintException sQLiteConstraintException) {}
            }
        };
        appCompatImageView.setOnClickListener(onClickListener);
        dialog.show();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void backpressCall() {
        if (this.browserPrintIntent) {
            Bluetooth.disconnect();
        }
        var1_1 = MainActivity.pref.getInt("appasked2ratecount", 0);
        var2_2 = MainActivity.pref.getLong("lastshowed2ratetime", 0L);
        var4_3 = new Date().getTime() - var2_2;
        var6_4 = Calendar.getInstance();
        var7_5 = var6_4.get(5);
        var8_6 = 1 + var6_4.get(2);
        var9_7 = var6_4.get(1);
        var10_8 = new StringBuilder();
        var10_8.append(var9_7);
        var10_8.append("-");
        var10_8.append(MyHelper.getTwoDigitsNo(var8_6));
        var10_8.append("-");
        var10_8.append(MyHelper.getTwoDigitsNo(var7_5));
        var16_9 = var10_8.toString();
        var17_10 = MainActivity.pref.getInt("todayprintedcount", 0);
        if (var1_1 >= 4 || var2_2 != 0L && var4_3 <= 1692000000L) ** GOTO lbl-1000
        var25_11 = MainActivity.pref.getString("lastshowed2ratedate", "");
        if (var17_10 > 10 && !var25_11.equals((Object)var16_9)) {
            var18_12 = true;
        } else lbl-1000: // 2 sources:
        {
            var18_12 = false;
        }
        if (var18_12) {
            this.showDialog2RateApp(var1_1, var16_9);
            return;
        }
        if (!this.appPurchased && Advertisement.isInterstitialReady()) {
            var23_13 = this.interType;
            var24_14 = false;
            if (var23_13 == 1) {
                var24_14 = true;
            }
            Advertisement.showInterstitialAd(var24_14);
        }
        if (this.capturePreview) {
            var19_15 = new Intent((Context)this, Preview.class);
            var19_15.setFlags(268468224);
            var19_15.putExtra("capturepreview", true);
            var19_15.putExtra("listid", this.listId);
            this.startActivity(var19_15);
        }
        this.finish();
    }

    private void bitmapPrint(PrintService printService, String string2, Bundle bundle) {
        if (!this.activityRunning) {
            return;
        }
        if (this.getPlatformVersion() > 21) {
            WebView.enableSlowWholeDocumentDraw();
        }
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558630);
        dialog.setCancelable(true);
        dialog.show();
        WebView webView = (WebView)dialog.findViewById(2131362523);
        int n = pref.getInt("multilingualfontsize", 8);
        webView.getSettings().setDefaultFontSize(n);
        if (Build.VERSION.SDK_INT >= 19) {
            webView.setLayerType(1, null);
        }
        WebViewClient webViewClient = new WebViewClient(this, webView, printService, dialog, string2, bundle){
            final /* synthetic */ MainActivity this$0;
            final /* synthetic */ String val$content;
            final /* synthetic */ Bundle val$fbEventBundle;
            final /* synthetic */ PrintService val$mService;
            final /* synthetic */ Dialog val$promptsView;
            final /* synthetic */ WebView val$w;
            {
                this.this$0 = mainActivity;
                this.val$w = webView;
                this.val$mService = printService;
                this.val$promptsView = dialog;
                this.val$content = string2;
                this.val$fbEventBundle = bundle;
            }

            public void onPageFinished(WebView webView, String string2) {
                MainActivity mainActivity = this.this$0;
                mainActivity.createdBitmap = false;
                int n = 500;
                for (int i = 0; i < 6; ++i) {
                    new Handler().postDelayed(new Runnable(this, webView, i){
                        final /* synthetic */ 42 this$1;
                        final /* synthetic */ int val$finalI;
                        final /* synthetic */ WebView val$view;
                        {
                            this.this$1 = var1_1;
                            this.val$view = webView;
                            this.val$finalI = n;
                        }

                        public void run() {
                            if (!this.this$1.this$0.createdBitmap && this.this$1.val$w.getWidth() > 0 && this.this$1.val$w.getHeight() > 0) {
                                this.this$1.this$0.createdBitmap = true;
                                this.this$1.this$0.runOnUiThread(new Runnable(this){
                                    final /* synthetic */ mate.bluetoothprint.MainActivity$42$1 this$2;
                                    {
                                        this.this$2 = var1_1;
                                    }

                                    public void run() {
                                        this.this$2.this$1.this$0.makeBitmap(this.this$2.this$1.val$mService, this.this$2.this$1.val$w, this.this$2.val$view, this.this$2.this$1.val$promptsView, this.this$2.this$1.val$content, this.this$2.this$1.val$fbEventBundle);
                                    }
                                });
                            }
                            if (this.val$finalI == 5 && this.this$1.val$promptsView.isShowing()) {
                                this.this$1.val$promptsView.dismiss();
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
        webView.loadDataWithBaseURL(null, string2, "text/html", "UTF-8", null);
    }

    /*
     * Exception decompiling
     */
    private void captureImageWithCamera() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl17.1 : ALOAD_2 : trying to set 1 previously set to 0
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

    private void check4CodePage(String string2, long l, boolean bl) {
        this.codePagesCounts.clear();
        String string3 = CodePages.remove437(string2);
        if (string3.trim().length() > 0 && l != -1L) {
            if (string3.length() > 10) {
                string3 = string3.substring(0, 9);
            }
            String string4 = string3;
            int n = string4.length();
            for (int i = 0; i < n; ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string4.charAt(i));
                stringBuilder.append("");
                String string5 = stringBuilder.toString();
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00f0\u00d0\u00ca\u00cb\u00c8\u0131\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00fe\u00de\u00da\u00db\u00d9\u00fd\u00dd\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp850", string5);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e3\u00e0\u00c1\u00e7\u00ea\u00ca\u00e8\u00cd\u00d4\u00ec\u00c3\u00c2\u00c9\u00c0\u00c8\u00f4\u00f5\u00f2\u00da\u00f9\u00cc\u00d5\u00dc\u00a2\u00a3\u00d9\u20a7\u00d3\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00d2\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp860", string5);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00c2\u00e0\u00b6\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u2017\u00c0\u00a7\u00c9\u00c8\u00ca\u00f4\u00cb\u00cf\u00fb\u00f9\u00a4\u00d4\u00dc\u00a2\u00a3\u00d9\u00db\u0192\u00a6\u00b4\u00f3\u00fa\u00a8\u00b8\u00b3\u00af\u00ce\u2310\u00ac\u00bd\u00bc\u00be\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp863", string5);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00a4\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp865", string5);
                this.addCodePageCount4Char("{|}~DEL\u20ac\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0160\u2039\u0152\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0161\u203a\u0153\u0178NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "cp1252", string5);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u016f\u0107\u00e7\u0142\u00eb\u0150\u0151\u00ee\u0179\u00c4\u0106\u00c9\u0139\u013a\u00f4\u00f6\u013d\u013e\u015a\u015b\u00d6\u00dc\u0164\u0165\u0141\u00d7\u010d\u00e1\u00ed\u00f3\u00fa\u0104\u0105\u017d\u017e\u0118\u0119\u00ac\u017a\u010c\u015f\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u011a\u015e\u2563\u2551\u2557\u255d\u017b\u017c\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u0102\u0103\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u0111\u0110\u010e\u00cb\u010f\u0147\u00cd\u00ce\u011b\u2518\u250c\u2588\u2584\u0162\u016e\u2580\u00d3\u00df\u00d4\u0143\u0144\u0148\u0160\u0161\u0154\u00da\u0155\u0170\u00fd\u00dd\u0163\u00b4\u02dd\u02db\u02c7\u02d8\u00a7\u00f7\u00b8\u00b0\u00a8\u02d9\u0171\u0158\u0159\u25a0", "cp852", string5);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00f0\u00d0\u00ca\u00cb\u00c8\u20ac\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00fe\u00de\u00da\u00db\u00d9\u00fd\u00dd\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp858", string5);
                this.addCodePageCount4Char("\u0402\u0403\u201a\u0453\u201e\u2026\u2020\u2021\u20ac\u2030\u0409\u2039\u040a\u040c\u040b\u040f\u0452\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u0459\u203a\u045a\u045c\u045b\u045fNBSP\u040e\u045e\u0408\u00a4\u0490\u00a6\u00a7\u0401\u00a9\u0404\u00ab\u00ac\u00ae\u0407\u00b0\u00b1\u0406\u0456\u0491\u00b5\u00b6\u00b7\u0451\u2116\u0454\u00bb\u0458\u0405\u0455\u0457\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f", "cp1251", string5);
                this.addCodePageCount4Char("\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f\u0401\u0451\u0404\u0454\u0407\u0457\u040e\u045e\u00b0\u2219\u00b7\u221a\u2116\u00a4\u25a0", "cp866", string5);
                this.addCodePageCount4Char("\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u00a2\u00a3\u00a5\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u05d0\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "cp862", string5);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u2030\u2039\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u203a\u0385\u0386\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00ab\u00ac\u00ae\u2015\u00b0\u00b1\u00b2\u00b3\u0384\u00b5\u00b6\u00b7\u0388\u0389\u038a\u00bb\u038c\u00bd\u038e\u038f\u0390\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03aa\u03ab\u03ac\u03ad\u03ae\u03af\u03b0\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c2\u03c3\u03c4\u03c5\u03c6\u03c7\u03c8\u03c9\u03ca\u03cb\u03cc\u03cd\u03ce", "cp1253", string5);
                this.addCodePageCount4Char("\u2302\u00b0\u00b7\u2219\u221a\u2592\u2500\u2502\u253c\u2524\u252c\u251c\u2534\u2510\u250c\u2514\u2518\u03b2\u221e\u03c6\u00b1\u00bd\u00bc\u2248\u00ab\u00bb\ufef7\ufef8\ufefb\ufefc\ufe82\u00a3\u00a4\ufe84\u20ac\ufe8e\ufe8f\ufe95\ufe99\u060c\ufe9d\ufea1\ufea5\u0660\u0661\u0662\u0663\u0664\u0665\u0666\u0667\u0668\u0669\ufed1\u061b\ufeb1\ufeb5\ufeb9\u061f\u00a2\ufe80\ufe81\ufe83\ufe85\ufeca\ufe8b\ufe8d\ufe91\ufe93\ufe97\ufe9b\ufe9f\ufea3\ufea7\ufea9\ufeab\ufead\ufeaf\ufeb3\ufeb7\ufebb\ufebf\ufec1\ufec5\ufecb\ufecf\u00a6\u00ac\u00f7\u00d7\ufec9\u0640\ufed3\ufed7\ufedb\ufedf\ufee3\ufee7\ufeeb\ufeed\ufeef\ufef3\ufebd\ufecc\ufece\ufecd\ufee1\ufe7d_\u0651\ufee5\ufee9\ufeec\ufef0\ufef2\ufed0\ufed5\ufef5\ufef6\ufedd\ufed9\ufef1\u25a0", "cp864", string5);
                this.addCodePageCount4Char("\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u03c5\u03c6\u03c7\u03c8\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03c9\u03ac\u03ad\u03ae\u03ca\u03af\u03cc\u03cd\u03cb\u03ce\u0386\u0388\u0389\u038a\u038c\u038e\u038f\u00b1\u2265\u2264\u03aa\u03ab\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp737", string5);
                this.addCodePageCount4Char("\u0106\u00fc\u00e9\u0101\u00e4\u0123\u00e5\u0107\u0142\u0113\u0156\u0157\u012b\u0179\u00c4\u00c5\u00c9\u00e6\u00c6\u014d\u00f6\u0122\u00a2\u015a\u015b\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u00a4\u0100\u012a\u00f3\u017b\u017c\u017a\u201d\u00a6\u00a9\u00ae\u00ac\u00bd\u00bc\u0141\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u0104\u010c\u0118\u0116\u2563\u2551\u2557\u255d\u012e\u0160\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u0172\u016a\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u017d\u0105\u010d\u0119\u0117\u012f\u0161\u0173\u016b\u017e\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u00d3\u00df\u014c\u0143\u00f5\u00d5\u00b5\u0144\u0136\u0137\u013b\u013c\u0146\u0112\u0145\u2019\u00b1\u201c\u00be\u00b6\u00a7\u00f7\u201e\u00b0\u2219\u00b7\u00b9\u00b3\u00b2\u25a0", "cp775", string5);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u0386\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u0388\u00c4\u0389\u038a\u038c\u00f4\u00f6\u038e\u00fb\u00f9\u038f\u00d6\u00dc\u03ac\u00a3\u03ad\u03ae\u03af\u03ca\u0390\u03cc\u03cd\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u00bd\u0398\u0399\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u039a\u039b\u039c\u039d\u2563\u2551\u2557\u255d\u039e\u039f\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u03a0\u03a1\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u2518\u250c\u2588\u2584\u03b4\u03b5\u2580\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u0384\u00b1\u03c5\u03c6\u03c7\u00a7\u03c8\u0385\u00b0\u00a8\u03c9\u03cb\u03b0\u03ce\u25a0", "cp851", string5);
                this.addCodePageCount4Char("\u0452\u0402\u0453\u0403\u0451\u0401\u0454\u0404\u0455\u0405\u0456\u0406\u0457\u0407\u0458\u0408\u0459\u0409\u045a\u040a\u045b\u040b\u045c\u040c\u045e\u040e\u045f\u040f\u044e\u042e\u044a\u042a\u0430\u0410\u0431\u0411\u0446\u0426\u0434\u0414\u0435\u0415\u0444\u0424\u0433\u0413\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u0445\u0425\u0438\u0418\u2563\u2551\u2557\u255d\u0439\u0419\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u043a\u041a\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u043b\u041b\u043c\u041c\u043d\u041d\u043e\u041e\u043f\u2518\u250c\u2588\u2584\u041f\u044f\u2580\u042f\u0440\u0420\u0441\u0421\u0442\u0422\u0443\u0423\u0436\u0416\u0432\u0412\u044c\u042c\u2116\u044b\u042b\u0437\u0417\u0448\u0428\u044d\u042d\u0449\u0429\u0447\u0427\u00a7\u25a0", "cp855", string5);
                this.addCodePageCount4Char("\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea\u00a3\u00d7\u20aa\u00ae\u00ac\u00bd\u00bc\u20ac\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u2518\u250c\u2588\u00a6\u2590\u2580\u00af\u00b4\u00b1\u2017\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u2022\u00b9\u00b3\u00b2\u25a0", "cp856", string5);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u0131\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u0130\u00d6\u00dc\u00f8\u00a3\u00d8\u015e\u015f\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u011e\u011f\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u00c1\u00c2\u00c0\u00a9\u2563\u2551\u2557\u255d\u00a2\u00a5\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u00e3\u00c3\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u00a4\u00ba\u00aa\u00ca\u00cb\u00c8\u20ac\u00cd\u00ce\u00cf\u2518\u250c\u2588\u2584\u00a6\u00cc\u2580\u00d3\u00df\u00d4\u00d2\u00f5\u00d5\u00b5\u00d7\u00da\u00db\u00d9\u00ec\u00ff\u00af\u00b4\u00b1\u00be\u00b6\u00a7\u00f7\u00b8\u00b0\u00a8\u00b7\u00b9\u00b3\u00b2\u25a0", "cp857", string5);
                this.addCodePageCount4Char("\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00d0\u00f0\u00de\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00fe\u00fb\u00dd\u00fd\u00d6\u00dc\u00f8\u00a3\u00d8\u20a7\u0192\u00e1\u00ed\u00f3\u00fa\u00c1\u00cd\u00d3\u00da\u00bf\u2310\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u00df\u0393\u03c0\u03a3\u03c3\u00b5\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u03c6\u03b5\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0", "cp861", string5);
                this.addCodePageCount4Char("\u0386\u20ac\u00b7\u00ac\u00a6\u2018\u2019\u0388\u2015\u0389\u038a\u03aa\u038c\u038e\u03ab\u00a9\u038f\u00b2\u00b3\u03ac\u00a3\u03ad\u03ae\u03af\u03ca\u0390\u03cc\u03cd\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u00bd\u0398\u0399\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u039a\u039b\u039c\u039d\u2563\u2551\u2557\u255d\u039e\u039f\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u03a0\u03a1\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03b1\u03b2\u03b3\u2518\u250c\u2588\u2584\u03b4\u03b5\u2580\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c3\u03c2\u03c4\u0384\u00b1\u03c5\u03c6\u03c7\u00a7\u03c8\u0385\u00b0\u00a8\u03c9\u03cb\u03b0\u03ce\u25a0", "cp869", string5);
                this.addCodePageCount4Char("\u0e01\u0e02\u0e03\u0159\u0e05\u0e06\u0e07\u0e08\u0e09\u0e0a\u0e0b\u0e0c\u0e0d\u0e0e\u0e0f\u0e10\u0e11\u0e12\u0e13\u0e14\u0e15\u0e16\u0e17\u0e18\u0e19\u0e1a\u0e1b\u0e1c\u0e1d\u0e1e\u0e1f\u0e20\u0e21\u0e22\u0e23\u0e24\u0e25\u0e26\u0e27\u0e28\u0e29\u0e2a\u0e2b\u0e2c\u0e2d\u0e2e\u0e2f\u0e30\u25cc\u0e31\u0e32\u0e33\u25cc\u0e34\u25cc\u0e35\u25cc\u0e36\u25cc\u0e37\u25cc\u0e38\u25cc\u0e39\u25cc\u0e3a\u25cc\u0e49\ufe00\u25cc\u0e4a\ufe00\u25cc\u0e4b\ufe00\u25cc\u0e4c\ufe00\u0e3f\u0e40\u0e41\u0e42\u0e43\u0e44\u0e45\u0e46\u25cc\u0e47\u25cc\u0e48\u25cc\u0e49\u25cc\u0e4a\u25cc\u0e4b\u25cc\u0e4c\u25cc\u0e4d\u25cc\u0e4e\u0e4f\u0e50\u0e51\u0e52\u0e53\u0e54\u0e55\u0e56\u0e57\u0e58\u0e59\u0e5a\u0e5b\u00a2\u00ac\u00a6", "cp874", string5);
                this.addCodePageCount4Char("\u20ac\u201a\u201e\u2026\u2020\u2021\u2030\u0160\u2039\u015a\u0164\u017d\u0179\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u0161\u203a\u015b\u0165\u017e\u017aNBSP\u02c7\u02d8\u0141\u00a4\u0104\u00a6\u00a7\u00a8\u00a9\u015e\u00ab\u00ac\u00ae\u017b\u00b0\u00b1\u02db\u0142\u00b4\u00b5\u00b6\u00b7\u00b8\u0105\u015f\u00bb\u013d\u02dd\u013e\u017c\u0154\u00c1\u00c2\u0102\u00c4\u0139\u0106\u00c7\u010c\u00c9\u0118\u00cb\u011a\u00cd\u00ce\u010e\u0110\u0143\u0147\u00d3\u00d4\u0150\u00d6\u00d7\u0158\u016e\u00da\u0170\u00dc\u00dd\u0162\u00df\u0155\u00e1\u00e2\u0103\u00e4\u013a\u0107\u00e7\u010d\u00e9\u0119\u00eb\u011b\u00ed\u00ee\u010f\u0111\u0144\u0148\u00f3\u00f4\u0151\u00f6\u00f7\u0159\u016f\u00fa\u0171\u00fc\u00fd\u0163\u02d9", "cp1250", string5);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0160\u2039\u0152\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0161\u203a\u0153\u0178NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u011e\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u0130\u015e\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u011f\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u0131\u015f\u00ff", "cp1254", string5);
                this.addCodePageCount4Char("\u20ac\u201a\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u2039\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u203aNBSP\u00a1\u00a2\u00a3\u20aa\u00a5\u00a6\u00a7\u00a8\u00a9\u00d7\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00f7\u00bb\u00bc\u00bd\u00be\u00bf \u05b0 \u05b1 \u05b2 \u05b3 \u05b4 \u05b5 \u05b6 \u05b7 \u05b8 \u05b9 \u05ba \u05bb \u05bc \u05bd\u05be \u05bf \u05c0 \u05c1 \u05c2\u05c3\u05f0\u05f1\u05f2\u05f3\u05f4\u05d0\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "cp1255", string5);
                this.addCodePageCount4Char("\u20ac\u067e\u201a\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0679\u2039\u0152\u0686\u0698\u0688\u06af\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u06a9\u2122\u0691\u203a\u0153ZWNJZWJ\u06baNBSP\u060c\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u06be\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u061b\u00bb\u00bc\u00bd\u00be\u061f\u06c1\u0621\u0622\u0623\u0624\u0625\u0626\u0627\u0628\u0629\u062a\u062b\u062c\u062d\u062e\u062f\u0630\u0631\u0632\u0633\u0634\u0635\u0636\u00d7\u0637\u0638\u0639\u063a\u0640\u0641\u0642\u0643\u00e0\u0644\u00e2\u0645\u0646\u0647\u0648\u00e7\u00e8\u00e9\u00ea\u00eb\u0649\u064a\u00ee\u00ef\u064d \u064e\u00f4\u0650\u00f7\u0651\u00f9\u0652\u00fb\u00fc", "cp1256", string5);
                this.addCodePageCount4Char("\u20ac\u201a\u201e\u2026\u2020\u2021\u2030\u2039\u00a8\u02c7\u00b8\u2018\u2019\u201c\u201d\u2022\u2013\u2014\u2122\u203a\u00af\u02dbNBSP\u00a2\u00a3\u00a4\u00a7\u00d8\u00a9\u0156\u00ab\u00ac\u00ae\u00c6\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00f8\u00b9\u0157\u00bb\u00bc\u00bd\u00be\u00e6\u0104\u012e\u0100\u0106\u00c4\u00c5\u0118\u0112\u010c\u00c9\u0179\u0116\u0122\u0136\u012a\u013b\u0160\u0143\u0145\u00d3\u014c\u00d5\u00d6\u00d7\u0172\u0141\u015a\u016a\u00dc\u017b\u017d\u00df\u0105\u012f\u0101\u0107\u00e4\u00e5\u0119\u0113\u010d\u00e9\u017a\u0117\u0123\u0137\u012b\u013c\u0161\u0144\u0146\u00f3\u014d\u00f5\u00f6\u00f7\u0173\u0142\u015b\u016b\u00fc\u017c\u017e", "cp1257", string5);
                this.addCodePageCount4Char("\u20ac\u0192\u201e\u2026\u2020\u2021\u02c6\u2030\u0152\u2019\u201c\u201d\u2022\u2013\u2014\u02dc\u2122\u0153NBSP\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u0102\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cd\u00ce\u00cf\u0110\u00d1\u00d3\u00d4\u01a0\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u01af\u00df\u00e0\u00e1\u00e2\u0103\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ed\u00ee\u00ef\u0111\u00f1\u00f3\u00f4\u01a1\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u01b0\u20ab\u00ff", "cp1258", string5);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "ISO-8859-1", string5);
                this.addCodePageCount4Char("\u0104\u02d8\u0141\u00a4\u013d\u015a\u00a7\u00a8\u0160\u015e\u0164\u0179\u017d\u017b\u00b0\u0105\u02db\u0142\u00b4\u013e\u015b\u02c7\u00b8\u0161\u015f\u0165\u017a\u02dd\u017e\u017c\u0154\u00c1\u00c2\u0102\u00c4\u0139\u0106\u00c7\u010c\u00c9\u0118\u00cb\u011a\u00cd\u00ce\u010e\u0110\u0143\u0147\u00d3\u00d4\u0150\u00d6\u00d7\u0158\u016e\u00da\u0170\u00dc\u00dd\u0162\u00df\u0155\u00e1\u00e2\u0103\u00e4\u013a\u0107\u00e7\u010d\u00e9\u0119\u00eb\u011b\u00ed\u00ee\u010f\u0111\u0144\u0148\u00f3\u00f4\u0151\u00f6\u00f7\u0159\u016f\u00fa\u0171\u00fc\u00fd\u0163", "ISO-8859-2", string5);
                this.addCodePageCount4Char("\u0126\u02d8\u00a3\u00a4\u00a7\u00a8\u0130\u015e\u011e\u0134\u00b0\u0127\u00b2\u00b3\u00b4\u00b5\u0125\u00b7\u00b8\u0131\u015f\u011f\u0135\u00bd\u00c0\u00c1\u00c2\u010a\u0108\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d2\u00d3\u00d4\u0120\u00d6\u00d7\u011c\u00d9\u00da\u00db\u00dc\u016c\u015c\u00df\u00e0\u00e1\u00e2\u010b\u0109\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f2\u00f3\u00f4\u0121\u00f6\u00f7\u011d\u00f9\u00fa\u00fb\u00fc\u016d\u015d", "ISO-8859-3", string5);
                this.addCodePageCount4Char("\u0104\u0138\u0156\u00a4\u0128\u013b\u00a7\u00a8\u0160\u0112\u0122\u0166\u017d\u00af\u00b0\u0105\u02db\u0157\u00b4\u0129\u013c\u02c7\u00b8\u0161\u0113\u0123\u0167\u014a\u017e\u014b\u0100\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u012e\u010c\u00c9\u0118\u00cb\u0116\u00cd\u00ce\u012a\u0110\u0145\u014c\u0136\u00d4\u00d5\u00d6\u00d7\u00d8\u0172\u00da\u00db\u00dc\u0168\u016a\u00df\u0101\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u012f\u010d\u00e9\u0119\u00eb\u0117\u00ed\u00ee\u012b\u0111\u0146\u014d\u0137\u00f4\u00f5\u00f6\u00f7\u00f8\u0173\u00fa\u00fb\u00fc\u0169\u016b\u02d9", "ISO-8859-4", string5);
                this.addCodePageCount4Char(" \u0401\u0402\u0403\u0404\u0405\u0406\u0407\u0408\u0409\u040a\u040b\u040c\u040e\u040f\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429\u042a\u042b\u042c\u042d\u042e\u042f\u0430\u0431\u0432\u0433\u0434\u0435\u0436\u0437\u0438\u0439\u043a\u043b\u043c\u043d\u043e\u043f\u0440\u0441\u0442\u0443\u0444\u0445\u0446\u0447\u0448\u0449\u044a\u044b\u044c\u044d\u044e\u044f\u2116\u0451\u0452\u0453\u0454\u0455\u0456\u0457\u0458\u0459\u045a\u045b\u045c\u00a7\u045e\u045f", "ISO-8859-5", string5);
                this.addCodePageCount4Char("\u0660\u0661\u0662\u0663\u0664\u0665\u0666\u0667\u0668\u0669\u00a4\u061b\u061f\u0622\u0623\u0624\u0625\u0626\u0627\u0628\u0629\u062a\u062b\u062c\u062d\u062e\u062f\u0630\u0631\u0632\u0633\u0634\u0635\u0636\u0637\u0638\u0639\u063a\u0640\u0641\u0642\u0643\u0644\u0645\u0646\u0647\u0648\u0649\u064a\u25cc\u064b\u25cc\u064c\u25cc\u064d\u25cc\u064e\u25cc\u064f\u25cc\u0650\u25cc\u0651\u25cc\u0652", "ISO-8859-6", string5);
                this.addCodePageCount4Char("\u00a3\u20ac\u20af\u00a6\u00a7\u00a8\u00a9\u037a\u00ab\u00ac\u2015\u00b0\u00b1\u00b2\u00b3\u0384\u0385\u0386\u00b7\u0388\u0389\u038a\u00bb\u038c\u00bd\u038e\u038f\u0390\u0391\u0392\u0393\u0394\u0395\u0396\u0397\u0398\u0399\u039a\u039b\u039c\u039d\u039e\u039f\u03a0\u03a1\u03a3\u03a4\u03a5\u03a6\u03a7\u03a8\u03a9\u03aa\u03ab\u03ac\u03ad\u03ae\u03af\u03b0\u03b1\u03b2\u03b3\u03b4\u03b5\u03b6\u03b7\u03b8\u03b9\u03ba\u03bb\u03bc\u03bd\u03be\u03bf\u03c0\u03c1\u03c2\u03c3\u03c4\u03c5\u03c6\u03c7\u03c8\u03c9\u03ca\u03cb\u03cc\u03cd\u03ce", "ISO-8859-7", string5);
                this.addCodePageCount4Char("\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00d7\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00f7\u00bb\u00bc\u00bd\u00be\u05d1\u05d2\u05d3\u05d4\u05d5\u05d6\u05d7\u05d8\u05d9\u05da\u05db\u05dc\u05dd\u05de\u05df\u05e0\u05e1\u05e2\u05e3\u05e4\u05e5\u05e6\u05e7\u05e8\u05e9\u05ea", "ISO-8859-8", string5);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u00a4\u00a5\u00a6\u00a7\u00a8\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u00b4\u00b5\u00b6\u00b7\u00b8\u00b9\u00ba\u00bb\u00bc\u00bd\u00be\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u011e\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u0130\u015e\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u011f\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u0131\u015f\u00ff", "ISO-8859-9", string5);
                this.addCodePageCount4Char("\u00a1\u00a2\u00a3\u20ac\u00a5\u0160\u00a7\u0161\u00a9\u00aa\u00ab\u00ac\u00ae\u00af\u00b0\u00b1\u00b2\u00b3\u017d\u00b5\u00b6\u00b7\u017e\u00b9\u00ba\u00bb\u0152\u0153\u0178\u00bf\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00c6\u00c7\u00c8\u00c9\u00ca\u00cb\u00cc\u00cd\u00ce\u00cf\u00d0\u00d1\u00d2\u00d3\u00d4\u00d5\u00d6\u00d7\u00d8\u00d9\u00da\u00db\u00dc\u00dd\u00de\u00df\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5\u00e6\u00e7\u00e8\u00e9\u00ea\u00eb\u00ec\u00ed\u00ee\u00ef\u00f0\u00f1\u00f2\u00f3\u00f4\u00f5\u00f6\u00f7\u00f8\u00f9\u00fa\u00fb\u00fc\u00fd\u00fe\u00ff", "ISO-8859-15", string5);
            }
            String string6 = this.codePagesCounts.size() > 0 ? ((CodePagesCount)this.codePagesCounts.get((int)0)).code : "cp437";
            this.showCodePageASCIINote();
            if (string6.equals((Object)"cp850")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder.append(2);
                stringBuilder.append(",enocding='");
                stringBuilder.append(string6);
                stringBuilder.append("' WHERE _id=");
                stringBuilder.append(l);
                sQLiteDatabase.execSQL(stringBuilder.toString());
                this.logEventPredefined(string6, string4);
                return;
            }
            if (string6.equals((Object)"cp860")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder.append(3);
                stringBuilder.append(",enocding='");
                stringBuilder.append(string6);
                stringBuilder.append("' WHERE _id=");
                stringBuilder.append(l);
                sQLiteDatabase.execSQL(stringBuilder.toString());
                this.logEventPredefined(string6, string4);
                return;
            }
            if (string6.equals((Object)"cp863")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder.append(4);
                stringBuilder.append(",enocding='");
                stringBuilder.append(string6);
                stringBuilder.append("' WHERE _id=");
                stringBuilder.append(l);
                sQLiteDatabase.execSQL(stringBuilder.toString());
                this.logEventPredefined(string6, string4);
                return;
            }
            if (string6.equals((Object)"cp865")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder.append(5);
                stringBuilder.append(",enocding='");
                stringBuilder.append(string6);
                stringBuilder.append("' WHERE _id=");
                stringBuilder.append(l);
                sQLiteDatabase.execSQL(stringBuilder.toString());
                this.logEventPredefined(string6, string4);
                return;
            }
            if (string6.equals((Object)"cp1252")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder.append(16);
                stringBuilder.append(",enocding='");
                stringBuilder.append(string6);
                stringBuilder.append("' WHERE _id=");
                stringBuilder.append(l);
                sQLiteDatabase.execSQL(stringBuilder.toString());
                this.logEventPredefined(string6, string4);
                return;
            }
            if (string6.equals((Object)"cp852")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder.append(18);
                stringBuilder.append(",enocding='");
                stringBuilder.append(string6);
                stringBuilder.append("' WHERE _id=");
                stringBuilder.append(l);
                sQLiteDatabase.execSQL(stringBuilder.toString());
                this.logEventPredefined(string6, string4);
                return;
            }
            if (string6.equals((Object)"cp858")) {
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedentries SET codepagenumber=");
                stringBuilder.append(19);
                stringBuilder.append(",enocding='");
                stringBuilder.append(string6);
                stringBuilder.append("' WHERE _id=");
                stringBuilder.append(l);
                sQLiteDatabase.execSQL(stringBuilder.toString());
                this.logEventPredefined(string6, string4);
                return;
            }
            int n2 = this.codePagesCounts.size();
            boolean bl2 = false;
            if (n2 == 0) {
                this.logEventEncodingsNotDefined(string4);
                if (this.autoUndefTextSpecial) {
                    this.convertToTextSpecial(l);
                }
                bl2 = true;
            }
            if (!this.country.equals((Object)"CN") && !this.country.equals((Object)"CHN")) {
                this.checkUncommonEncoding(string4, l, true, bl2, bl);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void checkActiveRunTimeShortCodes() {
        this.activeRunTimeShortCodes.clear();
        for (int i = 0; i < this.runTimeShortCodes.size(); ++i) {
            String string2 = ((RunTimeShortCodeFields)this.runTimeShortCodes.get((int)i)).code;
            String string3 = this.currentContent;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("#");
            stringBuilder.append(string2);
            stringBuilder.append("#");
            if (!string3.contains((CharSequence)stringBuilder.toString())) continue;
            this.activeRunTimeShortCodes.add(this.runTimeShortCodes.get(i));
        }
        int n = 0;
        do {
            JSONArray jSONArray;
            if (n < this.activeRunTimeShortCodes.size()) {
                if (((RunTimeShortCodeFields)this.activeRunTimeShortCodes.get((int)n)).type == 3) {
                    String string4 = ((RunTimeShortCodeFields)this.activeRunTimeShortCodes.get((int)n)).formula;
                    try {
                        jSONArray = new JSONArray(string4);
                        break block11;
                    }
                    catch (JSONException jSONException) {
                        jSONException.printStackTrace();
                    }
                }
            } else {
                block11 : {
                    if (this.activeRunTimeShortCodes.size() > 0) {
                        this.shortCodesInputStatus = 1;
                    }
                    return;
                }
                block4 : for (int i = 0; i < jSONArray.length(); ++i) {
                    String string5;
                    boolean bl;
                    block13 : {
                        String string6 = jSONArray.getString(i);
                        if (string6.length() <= 3 || !string6.startsWith("#")) continue;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string6.charAt(string6.length() - 1));
                        stringBuilder.append("");
                        if (!stringBuilder.toString().equals((Object)"#")) continue;
                        string5 = string6.replaceAll("#", "");
                        for (int j = 0; j < this.activeRunTimeShortCodes.size(); ++j) {
                            if (!string5.equals((Object)((RunTimeShortCodeFields)this.activeRunTimeShortCodes.get((int)j)).code)) continue;
                            bl = true;
                            break block13;
                        }
                        bl = false;
                    }
                    if (bl) continue;
                    for (int j = 0; j < this.runTimeShortCodes.size(); ++j) {
                        if (!((RunTimeShortCodeFields)this.runTimeShortCodes.get((int)j)).code.equals((Object)string5)) continue;
                        this.activeRunTimeShortCodes.add(this.runTimeShortCodes.get(j));
                        continue block4;
                    }
                }
            }
            ++n;
        } while (true);
    }

    private void checkCodePage4Encoding(String string2, String string3, long l, boolean bl) {
        String string4;
        String string5 = CodePages.isRTLText(string2) ? new StringBuilder(string2).reverse().toString() : string2;
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.getString(2131820656));
            stringBuilder.append(" ");
            stringBuilder.append(this.getString(2131820657));
            string4 = stringBuilder.toString();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.getString(2131820658));
            stringBuilder.append(" ");
            stringBuilder.append(this.getString(2131820657));
            string4 = stringBuilder.toString();
        }
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558463);
        dialog.setCancelable(true);
        dialog.show();
        ArrayList<Integer> arrayList = CodePages.getPossiblePageNumbers(string3);
        TextView textView = (TextView)dialog.findViewById(2131362829);
        TextView textView2 = (TextView)dialog.findViewById(2131362828);
        TextView textView3 = (TextView)dialog.findViewById(2131362880);
        textView.setText((CharSequence)this.getString(2131821074));
        textView2.setText((CharSequence)Html.fromHtml((String)string4));
        textView3.setText((CharSequence)string2);
        Button button = (Button)dialog.findViewById(2131361943);
        button.setText((CharSequence)this.getString(2131820990));
        Button button2 = (Button)dialog.findViewById(2131361942);
        button2.setText((CharSequence)this.getString(2131820631));
        View.OnClickListener onClickListener = new View.OnClickListener(this, arrayList, string5, string3, dialog, string2, l){
            final /* synthetic */ MainActivity this$0;
            final /* synthetic */ String val$characters;
            final /* synthetic */ Dialog val$dialog;
            final /* synthetic */ String val$encoding;
            final /* synthetic */ long val$myId;
            final /* synthetic */ ArrayList val$myList;
            final /* synthetic */ String val$printCharacters;
            {
                this.this$0 = mainActivity;
                this.val$myList = arrayList;
                this.val$printCharacters = string2;
                this.val$encoding = string3;
                this.val$dialog = dialog;
                this.val$characters = string4;
                this.val$myId = l;
            }

            /*
             * Exception decompiling
             */
            public void onClick(View var1_1) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 6[WHILELOOP]
                // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
                // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
                // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.a(Method.java:474)
                // org.benf.cfr.reader.entities.c.d.a(ClassFileDumperAnonymousInner.java:87)
                // org.benf.cfr.reader.b.a.b.a.x.b(ConstructorInvokationAnonymousInner.java:73)
                // org.benf.cfr.reader.b.a.b.a.c.a(AbstractExpression.java:119)
                // org.benf.cfr.reader.b.a.b.a.c.a(AbstractExpression.java:80)
                // org.benf.cfr.reader.util.output.t.a(StreamDumper.java:146)
                // org.benf.cfr.reader.b.a.d.b.g.a(StructuredAssignment.java:59)
                // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:204)
                // org.benf.cfr.reader.b.a.d.b.e.a(Block.java:543)
                // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:204)
                // org.benf.cfr.reader.entities.attributes.f.a(AttributeCode.java:141)
                // org.benf.cfr.reader.util.output.t.a(StreamDumper.java:146)
                // org.benf.cfr.reader.entities.g.a(Method.java:493)
                // org.benf.cfr.reader.entities.c.g.a(ClassFileDumperNormal.java:87)
                // org.benf.cfr.reader.entities.d.a(ClassFile.java:1000)
                // org.benf.cfr.reader.b.a(Driver.java:134)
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
        button.setOnClickListener(onClickListener);
        button2.setOnClickListener(new View.OnClickListener(this, dialog){
            final /* synthetic */ MainActivity this$0;
            final /* synthetic */ Dialog val$dialog;
            {
                this.this$0 = mainActivity;
                this.val$dialog = dialog;
            }

            public void onClick(View view) {
                this.val$dialog.dismiss();
            }
        });
        if (arrayList.size() == 0) {
            dialog.dismiss();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void checkUncommonEncoding(String string2, long l, boolean bl, boolean bl2, boolean bl3) {
        boolean bl4;
        block7 : {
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
                    if (!this.autoUndefTextSpecial) continue;
                    this.convertToTextSpecial(l);
                    continue;
                }
                if (n2 > 0) {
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
                } else {
                    if (n2 != 0) continue;
                    if (bl3) {
                        this.checkCodePage4Encoding(string2, string3, l, bl);
                    }
                }
                bl4 = false;
                break block7;
            }
            bl4 = bl2;
        }
        boolean bl5 = pref.getBoolean("suggestedimgprint", false);
        if (bl4 && !bl5) {
            if (this.autoUndefTextSpecial) {
                this.convertToTextSpecial(l);
            }
            pref.edit().putBoolean("suggestedimgprint", true).apply();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.getString(2131820951));
            stringBuilder.append("<br />");
            stringBuilder.append(this.getString(2131820952));
            String string4 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(string4);
            stringBuilder3.append("<br /><br />");
            stringBuilder3.append(this.getString(2131820953));
            String string5 = stringBuilder3.toString();
            MyHelper.getConfirmDialog((Context)this, this.getString(2131821104), string5, this.getString(2131820715), this.getString(2131820651), true, new AlertMagnatic(this){
                final /* synthetic */ MainActivity this$0;
                {
                    this.this$0 = mainActivity;
                }

                public void NegativeMethod(android.content.DialogInterface dialogInterface, int n) {
                }

                public void PositiveMethod(android.content.DialogInterface dialogInterface, int n) {
                    SharedPreferences.Editor editor = MainActivity.access$500().edit();
                    editor.putInt("codepageoption", 3);
                    editor.apply();
                    Toast.makeText((Context)this.this$0.getApplicationContext(), (CharSequence)this.this$0.getString(2131821060), (int)0).show();
                    this.this$0.finish();
                    MainActivity mainActivity = this.this$0;
                    mainActivity.startActivity(mainActivity.getIntent());
                }
            });
        }
    }

    public static String clean(String string2) {
        if (string2.contains((CharSequence)"'")) {
            string2 = string2.replaceAll("'", "''");
        }
        return string2;
    }

    private void cloneTemplate() {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558462);
        dialog.setCancelable(false);
        dialog.show();
        EditText editText = (EditText)dialog.findViewById(2131362157);
        editText.setHint((CharSequence)MyHelper.getDefaultTitle());
        Button button = (Button)dialog.findViewById(2131361956);
        Button button2 = (Button)dialog.findViewById(2131361940);
        button.setOnClickListener(new View.OnClickListener(this, dialog, editText){
            final /* synthetic */ MainActivity this$0;
            final /* synthetic */ EditText val$etTemplateName;
            final /* synthetic */ Dialog val$promptsView;
            {
                this.this$0 = mainActivity;
                this.val$promptsView = dialog;
                this.val$etTemplateName = editText;
            }

            /*
             * Exception decompiling
             */
            public void onClick(}
        java.lang.IllegalStateException: Parameters not created
        
        