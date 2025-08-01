/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.text.Html
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.Window
 *  android.widget.Button
 *  android.widget.LinearLayout
 *  android.widget.ProgressBar
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatActivity
 *  com.google.firebase.analytics.FirebaseAnalytics
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Calendar
 *  java.util.Date
 */
package mate.bluetoothprint;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import mate.bluetoothprint.Stats;
import mate.bluetoothprint.helpers.MyHelper;

public class Stats
extends AppCompatActivity {
    private static SharedPreferences pref;
    long defaultDateMilliSeconds;
    String fDate;
    int fDay;
    int fMonth;
    int fYear;
    long fromDateMilliSeconds;
    int mDay;
    private FirebaseAnalytics mFirebaseAnalytics;
    int mMonth;
    int mYear;
    SQLiteDatabase myDatabase = null;
    ArrayList<Prints> prints;
    TextView spinnerSelectDates;
    String tDate;
    int tDay;
    int tMonth;
    int tYear;
    long toDateMilliSeconds;
    String todaySQLDate;
    TextView txtCount;
    TextView txtDateDisc;
    int yestDay;
    int yestMonth;
    int yestYear;
    String yesterdayStatement;

    static /* synthetic */ void access$000(Stats stats, String string2) {
        stats.updateData(string2);
    }

    public static int getLastDayOf(int n, int n2) {
        if (n != 1) {
            if (n != 3 && n != 5 && n != 8 && n != 10) {
                return 31;
            }
            return 30;
        }
        if (n2 % 4 == 0) {
            return 29;
        }
        return 28;
    }

    private void updateData(String string2) {
        if (MyHelper.getValue(string2).trim().length() == 0) {
            return;
        }
        this.prints.clear();
        LinearLayout linearLayout = (LinearLayout)this.findViewById(2131362388);
        Cursor cursor = this.myDatabase.rawQuery(string2, null);
        int n = cursor.getCount();
        linearLayout.removeAllViews();
        if (n == 0) {
            this.txtCount.setText((CharSequence)"0");
        } else {
            cursor.moveToFirst();
            int n2 = 0;
            do {
                String string3 = cursor.getString(cursor.getColumnIndex("listname"));
                int n3 = cursor.getInt(cursor.getColumnIndex("count"));
                String string4 = MyHelper.getValue(cursor.getString(cursor.getColumnIndex("date_created")));
                ArrayList<Prints> arrayList = this.prints;
                Object object = new Object(string3, n3, string4){
                    private int count;
                    private String dateCreated;
                    private String listName;
                    {
                        this.listName = string2;
                        this.count = n;
                        this.dateCreated = string3;
                    }
                };
                arrayList.add(object);
                n2 += n3;
            } while (cursor.moveToNext());
            TextView textView = this.txtCount;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("");
            textView.setText((CharSequence)stringBuilder.toString());
            for (int i = 0; i < this.prints.size(); ++i) {
                int n4 = (this.prints.get(i)).count;
                LinearLayout linearLayout2 = (LinearLayout)LayoutInflater.from((Context)this).inflate(2131558639, (ViewGroup)linearLayout, false);
                linearLayout.addView((View)linearLayout2);
                TextView textView2 = (TextView)linearLayout2.findViewById(2131362886);
                TextView textView3 = (TextView)linearLayout2.findViewById(2131362883);
                ProgressBar progressBar = (ProgressBar)linearLayout2.findViewById(2131362592);
                progressBar.setMax(n2);
                progressBar.setProgress(n4);
                String string5 = MyHelper.getValue((this.prints.get(i)).listName);
                if (string5.trim().length() == 0) {
                    string5 = "Other";
                }
                textView2.setText((CharSequence)string5);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(n4);
                stringBuilder2.append("");
                textView3.setText((CharSequence)stringBuilder2.toString());
            }
        }
        cursor.close();
    }

    public void allTime() {
        Bundle bundle = new Bundle();
        bundle.putString("stats", "all_time");
        this.mFirebaseAnalytics.logEvent("stats", bundle);
        this.txtDateDisc.setText((CharSequence)this.getString(2131820595));
        this.updateData("SELECT savedlist.name AS listname,SUM(prints.count) AS count,prints.date_created FROM prints LEFT JOIN savedlist ON savedlist._id=prints.listid GROUP BY prints.listid,prints.date_created");
    }

    public void currentMonthQuery() {
        String string2;
        Bundle bundle = new Bundle();
        bundle.putString("stats", "current_month");
        this.mFirebaseAnalytics.logEvent("stats", bundle);
        Calendar calendar = Calendar.getInstance();
        calendar.get(5);
        int n = 1 + calendar.get(2);
        int n2 = calendar.get(1);
        if (n < 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(n);
            string2 = stringBuilder.toString();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n);
            stringBuilder.append("");
            string2 = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MyHelper.getMonth(n));
        stringBuilder.append(" ");
        stringBuilder.append(1);
        stringBuilder.append(",");
        stringBuilder.append(n2);
        stringBuilder.append(" ~ ");
        stringBuilder.append(MyHelper.getMonth(1 + this.mMonth));
        stringBuilder.append(" ");
        stringBuilder.append(this.mDay);
        stringBuilder.append(",");
        stringBuilder.append(this.mYear);
        String string3 = stringBuilder.toString();
        this.txtDateDisc.setText((CharSequence)string3);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(n2);
        stringBuilder2.append("-");
        stringBuilder2.append(string2);
        String string4 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("SELECT savedlist.name AS listname,SUM(prints.count) AS count,prints.date_created FROM prints LEFT JOIN savedlist ON savedlist._id=prints.listid WHERE prints.date_created LIKE '");
        stringBuilder3.append(string4);
        stringBuilder3.append("%' GROUP BY prints.listid,prints.date_created");
        this.updateData(stringBuilder3.toString());
    }

    public void customQuery() {
        int n;
        int n2;
        long l;
        int n3;
        Bundle bundle = new Bundle();
        bundle.putString("stats", "custom");
        this.mFirebaseAnalytics.logEvent("stats", bundle);
        Calendar.getInstance();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MyHelper.getMonth(1 + this.mMonth));
        stringBuilder.append(" ");
        stringBuilder.append(this.mDay);
        stringBuilder.append(",");
        stringBuilder.append(this.mYear);
        String string2 = stringBuilder.toString();
        this.tDay = n2 = this.mDay;
        this.fDay = n2;
        this.tMonth = n = this.mMonth;
        this.fMonth = n;
        this.tYear = n3 = this.mYear;
        this.fYear = n3;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(MyHelper.getMonth(1 + this.fMonth));
        stringBuilder2.append(" ");
        stringBuilder2.append(this.fDay);
        stringBuilder2.append(",");
        stringBuilder2.append(this.fYear);
        this.fDate = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(MyHelper.getMonth(1 + this.tMonth));
        stringBuilder3.append(" ");
        stringBuilder3.append(this.tDay);
        stringBuilder3.append(",");
        stringBuilder3.append(this.tYear);
        this.tDate = stringBuilder3.toString();
        this.toDateMilliSeconds = l = this.defaultDateMilliSeconds;
        this.fromDateMilliSeconds = l;
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558468);
        dialog.setCancelable(true);
        TextView textView = (TextView)dialog.findViewById(2131362830);
        TextView textView2 = (TextView)dialog.findViewById(2131362831);
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("<b>");
        stringBuilder4.append(this.getString(2131820797));
        stringBuilder4.append(":</b> ");
        stringBuilder4.append(string2);
        textView.setText((CharSequence)Html.fromHtml((String)stringBuilder4.toString()));
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("<b>");
        stringBuilder5.append(this.getString(2131821095));
        stringBuilder5.append(":</b> ");
        stringBuilder5.append(string2);
        textView2.setText((CharSequence)Html.fromHtml((String)stringBuilder5.toString()));
        dialog.show();
        ((Button)dialog.findViewById(2131361945)).setOnClickListener(new View.OnClickListener(this, textView){
            final /* synthetic */ Stats this$0;
            final /* synthetic */ TextView val$txtCustomTimeFrom;
            {
                this.this$0 = stats;
                this.val$txtCustomTimeFrom = textView;
            }

            public void onClick(View view) {
                Calendar calendar = Calendar.getInstance();
                com.wdullaer.materialdatetimepicker.date.DatePickerDialog datePickerDialog = com.wdullaer.materialdatetimepicker.date.DatePickerDialog.newInstance(new com.wdullaer.materialdatetimepicker.date.DatePickerDialog$OnDateSetListener(this){
                    final /* synthetic */ 3 this$1;
                    {
                        this.this$1 = var1_1;
                    }

                    public void onDateSet(com.wdullaer.materialdatetimepicker.date.DatePickerDialog datePickerDialog, int n, int n2, int n3) {
                        this.this$1.this$0.fDay = n3;
                        this.this$1.this$0.fMonth = n2;
                        this.this$1.this$0.fYear = n;
                        Stats stats = this.this$1.this$0;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(MyHelper.getMonth(1 + this.this$1.this$0.fMonth));
                        stringBuilder.append(" ");
                        stringBuilder.append(this.this$1.this$0.fDay);
                        stringBuilder.append(",");
                        stringBuilder.append(this.this$1.this$0.fYear);
                        stats.fDate = stringBuilder.toString();
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("<b>");
                        stringBuilder2.append(this.this$1.this$0.getString(2131820797));
                        stringBuilder2.append(":</b> ");
                        stringBuilder2.append(this.this$1.this$0.fDate);
                        String string2 = stringBuilder2.toString();
                        this.this$1.val$txtCustomTimeFrom.setText((CharSequence)Html.fromHtml((String)string2));
                        Calendar calendar = Calendar.getInstance();
                        calendar.set(1, n);
                        calendar.set(2, n2);
                        calendar.set(5, n3);
                        this.this$1.this$0.fromDateMilliSeconds = calendar.getTimeInMillis();
                    }
                }, calendar.get(1), calendar.get(2), calendar.get(5));
                datePickerDialog.setThemeDark(false);
                datePickerDialog.setAccentColor(this.this$0.getResources().getColor(2131099725));
                datePickerDialog.show(this.this$0.getSupportFragmentManager(), "Datetimepicker");
            }
        });
        ((Button)dialog.findViewById(2131361947)).setOnClickListener(new View.OnClickListener(this, textView2){
            final /* synthetic */ Stats this$0;
            final /* synthetic */ TextView val$txtCustomTimeTo;
            {
                this.this$0 = stats;
                this.val$txtCustomTimeTo = textView;
            }

            public void onClick(View view) {
                Calendar calendar = Calendar.getInstance();
                com.wdullaer.materialdatetimepicker.date.DatePickerDialog datePickerDialog = com.wdullaer.materialdatetimepicker.date.DatePickerDialog.newInstance(new com.wdullaer.materialdatetimepicker.date.DatePickerDialog$OnDateSetListener(this){
                    final /* synthetic */ 4 this$1;
                    {
                        this.this$1 = var1_1;
                    }

                    public void onDateSet(com.wdullaer.materialdatetimepicker.date.DatePickerDialog datePickerDialog, int n, int n2, int n3) {
                        this.this$1.this$0.tYear = n;
                        this.this$1.this$0.tMonth = n2;
                        this.this$1.this$0.tDay = n3;
                        Stats stats = this.this$1.this$0;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(MyHelper.getMonth(1 + this.this$1.this$0.tMonth));
                        stringBuilder.append(" ");
                        stringBuilder.append(this.this$1.this$0.tDay);
                        stringBuilder.append(",");
                        stringBuilder.append(this.this$1.this$0.tYear);
                        stats.tDate = stringBuilder.toString();
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("<b>");
                        stringBuilder2.append(this.this$1.this$0.getString(2131821095));
                        stringBuilder2.append(":</b> ");
                        stringBuilder2.append(this.this$1.this$0.tDate);
                        String string2 = stringBuilder2.toString();
                        this.this$1.val$txtCustomTimeTo.setText((CharSequence)Html.fromHtml((String)string2));
                        Calendar calendar = Calendar.getInstance();
                        calendar.set(1, n);
                        calendar.set(2, n2);
                        calendar.set(5, n3);
                        this.this$1.this$0.toDateMilliSeconds = calendar.getTimeInMillis();
                    }
                }, calendar.get(1), calendar.get(2), calendar.get(5));
                datePickerDialog.setThemeDark(false);
                datePickerDialog.setAccentColor(this.this$0.getResources().getColor(2131099725));
                datePickerDialog.show(this.this$0.getSupportFragmentManager(), "Datetimepicker1");
            }
        });
        ((Button)dialog.findViewById(2131361946)).setOnClickListener(new View.OnClickListener(this, dialog){
            final /* synthetic */ Stats this$0;
            final /* synthetic */ Dialog val$promptsView;
            {
                this.this$0 = stats;
                this.val$promptsView = dialog;
            }

            public void onClick(View view) {
                this.val$promptsView.dismiss();
                if (this.this$0.fromDateMilliSeconds < this.this$0.toDateMilliSeconds) {
                    String string2;
                    String string3;
                    String string4;
                    String string5;
                    if (1 + this.this$0.fMonth < 10) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("0");
                        stringBuilder.append(1 + this.this$0.fMonth);
                        string3 = stringBuilder.toString();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(1 + this.this$0.fMonth);
                        stringBuilder.append("");
                        string3 = stringBuilder.toString();
                    }
                    if (this.this$0.fDay < 10) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("0");
                        stringBuilder.append(this.this$0.fDay);
                        string2 = stringBuilder.toString();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.this$0.fDay);
                        stringBuilder.append("");
                        string2 = stringBuilder.toString();
                    }
                    if (1 + this.this$0.tMonth < 10) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("0");
                        stringBuilder.append(1 + this.this$0.tMonth);
                        string5 = stringBuilder.toString();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(1 + this.this$0.tMonth);
                        stringBuilder.append("");
                        string5 = stringBuilder.toString();
                    }
                    if (this.this$0.tDay < 10) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("0");
                        stringBuilder.append(this.this$0.tDay);
                        string4 = stringBuilder.toString();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.this$0.tDay);
                        stringBuilder.append("");
                        string4 = stringBuilder.toString();
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.this$0.fDate);
                    stringBuilder.append(" ~ ");
                    stringBuilder.append(this.this$0.tDate);
                    String string6 = stringBuilder.toString();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.this$0.fYear);
                    stringBuilder2.append("-");
                    stringBuilder2.append(string3);
                    stringBuilder2.append("-");
                    stringBuilder2.append(string2);
                    String string7 = stringBuilder2.toString();
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(this.this$0.tYear);
                    stringBuilder3.append("-");
                    stringBuilder3.append(string5);
                    stringBuilder3.append("-");
                    stringBuilder3.append(string4);
                    String string8 = stringBuilder3.toString();
                    this.this$0.txtDateDisc.setText((CharSequence)string6);
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("SELECT savedlist.name AS listname,SUM(prints.count) AS count,prints.date_created FROM prints LEFT JOIN savedlist ON savedlist._id=prints.listid WHERE prints.date_created BETWEEN '");
                    stringBuilder4.append(string7);
                    stringBuilder4.append("' AND '");
                    stringBuilder4.append(string8);
                    stringBuilder4.append("' GROUP BY prints.listid,prints.date_created");
                    String string9 = stringBuilder4.toString();
                    Stats.access$000(this.this$0, string9);
                    return;
                }
                this.this$0.todayQuery();
            }
        });
        ((Button)dialog.findViewById(2131361944)).setOnClickListener(new View.OnClickListener(this, dialog){
            final /* synthetic */ Stats this$0;
            final /* synthetic */ Dialog val$promptsView;
            {
                this.this$0 = stats;
                this.val$promptsView = dialog;
            }

            public void onClick(View view) {
                this.val$promptsView.dismiss();
            }
        });
    }

    public void last30daysQuery() {
        Bundle bundle = new Bundle();
        bundle.putString("stats", "last30days");
        this.mFirebaseAnalytics.logEvent("stats", bundle);
        Calendar.getInstance().add(5, -30);
        this.txtDateDisc.setText((CharSequence)this.getString(2131820831));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT savedlist.name AS listname,SUM(prints.count) AS count,prints.date_created FROM prints LEFT JOIN savedlist ON savedlist._id=prints.listid WHERE prints.date_created > (SELECT DATETIME('now', '-30 day')) AND prints.date_created NOT LIKE '");
        stringBuilder.append(this.todaySQLDate);
        stringBuilder.append("' GROUP BY prints.listid,prints.date_created");
        this.updateData(stringBuilder.toString());
    }

    public void last7daysQuery() {
        Bundle bundle = new Bundle();
        bundle.putString("stats", "last7days");
        this.mFirebaseAnalytics.logEvent("stats", bundle);
        Calendar.getInstance().add(5, -7);
        this.txtDateDisc.setText((CharSequence)this.getString(2131820832));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT savedlist.name AS listname,SUM(prints.count) AS count,prints.date_created FROM prints LEFT JOIN savedlist ON savedlist._id=prints.listid WHERE prints.date_created > (SELECT DATETIME('now', '-7 day')) AND prints.date_created NOT LIKE '");
        stringBuilder.append(this.todaySQLDate);
        stringBuilder.append("' GROUP BY prints.listid,prints.date_created");
        this.updateData(stringBuilder.toString());
    }

    public void lastMonthQuery() {
        Bundle bundle = new Bundle();
        bundle.putString("stats", "last_month");
        this.mFirebaseAnalytics.logEvent("stats", bundle);
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        int n = 1 + calendar.get(2);
        int n2 = calendar.get(1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MyHelper.getMonth(n));
        stringBuilder.append(" ");
        stringBuilder.append(1);
        stringBuilder.append(",");
        stringBuilder.append(n2);
        stringBuilder.append(" ~ ");
        stringBuilder.append(MyHelper.getMonth(n));
        stringBuilder.append(" ");
        stringBuilder.append(Stats.getLastDayOf(n, n2));
        stringBuilder.append(",");
        stringBuilder.append(n2);
        String string2 = stringBuilder.toString();
        this.txtDateDisc.setText((CharSequence)string2);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(n2);
        stringBuilder2.append("-");
        stringBuilder2.append(MyHelper.getTwoDigitsNo(n));
        String string3 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("SELECT savedlist.name AS listname,SUM(prints.count) AS count,prints.date_created FROM prints LEFT JOIN savedlist ON savedlist._id=prints.listid WHERE prints.date_created LIKE '");
        stringBuilder3.append(string3);
        stringBuilder3.append("%' GROUP BY prints.listid,prints.date_created");
        this.updateData(stringBuilder3.toString());
    }

    /*
     * Exception decompiling
     */
    protected void onCreate(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl81 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void todayQuery() {
        Bundle bundle = new Bundle();
        bundle.putString("stats", "today");
        this.mFirebaseAnalytics.logEvent("stats", bundle);
        this.txtDateDisc.setText((CharSequence)this.getString(2131821096));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT savedlist.name AS listname,SUM(prints.count) AS count,prints.date_created FROM prints LEFT JOIN savedlist ON savedlist._id=prints.listid WHERE prints.date_created LIKE '");
        stringBuilder.append(this.todaySQLDate);
        stringBuilder.append("%' GROUP BY prints.listid,prints.date_created");
        this.updateData(stringBuilder.toString());
    }

    public void yesterdayQuery() {
        Bundle bundle = new Bundle();
        bundle.putString("stats", "yesterday");
        this.mFirebaseAnalytics.logEvent("stats", bundle);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        String string2 = simpleDateFormat.format(calendar.getTime());
        this.txtDateDisc.setText((CharSequence)this.getString(2131821110));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT savedlist.name AS listname,SUM(prints.count) AS count,prints.date_created FROM prints LEFT JOIN savedlist ON savedlist._id=prints.listid WHERE prints.date_created LIKE '");
        stringBuilder.append(string2);
        stringBuilder.append("%' GROUP BY prints.listid,prints.date_created");
        this.updateData(stringBuilder.toString());
    }

}

