/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Notification
 *  android.app.NotificationChannel
 *  android.app.NotificationManager
 *  android.app.PendingIntent
 *  android.app.TaskStackBuilder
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
 *  android.database.sqlite.SQLiteException
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.preference.PreferenceManager
 *  android.text.Html
 *  androidx.core.app.NotificationCompat
 *  androidx.core.app.NotificationCompat$Builder
 *  androidx.core.content.ContextCompat
 *  androidx.work.ListenableWorker
 *  androidx.work.ListenableWorker$Result
 *  androidx.work.Operation
 *  androidx.work.WorkManager
 *  androidx.work.Worker
 *  androidx.work.WorkerParameters
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.text.SimpleDateFormat
 *  java.util.Arrays
 *  java.util.Calendar
 *  java.util.Date
 *  javax.xml.parsers.ParserConfigurationException
 *  org.json.JSONException
 *  org.json.JSONObject
 *  org.w3c.dom.Element
 *  org.w3c.dom.Node
 *  org.xml.sax.SAXException
 */
package mate.bluetoothprint.background;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.Html;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.work.ListenableWorker;
import androidx.work.Operation;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import javax.xml.parsers.ParserConfigurationException;
import mate.bluetoothprint.MainActivity;
import mate.bluetoothprint.Overview;
import mate.bluetoothprint.background.ServerConnection;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.helpers.SqliteHelper;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

