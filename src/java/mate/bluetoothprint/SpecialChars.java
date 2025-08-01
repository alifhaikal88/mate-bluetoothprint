/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.preference.PreferenceManager
 *  android.text.Html
 *  android.util.DisplayMetrics
 *  android.view.KeyEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.CheckBox
 *  android.widget.CompoundButton
 *  android.widget.CompoundButton$OnCheckedChangeListener
 *  android.widget.EditText
 *  android.widget.ImageView
 *  android.widget.RadioButton
 *  android.widget.RadioGroup
 *  android.widget.RadioGroup$OnCheckedChangeListener
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.core.app.ActivityCompat
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.splunk.mint.Mint;
import java.util.Locale;
import mate.bluetoothprint.SpecialChars;
import mate.bluetoothprint.helpers.MyHelper;

public class SpecialChars
extends AppCompatActivity {
    private static SharedPreferences pref;
    CheckBox cbAutoTextSpecial;
    SharedPreferences.Editor editor = null;
    EditText etCPNumber;
    EditText etFontSize;
    EditText etFontType;
    RadioButton rdOpt0;
    RadioButton rdOpt1;
    RadioButton rdOpt2;
    RadioButton rdOpt3;
    int reqSelectFontCodepageOption = 0;
    TextView txtEncode;

    static /* synthetic */ void access$000(SpecialChars specialChars) {
        specialChars.onFinishCall();
    }

    static /* synthetic */ void access$100(SpecialChars specialChars, Activity activity, String string2, int n) {
        specialChars.requestRuntimePermission(activity, string2, n);
    }

    static /* synthetic */ SharedPreferences access$200() {
        return pref;
    }

    /*
     * Exception decompiling
     */
    private void onFinishCall() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55.1 : ILOAD : trying to set 1 previously set to 0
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

    private void requestRuntimePermission(Activity activity, String string2, int n) {
        this.requestPermissions(new String[]{string2}, n);
    }

    public boolean hasRuntimePermission(Context context, String string2) {
        return Build.VERSION.SDK_INT < 23 || context == null || string2 == null || ActivityCompat.checkSelfPermission((Context)context, (String)string2) == 0;
    }

    protected void onActivityResult(int n, int n2, Intent intent) {
        super.onActivityResult(n, n2, intent);
        if (n == this.reqSelectFontCodepageOption && n2 == -1) {
            String string2 = intent.getStringExtra("path");
            if (string2.equals((Object)"default")) {
                this.etFontType.setText((CharSequence)this.getString(2131820695));
                this.editor.putString("fontcodepageoption", "default");
            } else {
                this.etFontType.setText((CharSequence)this.getString(2131820689));
                this.editor.putString("fontcodepageoption", string2);
            }
            this.editor.apply();
        }
    }

    public void onBackPressed() {
        this.onFinishCall();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.requestWindowFeature(1);
        if (Build.VERSION.SDK_INT != 26) {
            this.setRequestedOrientation(1);
        }
        pref = PreferenceManager.getDefaultSharedPreferences((Context)this);
        Locale locale = new Locale(pref.getString("languagecode", "en"));
        Locale.setDefault((Locale)locale);
        Configuration configuration = new Configuration();
        configuration.locale = locale;
        this.getBaseContext().getResources().updateConfiguration(configuration, this.getBaseContext().getResources().getDisplayMetrics());
        this.setContentView(2131558448);
        this.editor = pref.edit();
        this.findViewById(2131362262).setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ SpecialChars this$0;
            {
                this.this$0 = specialChars;
            }

            public void onClick(View view) {
                SpecialChars.access$000(this.this$0);
            }
        });
        this.cbAutoTextSpecial = (CheckBox)this.findViewById(2131362017);
        this.cbAutoTextSpecial.setText((CharSequence)this.getString(2131820614));
        if (pref.getBoolean("autoundftspecial", true)) {
            this.cbAutoTextSpecial.setChecked(true);
        }
        this.cbAutoTextSpecial.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this){
            final /* synthetic */ SpecialChars this$0;
            {
                this.this$0 = specialChars;
            }

            public void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
                if (this.this$0.cbAutoTextSpecial.isChecked()) {
                    this.this$0.editor.putBoolean("autoundftspecial", true).apply();
                    return;
                }
                this.this$0.editor.putBoolean("autoundftspecial", false).apply();
            }
        });
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131821075));
        stringBuilder.append(this.getString(2131821076));
        stringBuilder.append(this.getString(2131821077));
        String string2 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string2);
        stringBuilder2.append("<br /><b>");
        stringBuilder2.append(this.getString(2131821082));
        stringBuilder2.append("</b>");
        String string3 = stringBuilder2.toString();
        String string4 = this.getString(2131820955);
        String string5 = this.getString(2131821078);
        String string6 = this.getString(2131821079);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.getString(2131821080));
        stringBuilder3.append(" (");
        stringBuilder3.append(this.getString(2131821081));
        stringBuilder3.append(")");
        String string7 = stringBuilder3.toString();
        RelativeLayout relativeLayout = (RelativeLayout)this.findViewById(2131362373);
        this.etFontSize = (EditText)this.findViewById(2131362139);
        this.etFontType = (EditText)this.findViewById(2131362142);
        ((TextView)this.findViewById(2131362886)).setText((CharSequence)this.getString(2131821074));
        ((TextView)this.findViewById(2131362833)).setText((CharSequence)Html.fromHtml((String)string3));
        RelativeLayout relativeLayout2 = (RelativeLayout)this.findViewById(2131362352);
        (ImageView)this.findViewById(2131362291);
        this.etCPNumber = (EditText)this.findViewById(2131362129);
        this.txtEncode = (TextView)this.findViewById(2131362840);
        ImageView imageView = (ImageView)this.findViewById(2131362313);
        if (MyHelper.getPlatformVersion() > 21) {
            this.etFontType.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 2131231033, 0);
        }
        int n = pref.getInt("codepageoption", 2);
        this.txtEncode.setText((CharSequence)this.getString(2131821051));
        this.rdOpt0 = (RadioButton)this.findViewById(2131362620);
        this.rdOpt1 = (RadioButton)this.findViewById(2131362621);
        this.rdOpt2 = (RadioButton)this.findViewById(2131362622);
        this.rdOpt3 = (RadioButton)this.findViewById(2131362623);
        RadioButton radioButton = this.rdOpt0;
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(" ");
        stringBuilder4.append(string4);
        radioButton.setText((CharSequence)stringBuilder4.toString());
        RadioButton radioButton2 = this.rdOpt1;
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(" ");
        stringBuilder5.append(string5);
        radioButton2.setText((CharSequence)stringBuilder5.toString());
        RadioButton radioButton3 = this.rdOpt2;
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append(" ");
        stringBuilder6.append(string6);
        radioButton3.setText((CharSequence)stringBuilder6.toString());
        RadioButton radioButton4 = this.rdOpt3;
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append(" ");
        stringBuilder7.append(string7);
        radioButton4.setText((CharSequence)stringBuilder7.toString());
        int n2 = pref.getInt("multilingualfontsize", 8);
        EditText editText = this.etFontSize;
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append(n2);
        stringBuilder8.append("");
        editText.setText((CharSequence)stringBuilder8.toString());
        this.etFontType.setText((CharSequence)this.getString(2131820695));
        relativeLayout.setVisibility(8);
        relativeLayout2.setVisibility(8);
        if (n == 1) {
            this.rdOpt1.setChecked(true);
            relativeLayout2.setVisibility(0);
            this.etCPNumber.setText((CharSequence)pref.getString("codepagenumber", "0"));
            this.txtEncode.setText((CharSequence)pref.getString("codepageencoding", this.getString(2131821051)));
            this.cbAutoTextSpecial.setVisibility(8);
        } else if (n == 2) {
            this.rdOpt2.setChecked(true);
            this.cbAutoTextSpecial.setVisibility(0);
        } else if (n == 3) {
            this.rdOpt3.setChecked(true);
            relativeLayout.setVisibility(0);
            this.cbAutoTextSpecial.setVisibility(8);
        } else {
            this.cbAutoTextSpecial.setVisibility(8);
        }
        if (pref.getString("fontcodepageoption", "anonymous.ttf").equals((Object)"default")) {
            this.etFontType.setText((CharSequence)this.getString(2131820695));
        } else {
            this.etFontType.setText((CharSequence)this.getString(2131820689));
        }
        this.etFontType.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ SpecialChars this$0;
            {
                this.this$0 = specialChars;
            }

            public void onClick(View view) {
                SpecialChars specialChars = this.this$0;
                if (!specialChars.hasRuntimePermission(specialChars.getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
                    SpecialChars specialChars2 = this.this$0;
                    SpecialChars.access$100(specialChars2, (Activity)specialChars2, "android.permission.READ_EXTERNAL_STORAGE", 1223);
                    return;
                }
                if (MyHelper.isDFMInstalled((Context)this.this$0, "dfm_photoeditor")) {
                    try {
                        String string2 = SpecialChars.access$200().getString("fontcodepageoption", "");
                        Intent intent = new Intent((Context)this.this$0, java.lang.Class.forName((String)"bprint.dfm_photoeditor.SelectFont"));
                        intent.putExtra("type", "select");
                        intent.putExtra("set", string2);
                        intent.putExtra("text", "This is sample text");
                        intent.putExtra("callback", true);
                        this.this$0.startActivityForResult(intent, this.this$0.reqSelectFontCodepageOption);
                        return;
                    }
                    catch (java.lang.ClassNotFoundException classNotFoundException) {
                        classNotFoundException.printStackTrace();
                    }
                }
            }
        });
        ((RadioGroup)this.findViewById(2131362624)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this, relativeLayout2, relativeLayout){
            final /* synthetic */ SpecialChars this$0;
            final /* synthetic */ RelativeLayout val$lloutFonts;
            final /* synthetic */ RelativeLayout val$rlcodepage;
            {
                this.this$0 = specialChars;
                this.val$rlcodepage = relativeLayout;
                this.val$lloutFonts = relativeLayout2;
            }

            public void onCheckedChanged(RadioGroup radioGroup, int n) {
                if (this.this$0.rdOpt1.isChecked()) {
                    this.val$rlcodepage.setVisibility(0);
                } else {
                    this.val$rlcodepage.setVisibility(8);
                }
                if (this.this$0.rdOpt2.isChecked()) {
                    this.this$0.cbAutoTextSpecial.setVisibility(0);
                } else {
                    this.this$0.cbAutoTextSpecial.setVisibility(8);
                }
                if (this.this$0.rdOpt3.isChecked()) {
                    this.val$lloutFonts.setVisibility(0);
                    return;
                }
                this.val$lloutFonts.setVisibility(8);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ SpecialChars this$0;
            {
                this.this$0 = specialChars;
            }

            public void onClick(View view) {
                SpecialChars specialChars = this.this$0;
                MyHelper.selectEncodingType((Activity)specialChars, (Context)specialChars, specialChars.txtEncode);
            }
        });
        Mint.initAndStartSession(this.getApplication(), "476e2174");
    }

    public boolean onKeyDown(int n, KeyEvent keyEvent) {
        if (n == 4) {
            this.onFinishCall();
        }
        return super.onKeyDown(n, keyEvent);
    }
}

