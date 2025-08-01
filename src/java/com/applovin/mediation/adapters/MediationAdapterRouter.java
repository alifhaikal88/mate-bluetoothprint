/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.os.Bundle
 *  android.view.View
 *  com.applovin.impl.mediation.MaxRewardImpl
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$OnCompletionListener
 *  com.applovin.mediation.adapter.listeners.MaxAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.applovin.impl.mediation.MaxRewardImpl;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class MediationAdapterRouter {
    private static final Map<String, MediationAdapterRouter> sharedInstances = new HashMap();
    private static final Object sharedInstancesLock = new Object();
    private final Map<String, List<MediationAdapterRouterListenerWrapper>> listeners;
    private final Object listenersLock;
    private final Set<MaxAdapter> loadedAdapters;
    private final Object loadedAdaptersLock;
    protected MaxAdapter.OnCompletionListener mOnCompletionListener;
    private o mSdk;
    private final String mTag;
    private final Set<MaxAdapter> showingAdapters;
    private final Object showingAdaptersLock;

    protected MediationAdapterRouter() {
        String string;
        this.mTag = string = this.getClass().getSimpleName();
        this.listeners = new HashMap();
        this.listenersLock = new Object();
        this.loadedAdapters = new HashSet();
        this.loadedAdaptersLock = new Object();
        this.showingAdapters = new HashSet();
        this.showingAdaptersLock = new Object();
        if ("max".equalsIgnoreCase(o.a.u())) {
            this.mSdk = o.a;
            return;
        }
        y.j(string, "Invalid mediation provider detected. Please set AppLovin SDK mediation provider to MAX via AppLovinSdk.getInstance(context).setMediationProvider( AppLovinMediationProvider.MAX )");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void addAdapter(MaxAdapter maxAdapter, MaxAdapterListener maxAdapterListener, String string, RouterAdLoadType routerAdLoadType, View view) {
        Object object;
        Object object2 = object = this.listenersLock;
        synchronized (object2) {
            MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper = new MediationAdapterRouterListenerWrapper(maxAdapter, maxAdapterListener, routerAdLoadType, view);
            Object object3 = this.listeners.get((Object)string) != null ? (List)this.listeners.get((Object)string) : new ArrayList(1);
            object3.add((Object)mediationAdapterRouterListenerWrapper);
            this.listeners.put((Object)string, object3);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void addLoadedAdapter(MaxAdapter maxAdapter) {
        Object object;
        Object object2 = object = this.loadedAdaptersLock;
        synchronized (object2) {
            this.loadedAdapters.add((Object)maxAdapter);
            return;
        }
    }

    private List<MediationAdapterRouterListenerWrapper> getListenerWrappers(String string) {
        if (this.listeners.containsKey((Object)string)) {
            return new ArrayList((Collection)this.listeners.get((Object)string));
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List<MediationAdapterRouterListenerWrapper> getLoadingListenerWrappers(String string) {
        Object object;
        ArrayList arrayList = new ArrayList();
        Object object2 = object = this.listenersLock;
        synchronized (object2) {
            List<MediationAdapterRouterListenerWrapper> list = this.getListenerWrappers(string);
            if (list == null) return null;
            if (list.size() <= 0) return null;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper = (MediationAdapterRouterListenerWrapper)iterator.next();
                if (this.isAdLoaded(mediationAdapterRouterListenerWrapper.getAdapter())) continue;
                arrayList.add((Object)mediationAdapterRouterListenerWrapper);
            }
            return arrayList;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static MediationAdapterRouter getSharedInstance(Class class_) {
        Object object;
        Object object2 = object = sharedInstancesLock;
        synchronized (object2) {
            String string = class_.getName();
            MediationAdapterRouter mediationAdapterRouter = (MediationAdapterRouter)sharedInstances.get((Object)string);
            if (mediationAdapterRouter == null) {
                try {
                    MediationAdapterRouter mediationAdapterRouter2;
                    Constructor constructor = class_.getDeclaredConstructor(new Class[0]);
                    constructor.setAccessible(true);
                    mediationAdapterRouter = mediationAdapterRouter2 = (MediationAdapterRouter)constructor.newInstance(new Object[0]);
                }
                catch (Throwable throwable) {}
                sharedInstances.put((Object)string, (Object)mediationAdapterRouter);
            }
            return mediationAdapterRouter;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List<MediationAdapterRouterListenerWrapper> getShowingListenerWrappers(String string) {
        Object object;
        ArrayList arrayList = new ArrayList();
        Object object2 = object = this.listenersLock;
        synchronized (object2) {
            List<MediationAdapterRouterListenerWrapper> list = this.getListenerWrappers(string);
            if (list == null) return null;
            if (list.size() <= 0) return null;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper = (MediationAdapterRouterListenerWrapper)iterator.next();
                if (!this.isAdShowing(mediationAdapterRouterListenerWrapper.getAdapter())) continue;
                arrayList.add((Object)mediationAdapterRouterListenerWrapper);
            }
            return arrayList;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean isAdLoaded(MaxAdapter maxAdapter) {
        Object object;
        Object object2 = object = this.loadedAdaptersLock;
        synchronized (object2) {
            return this.loadedAdapters.contains((Object)maxAdapter);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean isAdShowing(MaxAdapter maxAdapter) {
        Object object;
        Object object2 = object = this.showingAdaptersLock;
        synchronized (object2) {
            return this.showingAdapters.contains((Object)maxAdapter);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void removeLoadedAdapter(MaxAdapter maxAdapter) {
        Object object;
        Object object2 = object = this.loadedAdaptersLock;
        synchronized (object2) {
            this.loadedAdapters.remove((Object)maxAdapter);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void removeShowingAdapter(MaxAdapter maxAdapter) {
        Object object;
        Object object2 = object = this.showingAdaptersLock;
        synchronized (object2) {
            this.showingAdapters.remove((Object)maxAdapter);
            return;
        }
    }

    public void addAdViewAdapter(MaxAdapter maxAdapter, MaxAdViewAdapterListener maxAdViewAdapterListener, String string, View view) {
        this.addAdapter(maxAdapter, maxAdViewAdapterListener, string, RouterAdLoadType.ADVIEW, view);
    }

    public void addAppOpenAdapter(MaxAdapter maxAdapter, MaxAppOpenAdapterListener maxAppOpenAdapterListener, String string) {
        this.addAdapter(maxAdapter, (MaxAdapterListener)maxAppOpenAdapterListener, string, RouterAdLoadType.APPOPEN, null);
    }

    public void addInterstitialAdapter(MaxAdapter maxAdapter, MaxInterstitialAdapterListener maxInterstitialAdapterListener, String string) {
        this.addAdapter(maxAdapter, maxInterstitialAdapterListener, string, RouterAdLoadType.INTERSTITIAL, null);
    }

    public void addRewardedAdapter(MaxAdapter maxAdapter, MaxRewardedAdapterListener maxRewardedAdapterListener, String string) {
        this.addAdapter(maxAdapter, maxRewardedAdapterListener, string, RouterAdLoadType.REWARDED, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void addShowingAdapter(MaxAdapter maxAdapter) {
        Object object;
        Object object2 = object = this.showingAdaptersLock;
        synchronized (object2) {
            this.showingAdapters.add((Object)maxAdapter);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected MaxReward getReward(String string) {
        Object object;
        Object object2 = object = this.listenersLock;
        synchronized (object2) {
            List<MediationAdapterRouterListenerWrapper> list = this.getListenerWrappers(string);
            if (list == null) return MaxRewardImpl.createDefault();
            if (list.size() <= 0) return MaxRewardImpl.createDefault();
            MaxAdapter maxAdapter = ((MediationAdapterRouterListenerWrapper)list.get(0)).getAdapter();
            if (!(maxAdapter instanceof MediationAdapterBase)) return MaxRewardImpl.createDefault();
            return ((MediationAdapterBase)maxAdapter).getReward();
        }
    }

    abstract void initialize(MaxAdapterInitializationParameters var1, Activity var2, MaxAdapter.OnCompletionListener var3);

    protected void log(String string) {
        o o2 = this.mSdk;
        if (o2 != null) {
            o2.F();
            if (y.a()) {
                this.mSdk.F().c(this.mTag, string);
            }
        }
    }

    protected void log(String string, Throwable throwable) {
        o o2 = this.mSdk;
        if (o2 != null) {
            o2.F();
            if (y.a()) {
                this.mSdk.F().b(this.mTag, string, throwable);
            }
        }
    }

    protected void onAdClicked(String string) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType == RouterAdLoadType.INTERSTITIAL) {
                    this.log("Interstitial clicked");
                    ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdClicked();
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.APPOPEN) {
                    this.log("App open clicked");
                    ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdClicked();
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.REWARDED) {
                    this.log("Rewarded clicked");
                    ((MaxRewardedAdapterListener)maxAdapterListener).onRewardedAdClicked();
                    continue;
                }
                if (routerAdLoadType != RouterAdLoadType.ADVIEW) continue;
                this.log("AdView clicked");
                ((MaxAdViewAdapterListener)maxAdapterListener).onAdViewAdClicked();
            }
        }
    }

    protected void onAdDisplayFailed(String string, MaxAdapterError maxAdapterError) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType == RouterAdLoadType.INTERSTITIAL) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Interstitial failed to display with error: ");
                    stringBuilder.append(maxAdapterError.toString());
                    this.log(stringBuilder.toString());
                    ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdDisplayFailed(maxAdapterError);
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.APPOPEN) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("App open failed to display with error: ");
                    stringBuilder.append(maxAdapterError.toString());
                    this.log(stringBuilder.toString());
                    ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdDisplayFailed(maxAdapterError);
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.REWARDED) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Rewarded failed to display with error: ");
                    stringBuilder.append(maxAdapterError.toString());
                    this.log(stringBuilder.toString());
                    ((MaxRewardedAdapterListener)maxAdapterListener).onRewardedAdDisplayFailed(maxAdapterError);
                    continue;
                }
                if (routerAdLoadType != RouterAdLoadType.ADVIEW) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("AdView failed to display with error: ");
                stringBuilder.append(maxAdapterError.toString());
                this.log(stringBuilder.toString());
                ((MaxAdViewAdapterListener)maxAdapterListener).onAdViewAdDisplayFailed(maxAdapterError);
            }
        }
    }

    protected void onAdDisplayed(String string) {
        this.onAdDisplayed(string, null);
    }

    protected void onAdDisplayed(String string, Bundle bundle) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType == RouterAdLoadType.INTERSTITIAL) {
                    this.log("Interstitial shown");
                    ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdDisplayed(bundle);
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.APPOPEN) {
                    this.log("App open shown");
                    ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdDisplayed(bundle);
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.REWARDED) {
                    this.log("Rewarded shown");
                    ((MaxRewardedAdapterListener)maxAdapterListener).onRewardedAdDisplayed(bundle);
                    continue;
                }
                if (routerAdLoadType != RouterAdLoadType.ADVIEW) continue;
                this.log("AdView shown");
                ((MaxAdViewAdapterListener)maxAdapterListener).onAdViewAdDisplayed(bundle);
            }
        }
    }

    protected void onAdHidden(String string) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType == RouterAdLoadType.INTERSTITIAL) {
                    this.log("Interstitial hidden");
                    ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdHidden();
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.APPOPEN) {
                    this.log("App open hidden");
                    ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdHidden();
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.REWARDED) {
                    this.log("Rewarded hidden");
                    ((MaxRewardedAdapterListener)maxAdapterListener).onRewardedAdHidden();
                    continue;
                }
                if (routerAdLoadType != RouterAdLoadType.ADVIEW) continue;
                this.log("AdView hidden");
                ((MaxAdViewAdapterListener)maxAdapterListener).onAdViewAdHidden();
            }
        }
    }

    protected void onAdLoadFailed(String string, MaxAdapterError maxAdapterError) {
        List<MediationAdapterRouterListenerWrapper> list = this.getLoadingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType == RouterAdLoadType.INTERSTITIAL) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Interstitial failed to load with error: ");
                    stringBuilder.append(maxAdapterError.toString());
                    this.log(stringBuilder.toString());
                    ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdLoadFailed(maxAdapterError);
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.APPOPEN) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("App open failed to load with error: ");
                    stringBuilder.append(maxAdapterError.toString());
                    this.log(stringBuilder.toString());
                    ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdLoadFailed(maxAdapterError);
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.REWARDED) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Rewarded failed to load with error: ");
                    stringBuilder.append(maxAdapterError.toString());
                    this.log(stringBuilder.toString());
                    ((MaxRewardedAdapterListener)maxAdapterListener).onRewardedAdLoadFailed(maxAdapterError);
                    continue;
                }
                if (routerAdLoadType != RouterAdLoadType.ADVIEW) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("AdView failed to load with error: ");
                stringBuilder.append(maxAdapterError.toString());
                this.log(stringBuilder.toString());
                ((MaxAdViewAdapterListener)maxAdapterListener).onAdViewAdLoadFailed(maxAdapterError);
            }
        }
    }

    protected void onAdLoaded(String string) {
        this.onAdLoaded(string, null);
    }

    protected void onAdLoaded(String string, Bundle bundle) {
        List<MediationAdapterRouterListenerWrapper> list = this.getLoadingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                this.addLoadedAdapter(mediationAdapterRouterListenerWrapper.getAdapter());
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType == RouterAdLoadType.INTERSTITIAL) {
                    this.log("Interstitial loaded");
                    ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdLoaded(bundle);
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.APPOPEN) {
                    this.log("App open loaded");
                    ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdLoaded(bundle);
                    continue;
                }
                if (routerAdLoadType == RouterAdLoadType.REWARDED) {
                    this.log("Rewarded loaded");
                    ((MaxRewardedAdapterListener)maxAdapterListener).onRewardedAdLoaded(bundle);
                    continue;
                }
                if (routerAdLoadType != RouterAdLoadType.ADVIEW) continue;
                this.log("AdView loaded");
                ((MaxAdViewAdapterListener)maxAdapterListener).onAdViewAdLoaded(mediationAdapterRouterListenerWrapper.getAdView(), bundle);
            }
        }
    }

    protected void onAdViewAdCollapsed(String string) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType != RouterAdLoadType.ADVIEW) continue;
                this.log("AdView collapsed");
                ((MaxAdViewAdapterListener)maxAdapterListener).onAdViewAdCollapsed();
            }
        }
    }

    protected void onAdViewAdExpanded(String string) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType != RouterAdLoadType.ADVIEW) continue;
                this.log("AdView expanded");
                ((MaxAdViewAdapterListener)maxAdapterListener).onAdViewAdExpanded();
            }
        }
    }

    protected void onRewardedAdVideoCompleted(String string) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType != RouterAdLoadType.REWARDED) continue;
                this.log("Rewarded video completed");
                ((MaxRewardedAdapterListener)maxAdapterListener).onRewardedAdVideoCompleted();
            }
        }
    }

    protected void onRewardedAdVideoStarted(String string) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType != RouterAdLoadType.REWARDED) continue;
                this.log("Rewarded video started");
                ((MaxRewardedAdapterListener)maxAdapterListener).onRewardedAdVideoStarted();
            }
        }
    }

    protected void onUserRewarded(String string, MaxReward maxReward) {
        List<MediationAdapterRouterListenerWrapper> list = this.getShowingListenerWrappers(string);
        if (list != null && list.size() > 0) {
            for (MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper : list) {
                RouterAdLoadType routerAdLoadType = mediationAdapterRouterListenerWrapper.getLoadType();
                MaxAdapterListener maxAdapterListener = mediationAdapterRouterListenerWrapper.getListener();
                if (routerAdLoadType != RouterAdLoadType.REWARDED) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded user with reward: ");
                stringBuilder.append((Object)maxReward);
                this.log(stringBuilder.toString());
                ((MaxRewardedAdapterListener)maxAdapterListener).onUserRewarded(maxReward);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void removeAdapter(MaxAdapter maxAdapter, String string) {
        Object object;
        this.removeLoadedAdapter(maxAdapter);
        this.removeShowingAdapter(maxAdapter);
        Object object2 = object = this.listenersLock;
        synchronized (object2) {
            List list;
            MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper;
            block4 : {
                MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper2;
                list = (List)this.listeners.get((Object)string);
                if (list == null) return;
                if (list.size() <= 0) return;
                Iterator iterator = list.iterator();
                do {
                    boolean bl = iterator.hasNext();
                    mediationAdapterRouterListenerWrapper = null;
                    if (!bl) break block4;
                } while ((mediationAdapterRouterListenerWrapper2 = (MediationAdapterRouterListenerWrapper)iterator.next()).getAdapter() != maxAdapter);
                mediationAdapterRouterListenerWrapper = mediationAdapterRouterListenerWrapper2;
            }
            if (mediationAdapterRouterListenerWrapper == null) return;
            list.remove(mediationAdapterRouterListenerWrapper);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected boolean shouldAlwaysRewardUser(String string) {
        Object object;
        Object object2 = object = this.listenersLock;
        synchronized (object2) {
            List<MediationAdapterRouterListenerWrapper> list = this.getListenerWrappers(string);
            if (list == null) return false;
            if (list.size() <= 0) return false;
            MaxAdapter maxAdapter = ((MediationAdapterRouterListenerWrapper)list.get(0)).getAdapter();
            if (!(maxAdapter instanceof MediationAdapterBase)) return false;
            return ((MediationAdapterBase)maxAdapter).shouldAlwaysRewardUser();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void updateAdView(View view, String string) {
        Object object;
        Object object2 = object = this.listenersLock;
        synchronized (object2) {
            MediationAdapterRouterListenerWrapper mediationAdapterRouterListenerWrapper;
            List<MediationAdapterRouterListenerWrapper> list = this.getListenerWrappers(string);
            if (list == null) return;
            if (list.size() <= 0) return;
            Iterator iterator = list.iterator();
            do {
                if (!iterator.hasNext()) return;
            } while ((mediationAdapterRouterListenerWrapper = (MediationAdapterRouterListenerWrapper)iterator.next()).getAdView() != null);
            mediationAdapterRouterListenerWrapper.setAdView(view);
            return;
        }
    }

    private final class MediationAdapterRouterListenerWrapper {
        private View mAdView;
        private final MaxAdapter mAdapter;
        private final MaxAdapterListener mListener;
        private final RouterAdLoadType mLoadType;

        MediationAdapterRouterListenerWrapper(MaxAdapter maxAdapter, MaxAdapterListener maxAdapterListener, RouterAdLoadType routerAdLoadType, View view) {
            this.mAdapter = maxAdapter;
            this.mListener = maxAdapterListener;
            this.mLoadType = routerAdLoadType;
            this.mAdView = view;
        }

        View getAdView() {
            return this.mAdView;
        }

        MaxAdapter getAdapter() {
            return this.mAdapter;
        }

        MaxAdapterListener getListener() {
            return this.mListener;
        }

        RouterAdLoadType getLoadType() {
            return this.mLoadType;
        }

        void setAdView(View view) {
            this.mAdView = view;
        }
    }

    private static final class RouterAdLoadType
    extends Enum<RouterAdLoadType> {
        private static final /* synthetic */ RouterAdLoadType[] $VALUES;
        public static final /* enum */ RouterAdLoadType ADVIEW;
        public static final /* enum */ RouterAdLoadType APPOPEN;
        public static final /* enum */ RouterAdLoadType INTERSTITIAL;
        public static final /* enum */ RouterAdLoadType REWARDED;

        static {
            RouterAdLoadType routerAdLoadType;
            RouterAdLoadType routerAdLoadType2;
            RouterAdLoadType routerAdLoadType3;
            RouterAdLoadType routerAdLoadType4;
            INTERSTITIAL = routerAdLoadType4 = new RouterAdLoadType();
            APPOPEN = routerAdLoadType3 = new RouterAdLoadType();
            REWARDED = routerAdLoadType2 = new RouterAdLoadType();
            ADVIEW = routerAdLoadType = new RouterAdLoadType();
            $VALUES = new RouterAdLoadType[]{routerAdLoadType4, routerAdLoadType3, routerAdLoadType2, routerAdLoadType};
        }

        public static RouterAdLoadType valueOf(String string) {
            return (RouterAdLoadType)Enum.valueOf(RouterAdLoadType.class, (String)string);
        }

        public static RouterAdLoadType[] values() {
            return (RouterAdLoadType[])$VALUES.clone();
        }
    }

}

