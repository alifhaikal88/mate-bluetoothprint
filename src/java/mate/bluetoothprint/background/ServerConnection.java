/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.io.BufferedReader
 *  java.io.BufferedWriter
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.net.URLEncoder
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint.background;

import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mate.bluetoothprint.background.NameValuePair;
import org.json.JSONException;
import org.json.JSONObject;

public class ServerConnection {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject connectGet(String string2) {
        StringBuffer stringBuffer = new StringBuffer("");
        try {
            String string3;
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(string2).openConnection();
            httpURLConnection.setRequestProperty("User-Agent", "");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(httpURLConnection.getInputStream()));
            while ((string3 = bufferedReader.readLine()) != null) {
                stringBuffer.append(string3);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("chaine ");
            stringBuilder.append((Object)stringBuffer);
            Log.v((String)"SFONT", (String)stringBuilder.toString());
            try {
                return new JSONObject(stringBuffer.toString());
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
                return null;
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject connectGetJSObject(String string2) {
        StringBuffer stringBuffer = new StringBuffer("");
        try {
            String string3;
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(string2).openConnection();
            httpURLConnection.setRequestProperty("User-Agent", "");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(httpURLConnection.getInputStream()));
            while ((string3 = bufferedReader.readLine()) != null) {
                stringBuffer.append(string3);
            }
            try {
                return new JSONObject(stringBuffer.toString());
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
                return null;
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject connectPOST(String string2, List<? extends NameValuePair> list) {
        try {
            String string3;
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(string2).openConnection();
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setRequestMethod("POST");
            boolean bl = true;
            httpURLConnection.setDoInput(bl);
            httpURLConnection.setDoOutput(bl);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter((Writer)new OutputStreamWriter(outputStream, "UTF-8"));
            HashMap hashMap = new HashMap();
            for (NameValuePair nameValuePair : list) {
                hashMap.put((Object)nameValuePair.name, (Object)nameValuePair.value);
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (Map.Entry entry : hashMap.entrySet()) {
                if (bl) {
                    bl = false;
                } else {
                    stringBuilder.append("&");
                }
                stringBuilder.append(URLEncoder.encode((String)((String)entry.getKey()), (String)"UTF-8"));
                stringBuilder.append("=");
                stringBuilder.append(URLEncoder.encode((String)((String)entry.getValue()), (String)"UTF-8"));
            }
            bufferedWriter.write(stringBuilder.toString());
            bufferedWriter.flush();
            outputStream.close();
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(httpURLConnection.getInputStream()));
            StringBuilder stringBuilder2 = new StringBuilder();
            while ((string3 = bufferedReader.readLine()) != null) {
                stringBuilder2.append(string3);
                stringBuilder2.append('\n');
            }
            bufferedReader.close();
            bufferedWriter.close();
            String string4 = stringBuilder2.toString();
            return new JSONObject(string4);
        }
        catch (Exception | JSONException throwable) {
            return null;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public JSONObject connectPostJSON(String var1_1, String var2_2) {
        var3_3 = (HttpURLConnection)new URL(var1_1).openConnection();
        var3_3.setReadTimeout(15000);
        var3_3.setConnectTimeout(15000);
        var3_3.setRequestMethod("POST");
        var3_3.setDoInput(true);
        var3_3.setDoOutput(true);
        try {
            var24_4 = var3_3.getOutputStream();
            var25_5 = new BufferedWriter((Writer)new OutputStreamWriter(var24_4, "UTF-8"));
            var25_5.write(var2_2.toString());
            var25_5.flush();
            var24_4.close();
            ** GOTO lbl22
        }
        catch (Exception var4_6) {
            try {
                var5_7 = new StringBuilder();
                var5_7.append("json exception thrown ");
                var5_7.append(var4_6.getMessage());
                Log.v((String)"scn response", (String)var5_7.toString());
                var4_6.printStackTrace();
lbl22: // 2 sources:
                var9_8 = new StringBuilder();
                var9_8.append(var3_3.getResponseCode());
                var9_8.append("");
                Log.i((String)"scn Response Code", (String)var9_8.toString());
                Log.v((String)"scn response", (String)"go");
                var14_9 = new BufferedReader((Reader)new InputStreamReader(var3_3.getInputStream()));
                var15_10 = new StringBuilder();
                while ((var16_11 = var14_9.readLine()) != null) {
                    var15_10.append(var16_11);
                    var15_10.append('\n');
                }
                Log.v((String)"scn response return", (String)var15_10.toString());
                var14_9.close();
                var20_12 = var15_10.toString();
                Log.v((String)"scn instream", (String)var20_12);
                var22_13 = new JSONObject(var20_12);
                Log.v((String)"scn jsonResponse", (String)var22_13.toString());
                return var22_13;
            }
            catch (Exception | JSONException v0) {
                return null;
            }
        }
    }
}

