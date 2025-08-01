/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnCancelListener
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.DisplayMetrics
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  android.widget.Button
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.mbridge.msdk.widget.dialog.a
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.widget.dialog.a;

public class MBFeedBackDialog
extends Dialog {
    private a a;
    private TextView b;
    private LinearLayout c;
    private Button d;
    private Button e;
    private Button f;
    private int g;
    private int h;

    public MBFeedBackDialog(Context context, a a2) {
        Button button;
        Button button2;
        super(context);
        this.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        this.requestWindowFeature(1);
        View view = LayoutInflater.from((Context)context).inflate(t.a(context, "mbridge_cm_feedbackview", "layout"), null);
        this.setDialogWidthAndHeight(0.5f, 0.8f);
        this.a = a2;
        if (view != null) {
            this.setContentView(view);
            try {
                this.b = (TextView)view.findViewById(t.a(context, "mbridge_video_common_alertview_titleview", "id"));
            }
            catch (Exception exception) {
                aa.a("MBAlertDialog", exception.getMessage());
            }
            try {
                this.c = (LinearLayout)view.findViewById(t.a(context, "mbridge_video_common_alertview_contentview", "id"));
                this.d = (Button)view.findViewById(t.a(context, "mbridge_video_common_alertview_confirm_button", "id"));
                this.e = (Button)view.findViewById(t.a(context, "mbridge_video_common_alertview_cancel_button", "id"));
                this.f = (Button)view.findViewById(t.a(context, "mbridge_video_common_alertview_private_action_button", "id"));
            }
            catch (Exception exception) {
                aa.a("MBAlertDialog", exception.getMessage());
            }
        }
        this.setCanceledOnTouchOutside(false);
        this.setCancelable(false);
        Button button3 = this.e;
        if (button3 != null) {
            button3.setOnClickListener(new View.OnClickListener(){

                public final void onClick(View view) {
                    if (MBFeedBackDialog.this.a != null) {
                        MBFeedBackDialog.this.a.b();
                    }
                    MBFeedBackDialog.this.dismiss();
                }
            });
        }
        if ((button2 = this.d) != null) {
            button2.setOnClickListener(new View.OnClickListener(){

                public final void onClick(View view) {
                    if (MBFeedBackDialog.this.a != null) {
                        MBFeedBackDialog.this.a.c();
                    }
                    MBFeedBackDialog.this.dismiss();
                }
            });
        }
        if ((button = this.f) != null) {
            button.setOnClickListener(new View.OnClickListener(){

                public final void onClick(View view) {
                    MBFeedBackDialog.this.dismiss();
                    if (MBFeedBackDialog.this.a != null) {
                        MBFeedBackDialog.this.a.a();
                    }
                }
            });
        }
        this.setOnCancelListener(new DialogInterface.OnCancelListener(){

            public final void onCancel(DialogInterface dialogInterface) {
                if (MBFeedBackDialog.this.a != null) {
                    MBFeedBackDialog.this.a.c();
                }
            }
        });
    }

    public static boolean isScreenOrientationPortrait(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public void clear() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public a getListener() {
        return this.a;
    }

    public void hideNavigationBar(Window window) {
        if (window != null) {
            window.setFlags(1024, 1024);
            if (Build.VERSION.SDK_INT >= 19) {
                window.addFlags(67108864);
                window.getDecorView().setSystemUiVisibility(4098);
            } else {
                window.getDecorView().setSystemUiVisibility(2);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams layoutParams = window.getAttributes();
                layoutParams.layoutInDisplayCutoutMode = 1;
                window.setAttributes(layoutParams);
            }
            window.setBackgroundDrawable((Drawable)new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
    }

    public void setCancelButtonClickable(boolean bl) {
        Button button = this.e;
        if (button != null) {
            button.setClickable(bl);
            if (bl) {
                this.e.setBackgroundResource(this.getContext().getResources().getIdentifier("mbridge_cm_feedback_choice_btn_bg_pressed", "drawable", b.d().b()));
                this.e.setAlpha(1.0f);
                return;
            }
            this.e.setBackgroundResource(this.getContext().getResources().getIdentifier("mbridge_cm_feedback_choice_btn_bg_pressed", "drawable", b.d().b()));
            this.e.setAlpha(0.4f);
        }
    }

    public void setCancelText(String string2) {
        Button button = this.e;
        if (button != null) {
            button.setText((CharSequence)string2);
        }
    }

    public void setConfirmText(String string2) {
    }

    public void setContent(ViewGroup viewGroup) {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            ViewGroup viewGroup2 = (ViewGroup)viewGroup.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView((View)viewGroup);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = af.b(b.d().g(), 16.0f);
            layoutParams.rightMargin = af.b(b.d().g(), 16.0f);
            layoutParams.topMargin = af.b(b.d().g(), 3.0f);
            layoutParams.bottomMargin = af.b(b.d().g(), 3.0f);
            this.c.addView((View)viewGroup, (ViewGroup.LayoutParams)layoutParams);
        }
    }

    public void setDialogWidthAndHeight(float f2, float f3) {
        DisplayMetrics displayMetrics = this.getContext().getResources().getDisplayMetrics();
        if (MBFeedBackDialog.isScreenOrientationPortrait(this.getContext())) {
            this.h = displayMetrics.widthPixels;
            this.g = displayMetrics.heightPixels;
            WindowManager.LayoutParams layoutParams = this.getWindow().getAttributes();
            int n2 = (int)(f3 * (float)this.g);
            layoutParams.width = -1;
            layoutParams.height = n2;
            layoutParams.gravity = 80;
            this.getWindow().setAttributes(layoutParams);
            return;
        }
        this.h = displayMetrics.heightPixels;
        this.g = displayMetrics.widthPixels;
        WindowManager.LayoutParams layoutParams = this.getWindow().getAttributes();
        layoutParams.width = (int)(f2 * (float)this.g);
        layoutParams.height = -1;
        layoutParams.gravity = 17;
        this.getWindow().setAttributes(layoutParams);
    }

    public void setListener(a a2) {
        this.a = a2;
    }

    public void setPrivacyText(String string2) {
        Button button = this.f;
        if (button != null) {
            button.setText((CharSequence)string2);
        }
    }

    public void setTitle(String string2) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText((CharSequence)string2);
        }
    }

    public void show() {
        super.show();
        try {
            this.getWindow().setFlags(8, 8);
            super.show();
            this.hideNavigationBar(this.getWindow());
            this.getWindow().clearFlags(8);
            return;
        }
        catch (Exception exception) {
            aa.d("MBAlertDialog", exception.getMessage());
            super.show();
            return;
        }
    }

}

