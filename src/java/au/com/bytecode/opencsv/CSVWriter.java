/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  au.com.bytecode.opencsv.ResultSetHelperService
 *  java.io.Closeable
 *  java.io.IOException
 *  java.io.PrintWriter
 *  java.io.Writer
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.sql.ResultSet
 *  java.sql.SQLException
 *  java.util.Iterator
 *  java.util.List
 */
package au.com.bytecode.opencsv;

import au.com.bytecode.opencsv.ResultSetHelper;
import au.com.bytecode.opencsv.ResultSetHelperService;
import java.io.Closeable;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

public class CSVWriter
implements Closeable {
    public static final char DEFAULT_ESCAPE_CHARACTER = '\"';
    public static final String DEFAULT_LINE_END = "\n";
    public static final char DEFAULT_QUOTE_CHARACTER = '\"';
    public static final char DEFAULT_SEPARATOR = ',';
    public static final int INITIAL_STRING_SIZE = 128;
    public static final char NO_ESCAPE_CHARACTER;
    public static final char NO_QUOTE_CHARACTER;
    private char escapechar;
    private String lineEnd;
    private PrintWriter pw;
    private char quotechar;
    private Writer rawWriter;
    private ResultSetHelper resultService = new ResultSetHelperService();
    private char separator;

    public CSVWriter(Writer writer) {
        this(writer, ',');
    }

    public CSVWriter(Writer writer, char c2) {
        this(writer, c2, '\"');
    }

    public CSVWriter(Writer writer, char c2, char c3) {
        this(writer, c2, c3, '\"');
    }

    public CSVWriter(Writer writer, char c2, char c3, char c4) {
        this(writer, c2, c3, c4, DEFAULT_LINE_END);
    }

    public CSVWriter(Writer writer, char c2, char c3, char c4, String string) {
        this.rawWriter = writer;
        this.pw = new PrintWriter(writer);
        this.separator = c2;
        this.quotechar = c3;
        this.escapechar = c4;
        this.lineEnd = string;
    }

    public CSVWriter(Writer writer, char c2, char c3, String string) {
        this(writer, c2, c3, '\"', string);
    }

    private boolean stringContainsSpecialCharacters(String string) {
        return string.indexOf((int)this.quotechar) != -1 || string.indexOf((int)this.escapechar) != -1;
        {
        }
    }

    public boolean checkError() {
        return this.pw.checkError();
    }

    public void close() throws IOException {
        this.flush();
        this.pw.close();
        this.rawWriter.close();
    }

    public void flush() throws IOException {
        this.pw.flush();
    }

    /*
     * Enabled aggressive block sorting
     */
    protected StringBuilder processLine(String string) {
        StringBuilder stringBuilder = new StringBuilder(128);
        int n2 = 0;
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            char c3 = this.escapechar;
            if (c3 != '\u0000' && c2 == this.quotechar || c3 != '\u0000' && c2 == c3) {
                stringBuilder.append(c3);
            }
            stringBuilder.append(c2);
            ++n2;
        }
        return stringBuilder;
    }

    public void setResultService(ResultSetHelper resultSetHelper) {
        this.resultService = resultSetHelper;
    }

    public void writeAll(ResultSet resultSet, boolean bl) throws SQLException, IOException {
        if (bl) {
            this.writeColumnNames(resultSet);
        }
        while (resultSet.next()) {
            this.writeNext(this.resultService.getColumnValues(resultSet));
        }
    }

    public void writeAll(List<String[]> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            this.writeNext((String[])iterator.next());
        }
    }

    protected void writeColumnNames(ResultSet resultSet) throws SQLException {
        this.writeNext(this.resultService.getColumnNames(resultSet));
    }

    public void writeNext(String[] arrstring) {
        if (arrstring == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder(128);
        for (int i2 = 0; i2 < arrstring.length; ++i2) {
            String string;
            if (i2 != 0) {
                stringBuilder.append(this.separator);
            }
            if ((string = arrstring[i2]) == null) continue;
            char c2 = this.quotechar;
            if (c2 != '\u0000') {
                stringBuilder.append(c2);
            }
            if (this.stringContainsSpecialCharacters(string)) {
                string = this.processLine(string);
            }
            stringBuilder.append((CharSequence)string);
            char c3 = this.quotechar;
            if (c3 == '\u0000') continue;
            stringBuilder.append(c3);
        }
        stringBuilder.append(this.lineEnd);
        this.pw.write(stringBuilder.toString());
    }
}