public class NotificationWorker
extends Worker {
    private static SharedPreferences pref;
    Context context;
    SQLiteDatabase myDatabase = null;

    public NotificationWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.context = context;
        pref = PreferenceManager.getDefaultSharedPreferences((Context)context);
        SqliteHelper sqliteHelper = new SqliteHelper(context);
        try {
            this.myDatabase = sqliteHelper.getWritableDatabase();
            return;
        }
        catch (SQLiteException sQLiteException) {
            this.myDatabase = sqliteHelper.getReadableDatabase();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ListenableWorker.Result doWork() {
        JSONObject jSONObject;
        block19 : {
            if (!pref.getBoolean("sndntfc", true)) {
                return ListenableWorker.Result.failure();
            }
            long l = new Date().getTime() - pref.getLong("lasttimeexit", 0L);
            int n = pref.getInt("notfsentcount", 0);
            if (n == 4) {
                WorkManager.getInstance((Context)this.context).cancelAllWorkByTag("notficmanager");
                return ListenableWorker.Result.success();
            }
            if (!(n == 0 && l > (long)84600 || n == 1 && l > (long)253800 || n == 2 && l > (long)592200)) {
                if (n != 3) return ListenableWorker.Result.success();
                if (l <= (long)846000) return ListenableWorker.Result.success();
            }
            jSONObject = new JSONObject();
            Object[] arrobject = new String[]{"bpactive", "privacy_personalization", "gdprcountryuser", "pwidth", "codepageoption", "appfirstuseddate", "dragndrop", "cutpaper", "notfsentcount", "autoconnect", "lastfontcategory", "defcharset", "appuseddayscount", "connectiontype", "addbarcodenumber", "shortcodes", "languagecode"};
            File file = this.context.getFilesDir();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("../shared_prefs/");
            stringBuilder.append(this.context.getPackageName());
            stringBuilder.append("_preferences.xml");
            File file2 = new File(file, stringBuilder.toString());
            try {
                FileInputStream fileInputStream = new FileInputStream(file2);
                for (Node node = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder().parse((java.io.InputStream)fileInputStream).getDocumentElement().getFirstChild(); node != null; node = node.getNextSibling()) {
                    if (node.getNodeType() != 1) continue;
                    Element element = (Element)node;
                    String string2 = MyHelper.clean(element.getAttribute("name"));
                    String string3 = element.getAttribute("value");
                    if (!Arrays.asList((Object[])arrobject).contains((Object)string2)) continue;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string3);
                    stringBuilder2.append("");
                    jSONObject.put(string2, (Object)stringBuilder2.toString());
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
                    int n2 = this.context.getPackageManager().getPackageInfo((String)this.context.getPackageName(), (int)0).versionCode;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(n2);
                    stringBuilder3.append("");
                    jSONObject.put("vcode", (Object)stringBuilder3.toString());
                }
                catch (PackageManager.NameNotFoundException nameNotFoundException) {
                    nameNotFoundException.printStackTrace();
                }
                String string4 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                if (pref.getString("country", "").trim().length() == 0) {
                    jSONObject.put("country", (Object)this.getUserCountry(this.getApplicationContext()).toUpperCase());
                } else {
                    jSONObject.put("country", (Object)pref.getString("country", ""));
                }
                jSONObject.put("deviceid", (Object)MyHelper.getDeviceId(this.context));
                stringBuilder = new StringBuilder();
                stringBuilder.append(this.getTodayPrints(string4));
                stringBuilder.append("");
                jSONObject.put("prints_today", (Object)stringBuilder.toString());
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(this.getYesterdayPrints());
                stringBuilder4.append("");
                jSONObject.put("prints_yesterday", (Object)stringBuilder4.toString());
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(this.getLast7DaysPrints(string4));
                stringBuilder5.append("");
                jSONObject.put("prints_last7days", (Object)stringBuilder5.toString());
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append(this.getCurrentMonthPrints());
                stringBuilder6.append("");
                jSONObject.put("prints_current_month", (Object)stringBuilder6.toString());
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append(this.getLast30DaysPrints(string4));
                stringBuilder7.append("");
                jSONObject.put("prints_last30days", (Object)stringBuilder7.toString());
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append(this.getAllTimePrints());
                stringBuilder8.append("");
                jSONObject.put("prints_alltime", (Object)stringBuilder8.toString());
                jSONObject.put("auth", (Object)"hTgs");
                break block19;
            }
            catch (JSONException jSONException3) {}
            jSONException3.printStackTrace();
        }
        JSONObject jSONObject2 = new ServerConnection().connectPostJSON("https://www.matetech.in/myfiles/bprint/getnotification.php", jSONObject.toString());
        if (jSONObject2 == null) return ListenableWorker.Result.success();
        try {
            boolean bl = jSONObject2.has("success");
            String string5 = "0";
            String string6 = bl ? jSONObject2.getString("success") : string5;
            if (!string6.equals((Object)"1")) return ListenableWorker.Result.success();
            String string7 = jSONObject2.has("actcode") ? jSONObject2.getString("actcode") : string5;
            if (jSONObject2.has("track")) {
                string5 = jSONObject2.getString("track");
            }
            String string8 = jSONObject2.has("groupid") ? jSONObject2.getString("groupid") : "";
            String string9 = jSONObject2.has("itemid") ? jSONObject2.getString("itemid") : "";
            String string10 = jSONObject2.has("title") ? jSONObject2.getString("title") : "Missing you...";
            String string11 = string10;
            String string12 = jSONObject2.has("message") ? jSONObject2.getString("message") : "It has been long time you used the app";
            String string13 = string12;
            this.notificationDialog(string7, string11, string13, string5, string8, string9);
            return ListenableWorker.Result.success();
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return ListenableWorker.Result.success();
    }

    public int getAllTimePrints() {
        Calendar.getInstance().add(5, -1);
        Cursor cursor = this.myDatabase.rawQuery("SELECT SUM(count) FROM prints", null);
        boolean bl = cursor.moveToFirst();
        int n = 0;
        if (bl) {
            n = cursor.getInt(0);
        }
        cursor.close();
        return n;
    }

    public int getCurrentMonthPrints() {
        Calendar calendar = Calendar.getInstance();
        int n = 1 + calendar.get(2);
        int n2 = calendar.get(1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append("-");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n));
        String string2 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("SELECT SUM(count) FROM prints WHERE date_created LIKE '");
        stringBuilder2.append(string2);
        stringBuilder2.append("%'");
        String string3 = stringBuilder2.toString();
        Cursor cursor = this.myDatabase.rawQuery(string3, null);
        boolean bl = cursor.moveToFirst();
        int n3 = 0;
        if (bl) {
            n3 = cursor.getInt(0);
        }
        cursor.close();
        return n3;
    }

    public int getLast30DaysPrints(String string2) {
        Calendar.getInstance().add(5, -1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT SUM(count) FROM prints WHERE date_created > (SELECT DATETIME('now', '-30 day')) AND date_created NOT LIKE '");
        stringBuilder.append(string2);
        stringBuilder.append("'");
        String string3 = stringBuilder.toString();
        Cursor cursor = this.myDatabase.rawQuery(string3, null);
        boolean bl = cursor.moveToFirst();
        int n = 0;
        if (bl) {
            n = cursor.getInt(0);
        }
        cursor.close();
        return n;
    }

    public int getLast7DaysPrints(String string2) {
        Calendar.getInstance().add(5, -1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT SUM(count) FROM prints WHERE date_created > (SELECT DATETIME('now', '-7 day')) AND date_created NOT LIKE '");
        stringBuilder.append(string2);
        stringBuilder.append("'");
        String string3 = stringBuilder.toString();
        Cursor cursor = this.myDatabase.rawQuery(string3, null);
        boolean bl = cursor.moveToFirst();
        int n = 0;
        if (bl) {
            n = cursor.getInt(0);
        }
        cursor.close();
        return n;
    }

    public int getTodayPrints(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT SUM(count) FROM prints WHERE date_created LIKE '");
        stringBuilder.append(string2);
        stringBuilder.append("%'");
        String string3 = stringBuilder.toString();
        Cursor cursor = this.myDatabase.rawQuery(string3, null);
        boolean bl = cursor.moveToFirst();
        int n = 0;
        if (bl) {
            n = cursor.getInt(0);
        }
        cursor.close();
        return n;
    }

    /*
     * Exception decompiling
     */
    public String getUserCountry(Context var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl38.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    public int getYesterdayPrints() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        String string2 = simpleDateFormat.format(calendar.getTime());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT SUM(count) FROM prints WHERE date_created LIKE '");
        stringBuilder.append(string2);
        stringBuilder.append("%'");
        String string3 = stringBuilder.toString();
        Cursor cursor = this.myDatabase.rawQuery(string3, null);
        boolean bl = cursor.moveToFirst();
        int n = 0;
        if (bl) {
            n = cursor.getInt(0);
        }
        cursor.close();
        return n;
    }

    public void notificationDialog(String string2, String string3, String string4, String string5, String string6, String string7) {
        NotificationManager notificationManager = (NotificationManager)this.context.getSystemService("notification");
        if (string3.length() >= 5) {
            if (string4.length() < 5) {
                return;
            }
            Intent intent = new Intent(this.context, Overview.class);
            intent.putExtra("actcode", string2);
            intent.putExtra("acttrack", string5);
            intent.putExtra("actgroupid", string6);
            intent.putExtra("actitemid", string7);
            TaskStackBuilder taskStackBuilder = TaskStackBuilder.create((Context)this.context);
            taskStackBuilder.addParentStack(MainActivity.class);
            taskStackBuilder.addNextIntent(intent);
            PendingIntent pendingIntent = taskStackBuilder.getPendingIntent(0, 134217728);
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel("bluetoothprint", (CharSequence)"Bluetooth Print", 5);
                notificationChannel.setDescription(string4);
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(-65536);
                notificationChannel.setVibrationPattern(new long[]{0L, 1000L, 500L, 1000L});
                notificationChannel.enableVibration(true);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this.context, "bluetoothprint");
            Bitmap bitmap = BitmapFactory.decodeResource((Resources)this.context.getResources(), (int)2131231044);
            builder.setAutoCancel(true).setDefaults(-1).setWhen(System.currentTimeMillis()).setSmallIcon(2131231057).setLargeIcon(bitmap).setColor(ContextCompat.getColor((Context)this.context, (int)2131099968)).setTicker((CharSequence)this.context.getString(2131820600)).setContentTitle((CharSequence)string3).setContentText((CharSequence)Html.fromHtml((String)string4)).setContentInfo((CharSequence)this.context.getString(2131820600)).setContentIntent(pendingIntent);
            notificationManager.notify(1, builder.build());
            SharedPreferences.Editor editor = pref.edit();
            editor.putInt("notfsentcount", 1 + pref.getInt("notfsentcount", 0));
            editor.apply();
        }
    }
}

