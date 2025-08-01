/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.IExperiments
 *  java.lang.Object
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.configuration;

import com.unity3d.services.core.configuration.Experiments;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import org.json.JSONException;
import org.json.JSONObject;

public class ExperimentsReader {
    private IExperiments _localExperiments;
    private IExperiments _remoteExperiments;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public IExperiments getCurrentlyActiveExperiments() {
        ExperimentsReader experimentsReader = this;
        synchronized (experimentsReader) {
            IExperiments iExperiments = this._remoteExperiments;
            if (iExperiments == null && this._localExperiments == null) {
                return new Experiments();
            }
            if (iExperiments == null) {
                return this._localExperiments;
            }
            if (this._localExperiments == null) {
                this._localExperiments = new Experiments();
            }
            JSONObject jSONObject = this._localExperiments.getNextSessionExperiments();
            JSONObject jSONObject2 = this._remoteExperiments.getCurrentSessionExperiments();
            try {
                return new Experiments(Utilities.mergeJsonObjects(jSONObject, jSONObject2));
            }
            catch (JSONException jSONException) {
                DeviceLog.error("Couldn't get active experiments, reverting to default experiments");
                return new Experiments();
            }
        }
    }

    public void updateLocalExperiments(IExperiments iExperiments) {
        ExperimentsReader experimentsReader = this;
        synchronized (experimentsReader) {
            this._localExperiments = iExperiments;
            return;
        }
    }

    public void updateRemoteExperiments(IExperiments iExperiments) {
        ExperimentsReader experimentsReader = this;
        synchronized (experimentsReader) {
            this._remoteExperiments = iExperiments;
            return;
        }
    }
}

