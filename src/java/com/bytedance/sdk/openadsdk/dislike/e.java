/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnCancelListener
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.os.IBinder
 *  android.text.Editable
 *  android.text.InputFilter
 *  android.text.InputFilter$LengthFilter
 *  android.text.Spanned
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.text.TextWatcher
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  android.view.inputmethod.InputMethodManager
 *  android.widget.EditText
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.dislike.a
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.dislike;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.customview.PAGEditText;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.ArrayList;
import java.util.List;

public class e
extends Dialog {
    private PAGLinearLayout a;
    private a b;
    private PAGEditText c;
    private PAGTextView d;
    private PAGTextView e;
    private PAGImageView f;
    private String g;
    private String h;

    public e(Context context) {
        super(context, s.f(context, "tt_quick_option_dialog"));
        this.setCanceledOnTouchOutside(false);
    }

    private PAGLinearLayout a(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setBackground(s.c(context, "tt_dislike_dialog_bg"));
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b(context, 48.0f)));
        pAGRelativeLayout.setBackground(s.c(context, "tt_dislike_dialog_bg"));
        this.f = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(16);
        layoutParams.topMargin = ad.b(context, 12.0f);
        layoutParams.leftMargin = ad.b(context, 12.0f);
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.f.setClickable(true);
        this.f.setFocusable(true);
        this.f.setImageResource(s.d(context, "tt_titlebar_close_seletor"));
        PAGTextView pAGTextView = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(16);
        layoutParams2.topMargin = ad.b(context, 12.0f);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        pAGTextView.setGravity(17);
        pAGTextView.setSingleLine(true);
        pAGTextView.setText((CharSequence)s.a(context, "tt_display_error"));
        pAGTextView.setTextColor(Color.parseColor((String)"#161823"));
        pAGTextView.setTextSize(15.0f);
        pAGTextView.setTypeface(Typeface.defaultFromStyle((int)0));
        this.e = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(16);
        layoutParams3.topMargin = ad.b(context, 12.0f);
        layoutParams3.leftMargin = ad.b(context, 5.0f);
        layoutParams3.rightMargin = ad.b(context, 12.0f);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.e.setPadding(0, 0, ad.b(context, 12.0f), 0);
        this.e.setTextSize(14.0f);
        this.e.setTextColor(-7829368);
        this.e.setClickable(false);
        this.e.setVisibility(0);
        this.e.setGravity(5);
        this.e.setSingleLine(true);
        this.e.setText((CharSequence)s.a(context, "tt_suggestion_commit"));
        View view = new View(context);
        view.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b(context, 0.5f)));
        view.setBackgroundColor(Color.parseColor((String)"#0F161823"));
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        pAGLinearLayout2.setOrientation(0);
        this.c = new PAGEditText(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 15.0f;
        layoutParams4.leftMargin = ad.b(context, 12.0f);
        layoutParams4.topMargin = ad.b(context, 11.5f);
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.c.setLines(7);
        this.c.setHint((CharSequence)s.a(context, "tt_suggestion_description"));
        this.c.setGravity(3);
        this.c.setTextSize(15.0f);
        this.c.setTextColor(Color.parseColor((String)"#161823"));
        this.c.setHintTextColor(Color.parseColor((String)"#57161823"));
        this.c.setBackground(null);
        this.c.setImeOptions(268435456);
        this.d = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.rightMargin = ad.b(context, 12.0f);
        layoutParams5.bottomMargin = ad.b(context, 6.0f);
        layoutParams5.gravity = 80;
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.d.setText((CharSequence)"0");
        this.d.setGravity(5);
        this.d.setTextColor(Color.parseColor((String)"#BF161823"));
        this.d.setHintTextColor(Color.parseColor((String)"#57161823"));
        this.d.setTextSize(12.0f);
        pAGLinearLayout.addView((View)pAGRelativeLayout);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView((View)pAGLinearLayout2);
        pAGRelativeLayout.addView((View)this.f);
        pAGRelativeLayout.addView((View)pAGTextView);
        pAGRelativeLayout.addView((View)this.e);
        pAGLinearLayout2.addView((View)this.c);
        pAGLinearLayout2.addView((View)this.d);
        return pAGLinearLayout;
    }

    private void a(View view) {
        e.a(this.c);
        this.e.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                String string = e.this.c.getText().toString();
                if (string.length() > 0 && !string.isEmpty()) {
                    FilterWord filterWord = new FilterWord("0:00", string);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((Object)filterWord);
                    com.bytedance.sdk.openadsdk.dislike.a.a().a(e.this.g, (List)arrayList, e.this.h, string);
                    if (e.this.b != null) {
                        e.this.b.a(4, filterWord);
                    }
                    e.this.dismiss();
                }
            }
        });
        this.f.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (e.this.b != null) {
                    e.this.b.c();
                }
                e.this.dismiss();
            }
        });
        this.c.addTextChangedListener(new TextWatcher(){

            public void afterTextChanged(Editable editable) {
            }

            public void beforeTextChanged(CharSequence charSequence, int n2, int n3, int n4) {
            }

            public void onTextChanged(CharSequence charSequence, int n2, int n3, int n4) {
                int n5 = Math.round((float)charSequence.length());
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n5);
                stringBuilder.append("");
                String string = stringBuilder.toString();
                e.this.d.setText((CharSequence)string);
                if (n5 > 0) {
                    e.this.e.setTextColor(-16777216);
                    e.this.e.setClickable(true);
                    return;
                }
                e.this.e.setTextColor(-7829368);
                e.this.e.setClickable(false);
            }
        });
    }

    public static void a(EditText editText) {
        InputFilter inputFilter = new InputFilter(){

            public CharSequence filter(CharSequence charSequence, int n2, int n3, Spanned spanned, int n4, int n5) {
                while (n2 < n3) {
                    int n6 = Character.getType((char)charSequence.charAt(n2));
                    if (n6 != 19 && n6 != 28) {
                        ++n2;
                        continue;
                    }
                    return "";
                }
                return null;
            }
        };
        InputFilter[] arrinputFilter = new InputFilter[]{inputFilter, new InputFilter.LengthFilter(500)};
        editText.setFilters(arrinputFilter);
    }

    private void c() {
        this.setCanceledOnTouchOutside(true);
        this.setCancelable(true);
        Window window = this.getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            layoutParams.width = -1;
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
            window.setGravity(80);
        }
    }

    private void d() {
        this.setOnCancelListener(new DialogInterface.OnCancelListener(){

            public void onCancel(DialogInterface dialogInterface) {
                if (e.this.b != null) {
                    e.this.b.d();
                }
            }
        });
    }

    public void a() {
        PAGEditText pAGEditText = this.c;
        if (pAGEditText == null) {
            return;
        }
        pAGEditText.requestFocus();
        Window window = this.getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    public void a(a a2) {
        this.b = a2;
    }

    public void a(String string, String string2) {
        this.g = string;
        this.h = string2;
    }

    public void b() {
        PAGEditText pAGEditText = this.c;
        if (pAGEditText == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager)pAGEditText.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.a.getWindowToken(), 0);
        }
    }

    public void dismiss() {
        this.b();
        super.dismiss();
        a a2 = this.b;
        if (a2 != null) {
            a2.b();
        }
    }

    protected void onCreate(Bundle bundle) {
        PAGLinearLayout pAGLinearLayout;
        super.onCreate(bundle);
        this.a = pAGLinearLayout = this.a(o.a());
        this.setContentView((View)pAGLinearLayout);
        this.a((View)this.a);
        this.c();
        this.a();
        this.d();
    }

    public void show() {
        super.show();
        a a2 = this.b;
        if (a2 != null) {
            a2.a();
        }
    }

    public static interface a {
        public void a();

        public void a(int var1, FilterWord var2);

        public void b();

        public void c();

        public void d();
    }

}

