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
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Parcelable
 *  android.os.StrictMode
 *  android.os.StrictMode$VmPolicy
 *  android.os.StrictMode$VmPolicy$Builder
 *  android.preference.PreferenceManager
 *  android.text.Html
 *  android.util.DisplayMetrics
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.Button
 *  android.widget.CheckBox
 *  android.widget.CompoundButton
 *  android.widget.CompoundButton$OnCheckedChangeListener
 *  android.widget.RadioButton
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.widget.AppCompatImageButton
 *  androidx.core.app.ActivityCompat
 *  androidx.core.content.FileProvider
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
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
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import com.splunk.mint.Mint;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import mate.bluetoothprint.BrowserPrintDesc;
import mate.bluetoothprint.helpers.MyHelper;

public class BrowserPrintDesc
extends AppCompatActivity {
    private static SharedPreferences pref;
    boolean browserPrintEnabled = true;
    CheckBox cbEnbale;
    RadioButton rdOpen;
    RadioButton rdPrint;
    RadioButton rdPrintClose;
    TextView txtStatus;

    static /* synthetic */ void access$000(BrowserPrintDesc browserPrintDesc) {
        browserPrintDesc.saveDetails();
    }

    static /* synthetic */ void access$100(BrowserPrintDesc browserPrintDesc) {
        browserPrintDesc.shareWebsitePrintingFile();
    }

    private static void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        int n;
        byte[] arrby = new byte[1024];
        while ((n = inputStream.read(arrby)) != -1) {
            outputStream.write(arrby, 0, n);
        }
    }

    private void requestRuntimePermission(Activity activity, String string2, int n) {
        this.requestPermissions(new String[]{string2}, n);
    }

    private void saveDetails() {
        SharedPreferences.Editor editor = pref.edit();
        this.browserPrintEnabled = this.cbEnbale.isChecked();
        editor.putBoolean("browserprint", this.browserPrintEnabled);
        int n = this.rdPrint.isChecked() ? 1 : (this.rdPrintClose.isChecked() ? 2 : 0);
        editor.putInt("browserprinttype", n);
        editor.apply();
    }

    private void shareWebsitePrintingFile() {
        StrictMode.setVmPolicy((StrictMode.VmPolicy)new StrictMode.VmPolicy.Builder().build());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MyHelper.getRandomString(8));
        stringBuilder.append(".txt");
        String string2 = stringBuilder.toString();
        File file = new File(this.getExternalFilesDir("Temp"), string2);
        if (this.shareIntentPrintFile(file)) {
            Uri uri = Build.VERSION.SDK_INT >= 24 ? FileProvider.getUriForFile((Context)this, (String)"mate.bluetoothprint.fileprovider", (File)file) : Uri.fromFile((File)file);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.STREAM", (Parcelable)uri);
            this.startActivity(Intent.createChooser((Intent)intent, (CharSequence)"Share File"));
        }
    }

    public boolean hasRuntimePermission(Context context, String string2) {
        return Build.VERSION.SDK_INT < 23 || context == null || string2 == null || ActivityCompat.checkSelfPermission((Context)context, (String)string2) == 0;
    }

    public void onBackPressed() {
        this.saveDetails();
        this.finish();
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
        this.setContentView(2131558430);
        TextView textView = (TextView)this.findViewById(2131362886);
        TextView textView2 = (TextView)this.findViewById(2131362816);
        this.txtStatus = (TextView)this.findViewById(2131362881);
        textView.setText((CharSequence)"Browser / Website  Print");
        this.findViewById(2131362262).setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ BrowserPrintDesc this$0;
            {
                this.this$0 = browserPrintDesc;
            }

            public void onClick(View view) {
                BrowserPrintDesc.access$000(this.this$0);
                this.this$0.finish();
            }
        });
        this.browserPrintEnabled = pref.getBoolean("browserprint", true);
        this.cbEnbale = (CheckBox)this.findViewById(2131362023);
        int n = pref.getInt("browserprinttype", 2);
        this.rdOpen = (RadioButton)this.findViewById(2131362619);
        this.rdPrint = (RadioButton)this.findViewById(2131362625);
        this.rdPrintClose = (RadioButton)this.findViewById(2131362626);
        this.rdOpen.setText((CharSequence)this.getString(2131820966));
        RadioButton radioButton = this.rdPrint;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131820966));
        stringBuilder.append("+");
        stringBuilder.append(this.getString(2131820990));
        radioButton.setText((CharSequence)stringBuilder.toString());
        RadioButton radioButton2 = this.rdPrintClose;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.getString(2131820990));
        stringBuilder2.append("+");
        stringBuilder2.append(this.getString(2131820651));
        radioButton2.setText((CharSequence)stringBuilder2.toString());
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("<font color='#267F00'><big><b>");
        stringBuilder3.append(this.getString(2131820717));
        stringBuilder3.append("</b></big></font>");
        String string2 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("<font color='#FF0000'><big><b>");
        stringBuilder4.append(this.getString(2131820701));
        stringBuilder4.append("</b></big></font>");
        String string3 = stringBuilder4.toString();
        this.cbEnbale.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this, string2, string3){
            final /* synthetic */ BrowserPrintDesc this$0;
            final /* synthetic */ String val$disabledDesc;
            final /* synthetic */ String val$enabledDesc;
            {
                this.this$0 = browserPrintDesc;
                this.val$enabledDesc = string2;
                this.val$disabledDesc = string3;
            }

            public void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
                if (bl) {
                    this.this$0.txtStatus.setText((CharSequence)Html.fromHtml((String)this.val$enabledDesc));
                    return;
                }
                this.this$0.txtStatus.setText((CharSequence)Html.fromHtml((String)this.val$disabledDesc));
            }
        });
        if (this.browserPrintEnabled) {
            this.cbEnbale.setChecked(true);
            this.txtStatus.setText((CharSequence)Html.fromHtml((String)string2));
        } else {
            this.txtStatus.setText((CharSequence)Html.fromHtml((String)string3));
        }
        this.cbEnbale.setText((CharSequence)this.getString(2131820715));
        if (n == 1) {
            this.rdPrint.setChecked(true);
        } else if (n == 2) {
            this.rdPrintClose.setChecked(true);
        } else {
            this.rdOpen.setChecked(true);
        }
        textView2.setText((CharSequence)Html.fromHtml((String)"<big>You can now print from your website through any android browser on your Bluetooth / USB thermal printer. It means that you just need to open your website from any android browser and clinking a button on your website will send print command to Bluetooth print app provided that you install small program into your web page</big>"));
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("Instructions:\n - Enable this function with setting below \n - Put following HTML link on your website \n <a href=\"my.bluetoothprint.scheme://<RESPONSEURL>\">Print</a> \n where <RESPONSEURL> is your response URL \n e.g. <a href=\"my.bluetoothprint.scheme://http://www.mydomain.com/response.php?id=45\">Print</a>");
        stringBuilder5.append("\n - The response page must have data to print in JSON format \n - Now when you open your webpage with any android browser and click on button click me using above method, android browser will launch Bluetooth print app installed on device which will then try to access response url i.e. http://www.mydomain.com/response.php?id=45 and it will print data as shown in JSON");
        String string4 = stringBuilder5.toString();
        ((TextView)this.findViewById(2131362833)).setText((CharSequence)string4);
        ((TextView)this.findViewById(2131362873)).setText((CharSequence)"Share file having complete instructions");
        Button button = (Button)this.findViewById(2131361977);
        button.setText((CharSequence)"Share");
        button.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ BrowserPrintDesc this$0;
            {
                this.this$0 = browserPrintDesc;
            }

            public void onClick(View view) {
                BrowserPrintDesc.access$100(this.this$0);
            }
        });
        ((AppCompatImageButton)this.findViewById(2131362315)).setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ BrowserPrintDesc this$0;
            {
                this.this$0 = browserPrintDesc;
            }

            public void onClick(View view) {
                BrowserPrintDesc.access$100(this.this$0);
            }
        });
        Mint.initAndStartSession(this.getApplication(), "476e2174");
    }

    /*
     * Exception decompiling
     */
    public boolean shareIntentPrintFile(File var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23.3 : FAKE_TRY : trying to set 0 previously set to 1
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
}

