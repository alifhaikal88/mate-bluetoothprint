/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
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
import mate.bluetoothprint.IntentPrintDesc;
import mate.bluetoothprint.helpers.MyHelper;

public class IntentPrintDesc
extends AppCompatActivity {
    private static SharedPreferences pref;
    int reqShareFile = 0;

    static /* synthetic */ void access$000(IntentPrintDesc intentPrintDesc) {
        intentPrintDesc.shareIntentPrintingFile();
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

    private void shareIntentPrintingFile() {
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
        this.setContentView(2131558435);
        TextView textView = (TextView)this.findViewById(2131362886);
        TextView textView2 = (TextView)this.findViewById(2131362816);
        TextView textView3 = (TextView)this.findViewById(2131362833);
        textView.setText((CharSequence)"Intent Print");
        this.findViewById(2131362262).setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ IntentPrintDesc this$0;
            {
                this.this$0 = intentPrintDesc;
            }

            public void onClick(View view) {
                this.this$0.finish();
            }
        });
        textView2.setText((CharSequence)Html.fromHtml((String)"<big><b>You can print with Bluetooth Print app from your own Android app to your Bluetooth or USB thermal printer just by passing data through Intent</b></big>"));
        textView3.setText((CharSequence)"First of all, create your data\n\nString str = \"\";\n1. Print text data\nAdd <BAF>Content; where\nB: bold status and value must be 0 if no and 1 if yes\nA: align status and value must be 0 if left, 1 if center, 2 if right\nF: format type and valune must be 0 if normal, 1 if double Height, 2 if double Height + Width, 3 if double Width\nContent: Content is text that you want to print with given format\ne.g. str = str + \"<110>This is my testing data\";\n\n2. Print image\nAdd <IMAGE>A#Base64; where\nA: align status and value must be 0 if left, 1 if center, 2 if right\nBase64: Base 64 string of image\ne.g. str = str + \"<IMAGE>1#\"+getBase64(Environment.getExternalStorageDirectory().toString()+\"/BluetoothPrint/test.jpg\");\n\n3. Print Barcode\nAdd <BARCODE>A#W#H#Value; where\nA: align status and value must be 0 if left, 1 if center, 2 if right\nW: Valid barcode width\nH: Valid barcode height\nValue: Valid barcode value\ne.g. str = str + \"<BARCODE>0#100#50#2132137538472\";\n\n4. Print QR Code\nAdd <QR>A#S#Value; where\nA: align status and value must be 0 if left, 1 if center, 2 if right\nS: QR Code Size\nValue: Valid QR Code value\n\n5. Print HTML\nAdd <HTML>Code where\nCode: This is an HTML code to be printed; Put escape character before \"\ne.g. str = str + \"<HTML>\" + getHTMLEquivalent(\"<div><div style=\\\"float:left;\\\"><b>This is left</b></div><div style=\\\"float:right;font-size:15px;\\\">This is right</div></div>\");\n\nAdd below function for HTML\nprivate String getHTMLEquivalent(String s) {\n    return s.replaceAll(\"<\",\"&lt;\").replaceAll(\">\",\"&gt;\");\n}\n\nTo say in simple words, You can create an example string like below\nString imgpath = Environment.getExternalStorageDirectory().toString()+\"/BluetoothPrint/test.jpg\";\n\nString str = \"<113>Mate Technologies<100>Website: www.matetech.in\\nEmail: matetusshar@gmail.com<IMAGE>1#\"+imgpath;\nstr = str + \"<BARCODE>0#100#50#2132137538472<QR>1#40#testing text<HTML>\" + getHTMLEquivalent(\"<div><div style=\\\"float:left;\\\"><b>This is left</b></div><div style=\\\"float:right;font-size:15px;\\\">This is right</div></div>\")\";\n\nJust pass this to Bluetooth Print app using Intent below\n");
        ((TextView)this.findViewById(2131362865)).setText((CharSequence)"//check if app is already installed to avoid crash\n\nString str = getIntentString();\nboolean appInstalled = true;\nif(appInstalled){\n\nIntent sendIntent = new Intent();\n        sendIntent.setAction(Intent.ACTION_SEND);\n        sendIntent.setPackage(\"mate.bluetoothprint\");\n        sendIntent.putExtra(Intent.EXTRA_TEXT, str);\n        sendIntent.setType(\"text/plain\");\n\n        startActivity(sendIntent);\n}");
        ((TextView)this.findViewById(2131362873)).setText((CharSequence)"Share file having complete instructions");
        Button button = (Button)this.findViewById(2131361977);
        button.setText((CharSequence)"Share");
        button.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ IntentPrintDesc this$0;
            {
                this.this$0 = intentPrintDesc;
            }

            public void onClick(View view) {
                IntentPrintDesc.access$000(this.this$0);
            }
        });
        ((AppCompatImageButton)this.findViewById(2131362315)).setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ IntentPrintDesc this$0;
            {
                this.this$0 = intentPrintDesc;
            }

            public void onClick(View view) {
                IntentPrintDesc.access$000(this.this$0);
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

