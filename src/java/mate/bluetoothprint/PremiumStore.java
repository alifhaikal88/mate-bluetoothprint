/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.os.Bundle
 *  android.preference.PreferenceManager
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatActivity
 *  com.android.billingclient.api.BillingClient
 *  com.android.billingclient.api.BillingClient$Builder
 *  com.android.billingclient.api.BillingClientStateListener
 *  com.android.billingclient.api.PurchasesUpdatedListener
 *  com.android.billingclient.api.SkuDetails
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.SkuDetails;
import java.util.ArrayList;
import java.util.List;
import mate.bluetoothprint.PremiumStore;
import mate.bluetoothprint.background.NameValuePair;
import mate.bluetoothprint.background.ServerConnection;
import mate.bluetoothprint.helpers.MyHelper;
import org.json.JSONException;
import org.json.JSONObject;

public class PremiumStore
extends AppCompatActivity {
    private static SharedPreferences pref;
    String TAG = "PRMSTR";
    boolean activityRunning = false;
    private BillingClient billingClient;
    private View btn6months;
    private View btnEveryThreeMonths;
    private View btnOntimePurchase;
    private View btnYearly;
    boolean isAppPurchased = false;
    private TextView purchase_status;
    private final PurchasesUpdatedListener purchasesUpdatedListener = new PurchasesUpdatedListener(this){
        final /* synthetic */ PremiumStore this$0;
        {
            this.this$0 = premiumStore;
        }

        public void onPurchasesUpdated(com.android.billingclient.api.BillingResult billingResult, List<com.android.billingclient.api.Purchase> list) {
            if (billingResult.getResponseCode() == 7) {
                SharedPreferences.Editor editor = PremiumStore.access$000().edit();
                editor.putBoolean("bpactive", true);
                editor.apply();
                PremiumStore.access$100(this.this$0, "Success", "You have already purchased the app");
                return;
            }
            if (billingResult.getResponseCode() == 0) {
                SharedPreferences.Editor editor = PremiumStore.access$000().edit();
                editor.putBoolean("bpactive", true);
                editor.apply();
                if (list != null) {
                    for (int i = 0; i < list.size(); ++i) {
                        String string2 = MyHelper.getValue(((com.android.billingclient.api.Purchase)list.get(i)).getPurchaseToken());
                        editor.putBoolean("purchaseverified", false);
                        editor.putString("purchasetoken", string2);
                        editor.apply();
                        com.android.billingclient.api.AcknowledgePurchaseParams acknowledgePurchaseParams = com.android.billingclient.api.AcknowledgePurchaseParams.newBuilder().setPurchaseToken(string2).build();
                        com.android.billingclient.api.AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener = new com.android.billingclient.api.AcknowledgePurchaseResponseListener(this){
                            final /* synthetic */ 4 this$1;
                            {
                                this.this$1 = var1_1;
                            }

                            public void onAcknowledgePurchaseResponse(com.android.billingclient.api.BillingResult billingResult) {
                            }
                        };
                        PremiumStore.access$200(this.this$0).acknowledgePurchase(acknowledgePurchaseParams, acknowledgePurchaseResponseListener);
                        PremiumStore.access$400(this.this$0, editor, string2);
                    }
                }
                PremiumStore.access$100(this.this$0, "Thank you for purchase", "You have made the purchase successfully");
                return;
            }
            PremiumStore.access$100(this.this$0, "Error", "Something went wrong. Purchase failed");
        }
    };
    String sku = "full_access";
    SkuDetails skuDetails;
    private TextView tv6months;
    private TextView tvEveryThreeMonth;
    private TextView tvOneTime;
    private TextView tvYearly;

    static /* synthetic */ SharedPreferences access$000() {
        return pref;
    }

    static /* synthetic */ void access$100(PremiumStore premiumStore, String string2, String string3) {
        premiumStore.showDialog(string2, string3);
    }

    static /* synthetic */ BillingClient access$200(PremiumStore premiumStore) {
        return premiumStore.billingClient;
    }

    static /* synthetic */ TextView access$300(PremiumStore premiumStore) {
        return premiumStore.tvOneTime;
    }

    static /* synthetic */ void access$400(PremiumStore premiumStore, SharedPreferences.Editor editor, String string2) {
        premiumStore.verifyPurchase(editor, string2);
    }

    private void showDialog(String string2, String string3) {
        this.runOnUiThread(new Runnable(this, string2, string3){
            final /* synthetic */ PremiumStore this$0;
            final /* synthetic */ String val$msg;
            final /* synthetic */ String val$title;
            {
                this.this$0 = premiumStore;
                this.val$title = string2;
                this.val$msg = string3;
            }

            public void run() {
                if (this.this$0.activityRunning) {
                    android.app.Dialog dialog = new android.app.Dialog((Context)this.this$0);
                    dialog.getWindow().requestFeature(1);
                    dialog.getWindow().setBackgroundDrawable((android.graphics.drawable.Drawable)new android.graphics.drawable.ColorDrawable(0));
                    dialog.setContentView(2131558467);
                    dialog.setCancelable(false);
                    TextView textView = (TextView)dialog.findViewById(2131362829);
                    TextView textView2 = (TextView)dialog.findViewById(2131362828);
                    textView.setText((CharSequence)this.val$title);
                    textView2.setText((CharSequence)android.text.Html.fromHtml((String)this.val$msg));
                    android.widget.Button button = (android.widget.Button)dialog.findViewById(2131361943);
                    button.setText((CharSequence)this.this$0.getString(2131820651));
                    android.widget.Button button2 = (android.widget.Button)dialog.findViewById(2131361942);
                    button.setOnClickListener(new View.OnClickListener(this, dialog){
                        final /* synthetic */ 5 this$1;
                        final /* synthetic */ android.app.Dialog val$dialog;
                        {
                            this.this$1 = var1_1;
                            this.val$dialog = dialog;
                        }

                        public void onClick(View view) {
                            this.val$dialog.dismiss();
                            android.content.Intent intent = new android.content.Intent((Context)this.this$1.this$0, mate.bluetoothprint.Overview.class);
                            intent.setFlags(268468224);
                            this.this$1.this$0.startActivity(intent);
                            this.this$1.this$0.finish();
                        }
                    });
                    button2.setVisibility(8);
                    button2.setOnClickListener(new View.OnClickListener(this, dialog){
                        final /* synthetic */ 5 this$1;
                        final /* synthetic */ android.app.Dialog val$dialog;
                        {
                            this.this$1 = var1_1;
                            this.val$dialog = dialog;
                        }

                        public void onClick(View view) {
                            this.val$dialog.dismiss();
                        }
                    });
                    dialog.show();
                }
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void verifyPurchase(SharedPreferences.Editor editor, String string2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)new NameValuePair("auth", "hTgs"));
        arrayList.add((Object)new NameValuePair("app", "bprint"));
        arrayList.add((Object)new NameValuePair("token", string2));
        JSONObject jSONObject = new ServerConnection().connectPOST("https://www.matetech.in/myfiles/bprint/inapp/validation.php", (List<? extends NameValuePair>)arrayList);
        if (jSONObject == null) return;
        try {
            String string3 = MyHelper.getValue(jSONObject.getString("purchased"));
            boolean bl = string3.equals((Object)"yes");
            if (bl) {
                editor.putBoolean("purchaseverified", true);
                editor.apply();
                return;
            }
            if (!string3.equals((Object)"no")) return;
            editor.putBoolean("purchaseverified", true);
            editor.putBoolean("bpactive", false);
            editor.apply();
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.requestWindowFeature(1);
        this.setContentView(2131558443);
        pref = PreferenceManager.getDefaultSharedPreferences((Context)this);
        this.isAppPurchased = pref.getBoolean("bpactive", false);
        this.billingClient = BillingClient.newBuilder((Context)this).setListener(this.purchasesUpdatedListener).enablePendingPurchases().build();
        this.btnOntimePurchase = this.findViewById(2131361957);
        this.btnEveryThreeMonths = this.findViewById(2131361927);
        this.btnYearly = this.findViewById(2131362005);
        this.btn6months = this.findViewById(2131361928);
        this.tvEveryThreeMonth = (TextView)this.findViewById(2131362811);
        this.tvYearly = (TextView)this.findViewById(2131362812);
        this.tvOneTime = (TextView)this.findViewById(2131362810);
        this.tv6months = (TextView)this.findViewById(2131362809);
        this.purchase_status = (TextView)this.findViewById(2131362596);
        ((TextView)this.findViewById(2131362886)).setText((CharSequence)this.getString(2131821009));
        TextView textView = (TextView)this.findViewById(2131362834);
        TextView textView2 = (TextView)this.findViewById(2131362835);
        TextView textView3 = (TextView)this.findViewById(2131362836);
        textView.setText((CharSequence)this.getString(2131821010));
        textView2.setText((CharSequence)this.getString(2131821011));
        textView3.setText((CharSequence)this.getString(2131821012));
        textView3.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ PremiumStore this$0;
            {
                this.this$0 = premiumStore;
            }

            public void onClick(View view) {
            }
        });
        this.tvOneTime.setText((CharSequence)"...");
        this.billingClient.startConnection(new BillingClientStateListener(this){
            final /* synthetic */ PremiumStore this$0;
            {
                this.this$0 = premiumStore;
            }

            public void onBillingServiceDisconnected() {
            }

            public void onBillingSetupFinished(com.android.billingclient.api.BillingResult billingResult) {
                if (billingResult.getResponseCode() == 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((Object)this.this$0.sku);
                    com.android.billingclient.api.SkuDetailsParams$Builder builder = com.android.billingclient.api.SkuDetailsParams.newBuilder();
                    builder.setSkusList((List)arrayList).setType("inapp");
                    PremiumStore.access$200(this.this$0).queryPurchasesAsync("inapp", new com.android.billingclient.api.PurchasesResponseListener(this){
                        final /* synthetic */ 2 this$1;
                        {
                            this.this$1 = var1_1;
                        }

                        public void onQueryPurchasesResponse(com.android.billingclient.api.BillingResult billingResult, List<com.android.billingclient.api.Purchase> list) {
                            boolean bl = false;
                            for (int i = 0; i < list.size(); ++i) {
                                MyHelper.getValue(((com.android.billingclient.api.Purchase)list.get(i)).getPurchaseToken());
                                ArrayList arrayList = ((com.android.billingclient.api.Purchase)list.get(i)).getSkus();
                                boolean bl2 = bl;
                                for (int j = 0; j < arrayList.size(); ++j) {
                                    if (!((String)arrayList.get(j)).equals((Object)this.this$1.this$0.sku)) continue;
                                    bl2 = true;
                                }
                                bl = bl2;
                            }
                            this.this$1.this$0.runOnUiThread(new Runnable(this, bl){
                                final /* synthetic */ mate.bluetoothprint.PremiumStore$2$1 this$2;
                                final /* synthetic */ boolean val$finalPurchased;
                                {
                                    this.this$2 = var1_1;
                                    this.val$finalPurchased = bl;
                                }

                                public void run() {
                                    if (this.val$finalPurchased) {
                                        SharedPreferences.Editor editor = PremiumStore.access$000().edit();
                                        editor.putBoolean("bpactive", true);
                                        editor.apply();
                                        PremiumStore.access$100(this.this$2.this$1.this$0, "Success", "You have already purchased the app");
                                    }
                                }
                            });
                        }
                    });
                    PremiumStore.access$200(this.this$0).querySkuDetailsAsync(builder.build(), new com.android.billingclient.api.SkuDetailsResponseListener(this){
                        final /* synthetic */ 2 this$1;
                        {
                            this.this$1 = var1_1;
                        }

                        public void onSkuDetailsResponse(com.android.billingclient.api.BillingResult billingResult, List<SkuDetails> list) {
                            if (billingResult.getResponseCode() == 0) {
                                for (int i = 0; i < list.size(); ++i) {
                                    String string2 = MyHelper.getValue(((SkuDetails)list.get(i)).getSku());
                                    String string3 = MyHelper.getValue(((SkuDetails)list.get(i)).getPrice());
                                    if (!string2.equals((Object)this.this$1.this$0.sku)) continue;
                                    this.this$1.this$0.runOnUiThread(new Runnable(this, string3, list, i){
                                        final /* synthetic */ mate.bluetoothprint.PremiumStore$2$2 this$2;
                                        final /* synthetic */ int val$finalI;
                                        final /* synthetic */ String val$mPrice;
                                        final /* synthetic */ List val$skuDetailsList;
                                        {
                                            this.this$2 = var1_1;
                                            this.val$mPrice = string2;
                                            this.val$skuDetailsList = list;
                                            this.val$finalI = n;
                                        }

                                        public void run() {
                                            PremiumStore.access$300(this.this$2.this$1.this$0).setText((CharSequence)this.val$mPrice);
                                            this.this$2.this$1.this$0.skuDetails = (SkuDetails)this.val$skuDetailsList.get(this.val$finalI);
                                        }
                                    });
                                }
                            }
                        }
                    });
                }
            }
        });
        this.btnOntimePurchase.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ PremiumStore this$0;
            {
                this.this$0 = premiumStore;
            }

            public void onClick(View view) {
                if (this.this$0.skuDetails != null) {
                    com.android.billingclient.api.BillingFlowParams billingFlowParams = com.android.billingclient.api.BillingFlowParams.newBuilder().setSkuDetails(this.this$0.skuDetails).build();
                    PremiumStore.access$200(this.this$0).launchBillingFlow((android.app.Activity)this.this$0, billingFlowParams).getResponseCode();
                    return;
                }
                this.this$0.runOnUiThread(new Runnable(this){
                    final /* synthetic */ 3 this$1;
                    {
                        this.this$1 = var1_1;
                    }

                    public void run() {
                        MyHelper.showShortToast((Context)this.this$1.this$0, "Loading price information...");
                    }
                });
            }
        });
        if (this.isAppPurchased) {
            this.tvEveryThreeMonth.setVisibility(8);
            this.tv6months.setVisibility(8);
            this.tvYearly.setVisibility(8);
            this.btnEveryThreeMonths.setVisibility(8);
            this.btn6months.setVisibility(8);
            this.btnYearly.setVisibility(8);
            this.purchase_status.setVisibility(8);
            this.findViewById(2131362869).setVisibility(8);
        }
    }

    protected void onPause() {
        super.onPause();
        this.activityRunning = false;
    }

    protected void onResume() {
        super.onResume();
        this.activityRunning = true;
    }
}

