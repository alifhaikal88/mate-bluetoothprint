/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.sql.ResultSet
 *  java.sql.SQLException
 */
package au.com.bytecode.opencsv;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

public interface ResultSetHelper {
    public String[] getColumnNames(ResultSet var1) throws SQLException;

    public String[] getColumnValues(ResultSet var1) throws SQLException, IOException;
}

