/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcr
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz
 *  com.google.android.libraries.vision.visionkit.pipeline.zbbd
 *  com.google.android.libraries.vision.visionkit.pipeline.zbbe
 *  java.lang.Object
 *  java.nio.ByteBuffer
 */
package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcr;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz;
import com.google.android.libraries.vision.visionkit.pipeline.zbbd;
import com.google.android.libraries.vision.visionkit.pipeline.zbbe;
import java.nio.ByteBuffer;

final class zbj {
    static zbbe zba(ByteBuffer byteBuffer, zbnz zbnz2) {
        zbbd zbbd2 = new zbbd();
        zbbd2.zba(byteBuffer.array());
        zbbd2.zbf(zbj.zbb(zbnz2.zbc()));
        zbbd2.zbb(new zbcr(zbnz2.zbd(), zbnz2.zba()));
        zbbd2.zbc(1000L * zbnz2.zbe());
        zbbd2.zbe(2);
        return zbbd2.zbd();
    }

    static int zbb(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    return 1;
                }
                return 2;
            }
            return 3;
        }
        return 4;
    }
}

