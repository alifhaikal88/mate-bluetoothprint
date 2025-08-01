/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.ActionTransactionStart
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 */
package com.splunk.mint;

import com.splunk.mint.ActionTransactionStart;
import java.util.HashMap;

class TransactionsDatabase
extends HashMap<String, Container> {
    protected static final String TransName = "TStart:name:";
    private static final long serialVersionUID = -3516111185615801729L;

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public boolean addStartedTransaction(ActionTransactionStart actionTransactionStart) {
        TransactionsDatabase transactionsDatabase = this;
        // MONITORENTER : transactionsDatabase
        if (actionTransactionStart == null) {
            // MONITOREXIT : transactionsDatabase
            return false;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(TransName);
        stringBuilder.append(actionTransactionStart.name);
        this.put((Object)stringBuilder.toString(), (Object)new Container(actionTransactionStart.timestampMilis, actionTransactionStart.transaction_id));
        // MONITOREXIT : transactionsDatabase
        return true;
        catch (Exception exception) {
            exception.printStackTrace();
            // MONITOREXIT : transactionsDatabase
            return false;
        }
    }

    public boolean closeStartedTransaction(String string2) {
        TransactionsDatabase transactionsDatabase = this;
        synchronized (transactionsDatabase) {
            if (string2 == null) {
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(TransName);
            stringBuilder.append(string2);
            if (this.containsKey((Object)stringBuilder.toString())) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(TransName);
                stringBuilder2.append(string2);
                this.put((Object)stringBuilder2.toString(), (Object)new Container(-1L, null));
                return true;
            }
            return false;
        }
    }

    public Container getStartedTransactionContainer(String string2) {
        TransactionsDatabase transactionsDatabase = this;
        synchronized (transactionsDatabase) {
            if (string2 == null) {
                return null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(TransName);
            stringBuilder.append(string2);
            if (this.containsKey((Object)stringBuilder.toString())) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(TransName);
                stringBuilder2.append(string2);
                Container container = (Container)this.get((Object)stringBuilder2.toString());
                return container;
            }
            return null;
        }
    }

    public class Container {
        public Long timestamp;
        public String transid;

        public Container(Long l, String string2) {
            this.timestamp = l;
            this.transid = string2;
        }
    }

}

