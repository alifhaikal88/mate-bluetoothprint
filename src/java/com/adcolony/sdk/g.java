/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.UnsupportedEncodingException
 *  java.lang.IllegalArgumentException
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.charset.Charset
 *  java.util.Map
 *  java.util.zip.DataFormatException
 *  java.util.zip.Deflater
 *  java.util.zip.Inflater
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.DefaultConstructorMarker
 */
package com.adcolony.sdk;

import com.adcolony.sdk.h;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class g {
    public static final a e = new a(null);
    private static final Map<String, String> f;
    private final String a;
    private final String b;
    private final String c;
    private final String d;

    static {
        Pair[] arrpair = new Pair[]{TuplesKt.to((Object)"default", (Object)"truefalse"), TuplesKt.to((Object)"la-req-01", (Object)"\"iphoneos\"ipados\"cell\"tablet\"{\"carrier_name\":\",\"data_path\":\",\"device_api\":,\"screen_width\":,\"screen_height\":,\"display_dpi\":,\"device_type\":\"phone\",\"locale_language_code\":\",\"ln\":\",\"locale_country_code\":\",\"locale\":\",\"mac_address\":\"\",\"manufacturer\":\",\"device_brand\":\",\"media_path\":\",\"temp_storage_path\":\",\"memory_class\":,\"memory_used_mb\":,\"model\":\",\"device_model\":\",\"sdk_type\":\"android_native\",\"sdk_version\":\"4.\",\"network_type\":\"wifi\",\"os_version\":\",\"os_name\":\"android\",\"platform\":\"android\",\"arch\":\",\"user_id\":\"\",\"app_id\":\",\"app_bundle_name\":\",\"app_bundle_version\":\",\"battery_level\":1,\"cell_service_country_code\":\",\"timezone_ietf\":\",\"timezone_gmt_m\":,\"timezone_dst_m\":,\"controller_version\":\"3.\",\"current_orientation\":0,\"cleartext_permitted\":true,\"density\":,\"dark_mode\":false,\"available_stores\":[],\"advertiser_id\":\",\"limit_tracking\":false,\"adc_alt_id\":\"}"), TuplesKt.to((Object)"la-res-01", (Object)"{\"controller\":{\"url\":\"https://adc-ad-assets.adtilt.com/launch/__controllers__/4.0.0/controller.js\",\"sha1\":,\"version\":\"3.\"},\"libraries\":[],\"item\":0,\"logging\":{\"log_private\":false,\"send_level\":1,\"enable_crash_reporting\":false,\"print_level\":3,\"report_interval_ms\":5000},\"metadata\":{\"controller_heartbeat_interval\":300000,\"controller_heartbeat_timeout\":15000,\"ad_request_timeout\":20000,\"iab_url\":\"https://adc-ad-assets.adtilt.com/launch/__libs__/omsdk/omsdk-v1.js\",\"odt_config\":{\"version\":,\"streams\":[{\"stream\":\"events\",\"request_types\":[\"start\",\"html5_interaction\",\"in_video_engagement\",\"download\",\"info\",\"viewable_impression\",\"complete\",\"skip\",\"continue\",\"midpoint\",\"first_quartile\",\"third_quartile\",\"reward_v4vc\"configure\"session_start\",\"session_end\",\"session_resume\",\"session_pause\"]\"table_name\"max_rows\": GROUP BY ]},\"calculate_odt_timeout\":500,\"async_odt_query\":false},\"status\":\"success\",\"pie\":\"}")};
        f = MapsKt.mutableMapOf((Pair[])arrpair);
    }

    public g(String string2, String string3, String string4, String string5) {
        this.a = string2;
        this.b = string3;
        this.c = string4;
        this.d = string5;
    }

    @JvmStatic
    public static final g a(String string2, String string3) {
        return e.a(string2, string3);
    }

    @JvmStatic
    public static final void a(Map<String, String> map) {
        e.a(map);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final byte[] a(byte[] arrby, String string2) throws UnsupportedEncodingException {
        byte[] arrby2;
        Deflater deflater = new Deflater();
        Charset charset = h.a;
        if (string2 == null) throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        deflater.setDictionary(string2.getBytes(charset));
        deflater.setInput(arrby);
        deflater.finish();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] arrby3 = new byte[512];
            while (!deflater.finished()) {
                byteArrayOutputStream.write(arrby3, 0, deflater.deflate(arrby3));
            }
            arrby2 = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable) {
            try {
                throw throwable;
            }
            catch (Throwable throwable2) {
                CloseableKt.closeFinally((Closeable)byteArrayOutputStream, (Throwable)throwable);
                throw throwable2;
            }
        }
        try {
            CloseableKt.closeFinally((Closeable)byteArrayOutputStream, null);
            return arrby2;
        }
        finally {
            deflater.end();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final String b(byte[] arrby, String string2) throws DataFormatException, UnsupportedEncodingException, IllegalArgumentException {
        String string3;
        Inflater inflater = new Inflater();
        inflater.setInput(arrby);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] arrby2 = new byte[512];
            while (!inflater.finished()) {
                byteArrayOutputStream.write(arrby2, 0, inflater.inflate(arrby2));
                if (!inflater.needsDictionary()) continue;
                Charset charset = h.a;
                if (string2 == null) throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                inflater.setDictionary(string2.getBytes(charset));
            }
            string3 = new String(byteArrayOutputStream.toByteArray(), h.a);
        }
        catch (Throwable throwable) {
            try {
                throw throwable;
            }
            catch (Throwable throwable2) {
                CloseableKt.closeFinally((Closeable)byteArrayOutputStream, (Throwable)throwable);
                throw throwable2;
            }
        }
        try {
            CloseableKt.closeFinally((Closeable)byteArrayOutputStream, null);
            return string3;
        }
        finally {
            inflater.end();
        }
    }

    public final byte[] a(String string2) throws UnsupportedEncodingException {
        return this.a(string2.getBytes(h.a));
    }

    public final byte[] a(byte[] arrby) throws UnsupportedEncodingException {
        return this.a(arrby, this.c);
    }

    public final String b() {
        return this.a;
    }

    public final String b(byte[] arrby) throws DataFormatException, UnsupportedEncodingException, IllegalArgumentException {
        return this.b(arrby, this.d);
    }

    public final String c() {
        return this.b;
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @JvmStatic
        public final g a(String string2, String string3) {
            Map<String, String> map;
            if (string2 == null) return null;
            if (string3 == null) {
                return null;
            }
            Map<String, String> map2 = map = this.a();
            synchronized (map2) {
                a a2 = g.e;
                if (!a2.a().containsKey((Object)string2)) {
                    string2 = "default";
                }
                if (a2.a().containsKey((Object)string3)) return new g(string2, string3, (String)a2.a().get((Object)string2), (String)a2.a().get((Object)string3));
                string3 = "default";
                return new g(string2, string3, (String)a2.a().get((Object)string2), (String)a2.a().get((Object)string3));
            }
        }

        public final Map<String, String> a() {
            return f;
        }

        @JvmStatic
        public final void a(Map<String, String> map) {
            Map<String, String> map2;
            Map<String, String> map3 = map2 = this.a();
            synchronized (map3) {
                g.e.a().putAll(map);
                return;
            }
        }
    }

}

