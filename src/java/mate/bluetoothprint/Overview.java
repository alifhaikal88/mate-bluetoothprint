/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.ContentResolver
 *  android.content.Context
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
 *  android.graphics.BitmapFactory
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Environment
 *  android.os.Handler
 *  android.preference.PreferenceManager
 *  android.text.Html
 *  android.text.TextWatcher
 *  android.util.Base64
 *  android.util.Log
 *  android.view.KeyEvent
 *  android.view.Menu
 *  android.view.MenuItem
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.Button
 *  android.widget.EditText
 *  android.widget.ImageButton
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.RadioButton
 *  android.widget.RadioGroup
 *  android.widget.RadioGroup$OnCheckedChangeListener
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  android.widget.Toast
 *  androidx.appcompat.app.ActionBar
 *  androidx.appcompat.app.ActionBarDrawerToggle
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.appcompat.widget.Toolbar
 *  androidx.drawerlayout.widget.DrawerLayout
 *  androidx.drawerlayout.widget.DrawerLayout$DrawerListener
 *  androidx.recyclerview.widget.GridLayoutManager
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  androidx.work.BackoffPolicy
 *  androidx.work.Constraints
 *  androidx.work.Constraints$Builder
 *  androidx.work.ExistingPeriodicWorkPolicy
 *  androidx.work.NetworkType
 *  androidx.work.Operation
 *  androidx.work.PeriodicWorkRequest
 *  androidx.work.PeriodicWorkRequest$Builder
 *  androidx.work.WorkManager
 *  androidx.work.WorkRequest
 *  androidx.work.WorkRequest$Builder
 *  com.android.installreferrer.api.InstallReferrerClient
 *  com.android.installreferrer.api.InstallReferrerStateListener
 *  com.google.android.material.floatingactionbutton.FloatingActionButton
 *  com.google.android.material.navigation.NavigationView
 *  com.google.android.material.navigation.NavigationView$OnNavigationItemSelectedListener
 *  com.google.android.material.tabs.TabLayout
 *  com.google.android.material.tabs.TabLayout$OnTabSelectedListener
 *  com.google.android.material.tabs.TabLayout$Tab
 *  com.google.firebase.analytics.FirebaseAnalytics
 *  java.io.BufferedReader
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.FileWriter
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Calendar
 *  java.util.Date
 *  java.util.concurrent.TimeUnit
 *  javax.xml.parsers.DocumentBuilder
 *  javax.xml.parsers.DocumentBuilderFactory
 *  javax.xml.parsers.ParserConfigurationException
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 *  org.w3c.dom.Document
 *  org.w3c.dom.Element
 *  org.w3c.dom.Node
 *  org.xml.sax.SAXException
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.Operation;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import mate.bluetoothprint.Bluetooth;
import mate.bluetoothprint.MainActivity;
import mate.bluetoothprint.Overview;
import mate.bluetoothprint.adapters.CategorySetAdapter;
import mate.bluetoothprint.adapters.LanguageSelectAdapter;
import mate.bluetoothprint.adapters.TemplatesGridAdapter;
import mate.bluetoothprint.background.FileDialog;
import mate.bluetoothprint.background.NotificationWorker;
import mate.bluetoothprint.background.ServerConnection;
import mate.bluetoothprint.helpers.Advertisement;
import mate.bluetoothprint.helpers.Application;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AdStatus;
import mate.bluetoothprint.interfaces.AlertMagnatic;
import mate.bluetoothprint.interfaces.LanguageChange;
import mate.bluetoothprint.interfaces.TemplateEntries;
import mate.bluetoothprint.model.CategoryFields;
import mate.bluetoothprint.model.LanguageFields;
import mate.bluetoothprint.model.RunTimeShortCodeFields;
import mate.bluetoothprint.model.TemplateFields;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

