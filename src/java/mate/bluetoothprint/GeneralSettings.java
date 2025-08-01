/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Bundle
 *  android.preference.PreferenceManager
 *  android.text.Html
 *  android.text.InputFilter
 *  android.text.InputFilter$LengthFilter
 *  android.text.Spanned
 *  android.util.DisplayMetrics
 *  android.view.KeyEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.CheckBox
 *  android.widget.EditText
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GeneralSettings
extends Activity {
    private static SharedPreferences pref;
    CheckBox cbAddBarcodeNumber;
    CheckBox cbAutoConnect;
    CheckBox cbCutPaper;
    CheckBox cbEnableDragDrop;
    CheckBox cbOpenCashDrawer;
    int connectionType = 0;
    EditText etCharSet;
    EditText etDialog;
    InputFilter filter = new InputFilter(){

        public CharSequence filter(CharSequence charSequence, int n, int n2, Spanned spanned, int n3, int n4) {
            while (n < n2) {
                if (!Pattern.compile((String)"[ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890]*").matcher((CharSequence)String.valueOf((char)charSequence.charAt(n))).matches()) {
                    return "";
                }
                ++n;
            }
            return null;
        }
    };

    /*
     * Exception decompiling
     */
    private void onFinishCall() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : GETSTATIC : trying to set 1 previously set to 0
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

    public void onBackPressed() {
        this.onFinishCall();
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
        this.setContentView(2131558431);
        this.connectionType = pref.getInt("connectiontype", 0);
        TextView textView = (TextView)this.findViewById(2131362886);
        TextView textView2 = (TextView)this.findViewById(2131362833);
        this.etDialog = (EditText)this.findViewById(2131362134);
        this.etCharSet = (EditText)this.findViewById(2131362130);
        this.cbAutoConnect = (CheckBox)this.findViewById(2131362016);
        this.cbCutPaper = (CheckBox)this.findViewById(2131362019);
        this.cbEnableDragDrop = (CheckBox)this.findViewById(2131362022);
        this.cbAddBarcodeNumber = (CheckBox)this.findViewById(2131362012);
        this.cbOpenCashDrawer = (CheckBox)this.findViewById(2131362029);
        this.cbAddBarcodeNumber.setText((CharSequence)this.getString(2131820619));
        this.cbCutPaper.setText((CharSequence)this.getString(2131820616));
        if (this.connectionType != 0) {
            this.cbAutoConnect.setVisibility(8);
        }
        textView.setText((CharSequence)this.getString(2131820800));
        int n = pref.getInt("pwidth", 48);
        String string2 = pref.getString("defcharset", "cp437");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131820993));
        stringBuilder.append("<br />");
        stringBuilder.append(this.getString(2131820994));
        stringBuilder.append("<br />");
        stringBuilder.append(this.getString(2131820995));
        stringBuilder.append("<br />");
        stringBuilder.append(this.getString(2131820996));
        String string3 = stringBuilder.toString();
        if (this.connectionType == 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string3);
            stringBuilder2.append("<br />");
            stringBuilder2.append(this.getString(2131820997));
            string3 = stringBuilder2.toString();
        }
        textView2.setText((CharSequence)Html.fromHtml((String)string3));
        this.cbOpenCashDrawer.setText((CharSequence)this.getString(2131820967));
        this.etDialog.setInputType(2);
        this.etDialog.setHint((CharSequence)this.getString(2131820992));
        EditText editText = this.etDialog;
        InputFilter[] arrinputFilter = new InputFilter[]{this.filter, new InputFilter.LengthFilter(3)};
        editText.setFilters(arrinputFilter);
        if (n != 0) {
            EditText editText2 = this.etDialog;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(n);
            stringBuilder3.append("");
            editText2.setText((CharSequence)stringBuilder3.toString());
        }
        this.etCharSet.setText((CharSequence)string2);
        this.cbAutoConnect.setText((CharSequence)this.getString(2131820615));
        this.cbEnableDragDrop.setText((CharSequence)this.getString(2131820718));
        EditText editText3 = this.etDialog;
        InputFilter[] arrinputFilter2 = new InputFilter[]{this.filter, new InputFilter.LengthFilter(20)};
        editText3.setFilters(arrinputFilter2);
        boolean bl = pref.getBoolean("cutpaper", false);
        boolean bl2 = pref.getBoolean("autoconnect", false);
        boolean bl3 = pref.getBoolean("dragndrop", true);
        boolean bl4 = pref.getBoolean("addbarcodenumber", true);
        if (bl) {
            this.cbCutPaper.setChecked(true);
        }
        if (bl2) {
            this.cbAutoConnect.setChecked(true);
        }
        if (bl3) {
            this.cbEnableDragDrop.setChecked(true);
        }
        if (bl4) {
            this.cbAddBarcodeNumber.setChecked(true);
        }
        this.cbOpenCashDrawer.setChecked(pref.getBoolean("opencashdrawer", false));
        this.findViewById(2131362262).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                GeneralSettings.this.onFinishCall();
            }
        });
    }

    public boolean onKeyDown(int n, KeyEvent keyEvent) {
        if (n == 4) {
            this.onFinishCall();
        }
        return super.onKeyDown(n, keyEvent);
    }

}

