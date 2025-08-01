/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.view.KeyEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.unity3d.services.ads.adunit.AdUnitEvent
 *  com.unity3d.services.ads.adunit.AdUnitRelativeLayout
 *  com.unity3d.services.ads.adunit.IAdUnitActivity
 *  com.unity3d.services.ads.adunit.IAdUnitViewHandlerFactory
 *  com.unity3d.services.ads.adunit.PermissionsEvent
 *  com.unity3d.services.ads.api.AdUnit
 *  com.unity3d.services.core.api.Intent
 *  com.unity3d.services.core.webview.WebView
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NoSuchFieldException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Field
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 */
package com.unity3d.services.ads.adunit;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.unity3d.services.ads.adunit.AdUnitEvent;
import com.unity3d.services.ads.adunit.AdUnitRelativeLayout;
import com.unity3d.services.ads.adunit.IAdUnitActivity;
import com.unity3d.services.ads.adunit.IAdUnitViewHandler;
import com.unity3d.services.ads.adunit.IAdUnitViewHandlerFactory;
import com.unity3d.services.ads.adunit.PermissionsEvent;
import com.unity3d.services.ads.api.AdUnit;
import com.unity3d.services.core.api.Intent;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.ViewUtilities;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

public class AdUnitActivityController {
    private int _activityId;
    private final IAdUnitActivity _adUnitActivity;
    private final IAdUnitViewHandlerFactory _adUnitViewHandlerFactory;
    private int _displayCutoutMode;
    private final IEventSender _eventSender;
    boolean _keepScreenOn;
    private ArrayList<Integer> _keyEventList;
    protected AdUnitRelativeLayout _layout;
    private int _orientation = -1;
    private int _systemUiVisibility;
    private Map<String, IAdUnitViewHandler> _viewHandlers;
    private String[] _views;

    public AdUnitActivityController(IAdUnitActivity iAdUnitActivity, IEventSender iEventSender, IAdUnitViewHandlerFactory iAdUnitViewHandlerFactory) {
        this._adUnitActivity = iAdUnitActivity;
        this._eventSender = iEventSender;
        this._adUnitViewHandlerFactory = iAdUnitViewHandlerFactory;
    }

    private IAdUnitViewHandler createViewHandler(String string) {
        return this._adUnitViewHandlerFactory.createViewHandler(string);
    }

    private boolean handleViewPlacement(View view) {
        if (view == null) {
            this._adUnitActivity.finish();
            DeviceLog.error("Could not place view because it is null, finishing activity");
            return false;
        }
        if (view.getParent() != null && view.getParent().equals((Object)this._layout)) {
            this._layout.bringChildToFront(view);
        } else {
            ViewUtilities.removeViewFromParent(view);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            layoutParams.setMargins(0, 0, 0, 0);
            view.setPadding(0, 0, 0, 0);
            this._layout.addView(view, (ViewGroup.LayoutParams)layoutParams);
        }
        return true;
    }

    protected void createLayout() {
        AdUnitRelativeLayout adUnitRelativeLayout;
        if (this._layout != null) {
            return;
        }
        this._layout = adUnitRelativeLayout = new AdUnitRelativeLayout(this._adUnitActivity.getContext());
        adUnitRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        ViewUtilities.setBackground((View)this._layout, (Drawable)new ColorDrawable(-16777216));
    }

    public AdUnitRelativeLayout getLayout() {
        return this._layout;
    }

