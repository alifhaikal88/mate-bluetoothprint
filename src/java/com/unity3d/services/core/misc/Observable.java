/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.misc.IObserver
 *  java.lang.Object
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.unity3d.services.core.misc;

import com.unity3d.services.core.misc.IObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class Observable<T> {
    private final List<IObserver<T>> _observers = new ArrayList();

    protected void notifyObservers(T t) {
        Observable observable = this;
        synchronized (observable) {
            try {
                Iterator iterator = this._observers.iterator();
                while (iterator.hasNext()) {
                    ((IObserver)iterator.next()).updated(t);
                }
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    public void registerObserver(IObserver<T> iObserver) {
        Observable observable = this;
        synchronized (observable) {
            block4 : {
                boolean bl = this._observers.contains(iObserver);
                if (!bl) break block4;
                return;
            }
            this._observers.add(iObserver);
            return;
        }
    }

    public void unregisterObserver(IObserver<T> iObserver) {
        Observable observable = this;
        synchronized (observable) {
            if (this._observers.contains(iObserver)) {
                this._observers.remove(iObserver);
            }
            return;
        }
    }
}

