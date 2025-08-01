/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedReader
 *  java.io.Closeable
 *  java.io.IOException
 *  java.io.Reader
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.List
 */
package au.com.bytecode.opencsv;

import au.com.bytecode.opencsv.CSVParser;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class CSVReader
implements Closeable {
    public static final int DEFAULT_SKIP_LINES;
    private BufferedReader br;
    private boolean hasNext = true;
    private boolean linesSkiped;
    private CSVParser parser;
    private int skipLines;

    public CSVReader(Reader reader) {
        this(reader, ',', '\"', '\\');
    }

    public CSVReader(Reader reader, char c2) {
        this(reader, c2, '\"', '\\');
    }

    public CSVReader(Reader reader, char c2, char c3) {
        this(reader, c2, c3, '\\', 0, false);
    }

    public CSVReader(Reader reader, char c2, char c3, char c4) {
        this(reader, c2, c3, c4, 0, false);
    }

    public CSVReader(Reader reader, char c2, char c3, char c4, int n2) {
        this(reader, c2, c3, c4, n2, false);
    }

    public CSVReader(Reader reader, char c2, char c3, char c4, int n2, boolean bl) {
        this(reader, c2, c3, c4, n2, bl, true);
    }

    public CSVReader(Reader reader, char c2, char c3, char c4, int n2, boolean bl, boolean bl2) {
        CSVParser cSVParser;
        this.br = new BufferedReader(reader);
        this.parser = cSVParser = new CSVParser(c2, c3, c4, bl, bl2);
        this.skipLines = n2;
    }

    public CSVReader(Reader reader, char c2, char c3, int n2) {
        this(reader, c2, c3, '\\', n2, false);
    }

    public CSVReader(Reader reader, char c2, char c3, boolean bl) {
        this(reader, c2, c3, '\\', 0, bl);
    }

    private String getNextLine() throws IOException {
        String string;
        if (!this.linesSkiped) {
            for (int i2 = 0; i2 < this.skipLines; ++i2) {
                this.br.readLine();
            }
            this.linesSkiped = true;
        }
        if ((string = this.br.readLine()) == null) {
            this.hasNext = false;
        }
        if (this.hasNext) {
            return string;
        }
        return null;
    }

    public void close() throws IOException {
        this.br.close();
    }

    public List<String[]> readAll() throws IOException {
        ArrayList arrayList = new ArrayList();
        while (this.hasNext) {
            String[] arrstring = this.readNext();
            if (arrstring == null) continue;
            arrayList.add((Object)arrstring);
        }
        return arrayList;
    }

    public String[] readNext() throws IOException {
        String[] arrstring = null;
        do {
            String string = this.getNextLine();
            if (!this.hasNext) {
                return arrstring;
            }
            String[] arrstring2 = this.parser.parseLineMulti(string);
            if (arrstring2.length <= 0) continue;
            if (arrstring == null) {
                arrstring = arrstring2;
                continue;
            }
            String[] arrstring3 = new String[arrstring.length + arrstring2.length];
            System.arraycopy((Object)arrstring, (int)0, (Object)arrstring3, (int)0, (int)arrstring.length);
            System.arraycopy((Object)arrstring2, (int)0, (Object)arrstring3, (int)arrstring.length, (int)arrstring2.length);
            arrstring = arrstring3;
        } while (this.parser.isPending());
        return arrstring;
    }
}