    public Map<String, Integer> getViewFrame(String string) {
        IAdUnitViewHandler iAdUnitViewHandler = this.getViewHandler(string);
        if (string.equals((Object)"adunit")) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this._layout.getLayoutParams();
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"x", (Object)layoutParams.leftMargin);
            hashMap.put((Object)"y", (Object)layoutParams.topMargin);
            hashMap.put((Object)"width", (Object)this._layout.getWidth());
            hashMap.put((Object)"height", (Object)this._layout.getHeight());
            return hashMap;
        }
        View view = iAdUnitViewHandler != null ? iAdUnitViewHandler.getView() : null;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams)view.getLayoutParams();
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"x", (Object)layoutParams.leftMargin);
            hashMap.put((Object)"y", (Object)layoutParams.topMargin);
            hashMap.put((Object)"width", (Object)view.getWidth());
            hashMap.put((Object)"height", (Object)view.getHeight());
            return hashMap;
        }
        return null;
    }

    public IAdUnitViewHandler getViewHandler(String string) {
        Map<String, IAdUnitViewHandler> map = this._viewHandlers;
        if (map != null && map.containsKey((Object)string)) {
            return (IAdUnitViewHandler)this._viewHandlers.get((Object)string);
        }
        IAdUnitViewHandler iAdUnitViewHandler = this.createViewHandler(string);
        if (iAdUnitViewHandler != null) {
            if (this._viewHandlers == null) {
                this._viewHandlers = new HashMap();
            }
            this._viewHandlers.put((Object)string, (Object)iAdUnitViewHandler);
        }
        return iAdUnitViewHandler;
    }

    public String[] getViews() {
        return this._views;
    }

    public void onCreate(Bundle bundle) {
        AdUnitEvent adUnitEvent;
        if (!this._eventSender.canSend()) {
            DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onCreate");
            this._adUnitActivity.finish();
            return;
        }
        AdUnit.setAdUnitActivity((IAdUnitActivity)this._adUnitActivity);
        Intent.setActiveActivity((Activity)this._adUnitActivity.getActivity());
        this.createLayout();
        ViewUtilities.removeViewFromParent((View)this._layout);
        IAdUnitActivity iAdUnitActivity = this._adUnitActivity;
        AdUnitRelativeLayout adUnitRelativeLayout = this._layout;
        iAdUnitActivity.addContentView((View)adUnitRelativeLayout, adUnitRelativeLayout.getLayoutParams());
        if (bundle == null) {
            this._views = this._adUnitActivity.getIntent().getStringArrayExtra("views");
            this._keyEventList = this._adUnitActivity.getIntent().getIntegerArrayListExtra("keyEvents");
            if (this._adUnitActivity.getIntent().hasExtra("orientation")) {
                this._orientation = this._adUnitActivity.getIntent().getIntExtra("orientation", -1);
            }
            if (this._adUnitActivity.getIntent().hasExtra("systemUiVisibility")) {
                this._systemUiVisibility = this._adUnitActivity.getIntent().getIntExtra("systemUiVisibility", 0);
            }
            if (this._adUnitActivity.getIntent().hasExtra("activityId")) {
                this._activityId = this._adUnitActivity.getIntent().getIntExtra("activityId", -1);
            }
            if (this._adUnitActivity.getIntent().hasExtra("displayCutoutMode")) {
                this._displayCutoutMode = this._adUnitActivity.getIntent().getIntExtra("displayCutoutMode", 0);
            }
            adUnitEvent = AdUnitEvent.ON_CREATE;
        } else {
            this._views = bundle.getStringArray("views");
            this._orientation = bundle.getInt("orientation", -1);
            this._systemUiVisibility = bundle.getInt("systemUiVisibility", 0);
            this._keyEventList = bundle.getIntegerArrayList("keyEvents");
            this._keepScreenOn = bundle.getBoolean("keepScreenOn");
            this._activityId = bundle.getInt("activityId", -1);
            this._displayCutoutMode = bundle.getInt("displayCutoutMode", 0);
            this.setKeepScreenOn(this._keepScreenOn);
            adUnitEvent = AdUnitEvent.ON_RESTORE;
        }
        this.setOrientation(this._orientation);
        this.setSystemUiVisibility(this._systemUiVisibility);
        this.setLayoutInDisplayCutoutMode(this._displayCutoutMode);
        String[] arrstring = this._views;
        if (arrstring != null) {
            int n = arrstring.length;
            for (int i = 0; i < n; ++i) {
                IAdUnitViewHandler iAdUnitViewHandler = this.getViewHandler(arrstring[i]);
                if (iAdUnitViewHandler == null) continue;
                iAdUnitViewHandler.onCreate(this._adUnitActivity, bundle);
            }
        }
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
        Object[] arrobject = new Object[]{this._activityId};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
    }

    public void onDestroy() {
        if (!this._eventSender.canSend()) {
            if (!this._adUnitActivity.isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onDestroy");
                this._adUnitActivity.finish();
            }
            return;
        }
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
        AdUnitEvent adUnitEvent = AdUnitEvent.ON_DESTROY;
        Object[] arrobject = new Object[]{this._adUnitActivity.isFinishing(), this._activityId};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
        Map<String, IAdUnitViewHandler> map = this._viewHandlers;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() == null) continue;
                ((IAdUnitViewHandler)entry.getValue()).onDestroy(this._adUnitActivity);
            }
        }
        if (AdUnit.getCurrentAdUnitActivityId() == this._activityId) {
            AdUnit.setAdUnitActivity(null);
        }
        Intent.removeActiveActivity((Activity)this._adUnitActivity.getActivity());
    }

    public boolean onKeyDown(int n, KeyEvent keyEvent) {
        ArrayList<Integer> arrayList = this._keyEventList;
        int n2 = 0;
        if (arrayList != null) {
            boolean bl = arrayList.contains((Object)n);
            n2 = 0;
            if (bl) {
                IEventSender iEventSender = this._eventSender;
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
                AdUnitEvent adUnitEvent = AdUnitEvent.KEY_DOWN;
                Object[] arrobject = new Object[5];
                arrobject[0] = n;
                Long l = keyEvent.getEventTime();
                n2 = 1;
                arrobject[n2] = l;
                arrobject[2] = keyEvent.getDownTime();
                arrobject[3] = keyEvent.getRepeatCount();
                arrobject[4] = this._activityId;
                iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
            }
        }
        return (boolean)n2;
    }

    public void onPause() {
        if (!this._eventSender.canSend()) {
            if (!this._adUnitActivity.isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onPause");
                this._adUnitActivity.finish();
            }
            return;
        }
        if (WebViewApp.getCurrentApp().getWebView() == null) {
            DeviceLog.warning("Unity Ads web view is null, from onPause");
        } else if (this._adUnitActivity.isFinishing()) {
            ViewUtilities.removeViewFromParent((View)WebViewApp.getCurrentApp().getWebView());
        }
        Map<String, IAdUnitViewHandler> map = this._viewHandlers;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() == null) continue;
                ((IAdUnitViewHandler)entry.getValue()).onPause(this._adUnitActivity);
            }
        }
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
        AdUnitEvent adUnitEvent = AdUnitEvent.ON_PAUSE;
        Object[] arrobject = new Object[]{this._adUnitActivity.isFinishing(), this._activityId};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
    }

    public void onRequestPermissionsResult(int n, String[] arrstring, int[] arrn) {
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        int n2 = arrstring.length;
        for (int i = 0; i < n2; ++i) {
            jSONArray.put((Object)arrstring[i]);
        }
        int n3 = arrn.length;
        for (int i = 0; i < n3; ++i) {
            jSONArray2.put(arrn[i]);
        }
        try {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.PERMISSIONS;
            PermissionsEvent permissionsEvent = PermissionsEvent.PERMISSIONS_RESULT;
            Object[] arrobject = new Object[]{n, jSONArray, jSONArray2};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)permissionsEvent, arrobject);
            return;
        }
        catch (Exception exception) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.PERMISSIONS;
            PermissionsEvent permissionsEvent = PermissionsEvent.PERMISSIONS_ERROR;
            Object[] arrobject = new Object[]{exception.getMessage()};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)permissionsEvent, arrobject);
            return;
        }
    }

    public void onResume() {
        if (!this._eventSender.canSend()) {
            if (!this._adUnitActivity.isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onResume");
                this._adUnitActivity.finish();
            }
            return;
        }
        this.setViews(this._views);
        Map<String, IAdUnitViewHandler> map = this._viewHandlers;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() == null) continue;
                ((IAdUnitViewHandler)entry.getValue()).onResume(this._adUnitActivity);
            }
        }
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
        AdUnitEvent adUnitEvent = AdUnitEvent.ON_RESUME;
        Object[] arrobject = new Object[]{this._activityId};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("orientation", this._orientation);
        bundle.putInt("systemUiVisibility", this._systemUiVisibility);
        bundle.putIntegerArrayList("keyEvents", this._keyEventList);
        bundle.putBoolean("keepScreenOn", this._keepScreenOn);
        bundle.putStringArray("views", this._views);
        bundle.putInt("activityId", this._activityId);
    }

    public void onStart() {
        if (!this._eventSender.canSend()) {
            if (!this._adUnitActivity.isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onStart");
                this._adUnitActivity.finish();
            }
            return;
        }
        Map<String, IAdUnitViewHandler> map = this._viewHandlers;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() == null) continue;
                ((IAdUnitViewHandler)entry.getValue()).onStart(this._adUnitActivity);
            }
        }
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
        AdUnitEvent adUnitEvent = AdUnitEvent.ON_START;
        Object[] arrobject = new Object[]{this._activityId};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
    }

    public void onStop() {
        if (!this._eventSender.canSend()) {
            if (!this._adUnitActivity.isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onStop");
                this._adUnitActivity.finish();
            }
            return;
        }
        Map<String, IAdUnitViewHandler> map = this._viewHandlers;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() == null) continue;
                ((IAdUnitViewHandler)entry.getValue()).onStop(this._adUnitActivity);
            }
        }
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
        AdUnitEvent adUnitEvent = AdUnitEvent.ON_STOP;
        Object[] arrobject = new Object[]{this._activityId};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
    }

    public void onWindowFocusChanged(boolean bl) {
        if (bl) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
            AdUnitEvent adUnitEvent = AdUnitEvent.ON_FOCUS_GAINED;
            Object[] arrobject = new Object[]{this._activityId};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
            return;
        }
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.ADUNIT;
        AdUnitEvent adUnitEvent = AdUnitEvent.ON_FOCUS_LOST;
        Object[] arrobject = new Object[]{this._activityId};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)adUnitEvent, arrobject);
    }

    public boolean setKeepScreenOn(boolean bl) {
        this._keepScreenOn = bl;
        if (this._adUnitActivity.getWindow() == null) {
            return false;
        }
        if (bl) {
            this._adUnitActivity.getWindow().addFlags(128);
        } else {
            this._adUnitActivity.getWindow().clearFlags(128);
        }
        return true;
    }

    public void setKeyEventList(ArrayList<Integer> arrayList) {
        this._keyEventList = arrayList;
    }

    public void setLayoutInDisplayCutoutMode(int n) {
        this._displayCutoutMode = n;
        if (Build.VERSION.SDK_INT >= 28 && this._adUnitActivity.getWindow() != null) {
            WindowManager.LayoutParams layoutParams = this._adUnitActivity.getWindow().getAttributes();
            try {
                layoutParams.getClass().getField("layoutInDisplayCutoutMode").setInt((Object)layoutParams, n);
                return;
            }
            catch (NoSuchFieldException noSuchFieldException) {
                DeviceLog.debug("Error getting layoutInDisplayCutoutMode", new Object[]{noSuchFieldException});
                return;
            }
            catch (IllegalAccessException illegalAccessException) {
                DeviceLog.debug("Error setting layoutInDisplayCutoutMode", new Object[]{illegalAccessException});
            }
        }
    }

    public void setOrientation(int n) {
        this._orientation = n;
        this._adUnitActivity.setRequestedOrientation(n);
    }

    public boolean setSystemUiVisibility(int n) {
        this._systemUiVisibility = n;
        if (Build.VERSION.SDK_INT >= 11) {
            try {
                this._adUnitActivity.getWindow().getDecorView().setSystemUiVisibility(n);
                return true;
            }
            catch (Exception exception) {
                DeviceLog.exception("Error while setting SystemUIVisibility", exception);
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setViewFrame(String string, int n, int n2, int n3, int n4) {
        IAdUnitViewHandler iAdUnitViewHandler = this.getViewHandler(string);
        if (string.equals((Object)"adunit")) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n3, n4);
            layoutParams.setMargins(n, n2, 0, 0);
            this._layout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            return;
        }
        if (iAdUnitViewHandler == null) return;
        View view = iAdUnitViewHandler.getView();
        if (view == null) return;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(n3, n4);
        layoutParams.setMargins(n, n2, 0, 0);
        view.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    public void setViews(String[] arrstring) {
        int n = 0;
        if (arrstring == null) {
            arrstring = new String[]{};
        }
        ArrayList arrayList = new ArrayList((Collection)Arrays.asList((Object[])arrstring));
        if (this._views == null) {
            this._views = new String[0];
        }
        ArrayList arrayList2 = new ArrayList((Collection)Arrays.asList((Object[])this._views));
        arrayList2.removeAll((Collection)arrayList);
        Iterator iterator = arrayList2.iterator();
        while (iterator.hasNext()) {
            this.getViewHandler((String)iterator.next()).destroy();
        }
        this._views = arrstring;
        int n2 = arrstring.length;
        while (n < n2) {
            String string = arrstring[n];
            if (string != null) {
                IAdUnitViewHandler iAdUnitViewHandler = this.getViewHandler(string);
                iAdUnitViewHandler.create(this._adUnitActivity);
                if (!this.handleViewPlacement(iAdUnitViewHandler.getView())) {
                    return;
                }
            }
            ++n;
        }
    }
}

