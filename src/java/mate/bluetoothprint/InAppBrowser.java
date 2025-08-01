/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Canvas
 *  android.graphics.Matrix
 *  android.graphics.Paint
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.preference.PreferenceManager
 *  android.util.DisplayMetrics
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.widget.EditText
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.ProgressBar
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.widget.AppCompatImageButton
 *  java.lang.Math
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.Locale
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageButton;
import java.util.Locale;
import mate.bluetoothprint.Bluetooth;
import mate.bluetoothprint.InAppBrowser;
import mate.bluetoothprint.helpers.Application;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AlertMagnatic;

public class InAppBrowser
extends AppCompatActivity {
    private static SharedPreferences pref;
    int REQUEST_CONNECT_DEVICE = 6;
    int REQUEST_ENABLE_BT = 4;
    boolean pageLoaded = false;
    ProgressBar progress_indeterminate;
    WebView w;

    static /* synthetic */ void access$000(InAppBrowser inAppBrowser) {
        inAppBrowser.printBtnClick();
    }

    static /* synthetic */ void access$100(InAppBrowser inAppBrowser) {
        inAppBrowser.printWebpage();
    }

    static /* synthetic */ SharedPreferences access$200() {
        return pref;
    }

    private void printBtnClick() {
        if (Bluetooth.isPrinterConnected((Context)this, (Activity)this)) {
            if (this.pageLoaded) {
                this.printWebpage();
                return;
            }
            String string2 = this.getString(2131821105);
            MyHelper.getConfirmDialogPlain((Context)this, this.getString(2131821104), string2, this.getString(2131821109), this.getString(2131820949), true, new AlertMagnatic(this){
                final /* synthetic */ InAppBrowser this$0;
                {
                    this.this$0 = inAppBrowser;
                }

                public void NegativeMethod(android.content.DialogInterface dialogInterface, int n) {
                }

                public void PositiveMethod(android.content.DialogInterface dialogInterface, int n) {
                    InAppBrowser.access$100(this.this$0);
                }
            });
            return;
        }
        Bluetooth.connectPrinter((Context)this, (Activity)this, 0);
    }

    private void printWebpage() {
        float f = Application.getOverviewActivity().getResources().getDisplayMetrics().density;
        int n = this.w.getContentHeight();
        if (n == 0) {
            n = this.w.getHeight();
        }
        int n2 = (int)(f * (float)n);
        int n3 = this.w.getWidth();
        if (n3 != 0) {
            if (n2 == 0) {
                return;
            }
            Bitmap bitmap = Bitmap.createBitmap((int)n3, (int)n2, (Bitmap.Config)Bitmap.Config.ARGB_8888);
            if (bitmap != null) {
                Canvas canvas = new Canvas(bitmap);
                canvas.drawColor(-1);
                this.w.draw(canvas);
                new Thread(new Runnable(this, bitmap){
                    final /* synthetic */ InAppBrowser this$0;
                    final /* synthetic */ Bitmap val$bitmap;
                    {
                        this.this$0 = inAppBrowser;
                        this.val$bitmap = bitmap;
                    }

                    /*
                     * Exception decompiling
                     */
                    public void run(}
            }
        }
        java.lang.IllegalStateException: Parameters not created
        
        