/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.ActionTransactionStart
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.splunk.mint;

import com.splunk.mint.ActionTransactionStart;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

class StartedTransactions {
    HashMap<String, ActionTransactionStart> startedTransactions = new HashMap();

    StartedTransactions() {
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public boolean addStartedTransaction(ActionTransactionStart actionTransactionStart) {
        StartedTransactions startedTransactions = this;
        // MONITORENTER : startedTransactions
        if (actionTransactionStart == null) {
            // MONITOREXIT : startedTransactions
            return false;
        }
        this.startedTransactions.put((Object)actionTransactionStart.transaction_id, (Object)actionTransactionStart);
        // MONITOREXIT : startedTransactions
        return true;
        catch (Exception exception) {
            exception.printStackTrace();
            // MONITOREXIT : startedTransactions
            return false;
        }
    }

    public void closeTransaction(ActionTransactionStart actionTransactionStart) {
        StartedTransactions startedTransactions = this;
        synchronized (startedTransactions) {
            if (actionTransactionStart == null) {
                return;
            }
            this.startedTransactions.remove((Object)actionTransactionStart.transaction_id);
            return;
        }
    }

    public ActionTransactionStart[] getAndRemoveAllTransactions() {
        StartedTransactions startedTransactions = this;
        synchronized (startedTransactions) {
            ActionTransactionStart[] arractionTransactionStart = (ActionTransactionStart[])this.startedTransactions.values().toArray((Object[])new ActionTransactionStart[this.startedTransactions.values().size()]);
            this.startedTransactions.clear();
            return arractionTransactionStart;
        }
    }

    public ActionTransactionStart getTransaction(String string2) {
        StartedTransactions startedTransactions = this;
        synchronized (startedTransactions) {
            block6 : {
                if (string2 != null) {
                    if (string2.length() == 0) {
                        break block6;
                    }
                    ActionTransactionStart actionTransactionStart = (ActionTransactionStart)this.startedTransactions.get((Object)string2);
                    return actionTransactionStart;
                }
            }
            return null;
        }
    }

    public JSONArray getTransactionsJson() {
        StartedTransactions startedTransactions = this;
        synchronized (startedTransactions) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator iterator = this.startedTransactions.values().iterator();
                while (iterator.hasNext()) {
                    jSONArray.put((Object)((ActionTransactionStart)iterator.next()).getJsonWithoutBaseDTO());
                }
                return jSONArray;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }
}

