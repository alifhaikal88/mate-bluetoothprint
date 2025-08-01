/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.device.reader.pii.NonBehavioralFlag
 *  com.unity3d.services.core.device.reader.pii.NonBehavioralFlagReader
 *  com.unity3d.services.core.device.reader.pii.PiiPrivacyMode
 *  com.unity3d.services.core.misc.IJsonStorageReader
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.device.reader.pii;

import com.unity3d.services.core.device.reader.pii.NonBehavioralFlag;
import com.unity3d.services.core.device.reader.pii.NonBehavioralFlagReader;
import com.unity3d.services.core.device.reader.pii.PiiPrivacyMode;
import com.unity3d.services.core.misc.IJsonStorageReader;

public class PiiTrackingStatusReader {
    private final IJsonStorageReader _jsonStorageReader;
    private final NonBehavioralFlagReader _nonBehavioralFlagReader;

    public PiiTrackingStatusReader(IJsonStorageReader iJsonStorageReader) {
        this._jsonStorageReader = iJsonStorageReader;
        this._nonBehavioralFlagReader = new NonBehavioralFlagReader(iJsonStorageReader);
    }

    private PiiPrivacyMode getPrivacyMode(String string) {
        Object object;
        IJsonStorageReader iJsonStorageReader = this._jsonStorageReader;
        String string2 = iJsonStorageReader != null && (object = iJsonStorageReader.get(string)) instanceof String ? (String)object : null;
        return PiiPrivacyMode.getPiiPrivacyMode(string2);
    }

    private PiiPrivacyMode getSpmPrivacyMode() {
        return this.getPrivacyMode("privacy.spm.value");
    }

    private PiiPrivacyMode getUserPrivacyMode() {
        return this.getPrivacyMode("privacy.mode.value");
    }

    public PiiPrivacyMode getPrivacyMode() {
        if (this.getUserPrivacyMode() == PiiPrivacyMode.NULL && this.getSpmPrivacyMode() == PiiPrivacyMode.NULL) {
            return PiiPrivacyMode.NULL;
        }
        if (this.getUserPrivacyMode() != PiiPrivacyMode.APP && this.getSpmPrivacyMode() != PiiPrivacyMode.APP) {
            if (this.getUserPrivacyMode() != PiiPrivacyMode.MIXED && this.getSpmPrivacyMode() != PiiPrivacyMode.MIXED) {
                if (this.getUserPrivacyMode() != PiiPrivacyMode.NONE && this.getSpmPrivacyMode() != PiiPrivacyMode.NONE) {
                    return PiiPrivacyMode.UNDEFINED;
                }
                return PiiPrivacyMode.NONE;
            }
            return PiiPrivacyMode.MIXED;
        }
        return PiiPrivacyMode.APP;
    }

    public boolean getUserNonBehavioralFlag() {
        return this._nonBehavioralFlagReader.getUserNonBehavioralFlag() == NonBehavioralFlag.TRUE;
    }
}

