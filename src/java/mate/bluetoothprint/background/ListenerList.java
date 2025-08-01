/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 */
package mate.bluetoothprint.background;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

class ListenerList<L> {
    private List<L> listenerList = new ArrayList();

    ListenerList() {
    }

    public void add(L l) {
        this.listenerList.add(l);
    }

    public void fireEvent(FireHandler<L> fireHandler) {
        Iterator iterator = new ArrayList(this.listenerList).iterator();
        while (iterator.hasNext()) {
            fireHandler.fireEvent(iterator.next());
        }
    }

    public List<L> getListenerList() {
        return this.listenerList;
    }

    public void remove(L l) {
        this.listenerList.remove(l);
    }

    public static interface FireHandler<L> {
        public void fireEvent(L var1);
    }

}

