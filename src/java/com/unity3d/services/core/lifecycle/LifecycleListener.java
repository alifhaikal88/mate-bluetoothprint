/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.os.Bundle
 *  com.unity3d.services.core.lifecycle.LifecycleEvent
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 */
package com.unity3d.services.core.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.unity3d.services.core.lifecycle.LifecycleEvent;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import java.util.ArrayList;

public class LifecycleListener
implements Application.ActivityLifecycleCallbacks {
    private final IEventSender _eventSender;
    private final ArrayList<String> _events;

    public LifecycleListener(ArrayList<String> arrayList) {
        this(arrayList, SharedInstances.INSTANCE.getWebViewEventSender());
    }

    public LifecycleListener(ArrayList<String> arrayList, IEventSender iEventSender) {
        this._events = arrayList;
        this._eventSender = iEventSender;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (this._events.contains((Object)"onActivityCreated") && this._eventSender.canSend()) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.LIFECYCLE;
            LifecycleEvent lifecycleEvent = LifecycleEvent.CREATED;
            Object[] arrobject = new Object[]{activity.getClass().getName()};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)lifecycleEvent, arrobject);
        }
    }

    public void onActivityDestroyed(Activity activity) {
        if (this._events.contains((Object)"onActivityDestroyed") && this._eventSender.canSend()) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.LIFECYCLE;
            LifecycleEvent lifecycleEvent = LifecycleEvent.DESTROYED;
            Object[] arrobject = new Object[]{activity.getClass().getName()};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)lifecycleEvent, arrobject);
        }
    }

    public void onActivityPaused(Activity activity) {
        if (this._events.contains((Object)"onActivityPaused") && this._eventSender.canSend()) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.LIFECYCLE;
            LifecycleEvent lifecycleEvent = LifecycleEvent.PAUSED;
            Object[] arrobject = new Object[]{activity.getClass().getName()};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)lifecycleEvent, arrobject);
        }
    }

    public void onActivityResumed(Activity activity) {
        if (this._events.contains((Object)"onActivityResumed") && this._eventSender.canSend()) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.LIFECYCLE;
            LifecycleEvent lifecycleEvent = LifecycleEvent.RESUMED;
            Object[] arrobject = new Object[]{activity.getClass().getName()};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)lifecycleEvent, arrobject);
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        if (this._events.contains((Object)"onActivitySaveInstanceState") && this._eventSender.canSend()) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.LIFECYCLE;
            LifecycleEvent lifecycleEvent = LifecycleEvent.SAVE_INSTANCE_STATE;
            Object[] arrobject = new Object[]{activity.getClass().getName()};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)lifecycleEvent, arrobject);
        }
    }

    public void onActivityStarted(Activity activity) {
        if (this._events.contains((Object)"onActivityStarted") && this._eventSender.canSend()) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.LIFECYCLE;
            LifecycleEvent lifecycleEvent = LifecycleEvent.STARTED;
            Object[] arrobject = new Object[]{activity.getClass().getName()};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)lifecycleEvent, arrobject);
        }
    }

    public void onActivityStopped(Activity activity) {
        if (this._events.contains((Object)"onActivityStopped") && this._eventSender.canSend()) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.LIFECYCLE;
            LifecycleEvent lifecycleEvent = LifecycleEvent.STOPPED;
            Object[] arrobject = new Object[]{activity.getClass().getName()};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)lifecycleEvent, arrobject);
        }
    }
}

