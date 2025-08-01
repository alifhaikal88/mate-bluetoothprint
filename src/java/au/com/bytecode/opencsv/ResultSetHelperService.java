/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.io.Reader
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.math.BigDecimal
 *  java.sql.Clob
 *  java.sql.Date
 *  java.sql.ResultSet
 *  java.sql.ResultSetMetaData
 *  java.sql.SQLException
 *  java.sql.Time
 *  java.sql.Timestamp
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Date
 */
package au.com.bytecode.opencsv;

import au.com.bytecode.opencsv.ResultSetHelper;
import java.io.IOException;
import java.io.Reader;
import java.math.BigDecimal;
import java.sql.Clob;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class ResultSetHelperService
implements ResultSetHelper {
    public static final int CLOBBUFFERSIZE = 2048;
    private static final int LONGNVARCHAR = -16;
    private static final int NCHAR = -15;
    private static final int NCLOB = 2011;
    private static final int NVARCHAR = -9;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private String getColumnValue(ResultSet var1_1, int var2_2, int var3_3) throws SQLException, IOException {
        if (var2_2 == -16 || var2_2 == -15 || var2_2 == -9 || var2_2 == -1 || var2_2 == 12) ** GOTO lbl-1000
        if (var2_2 == 16) ** GOTO lbl39
        if (var2_2 == 2000) ** GOTO lbl37
        if (var2_2 == 2005 || var2_2 == 2011) ** GOTO lbl31
        if (var2_2 == -7) ** GOTO lbl37
        if (var2_2 == -6) ** GOTO lbl-1000
        if (var2_2 == -5) ** GOTO lbl26
        switch (var2_2) {
            default: {
                switch (var2_2) {
                    default: {
                        ** break;
                    }
                    case 93: {
                        var4_4 = this.handleTimestamp(var1_1.getTimestamp(var3_3));
                        ** break;
                    }
                    case 92: {
                        var4_4 = this.handleTime(var1_1.getTime(var3_3));
                        ** break;
                    }
                    case 91: 
                }
                var4_4 = this.handleDate(var1_1, var3_3);
                ** break;
lbl22: // 3 sources:
                break;
            }
            case 2: 
            case 3: 
            case 6: 
            case 7: 
            case 8: {
                var4_4 = this.handleBigDecimal(var1_1.getBigDecimal(var3_3));
                break;
            }
lbl26: // 1 sources:
            var4_4 = this.handleLong(var1_1, var3_3);
            break;
            case 4: 
            case 5: lbl-1000: // 2 sources:
            {
                var4_4 = this.handleInteger(var1_1, var3_3);
                break;
            }
lbl31: // 1 sources:
            var5_5 = var1_1.getClob(var3_3);
            if (var5_5 != null) {
                var4_4 = ResultSetHelperService.read(var5_5);
                break;
            }
lbl35: // 3 sources:
            var4_4 = "";
            break;
lbl37: // 2 sources:
            var4_4 = this.handleObject(var1_1.getObject(var3_3));
            break;
lbl39: // 1 sources:
            var4_4 = Boolean.valueOf((boolean)var1_1.getBoolean(var3_3)).toString();
            break;
            case 1: lbl-1000: // 2 sources:
            {
                var4_4 = var1_1.getString(var3_3);
            }
        }
        if (var4_4 != null) return var4_4;
        return "";
    }

    private String handleBigDecimal(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return "";
        }
        return bigDecimal.toString();
    }

    private String handleDate(ResultSet resultSet, int n2) throws SQLException {
        java.sql.Date date = resultSet.getDate(n2);
        if (date != null) {
            return new SimpleDateFormat("dd-MMM-yyyy").format((Date)date);
        }
        return null;
    }

    private String handleInteger(ResultSet resultSet, int n2) throws SQLException {
        int n3 = resultSet.getInt(n2);
        if (resultSet.wasNull()) {
            return "";
        }
        return Integer.toString((int)n3);
    }

    private String handleLong(ResultSet resultSet, int n2) throws SQLException {
        long l2 = resultSet.getLong(n2);
        if (resultSet.wasNull()) {
            return "";
        }
        return Long.toString((long)l2);
    }

    private String handleObject(Object object) {
        if (object == null) {
            return "";
        }
        return String.valueOf((Object)object);
    }

    private String handleTime(Time time) {
        if (time == null) {
            return null;
        }
        return time.toString();
    }

    private String handleTimestamp(Timestamp timestamp) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
        if (timestamp == null) {
            return null;
        }
        return simpleDateFormat.format((Date)timestamp);
    }

    private static String read(Clob clob) throws SQLException, IOException {
        int n2;
        StringBuilder stringBuilder = new StringBuilder((int)clob.length());
        Reader reader = clob.getCharacterStream();
        char[] arrc = new char[2048];
        while ((n2 = reader.read(arrc, 0, 2048)) != -1) {
            stringBuilder.append(arrc, 0, n2);
        }
        return stringBuilder.toString();
    }

    @Override
    public String[] getColumnNames(ResultSet resultSet) throws SQLException {
        ArrayList arrayList = new ArrayList();
        ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
        int n2 = 0;
        while (n2 < resultSetMetaData.getColumnCount()) {
            arrayList.add((Object)resultSetMetaData.getColumnName(++n2));
        }
        return (String[])arrayList.toArray((Object[])new String[arrayList.size()]);
    }

    @Override
    public String[] getColumnValues(ResultSet resultSet) throws SQLException, IOException {
        ArrayList arrayList = new ArrayList();
        ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
        int n2 = 0;
        while (n2 < resultSetMetaData.getColumnCount()) {
            arrayList.add((Object)this.getColumnValue(resultSet, resultSetMetaData.getColumnType(++n2), n2));
        }
        return (String[])arrayList.toArray((Object[])new String[arrayList.size()]);
    }
}

