/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.content.res.Resources
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.os.Bundle
 *  android.preference.PreferenceManager
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.Button
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.viewpager.widget.PagerAdapter
 *  androidx.viewpager.widget.ViewPager
 *  androidx.viewpager.widget.ViewPager$OnPageChangeListener
 *  com.google.firebase.analytics.FirebaseAnalytics
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import mate.bluetoothprint.Onboarding;
import mate.bluetoothprint.Overview;
import mate.bluetoothprint.helpers.MyHelper;
import org.json.JSONException;
import org.json.JSONObject;

public class Onboarding
extends AppCompatActivity {
    private static int MAX_STEP = 4;
    private ArrayList<String> about_description_array = new ArrayList();
    private ArrayList<Integer> about_images_array = new ArrayList();
    private ArrayList<String> about_title_array = new ArrayList();
    private Button btnNext;
    private FirebaseAnalytics mFirebaseAnalytics;
    private MyViewPagerAdapter myViewPagerAdapter;
    String onboarding = "no";
    private ViewPager viewPager;
    ViewPager.OnPageChangeListener viewPagerPageChangeListener = new ViewPager.OnPageChangeListener(this){
        final /* synthetic */ Onboarding this$0;
        {
            this.this$0 = onboarding;
        }

        public void onPageScrollStateChanged(int n) {
        }

        public void onPageScrolled(int n, float f, int n2) {
        }

        public void onPageSelected(int n) {
            Onboarding.access$400(this.this$0, n);
            if (n == -1 + Onboarding.access$500(this.this$0).size()) {
                Onboarding.access$600(this.this$0).setText((CharSequence)this.this$0.getString(2131820839));
                Onboarding.access$600(this.this$0).setBackgroundColor(this.this$0.getResources().getColor(2131099944));
                Onboarding.access$600(this.this$0).setTextColor(-1);
                return;
            }
            Onboarding.access$600(this.this$0).setText((CharSequence)this.this$0.getString(2131820948));
            Onboarding.access$600(this.this$0).setBackgroundColor(this.this$0.getResources().getColor(2131099799));
            Onboarding.access$600(this.this$0).setTextColor(this.this$0.getResources().getColor(2131099797));
        }
    };

    static /* synthetic */ void access$000(Onboarding onboarding) {
        onboarding.saveOnboardingCompleteState();
    }

    static /* synthetic */ FirebaseAnalytics access$100(Onboarding onboarding) {
        return onboarding.mFirebaseAnalytics;
    }

    static /* synthetic */ ViewPager access$200(Onboarding onboarding) {
        return onboarding.viewPager;
    }

    static /* synthetic */ int access$300() {
        return MAX_STEP;
    }

    static /* synthetic */ void access$400(Onboarding onboarding, int n) {
        onboarding.bottomProgressDots(n);
    }

    static /* synthetic */ Button access$600(Onboarding onboarding) {
        return onboarding.btnNext;
    }

    private void addImageArray(String string2) {
        if (string2.equals((Object)"receipt")) {
            this.about_images_array.add((Object)2131231061);
            return;
        }
        if (string2.equals((Object)"chars")) {
            this.about_images_array.add((Object)2131231076);
            return;
        }
        if (string2.equals((Object)"shcode")) {
            this.about_images_array.add((Object)2131231020);
            return;
        }
        if (string2.equals((Object)"print")) {
            this.about_images_array.add((Object)2131231057);
        }
    }

    private void bottomProgressDots(int n) {
        LinearLayout linearLayout = (LinearLayout)this.findViewById(2131362337);
        ImageView[] arrimageView = new ImageView[MAX_STEP];
        linearLayout.removeAllViews();
        for (int i = 0; i < arrimageView.length; ++i) {
            arrimageView[i] = new ImageView((Context)this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(new ViewGroup.LayoutParams(15, 15));
            layoutParams.setMargins(10, 10, 10, 10);
            arrimageView[i].setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            arrimageView[i].setImageResource(2131231142);
            arrimageView[i].setColorFilter(this.getResources().getColor(2131099800), PorterDuff.Mode.SRC_IN);
            linearLayout.addView((View)arrimageView[i]);
        }
        if (arrimageView.length > 0) {
            arrimageView[n].setImageResource(2131231142);
            arrimageView[n].setColorFilter(this.getResources().getColor(2131099944), PorterDuff.Mode.SRC_IN);
        }
    }

    private static String getJSValue(JSONObject jSONObject, String string2) {
        if (jSONObject.has(string2)) {
            try {
                String string3 = jSONObject.getString(string2);
                return string3;
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
        return "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void initComponent() {
        this.mFirebaseAnalytics = FirebaseAnalytics.getInstance((Context)this);
        this.viewPager = (ViewPager)this.findViewById(2131362909);
        this.btnNext = (Button)this.findViewById(2131362007);
        Intent intent = this.getIntent();
        if (intent.hasExtra("onboarding")) {
            this.onboarding = intent.getStringExtra("onboarding");
        }
        if (this.onboarding.length() < 10) {
            this.saveOnboardingCompleteState();
            Bundle bundle = new Bundle();
            bundle.putString("onboard_status", "invalid_data");
            this.mFirebaseAnalytics.logEvent("onboarding", bundle);
            this.startActivity(new Intent((Context)this, Overview.class));
            this.finish();
        } else {
            try {
                JSONObject jSONObject = new JSONObject(this.onboarding);
                int n = MyHelper.getValueInteger(Onboarding.getJSValue(jSONObject, "screens"));
                if (n == 3) {
                    MAX_STEP = 3;
                    String string2 = Onboarding.getJSValue(jSONObject, "t1");
                    String string3 = Onboarding.getJSValue(jSONObject, "i1");
                    String string4 = Onboarding.getJSValue(jSONObject, "tdesc1");
                    String string5 = Onboarding.getJSValue(jSONObject, "t2");
                    String string6 = Onboarding.getJSValue(jSONObject, "i2");
                    String string7 = Onboarding.getJSValue(jSONObject, "tdesc2");
                    String string8 = Onboarding.getJSValue(jSONObject, "t3");
                    String string9 = Onboarding.getJSValue(jSONObject, "i3");
                    String string10 = Onboarding.getJSValue(jSONObject, "tdesc3");
                    this.about_title_array.add((Object)string2);
                    this.about_title_array.add((Object)string5);
                    this.about_title_array.add((Object)string8);
                    this.about_description_array.add((Object)string4);
                    this.about_description_array.add((Object)string7);
                    this.about_description_array.add((Object)string10);
                    this.addImageArray(string3);
                    this.addImageArray(string6);
                    this.addImageArray(string9);
                } else if (n == 4) {
                    String string11 = Onboarding.getJSValue(jSONObject, "t1");
                    String string12 = Onboarding.getJSValue(jSONObject, "i1");
                    String string13 = Onboarding.getJSValue(jSONObject, "tdesc1");
                    String string14 = Onboarding.getJSValue(jSONObject, "t2");
                    String string15 = Onboarding.getJSValue(jSONObject, "i2");
                    String string16 = Onboarding.getJSValue(jSONObject, "tdesc2");
                    String string17 = Onboarding.getJSValue(jSONObject, "t3");
                    String string18 = Onboarding.getJSValue(jSONObject, "i3");
                    String string19 = Onboarding.getJSValue(jSONObject, "tdesc3");
                    String string20 = Onboarding.getJSValue(jSONObject, "t4");
                    String string21 = Onboarding.getJSValue(jSONObject, "i4");
                    String string22 = Onboarding.getJSValue(jSONObject, "tdesc4");
                    this.about_title_array.add((Object)string11);
                    this.about_title_array.add((Object)string14);
                    this.about_title_array.add((Object)string17);
                    this.about_title_array.add((Object)string20);
                    this.about_description_array.add((Object)string13);
                    this.about_description_array.add((Object)string16);
                    this.about_description_array.add((Object)string19);
                    this.about_description_array.add((Object)string22);
                    this.addImageArray(string12);
                    this.addImageArray(string15);
                    this.addImageArray(string18);
                    this.addImageArray(string21);
                } else {
                    this.saveOnboardingCompleteState();
                    Bundle bundle = new Bundle();
                    bundle.putString("onboard_status", "invalid_screens");
                    this.mFirebaseAnalytics.logEvent("onboarding", bundle);
                    this.startActivity(new Intent((Context)this, Overview.class));
                    this.finish();
                }
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
                this.saveOnboardingCompleteState();
                Bundle bundle = new Bundle();
                bundle.putString("onboard_status", "invalid_json");
                this.mFirebaseAnalytics.logEvent("onboarding", bundle);
                this.startActivity(new Intent((Context)this, Overview.class));
                this.finish();
            }
        }
        this.bottomProgressDots(0);
        this.myViewPagerAdapter = new PagerAdapter(){
            private LayoutInflater layoutInflater;

            public void destroyItem(ViewGroup viewGroup, int n, Object object) {
                viewGroup.removeView((View)object);
            }

            public int getCount() {
                return Onboarding.this.about_title_array.size();
            }

            public Object instantiateItem(ViewGroup viewGroup, int n) {
                this.layoutInflater = (LayoutInflater)Onboarding.this.getSystemService("layout_inflater");
                View view = this.layoutInflater.inflate(2131558516, viewGroup, false);
                ((TextView)view.findViewById(2131362788)).setText((CharSequence)Onboarding.this.about_title_array.get(n));
                ((TextView)view.findViewById(2131362093)).setText((CharSequence)Onboarding.this.about_description_array.get(n));
                ((AppCompatImageView)view.findViewById(2131362255)).setImageResource(((Integer)Onboarding.this.about_images_array.get(n)).intValue());
                viewGroup.addView(view);
                return view;
            }

            public boolean isViewFromObject(View view, Object object) {
                return view == object;
            }
        };
        this.viewPager.setAdapter((PagerAdapter)this.myViewPagerAdapter);
        this.viewPager.addOnPageChangeListener(this.viewPagerPageChangeListener);
        this.findViewById(2131361926).setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ Onboarding this$0;
            {
                this.this$0 = onboarding;
            }

            public void onClick(View view) {
                Onboarding.access$000(this.this$0);
                Bundle bundle = new Bundle();
                bundle.putString("onboard_status", "skip");
                Onboarding.access$100(this.this$0).logEvent("onboarding", bundle);
                Onboarding onboarding = this.this$0;
                onboarding.startActivity(new Intent((Context)onboarding, Overview.class));
                this.this$0.finish();
            }
        });
        this.btnNext.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ Onboarding this$0;
            {
                this.this$0 = onboarding;
            }

            public void onClick(View view) {
                int n = 1 + Onboarding.access$200(this.this$0).getCurrentItem();
                if (n < Onboarding.access$300()) {
                    Onboarding.access$200(this.this$0).setCurrentItem(n);
                    return;
                }
                Onboarding.access$000(this.this$0);
                Bundle bundle = new Bundle();
                bundle.putString("onboard_status", "finish");
                Onboarding.access$100(this.this$0).logEvent("onboarding", bundle);
                Onboarding onboarding = this.this$0;
                onboarding.startActivity(new Intent((Context)onboarding, Overview.class));
                this.this$0.finish();
            }
        });
    }

    private void saveOnboardingCompleteState() {
        PreferenceManager.getDefaultSharedPreferences((Context)this).edit().putBoolean("onboarding_shown", true).apply();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(2131558440);
        this.initComponent();
    }

}

