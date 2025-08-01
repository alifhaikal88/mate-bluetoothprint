/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.UnsupportedOperationException
 *  java.util.ArrayList
 */
package au.com.bytecode.opencsv;

import java.io.IOException;
import java.util.ArrayList;

public class CSVParser {
    public static final char DEFAULT_ESCAPE_CHARACTER = '\\';
    public static final boolean DEFAULT_IGNORE_LEADING_WHITESPACE = true;
    public static final char DEFAULT_QUOTE_CHARACTER = '\"';
    public static final char DEFAULT_SEPARATOR = ',';
    public static final boolean DEFAULT_STRICT_QUOTES = false;
    public static final int INITIAL_READ_SIZE = 128;
    public static final char NULL_CHARACTER;
    private final char escape;
    private final boolean ignoreLeadingWhiteSpace;
    private boolean inField = false;
    private String pending;
    private final char quotechar;
    private final char separator;
    private final boolean strictQuotes;

    public CSVParser() {
        this(',', '\"', '\\');
    }

    public CSVParser(char c2) {
        this(c2, '\"', '\\');
    }

    public CSVParser(char c2, char c3) {
        this(c2, c3, '\\');
    }

    public CSVParser(char c2, char c3, char c4) {
        this(c2, c3, c4, false);
    }

    public CSVParser(char c2, char c3, char c4, boolean bl) {
        this(c2, c3, c4, bl, true);
    }

    public CSVParser(char c2, char c3, char c4, boolean bl, boolean bl2) {
        if (!this.anyCharactersAreTheSame(c2, c3, c4)) {
            if (c2 != '\u0000') {
                this.separator = c2;
                this.quotechar = c3;
                this.escape = c4;
                this.strictQuotes = bl;
                this.ignoreLeadingWhiteSpace = bl2;
                return;
            }
            throw new UnsupportedOperationException("The separator character must be defined!");
        }
        throw new UnsupportedOperationException("The separator, quote, and escape characters must be different!");
    }

    private boolean anyCharactersAreTheSame(char c2, char c3, char c4) {
        return this.isSameCharacter(c2, c3) || this.isSameCharacter(c2, c4) || this.isSameCharacter(c3, c4);
        {
        }
    }

    private boolean isNextCharacterEscapedQuote(String string, boolean bl, int n2) {
        int n3;
        int n4;
        return bl && (n4 = string.length()) > (n3 = n2 + 1) && string.charAt(n3) == this.quotechar;
    }

    private boolean isSameCharacter(char c2, char c3) {
        return c2 != '\u0000' && c2 == c3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String[] parseLine(String string, boolean bl) throws IOException {
        boolean bl2;
        StringBuilder stringBuilder;
        if (!bl && this.pending != null) {
            this.pending = null;
        }
        if (string == null) {
            String string2 = this.pending;
            if (string2 == null) return null;
            this.pending = null;
            return new String[]{string2};
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder stringBuilder2 = new StringBuilder(128);
        String string3 = this.pending;
        if (string3 != null) {
            stringBuilder2.append(string3);
            this.pending = null;
            bl2 = true;
        } else {
            bl2 = false;
        }
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 == this.escape) {
                boolean bl3 = bl2 || this.inField;
                if (!this.isNextCharacterEscapable(string, bl3, i2)) continue;
                stringBuilder2.append(string.charAt(++i2));
                continue;
            }
            if (c2 == this.quotechar) {
                boolean bl4 = bl2 || this.inField;
                if (this.isNextCharacterEscapedQuote(string, bl4, i2)) {
                    stringBuilder2.append(string.charAt(++i2));
                } else {
                    int n2;
                    int n3;
                    if (!this.strictQuotes && i2 > 2 && string.charAt(i2 - 1) != this.separator && (n3 = string.length()) > (n2 = i2 + 1) && string.charAt(n2) != this.separator) {
                        if (this.ignoreLeadingWhiteSpace && stringBuilder2.length() > 0 && this.isAllWhiteSpace((CharSequence)stringBuilder2)) {
                            stringBuilder2.setLength(0);
                        } else {
                            stringBuilder2.append(c2);
                        }
                    }
                    bl2 ^= true;
                }
                this.inField = true ^ this.inField;
                continue;
            }
            if (c2 == this.separator && !bl2) {
                arrayList.add((Object)stringBuilder2.toString());
                stringBuilder2.setLength(0);
                this.inField = false;
                continue;
            }
            if (this.strictQuotes && !bl2) continue;
            stringBuilder2.append(c2);
            this.inField = true;
        }
        if (bl2) {
            if (!bl) throw new IOException("Un-terminated quoted field at end of CSV line");
            stringBuilder2.append("\n");
            this.pending = stringBuilder2.toString();
            stringBuilder = null;
        } else {
            stringBuilder = stringBuilder2;
        }
        if (stringBuilder == null) return (String[])arrayList.toArray((Object[])new String[arrayList.size()]);
        arrayList.add((Object)stringBuilder.toString());
        return (String[])arrayList.toArray((Object[])new String[arrayList.size()]);
    }

    protected boolean isAllWhiteSpace(CharSequence charSequence) {
        for (int i2 = 0; i2 < charSequence.length(); ++i2) {
            if (Character.isWhitespace((char)charSequence.charAt(i2))) continue;
            return false;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected boolean isNextCharacterEscapable(String string, boolean bl, int n2) {
        int n3;
        boolean bl2 = true;
        if (!bl) return false;
        int n4 = string.length();
        if (n4 <= (n3 = n2 + bl2)) return false;
        if (string.charAt(n3) == this.quotechar) return bl2;
        if (string.charAt(n3) != this.escape) return false;
        return bl2;
    }

    public boolean isPending() {
        return this.pending != null;
    }

    public String[] parseLine(String string) throws IOException {
        return this.parseLine(string, false);
    }

    public String[] parseLineMulti(String string) throws IOException {
        return this.parseLine(string, true);
    }
}