public class Overview
extends AppCompatActivity
implements TemplateEntries,
LanguageChange,
AdStatus {
    private static SharedPreferences pref;
    private ActionBar actionBar;
    boolean activityRunning = false;
    boolean adAlreadyRefreshed = false;
    LinearLayout adLinearLayout = null;
    boolean appPurchased = false;
    String billingBtnCaption = "";
    String billingDesc = "";
    String billingNavTitle = "";
    String billingTitle = "";
    ArrayList<CategoryFields> categories;
    String country = "";
    boolean createTemplateClicked = false;
    EditText etSearchTemplate;
    AppCompatImageView ic_clear;
    FloatingActionButton imgAddTemplate;
    Dialog languageSettingsDialog;
    boolean loadedAdsRequested = false;
    private FirebaseAnalytics mFirebaseAnalytics;
    SQLiteDatabase myDatabase = null;
    ArrayList<TemplateFields> myTemplates;
    boolean requestEUConsent = true;
    int requestSAFSelectDBFile = 1009;
    int rqPermSelectDB = 1005;
    ArrayList<RunTimeShortCodeFields> runTimeShortCodes;
    long selectedCategoryId = 0L;
    String selected_file = "";
    TemplatesGridAdapter templatesGridAdapter = null;
    private Toolbar toolbar;
    int totalNoOfTemplates = 0;
    boolean trackEntriesCreatedEvent = false;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void DTSH(String string2) {
        JSONObject jSONObject;
        block17 : {
            jSONObject = new JSONObject();
            Object[] arrobject = new String[]{"bpactive", "privacy_personalization", "gdprcountryuser", "pwidth", "codepageoption", "appfirstuseddate", "dragndrop", "cutpaper", "notfsentcount", "autoconnect", "lastfontcategory", "defcharset", "appuseddayscount", "connectiontype", "addbarcodenumber", "shortcodes", "languagecode"};
            File file = this.getFilesDir();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("../shared_prefs/");
            stringBuilder.append(this.getPackageName());
            stringBuilder.append("_preferences.xml");
            File file2 = new File(file, stringBuilder.toString());
            try {
                FileInputStream fileInputStream = new FileInputStream(file2);
                for (Node node = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse((InputStream)fileInputStream).getDocumentElement().getFirstChild(); node != null; node = node.getNextSibling()) {
                    if (node.getNodeType() != 1) continue;
                    Element element = (Element)node;
                    String string3 = MyHelper.clean(element.getAttribute("name"));
                    String string4 = element.getAttribute("value");
                    if (!Arrays.asList((Object[])arrobject).contains((Object)string3)) continue;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string4);
                    stringBuilder2.append("");
                    jSONObject.put(string3, (Object)stringBuilder2.toString());
                }
            }
            catch (JSONException jSONException2) {
                jSONException2.printStackTrace();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            catch (SAXException sAXException) {
                sAXException.printStackTrace();
            }
            catch (ParserConfigurationException parserConfigurationException) {
                parserConfigurationException.printStackTrace();
            }
            catch (FileNotFoundException fileNotFoundException) {
                fileNotFoundException.printStackTrace();
            }
            try {
                try {
                    jSONObject.put("vcode", this.getPackageManager().getPackageInfo((String)this.getPackageName(), (int)0).versionCode);
                }
                catch (PackageManager.NameNotFoundException nameNotFoundException) {
                    nameNotFoundException.printStackTrace();
                }
                String string5 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                if (pref.getString("country", "").trim().length() == 0) {
                    jSONObject.put("country", (Object)this.getUserCountry(this.getApplicationContext()).toUpperCase());
                } else {
                    jSONObject.put("country", (Object)pref.getString("country", ""));
                }
                jSONObject.put("deviceid", (Object)MyHelper.getDeviceId((Context)this));
                stringBuilder = new StringBuilder();
                stringBuilder.append(this.getTodayPrints(string5));
                stringBuilder.append("");
                jSONObject.put("prints_today", (Object)stringBuilder.toString());
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(this.getYesterdayPrints());
                stringBuilder3.append("");
                jSONObject.put("prints_yesterday", (Object)stringBuilder3.toString());
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(this.getLast7DaysPrints(string5));
                stringBuilder4.append("");
                jSONObject.put("prints_last7days", (Object)stringBuilder4.toString());
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(this.getCurrentMonthPrints());
                stringBuilder5.append("");
                jSONObject.put("prints_current_month", (Object)stringBuilder5.toString());
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append(this.getLast30DaysPrints(string5));
                stringBuilder6.append("");
                jSONObject.put("prints_last30days", (Object)stringBuilder6.toString());
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append(this.getAllTimePrints());
                stringBuilder7.append("");
                jSONObject.put("prints_alltime", (Object)stringBuilder7.toString());
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append(this.getTemplatesSize());
                stringBuilder8.append("");
                jSONObject.put("templates", (Object)stringBuilder8.toString());
                jSONObject.put("entries", (Object)this.getEntriesInfo());
                jSONObject.put("shortcodesinfo", (Object)this.getShortCodesInfo());
                jSONObject.put("auth", (Object)"hTgs");
                break block17;
            }
            catch (JSONException jSONException3) {}
            jSONException3.printStackTrace();
        }
        JSONObject jSONObject2 = new ServerConnection().connectPostJSON("https://www.matetech.in/myfiles/bprint/dtsh.php", jSONObject.toString());
        if (jSONObject2 == null) return;
        {
            try {
                String string6 = jSONObject2.has("success") ? jSONObject2.getString("success") : "0";
                if (!string6.equals((Object)"1")) return;
                {
                    pref.edit().putBoolean(string2, true).apply();
                    return;
                }
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
    }

    static /* synthetic */ SharedPreferences access$000() {
        return pref;
    }

    static /* synthetic */ void access$100(Overview overview) {
        overview.showTOSPrivacyDialog();
    }

    static /* synthetic */ void access$1000(Overview overview, String string2, String string3) {
        overview.checkCountryInfo(string2, string3);
    }

    static /* synthetic */ void access$1100(Overview overview) {
        overview.loadAdvertisement();
    }

    static /* synthetic */ void access$1200(Overview overview) {
        overview.createTemplate();
    }

    static /* synthetic */ void access$1300(Overview overview) {
        overview.checkGDPRCountryUser();
    }

    static /* synthetic */ void access$1400(Overview overview) {
        overview.setLoadingInterstitial();
    }

    static /* synthetic */ void access$1500(Overview overview, Activity activity, String string2, int n) {
        overview.requestRuntimePermission(activity, string2, n);
    }

    static /* synthetic */ void access$1600(Overview overview) {
        overview.importDBFile();
    }

    static /* synthetic */ void access$1700(Overview overview, long l, int n) {
        overview.setTemplateCategory(l, n);
    }

    static /* synthetic */ void access$1800(Overview overview) {
        overview.updateTemplatesListing();
    }

    static /* synthetic */ void access$1900(Overview overview, String string2) {
        overview.DTSH(string2);
    }

    static /* synthetic */ void access$200(Overview overview) {
        overview.billingSoftwarePOS();
    }

    static /* synthetic */ FirebaseAnalytics access$300(Overview overview) {
        return overview.mFirebaseAnalytics;
    }

    static /* synthetic */ void access$400(Overview overview) {
        overview.shareApp();
    }

    static /* synthetic */ void access$500(Overview overview, boolean bl) {
        overview.showlanguageSettings(bl);
    }

    static /* synthetic */ void access$600(Overview overview, boolean bl) {
        overview.showTermServicesDialog(bl);
    }

    static /* synthetic */ void access$700(Overview overview) {
        overview.gdprPrivacyDialog();
    }

    static /* synthetic */ void access$800(Overview overview, boolean bl) {
        overview.privacyPolicy(bl);
    }

    static /* synthetic */ void access$900(Overview overview, String string2) {
        overview.showUpdateAvailable(string2);
    }

    private void billingSoftwarePOS() {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558467);
        TextView textView = (TextView)dialog.findViewById(2131362829);
        TextView textView2 = (TextView)dialog.findViewById(2131362828);
        String string2 = this.billingTitle.trim().length() == 0 ? "Billing Software POS" : this.billingTitle;
        String string3 = this.billingBtnCaption.trim().length() == 0 ? "Download" : this.billingBtnCaption;
        String string4 = this.billingDesc.trim().length() == 0 ? "Get Our Billing Software for Retail and Restaurant Billing<br /><br />Easy and Fast billing software by <b>Mate Technologies</b><br /><br />Download Free from play store now" : this.billingDesc;
        textView.setText((CharSequence)string2);
        textView2.setText((CharSequence)Html.fromHtml((String)string4));
        Button button = (Button)dialog.findViewById(2131361943);
        button.setText((CharSequence)string3);
        Button button2 = (Button)dialog.findViewById(2131361942);
        button.setOnClickListener(new View.OnClickListener(this, dialog){
            final /* synthetic */ Overview this$0;
            final /* synthetic */ Dialog val$dialog;
            {
                this.this$0 = overview;
                this.val$dialog = dialog;
            }

            /*
             * Exception decompiling
             */
            public void onClick(}
        java.lang.IllegalStateException: Parameters not created
        
        