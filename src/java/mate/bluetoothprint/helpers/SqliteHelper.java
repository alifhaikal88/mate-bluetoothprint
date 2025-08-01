/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.database.sqlite.SQLiteDatabase$CursorFactory
 *  android.database.sqlite.SQLiteOpenHelper
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Field
 */
package mate.bluetoothprint.helpers;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.lang.reflect.Field;
import mate.bluetoothprint.helpers.MyHelper;

public class SqliteHelper
extends SQLiteOpenHelper {
    Context ctx;

    public SqliteHelper(Context context) {
        super(context, "bluetoothprint", null, 24);
        this.ctx = context;
    }

    private void sortEntries(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = sQLiteDatabase.rawQuery("SELECT _id FROM savedlist", null);
        if (cursor.moveToFirst()) {
            int n = 1;
            do {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE savedlist SET sort=");
                stringBuilder.append(n);
                stringBuilder.append(" WHERE _id=");
                stringBuilder.append(cursor.getInt(0));
                sQLiteDatabase.execSQL(stringBuilder.toString());
                ++n;
            } while (cursor.moveToNext());
        }
        cursor.close();
    }

    public int getPlatformVersion() {
        try {
            Field field = Class.forName((String)"android.os.Build$VERSION").getField("SDK_INT");
            int n = field.getInt((Object)field);
            return n;
        }
        catch (Exception exception) {
            return 1;
        }
    }

    public boolean isFieldExist(SQLiteDatabase sQLiteDatabase, String string, String string2) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SELECT ");
            stringBuilder.append(string2);
            stringBuilder.append(" FROM ");
            stringBuilder.append(string);
            sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS tabentries (_id integer PRIMARY KEY AUTOINCREMENT, boldstatus integer, type integer, content text, align integer, qrsize integer, filepath text, sort integer, htmlcontent text)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS savedlist (_id integer PRIMARY KEY AUTOINCREMENT, name VARCHAR, type integer, icontype integer, iconfilepath VARCHAR, entriescount integer, sort integer, categoryid integer, source integer)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS savedentries (_id integer PRIMARY KEY AUTOINCREMENT, savedlistid integer, boldstatus integer, underlinestatus integer, type integer, content text, htmlcontent text, htmlcontentpresent integer, align integer, qrsize integer, filepath text, sort integer, codepagenumber integer, enocding VARCHAR, isrtl integer, imgcontent text, htmleditable integer, FOREIGN KEY(savedlistid) REFERENCES savedlist(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS savedimagesfromweb (_id integer PRIMARY KEY AUTOINCREMENT, serverpath text, sdcardpath text)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS rtltoltrcontent (_id integer PRIMARY KEY AUTOINCREMENT, entriesid integer, content text, FOREIGN KEY(entriesid) REFERENCES savedentries(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS filecontents (_id integer PRIMARY KEY AUTOINCREMENT, savedentryid integer, type integer, content text, FOREIGN KEY(savedentryid) REFERENCES savedentries(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS myfonts (_id integer PRIMARY KEY AUTOINCREMENT, favorites integer, fonttype integer, language VARCHAR, filepath VARCHAR)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shortcodestext (_id integer PRIMARY KEY AUTOINCREMENT, code VARCHAR, length integer)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shortcodesamount (_id integer PRIMARY KEY AUTOINCREMENT, entrytype integer, numbertype integer, code VARCHAR, length integer, format integer, formula VARCHAR)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shortcodevalues (_id integer PRIMARY KEY AUTOINCREMENT, savedlistid integer, entrytype integer, code VARCHAR, value text, UNIQUE(code, value) ON CONFLICT REPLACE, FOREIGN KEY(savedlistid) REFERENCES savedlist(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS lastshortcodevalues (_id integer PRIMARY KEY AUTOINCREMENT, savedlistid integer, content text, FOREIGN KEY(savedlistid) REFERENCES savedlist(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS prints (_id integer PRIMARY KEY AUTOINCREMENT, listid integer, count integer, date_created VARCHAR)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS preferences (_id integer PRIMARY KEY AUTOINCREMENT,type integer,mykey VARCHAR,value text)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS categories (_id integer PRIMARY KEY AUTOINCREMENT,name VARCHAR unique)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS track_session (_id integer PRIMARY KEY AUTOINCREMENT, content text)");
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int n, int n2) {
        MyHelper.showDialog(this.ctx, "Error", "Please install latest version from play store");
    }

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        if (!sQLiteDatabase.isReadOnly()) {
            sQLiteDatabase.execSQL("PRAGMA foreign_keys=ON;");
        }
        if (this.getPlatformVersion() > 27) {
            sQLiteDatabase.disableWriteAheadLogging();
        }
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int n, int n2) {
        if (n < 2) {
            sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN align integer");
        }
        if (n < 3) {
            sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN filepath text");
        }
        if (n < 4) {
            sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN qrsize integer");
        }
        if (n < 5) {
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN align integer");
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN filepath text");
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN qrsize integer");
        }
        if (n < 6) {
            sQLiteDatabase.execSQL("ALTER TABLE tabentries ADD COLUMN align integer");
            sQLiteDatabase.execSQL("ALTER TABLE tabentries ADD COLUMN filepath text");
            sQLiteDatabase.execSQL("ALTER TABLE tabentries ADD COLUMN qrsize integer");
        }
        if (n < 7) {
            sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN htmlcontentpresent integer");
            sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN htmlcontent text");
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN htmlcontentpresent integer");
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN htmlcontent text");
            sQLiteDatabase.execSQL("ALTER TABLE tabentries ADD COLUMN htmlcontent text");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS savedimagesfromweb (_id integer PRIMARY KEY AUTOINCREMENT, serverpath text, sdcardpath text)");
        }
        if (n < 8) {
            sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN underlinestatus integer");
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN underlinestatus integer");
        }
        if (n < 9) {
            sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN codepagenumber integer");
            sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN enocding VARCHAR");
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN codepagenumber integer");
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN enocding VARCHAR");
        }
        if (n < 10) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS rtltoltrcontent (_id integer PRIMARY KEY AUTOINCREMENT, entriesid integer, content text, FOREIGN KEY(entriesid) REFERENCES entries(_id) ON DELETE CASCADE)");
            if (!this.isFieldExist(sQLiteDatabase, "entries", "isrtl")) {
                sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN isrtl integer");
            }
        }
        if (n < 11) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS advertisements (_id integer PRIMARY KEY AUTOINCREMENT, format integer, active integer, adgroup integer, nofill integer DEFAULT 0, rank integer DEFAULT 0, adcode VARCHAR, placementid VARCHAR, requestssent integer DEFAULT 0,matchedrequests integer DEFAULT 0)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS advertisemententries (_id integer PRIMARY KEY AUTOINCREMENT, adcode VARCHAR, placementid VARCHAR, requestssent integer DEFAULT 0,matchedrequests integer DEFAULT 0, date_created VARCHAR)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS advertisementfills (_id integer PRIMARY KEY AUTOINCREMENT, format integer, requestssent integer DEFAULT 0, round1fill integer DEFAULT 0, round2fill integer DEFAULT 0, round3fill integer DEFAULT 0, date_created VARCHAR)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS myfonts (_id integer PRIMARY KEY AUTOINCREMENT, status integer, favorites integer, fonttype integer, language VARCHAR, serverid integer, filepath VARCHAR)");
            if (!this.isFieldExist(sQLiteDatabase, "savedentries", "isrtl")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN isrtl integer");
            }
            if (!this.isFieldExist(sQLiteDatabase, "entries", "textspecialttributes")) {
                sQLiteDatabase.execSQL("ALTER TABLE entries ADD COLUMN textspecialttributes VARCHAR");
            }
            if (!this.isFieldExist(sQLiteDatabase, "savedentries", "textspecialttributes")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN textspecialttributes VARCHAR");
            }
        }
        if (n < 12) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS adentries (_id integer PRIMARY KEY AUTOINCREMENT, format integer, subformat integer, adcode VARCHAR, placementid VARCHAR, requestssent integer DEFAULT 0,matchedrequests integer DEFAULT 0,impressions integer DEFAULT 0,clicks integer DEFAULT 0, date_created VARCHAR)");
        }
        if (n < 13) {
            if (!this.isFieldExist(sQLiteDatabase, "savedentries", "htmleditable")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN htmleditable integer");
            }
            MyHelper.resetTablesForTemplates(sQLiteDatabase);
            if (!this.isFieldExist(sQLiteDatabase, "savedlist", "icontype")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedlist ADD COLUMN icontype integer");
            }
            if (!this.isFieldExist(sQLiteDatabase, "savedlist", "iconfilepath")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedlist ADD COLUMN iconfilepath VARCHAR");
            }
            if (!this.isFieldExist(sQLiteDatabase, "savedlist", "entriescount")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedlist ADD COLUMN entriescount integer");
            }
        }
        if (n < 14) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shortcodestext (_id integer PRIMARY KEY AUTOINCREMENT, code VARCHAR, length integer)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shortcodesamount (_id integer PRIMARY KEY AUTOINCREMENT, entrytype integer, numbertype integer, code VARCHAR, length integer, format integer, formula VARCHAR)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shortcodevalues (_id integer PRIMARY KEY AUTOINCREMENT, savedlistid integer, type integer, entrytype integer, code VARCHAR, value text, FOREIGN KEY(savedlistid) REFERENCES savedlist(_id) ON DELETE CASCADE)");
        }
        if (n < 15) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS shortcodevalues");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shortcodevalues (_id integer PRIMARY KEY AUTOINCREMENT, savedlistid integer, type integer, entrytype integer, code VARCHAR, value text, UNIQUE(type, code, value) ON CONFLICT REPLACE, FOREIGN KEY(savedlistid) REFERENCES savedlist(_id) ON DELETE CASCADE)");
        }
        if (n < 16) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS prints (_id integer PRIMARY KEY AUTOINCREMENT, listid integer, count integer, date_created VARCHAR)");
        }
        if (n < 17) {
            if (!this.isFieldExist(sQLiteDatabase, "savedentries", "imgcontent")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN imgcontent text");
            }
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS preferences (_id integer PRIMARY KEY AUTOINCREMENT,type integer,mykey VARCHAR,value text)");
            if (!this.isFieldExist(sQLiteDatabase, "savedlist", "sort")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedlist ADD COLUMN sort integer");
                this.sortEntries(sQLiteDatabase);
            }
            if (!this.isFieldExist(sQLiteDatabase, "savedlist", "categoryid")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedlist ADD COLUMN categoryid integer");
            }
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS categories (_id integer PRIMARY KEY AUTOINCREMENT,name VARCHAR unique)");
        }
        if (n < 18) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS filecontents (_id integer PRIMARY KEY AUTOINCREMENT, savedentryid integer, type integer, content text, FOREIGN KEY(savedentryid) REFERENCES savedentries(_id) ON DELETE CASCADE)");
        }
        if (n < 19) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS savedlist (_id integer PRIMARY KEY AUTOINCREMENT, name VARCHAR, icontype integer, iconfilepath VARCHAR, entriescount integer, sort integer, categoryid integer)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS savedentries (_id integer PRIMARY KEY AUTOINCREMENT, savedlistid integer, boldstatus integer, underlinestatus integer, type integer, content text, htmlcontent text, htmlcontentpresent integer, align integer, qrsize integer, filepath text, sort integer, codepagenumber integer, enocding VARCHAR, isrtl integer, textspecialttributes VARCHAR, imgcontent text, FOREIGN KEY(savedlistid) REFERENCES savedlist(_id) ON DELETE CASCADE)");
            if (!this.isFieldExist(sQLiteDatabase, "savedlist", "sort")) {
                sQLiteDatabase.execSQL("ALTER TABLE savedlist ADD COLUMN sort integer");
                this.sortEntries(sQLiteDatabase);
            }
        }
        if (n < 20 && !this.isFieldExist(sQLiteDatabase, "savedentries", "htmleditable")) {
            sQLiteDatabase.execSQL("ALTER TABLE savedentries ADD COLUMN htmleditable integer");
        }
        if (n < 21 && !this.isFieldExist(sQLiteDatabase, "savedlist", "type")) {
            sQLiteDatabase.execSQL("ALTER TABLE savedlist ADD COLUMN type integer");
        }
        if (n < 22) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS lastshortcodevalues (_id integer PRIMARY KEY AUTOINCREMENT, savedlistid integer, content text, FOREIGN KEY(savedlistid) REFERENCES savedlist(_id) ON DELETE CASCADE)");
        }
        if (n < 23 && !this.isFieldExist(sQLiteDatabase, "savedlist", "source")) {
            sQLiteDatabase.execSQL("ALTER TABLE savedlist ADD COLUMN source integer");
        }
        if (n < 24) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS track_session (_id integer PRIMARY KEY AUTOINCREMENT, content text)");
        }
    }
}

