/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.bluetooth.BluetoothDevice
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.SharedPreferences
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.preference.PreferenceManager
 *  android.util.DisplayMetrics
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.ArrayAdapter
 *  android.widget.Button
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.RelativeLayout
 *  androidx.appcompat.widget.AppCompatImageView
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 *  java.util.Set
 *  mate.bluetoothprint.DeviceListActivity$1
 *  mate.bluetoothprint.DeviceListActivity$2
 *  mate.bluetoothprint.DeviceListActivity$3
 *  mate.bluetoothprint.DeviceListActivity$4
 *  mate.bluetoothprint.DeviceListActivity$5
 *  mate.bluetoothprint.DeviceListActivity$6
 *  mate.bluetoothprint.DeviceListActivity$7
 *  mate.bluetoothprint.interfaces.AlertMagnatic
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.zj.btsdk.BluetoothService;
import java.util.Locale;
import java.util.Set;
import mate.bluetoothprint.DeviceListActivity;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AlertMagnatic;

public class DeviceListActivity
extends Activity {
    public static String EXTRA_DEVICE_ADDRESS = "device_address";
    public static String EXTRA_DEVICE_NAME = "device_name";
    private static SharedPreferences pref;
    String TAG = "Dlist";
    boolean appPurchased = false;
    private AdapterView.OnItemClickListener mDeviceClickListener = new 6(this);
    private ArrayAdapter<String> mNewDevicesArrayAdapter;
    private ArrayAdapter<String> mPairedDevicesArrayAdapter;
    private final BroadcastReceiver mReceiver = new 7(this);
    BluetoothService mService = null;
    AppCompatImageView refresh;
    int reqBluetoothCompanionScan = 0;
    RelativeLayout rloutRefresh;
    Button scanButton;

    static /* synthetic */ void access$000(DeviceListActivity deviceListActivity) {
        deviceListActivity.refreshList();
    }

    static /* synthetic */ void access$100(DeviceListActivity deviceListActivity) {
        deviceListActivity.showBluetoothSettingsDialog();
    }

    static /* synthetic */ ArrayAdapter access$200(DeviceListActivity deviceListActivity) {
        return deviceListActivity.mNewDevicesArrayAdapter;
    }

    private void doDiscovery() {
        this.setProgressBarIndeterminateVisibility(true);
        this.setTitle(2131821029);
        this.findViewById(2131362790).setVisibility(0);
        if (this.mService.isDiscovering()) {
            this.mService.cancelDiscovery();
        }
        this.mService.startDiscovery();
    }

    private void refreshList() {
        this.mPairedDevicesArrayAdapter = new 5(this, (Context)this, 2131558485, LayoutInflater.from((Context)this));
        this.mNewDevicesArrayAdapter = new ArrayAdapter((Context)this, 2131558485);
        ListView listView = (ListView)this.findViewById(2131362578);
        listView.setAdapter(this.mPairedDevicesArrayAdapter);
        listView.setOnItemClickListener(this.mDeviceClickListener);
        ListView listView2 = (ListView)this.findViewById(2131362564);
        listView2.setAdapter(this.mNewDevicesArrayAdapter);
        listView2.setOnItemClickListener(this.mDeviceClickListener);
        IntentFilter intentFilter = new IntentFilter("android.bluetooth.device.action.FOUND");
        this.registerReceiver(this.mReceiver, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        this.registerReceiver(this.mReceiver, intentFilter2);
        this.mService = new BluetoothService((Context)this, null);
        Set<BluetoothDevice> set = this.mService.getPairedDev();
        if (set.size() > 0) {
            for (BluetoothDevice bluetoothDevice : set) {
                ArrayAdapter<String> arrayAdapter = this.mPairedDevicesArrayAdapter;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("<b>");
                stringBuilder.append(bluetoothDevice.getName());
                stringBuilder.append("</b><br />");
                stringBuilder.append(bluetoothDevice.getAddress());
                arrayAdapter.add((Object)stringBuilder.toString());
            }
        } else {
            String string2 = this.getString(2131820957);
            this.mPairedDevicesArrayAdapter.add((Object)string2);
        }
    }

    private void showBluetoothSettingsDialog() {
        String string2 = this.getString(2131820621);
        String string3 = this.getString(2131820622);
        String string4 = this.getString(2131820584);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("<br /><br />");
        stringBuilder.append(string3);
        MyHelper.getConfirmDialog((Context)this, string4, stringBuilder.toString(), this.getString(2131820631), this.getString(2131820684), true, (AlertMagnatic)new 4(this));
    }

    /*
     * Exception decompiling
     */
    protected void onActivityResult(int var1, int var2, Intent var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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
        Intent intent = new Intent();
        intent.putExtra(EXTRA_DEVICE_ADDRESS, "");
        intent.putExtra(EXTRA_DEVICE_NAME, "");
        this.setResult(-1, intent);
        this.finish();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            this.setRequestedOrientation(1);
        }
        pref = PreferenceManager.getDefaultSharedPreferences((Context)this);
        Locale locale = new Locale(pref.getString("languagecode", "en"));
        Locale.setDefault((Locale)locale);
        Configuration configuration = new Configuration();
        configuration.locale = locale;
        this.getBaseContext().getResources().updateConfiguration(configuration, this.getBaseContext().getResources().getDisplayMetrics());
        this.requestWindowFeature(5);
        this.setContentView(2131558484);
        this.appPurchased = pref.getBoolean("bpactive", false);
        this.rloutRefresh = (RelativeLayout)this.findViewById(2131362663);
        this.refresh = (AppCompatImageView)this.findViewById(2131362636);
        this.refresh.setOnClickListener((View.OnClickListener)new 1(this));
        AppCompatImageView appCompatImageView = (AppCompatImageView)this.findViewById(2131362314);
        if (Build.VERSION.SDK_INT >= 26) {
            appCompatImageView.setVisibility(0);
            appCompatImageView.setOnClickListener((View.OnClickListener)new 2(this));
        }
        ((Button)this.findViewById(2131361933)).setOnClickListener((View.OnClickListener)new 3(this, appCompatImageView));
    }

    protected void onDestroy() {
        super.onDestroy();
        BluetoothService bluetoothService = this.mService;
        if (bluetoothService != null) {
            bluetoothService.cancelDiscovery();
        }
        this.mService = null;
        this.unregisterReceiver(this.mReceiver);
    }

    protected void onResume() {
        super.onResume();
        this.refreshList();
    }
}

