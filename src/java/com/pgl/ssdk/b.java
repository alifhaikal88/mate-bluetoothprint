/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.FileFilter
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.regex.Pattern
 */
package com.pgl.ssdk;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

final class b
implements FileFilter {
    b() {
    }

    public boolean accept(File file) {
        return Pattern.matches((String)"cpu[0-9]", (CharSequence)file.getName());
    }
}

