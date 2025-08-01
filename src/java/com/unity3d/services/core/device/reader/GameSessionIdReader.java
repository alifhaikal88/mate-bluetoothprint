/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.services.core.device.StorageManager
 *  com.unity3d.services.core.device.StorageManager$StorageType
 *  com.unity3d.services.core.properties.ClientProperties
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.UUID
 */
package com.unity3d.services.core.device.reader;

import android.content.Context;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.device.reader.IGameSessionIdReader;
import com.unity3d.services.core.properties.ClientProperties;
import java.util.UUID;

public class GameSessionIdReader
implements IGameSessionIdReader {
    private static final int GAME_SESSION_ID_LENGTH = 12;
    private static volatile GameSessionIdReader _instance;
    private Long gameSessionId;

    private GameSessionIdReader() {
    }

    private void generate() {
        UUID uUID = UUID.randomUUID();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Long.toString((long)uUID.getMostSignificantBits()));
        stringBuilder.append(Long.toString((long)uUID.getLeastSignificantBits()));
        this.gameSessionId = Long.valueOf((String)stringBuilder.toString().replace((CharSequence)"-", (CharSequence)"").substring(0, 12));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static GameSessionIdReader getInstance() {
        if (_instance != null) return _instance;
        Class<GameSessionIdReader> class_ = GameSessionIdReader.class;
        synchronized (GameSessionIdReader.class) {
            if (_instance != null) return _instance;
            _instance = new GameSessionIdReader();
            // ** MonitorExit[var1] (shouldn't be in output)
            return _instance;
        }
    }

    private void store() {
        Storage storage;
        if (StorageManager.init((Context)ClientProperties.getApplicationContext()) && (storage = StorageManager.getStorage((StorageManager.StorageType)StorageManager.StorageType.PRIVATE)) != null) {
            storage.set("unifiedconfig.data.gameSessionId", (Object)this.gameSessionId);
            storage.writeStorage();
        }
    }

    @Override
    public Long getGameSessionId() {
        GameSessionIdReader gameSessionIdReader = this;
        synchronized (gameSessionIdReader) {
            if (this.gameSessionId == null) {
                this.generate();
            }
            Long l2 = this.gameSessionId;
            return l2;
        }
    }

    @Override
    public Long getGameSessionIdAndStore() {
        GameSessionIdReader gameSessionIdReader = this;
        synchronized (gameSessionIdReader) {
            if (this.gameSessionId == null) {
                this.generate();
                this.store();
            }
            Long l2 = this.gameSessionId;
            return l2;
        }
    }
}

