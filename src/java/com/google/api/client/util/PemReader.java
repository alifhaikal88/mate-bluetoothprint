/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Base64
 *  com.google.api.client.util.Preconditions
 *  java.io.BufferedReader
 *  java.io.IOException
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.google.api.client.util;

import com.google.api.client.util.Base64;
import com.google.api.client.util.Preconditions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PemReader {
    private static final Pattern BEGIN_PATTERN = Pattern.compile((String)"-----BEGIN ([A-Z ]+)-----");
    private static final Pattern END_PATTERN = Pattern.compile((String)"-----END ([A-Z ]+)-----");
    private BufferedReader reader;

    public PemReader(Reader reader) {
        this.reader = new BufferedReader(reader);
    }

    public static Section readFirstSectionAndClose(Reader reader) throws IOException {
        return PemReader.readFirstSectionAndClose(reader, null);
    }

    public static Section readFirstSectionAndClose(Reader reader, String string) throws IOException {
        PemReader pemReader = new PemReader(reader);
        try {
            Section section = pemReader.readNextSection(string);
            return section;
        }
        finally {
            pemReader.close();
        }
    }

    public void close() throws IOException {
        this.reader.close();
    }

    public Section readNextSection() throws IOException {
        return this.readNextSection(null);
    }

    public Section readNextSection(String string) throws IOException {
        StringBuilder stringBuilder = null;
        String string2 = null;
        do {
            String string3;
            if ((string3 = this.reader.readLine()) == null) {
                boolean bl = string2 == null;
                Preconditions.checkArgument((boolean)bl, (String)"missing end tag (%s)", (Object[])new Object[]{string2});
                return null;
            }
            if (stringBuilder == null) {
                Matcher matcher = BEGIN_PATTERN.matcher((CharSequence)string3);
                if (!matcher.matches()) continue;
                String string4 = matcher.group(1);
                if (string != null && !string4.equals((Object)string)) continue;
                stringBuilder = new StringBuilder();
                string2 = string4;
                continue;
            }
            Matcher matcher = END_PATTERN.matcher((CharSequence)string3);
            if (matcher.matches()) {
                String string5 = matcher.group(1);
                Preconditions.checkArgument((boolean)string5.equals(string2), (String)"end tag (%s) doesn't match begin tag (%s)", (Object[])new Object[]{string5, string2});
                return new Section(string2, Base64.decodeBase64((String)stringBuilder.toString()));
            }
            stringBuilder.append(string3);
        } while (true);
    }

    public static final class Section {
        private final byte[] base64decodedBytes;
        private final String title;

        Section(String string, byte[] arrby) {
            this.title = (String)Preconditions.checkNotNull((Object)string);
            this.base64decodedBytes = (byte[])Preconditions.checkNotNull((Object)arrby);
        }

        public byte[] getBase64DecodedBytes() {
            return this.base64decodedBytes;
        }

        public String getTitle() {
            return this.title;
        }
    }

}

