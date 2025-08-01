/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.preference.PreferenceManager
 *  android.text.Editable
 *  android.text.Html
 *  android.text.InputFilter
 *  android.text.InputFilter$LengthFilter
 *  android.util.DisplayMetrics
 *  android.view.KeyEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.Window
 *  android.widget.Button
 *  android.widget.EditText
 *  android.widget.LinearLayout
 *  android.widget.RadioButton
 *  android.widget.TextView
 *  android.widget.Toast
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.core.app.ActivityCompat
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 *  mate.bluetoothprint.BrowserPrintDesc
 *  mate.bluetoothprint.CloudSync
 *  mate.bluetoothprint.GeneralSettings
 *  mate.bluetoothprint.IntentPrintDesc
 *  mate.bluetoothprint.PRO
 *  mate.bluetoothprint.Settings$
 *  mate.bluetoothprint.Settings$$ExternalSyntheticLambda0
 *  mate.bluetoothprint.Settings$$ExternalSyntheticLambda1
 *  mate.bluetoothprint.Settings$$ExternalSyntheticLambda2
 *  mate.bluetoothprint.Settings$$ExternalSyntheticLambda3
 *  mate.bluetoothprint.Settings$$ExternalSyntheticLambda4
 *  mate.bluetoothprint.Settings$$ExternalSyntheticLambda5
 *  mate.bluetoothprint.ShortCodes
 *  mate.bluetoothprint.SpecialChars
 *  mate.bluetoothprint.helpers.MyHelper
 *  mate.bluetoothprint.interfaces.AlertMagnatic
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import mate.bluetoothprint.BrowserPrintDesc;
import mate.bluetoothprint.CloudSync;
import mate.bluetoothprint.GeneralSettings;
import mate.bluetoothprint.IntentPrintDesc;
import mate.bluetoothprint.PRO;
import mate.bluetoothprint.Settings$;
import mate.bluetoothprint.Settings$$ExternalSyntheticLambda6;
import mate.bluetoothprint.ShortCodes;
import mate.bluetoothprint.SpecialChars;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AlertMagnatic;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class Settings
extends AppCompatActivity {
    private static SharedPreferences pref;
    int connectionType = 0;
    SharedPreferences.Editor editor;
    RadioButton rdBtnBluetoth;
    RadioButton rdBtnUSB;

    private void onFinishCall() {
        pref.edit().putInt("connectiontype", (int)this.rdBtnUSB.isChecked()).apply();
        this.setResult(-1, new Intent());
        this.finish();
    }

    private void requestRuntimePermission(Activity activity, String string2, int n2) {
        this.requestPermissions(new String[]{string2}, n2);
    }

    public static void safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings settings, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/Settings;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        settings.startActivity(intent);
    }

    public boolean hasRuntimePermission(Context context, String string2) {
        return Build.VERSION.SDK_INT < 23 || context == null || string2 == null || ActivityCompat.checkSelfPermission((Context)context, (String)string2) == 0;
    }

    public /* synthetic */ void lambda$onCreate$0$mate-bluetoothprint-Settings(View view) {
        this.onFinishCall();
    }

    public /* synthetic */ void lambda$onCreate$1$mate-bluetoothprint-Settings(View view) {
        Settings.safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(this, new Intent((Context)this, CloudSync.class));
    }

    public /* synthetic */ void lambda$onCreate$2$mate-bluetoothprint-Settings(View view) {
        Settings.safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(this, new Intent((Context)this, GeneralSettings.class));
    }

    public /* synthetic */ void lambda$onCreate$3$mate-bluetoothprint-Settings(View view) {
        this.noOfPrints();
    }

    public /* synthetic */ void lambda$onCreate$4$mate-bluetoothprint-Settings(View view) {
        Settings.safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(this, new Intent((Context)this, SpecialChars.class));
    }

    public /* synthetic */ void lambda$onCreate$5$mate-bluetoothprint-Settings(View view) {
        Settings.safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(this, new Intent((Context)this, ShortCodes.class));
    }

    public /* synthetic */ void lambda$onCreate$6$mate-bluetoothprint-Settings(final TextView textView, View view) {
        final boolean bl = pref.getBoolean("sndntfc", true);
        String string2 = bl ? this.getString(2131820812) : this.getString(2131820847);
        String string3 = string2;
        MyHelper.getConfirmDialog((Context)this, (String)this.getString(2131821206), (String)string3, (String)this.getString(2131821435), (String)this.getString(2131821076), (boolean)true, (AlertMagnatic)new AlertMagnatic(){

            public void NegativeMethod(DialogInterface dialogInterface, int n2) {
            }

            public void PositiveMethod(DialogInterface dialogInterface, int n2) {
                pref.edit().putBoolean("sndntfc", true ^ bl).apply();
                if (!bl) {
                    textView.setText((CharSequence)Settings.this.getString(2131821435));
                    return;
                }
                textView.setText((CharSequence)Settings.this.getString(2131821076));
            }
        });
    }

    protected void noOfPrints() {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558674);
        dialog.show();
        TextView textView = (TextView)dialog.findViewById(2131363151);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        final EditText editText = (EditText)dialog.findViewById(2131362225);
        textView.setText((CharSequence)this.getString(2131821213));
        textView2.setText((CharSequence)Html.fromHtml((String)this.getString(2131821090)));
        editText.setInputType(2);
        InputFilter[] arrinputFilter = new InputFilter[]{new InputFilter.LengthFilter(1)};
        editText.setFilters(arrinputFilter);
        int n2 = pref.getInt("noofprints", 1);
        if (n2 != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("");
            editText.setText((CharSequence)stringBuilder.toString());
        }
        ((Button)dialog.findViewById(2131361984)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        ((Button)dialog.findViewById(2131362018)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                String string2 = editText.getText().toString();
                if (string2 != null && string2.trim().length() != 0) {
                    int n2 = MyHelper.getValueInteger((String)string2);
                    if (n2 != 0 && n2 <= 10) {
                        dialog.dismiss();
                        Settings.this.editor.putInt("noofprints", n2);
                        Settings.this.editor.apply();
                        return;
                    }
                    Toast.makeText((Context)Settings.this.getApplicationContext(), (CharSequence)Settings.this.getString(2131820915), (int)0).show();
                    return;
                }
                Toast.makeText((Context)Settings.this.getApplicationContext(), (CharSequence)Settings.this.getString(2131820915), (int)0).show();
            }
        });
    }

    public void onBackPressed() {
        this.onFinishCall();
    }

    protected void onCreate(Bundle bundle) {
        SharedPreferences sharedPreferences;
        super.onCreate(bundle);
        this.requestWindowFeature(1);
        if (Build.VERSION.SDK_INT != 26) {
            this.setRequestedOrientation(1);
        }
        pref = sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)this);
        Locale locale = new Locale(sharedPreferences.getString("languagecode", "en"));
        Locale.setDefault((Locale)locale);
        Configuration configuration = new Configuration();
        configuration.locale = locale;
        this.getBaseContext().getResources().updateConfiguration(configuration, this.getBaseContext().getResources().getDisplayMetrics());
        this.setContentView(2131558449);
        this.editor = pref.edit();
        this.findViewById(2131362336).setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda0(this));
        TextView textView = (TextView)this.findViewById(2131363229);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131821233));
        stringBuilder.append(" / ");
        stringBuilder.append(this.getString(2131821064));
        textView.setText((CharSequence)stringBuilder.toString());
        LinearLayout linearLayout = (LinearLayout)this.findViewById(2131362484);
        LinearLayout linearLayout2 = (LinearLayout)this.findViewById(2131362487);
        LinearLayout linearLayout3 = (LinearLayout)this.findViewById(2131362491);
        LinearLayout linearLayout4 = (LinearLayout)this.findViewById(2131362490);
        LinearLayout linearLayout5 = (LinearLayout)this.findViewById(2131362488);
        TextView textView2 = (TextView)this.findViewById(2131363178);
        LinearLayout linearLayout6 = (LinearLayout)this.findViewById(2131362482);
        LinearLayout linearLayout7 = (LinearLayout)this.findViewById(2131362151);
        linearLayout6.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda1(this));
        if (MyHelper.isDFMInstalled((Context)this, (String)"dfm_photoeditor")) {
            linearLayout7.setVisibility(0);
        } else {
            linearLayout7.setVisibility(8);
        }
        linearLayout.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda2(this));
        linearLayout2.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda3(this));
        linearLayout3.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda4(this));
        linearLayout4.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda5(this));
        linearLayout5.setOnClickListener((View.OnClickListener)new Settings$$ExternalSyntheticLambda6(this, textView2));
        if (pref.getBoolean("sndntfc", true)) {
            textView2.setText((CharSequence)this.getString(2131821435));
        } else {
            textView2.setText((CharSequence)this.getString(2131821076));
        }
        LinearLayout linearLayout8 = (LinearLayout)this.findViewById(2131362485);
        LinearLayout linearLayout9 = (LinearLayout)this.findViewById(2131362481);
        TextView textView3 = (TextView)this.findViewById(2131363164);
        TextView textView4 = (TextView)this.findViewById(2131363227);
        textView3.setText((CharSequence)"Intent Print");
        textView4.setText((CharSequence)"Browser / Website Print");
        linearLayout8.setOnClickListener(new View.OnClickListener(){

            public static void safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings settings, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/Settings;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                settings.startActivity(intent);
            }

            public void onClick(View view) {
                2.safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings.this, new Intent((Context)Settings.this, IntentPrintDesc.class));
            }
        });
        linearLayout9.setOnClickListener(new View.OnClickListener(){

            public static void safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings settings, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/Settings;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                settings.startActivity(intent);
            }

            public void onClick(View view) {
                3.safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings.this, new Intent((Context)Settings.this, BrowserPrintDesc.class));
            }
        });
        ((LinearLayout)this.findViewById(2131362489)).setOnClickListener(new View.OnClickListener(){

            public static void safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings settings, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/Settings;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                settings.startActivity(intent);
            }

            public void onClick(View view) {
                Intent intent = new Intent((Context)Settings.this, PRO.class);
                intent.putExtra("sub_source", "Settings");
                4.safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings.this, intent);
            }
        });
        ((LinearLayout)this.findViewById(2131362483)).setOnClickListener(new View.OnClickListener(){

            public static void safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings settings, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/Settings;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                settings.startActivity(intent);
            }

            public void onClick(View view) {
                if (MyHelper.isDFMInstalled((Context)Settings.this, (String)"dfm_photoeditor")) {
                    try {
                        Intent intent = new Intent((Context)Settings.this, Class.forName((String)"bprint.dfm_photoeditor.SelectFont"));
                        intent.putExtra("type", "select");
                        intent.putExtra("set", "");
                        intent.putExtra("text", "This is sample text");
                        intent.putExtra("callback", false);
                        5.safedk_Settings_startActivity_f878de35f24369b45d439ec7ef535610(Settings.this, intent);
                        return;
                    }
                    catch (ClassNotFoundException classNotFoundException) {
                        classNotFoundException.printStackTrace();
                        return;
                    }
                }
                MyHelper.requestInstallDFM((Context)Settings.this, (String)"dfm_photoeditor");
            }
        });
        this.connectionType = pref.getInt("connectiontype", 0);
        this.rdBtnBluetoth = (RadioButton)this.findViewById(2131362869);
        this.rdBtnUSB = (RadioButton)this.findViewById(2131362872);
        this.rdBtnBluetoth.setText((CharSequence)"Bluetooth");
        this.rdBtnUSB.setText((CharSequence)"USB");
        if (this.connectionType == 1) {
            this.rdBtnUSB.setChecked(true);
            return;
        }
        this.rdBtnBluetoth.setChecked(true);
    }

    public boolean onKeyDown(int n2, KeyEvent keyEvent) {
        if (n2 == 4) {
            this.onFinishCall();
        }
        return super.onKeyDown(n2, keyEvent);
    }

    protected void shortCodes() {
    }

}

