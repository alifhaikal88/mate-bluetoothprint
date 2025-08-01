/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.preference.PreferenceManager
 *  androidx.multidex.MultiDexApplication
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.Locale
 */
package mate.bluetoothprint.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.multidex.MultiDexApplication;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import mate.bluetoothprint.helpers.MyHelper;

public class Session
extends MultiDexApplication {
    public static int add = 0;
    public static int clone = 3;
    public static int crop_text_ocr = 0;
    static SimpleDateFormat dateFormat;
    static SimpleDateFormat dateTimeFormat;
    public static int delete = 2;
    static ArrayList<Entries> entries;
    public static int imageFromCamera = 1;
    public static int imageFromGallery = 0;
    static ArrayList<ImageProperties> imageProperties;
    public static int modify = 1;
    public static int pdf_pages = 0;
    private static SharedPreferences pref;
    static int preview = 0;
    static ArrayList<Prints> prints;
    static ArrayList<Purchase> purchases;
    public static int receiptBrowserPrint = 4;
    public static int receiptIntentPrint = 3;
    public static int receiptNormal = 0;
    public static int receiptRichTextOCR = 2;
    public static int receiptShared = 1;
    static ArrayList<Receipts> receipts;
    public static int share = 4;
    static String shared_content_source = "";
    public static int shared_content_type = 0;
    public static int shared_print_asimage = 0;
    public static int shared_print_astext = 0;
    public static int shared_print_bitmap = 0;
    public static int shared_print_withtemplate = 0;
    static ArrayList<ShortCodes> shortCodes;
    static String startTime = "";
    static int stats_check = 0;
    public static int tab_data_advanced = 1;
    public static int tab_data_simple;
    public static int text_ocr_option;
    public static int text_ocr_type;
    public static boolean trackData;
    static ArrayList<Virality> viralities;

    static {
        prints = new ArrayList();
        entries = new ArrayList();
        purchases = new ArrayList();
        shortCodes = new ArrayList();
        receipts = new ArrayList();
        viralities = new ArrayList();
        imageProperties = new ArrayList();
        dateTimeFormat = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss", Locale.ENGLISH);
        dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        trackData = false;
    }

    static /* synthetic */ SharedPreferences access$000() {
        return pref;
    }

    public static void addShortCode(int n, int n2, String string, String string2) {
        if (!trackData) {
            return;
        }
        ArrayList<ShortCodes> arrayList = shortCodes;
        ShortCodes shortCodes = new ShortCodes(n, n2, string, string2);
        arrayList.add((Object)shortCodes);
    }

    public static void barcodeEntry(int n, int n2, int n3, int n4) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.receipt = n;
        entries.type = 7;
        entries.action_taken = n2;
        entries.barcode_type = n3;
        entries.align = n4;
        Session.entries.add((Object)entries);
    }

    public static void close(Context context) {
        if (!trackData) {
            return;
        }
        new Thread(new Runnable(){
            static final /* synthetic */ boolean $assertionsDisabled;

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl269.1 : ILOAD : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
                // org.benf.cfr.reader.b.a(Driver.java:128)
                // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
                // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
                // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
                // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
                // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
                // java.lang.Thread.run(Thread.java:929)
                throw new IllegalStateException("Decompilation failed");
            }
        }).start();
    }

    public static int getDaysDifference(Date date, Date date2) {
        if (date != null && date2 != null) {
            return (int)Math.abs((long)(date2.getTime() - date.getTime())) / 86400000;
        }
        return 0;
    }

    public static void horizontalLineEntry(int n, int n2, String string) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.receipt = n;
        entries.type = 15;
        entries.action_taken = n2;
        entries.horizontal_line_char = string;
        Session.entries.add((Object)entries);
    }

    public static void imageEntry(int n, int n2, int n3) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.receipt = n;
        entries.type = 3;
        entries.action_taken = n2;
        entries.image_taken = n3;
        Session.entries.add((Object)entries);
    }

    public static void imageProperties(int n, final int n2, final int n3, final int n4, final int n5) {
        if (!trackData) {
            return;
        }
        Runnable runnable = new Runnable(){

            public void run() {
                boolean bl = false;
                for (int i = 0; i < Session.imageProperties.size(); ++i) {
                    if (((ImageProperties)Session.imageProperties.get(i)).type != val$type || ((ImageProperties)Session.imageProperties.get(i)).resize != n2 || ((ImageProperties)Session.imageProperties.get(i)).compress != n3 || ((ImageProperties)Session.imageProperties.get(i)).align != n4 || ((ImageProperties)Session.imageProperties.get(i)).effect != n5) continue;
                    ImageProperties.access$4108((ImageProperties)Session.imageProperties.get(i));
                    bl = true;
                }
                if (!bl) {
                    ArrayList<ImageProperties> arrayList = Session.imageProperties;
                    ImageProperties imageProperties = new ImageProperties(val$type, 1, n2, n3, n4, n5);
                    arrayList.add((Object)imageProperties);
                }
            }
        };
        new Thread(runnable).start();
    }

    public static void leftRightLineEntry(int n, int n2, int n3, int n4) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.receipt = Session.receiptNormal;
        entries.type = 16;
        entries.action_taken = n;
        entries.bold = n2;
        entries.justify = n3;
        entries.format = n4;
        Session.entries.add((Object)entries);
    }

    public static void otherEntry(int n, int n2) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.receipt = Session.receiptNormal;
        entries.type = n2;
        entries.action_taken = n;
        Session.entries.add((Object)entries);
    }

    public static void preview() {
        if (!trackData) {
            return;
        }
        preview = 1 + preview;
    }

    public static void prints(final int n, final int n2, int n3, final int n4) {
        if (!trackData) {
            return;
        }
        new Thread(new Runnable(){

            public void run() {
                boolean bl;
                int n3 = 0;
                do {
                    int n22 = Session.prints.size();
                    bl = false;
                    if (n3 >= n22) break;
                    if (val$width == ((Prints)Session.prints.get(n3)).width && n4 == ((Prints)Session.prints.get(n3)).codepage && n2 == ((Prints)Session.prints.get(n3)).receipt_type) {
                        if (n == 1) {
                            Prints.access$808((Prints)Session.prints.get(n3));
                        } else {
                            Prints.access$908((Prints)Session.prints.get(n3));
                        }
                        bl = true;
                        break;
                    }
                    ++n3;
                } while (true);
                if (!bl) {
                    ArrayList<Prints> arrayList = Session.prints;
                    Prints prints = new Prints(n, n2, val$width, n4);
                    arrayList.add((Object)prints);
                }
            }
        }).start();
    }

    public static void purchase(String string, int n) {
        if (!trackData) {
            return;
        }
        purchases.add((Object)new Purchase(string, n));
    }

    public static void qrCodeEntry(int n, int n2, int n3) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.receipt = n;
        entries.type = 5;
        entries.action_taken = n2;
        entries.align = n3;
        Session.entries.add((Object)entries);
    }

    public static void receipt(int n, int n2) {
        boolean bl;
        if (!trackData) {
            return;
        }
        int n3 = 0;
        do {
            int n4 = receipts.size();
            bl = false;
            if (n3 >= n4) break;
            if (((Receipts)receipts.get(n3)).type == n && ((Receipts)receipts.get(n3)).action == n2) {
                Receipts.access$308((Receipts)receipts.get(n3));
                bl = true;
                break;
            }
            ++n3;
        } while (true);
        if (!bl) {
            receipts.add((Object)new Receipts(n, n2, 1));
        }
    }

    public static void setAutoTextSpecial(int n) {
        if (!trackData) {
            return;
        }
        for (int i = 0; i < entries.size(); ++i) {
            if (((Entries)entries.get(i)).id != n) continue;
            ((Entries)entries.get(i)).auto_text_special = 1;
            return;
        }
    }

    public static void setEncode(int n, String string, int n2) {
        if (!trackData) {
            return;
        }
        for (int i = 0; i < entries.size(); ++i) {
            if (((Entries)entries.get(i)).id != n) continue;
            ((Entries)entries.get(i)).encode = string;
            ((Entries)entries.get(i)).encode_type = n2;
            return;
        }
    }

    public static void setLanguageCode(int n, String string) {
        for (int i = 0; i < entries.size(); ++i) {
            if (((Entries)entries.get(i)).id != n) continue;
            ((Entries)entries.get(i)).language = string;
            return;
        }
    }

    public static void setPDFPages(int n) {
        if (!trackData) {
            return;
        }
        pdf_pages = n;
    }

    public static void setShownNoCodepage(int n) {
        if (!trackData) {
            return;
        }
        for (int i = 0; i < entries.size(); ++i) {
            if (((Entries)entries.get(i)).id != n) continue;
            ((Entries)entries.get(i)).shown_no_codepage = 1;
            return;
        }
    }

    public static void sharedContentPrints(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (!trackData) {
            return;
        }
        Session.prints(n, receiptShared, n2, n3);
        shared_print_bitmap = n4 + shared_print_bitmap;
        shared_print_astext = n5 + shared_print_astext;
        shared_print_asimage = n6 + shared_print_asimage;
        shared_print_withtemplate = n7 + shared_print_withtemplate;
    }

    public static void shared_content(String string, int n) {
        if (!trackData) {
            return;
        }
        shared_content_type = n;
        shared_content_source = string;
    }

    public static void start(Context context) {
        SharedPreferences sharedPreferences;
        pref = sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)context);
        String string = sharedPreferences.getString("track_data", "0");
        boolean bl = pref.getBoolean("track_eligible", false);
        if (string.equals((Object)"1") && bl) {
            trackData = true;
            startTime = dateTimeFormat.format((Object)new Date().getTime());
            preview = 0;
            stats_check = 0;
            prints.clear();
            entries.clear();
            purchases.clear();
            shortCodes.clear();
            receipts.clear();
            viralities.clear();
            imageProperties.clear();
        }
    }

    public static void statsChecked() {
        if (!trackData) {
            return;
        }
        stats_check = 1 + stats_check;
    }

    public static void tabularEntry(int n, int n2) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.receipt = Session.receiptNormal;
        entries.type = 17;
        entries.tab_data_type = n2;
        entries.action_taken = n;
        Session.entries.add((Object)entries);
    }

    public static void textEntry(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.id = n2;
        entries.receipt = n;
        entries.action_taken = n3;
        entries.type = 0;
        entries.format = n4;
        entries.bold = n5;
        entries.underline = n6;
        entries.align = n7;
        entries.void2text = n8;
        Session.entries.add((Object)entries);
    }

    public static void textOCR(int n, int n2, int n3) {
        if (!trackData) {
            return;
        }
        text_ocr_type = n;
        text_ocr_option = n2;
        crop_text_ocr = n3;
    }

    public static void textSpecialEntry(int n, int n2, int n3, int n4, int n5, int n6, int n7, String string, int n8, int n9, int n10) {
        if (!trackData) {
            return;
        }
        Entries entries = new Entries();
        entries.receipt = n;
        entries.id = n2;
        entries.type = 14;
        entries.void2text = n4;
        entries.bold = n5;
        entries.underline = n6;
        entries.align = n7;
        entries.font = string;
        entries.font_size = n8;
        entries.border = n9;
        entries.rotate = n10;
        entries.action_taken = n3;
        Session.entries.add((Object)entries);
    }

    public static String virality(String string) {
        if (!trackData) {
            return "";
        }
        String string2 = MyHelper.getRandomString(6);
        Virality virality = new Virality();
        virality.shown = string;
        virality.vId = string2;
        viralities.add((Object)virality);
        return string2;
    }

    public static void virality(String string, float f) {
        if (!trackData) {
            return;
        }
        for (int i = 0; i < viralities.size(); ++i) {
            if (!((Virality)viralities.get(i)).vId.equals((Object)string)) continue;
            ((Virality)Session.viralities.get((int)i)).rating = f;
            return;
        }
    }

    public static void viralityAction(String string, int n, int n2) {
        if (!trackData) {
            return;
        }
        for (int i = 0; i < viralities.size(); ++i) {
            if (!((Virality)viralities.get(i)).vId.equals((Object)string)) continue;
            ((Virality)viralities.get(i)).rating_shown = n;
            ((Virality)viralities.get(i)).contact_shown = n2;
            return;
        }
    }

    public static void viralityAction1(String string, int n, int n2) {
        if (!trackData) {
            return;
        }
        for (int i = 0; i < viralities.size(); ++i) {
            if (!((Virality)viralities.get(i)).vId.equals((Object)string)) continue;
            ((Virality)viralities.get(i)).rated = n2;
            ((Virality)viralities.get(i)).shared = n;
            return;
        }
    }

    private static class Entries {
        private int action_taken;
        private int align;
        private int auto_text_special = 0;
        private int barcode_type;
        private int bold;
        private int border;
        private String encode = "";
        private int encode_type = 0;
        private String font = "";
        private int font_size;
        private int format;
        private String horizontal_line_char;
        private int id;
        private int image_taken;
        private int justify;
        private String language;
        private int receipt;
        private int rotate = 0;
        private String sc_amount;
        private String sc_calculated_amount;
        private String sc_calculated_formula;
        private String sc_predefined;
        private String sc_text;
        private int shown_no_codepage = 0;
        private int tab_data_type;
        private int text_type;
        private int type;
        private int underline;
        private int void2text;

        private Entries() {
        }
    }

    private static class ImageProperties {
        private int align;
        private int compress;
        private int count;
        private int effect;
        private int resize;
        private int type;

        private ImageProperties(int n, int n2, int n3, int n4, int n5, int n6) {
            this.type = n;
            this.count = n2;
            this.resize = n3;
            this.compress = n4;
            this.align = n5;
            this.effect = n6;
        }

        static /* synthetic */ int access$4108(ImageProperties imageProperties) {
            int n = imageProperties.count;
            imageProperties.count = n + 1;
            return n;
        }
    }

    private static class Prints {
        private int bluetooth_print = 0;
        private final int codepage;
        private final int receipt_type;
        private int usb_print = 0;
        private final int width;

        private Prints(int n, int n2, int n3, int n4) {
            if (n == 1) {
                this.usb_print = 0 + 1;
            } else {
                this.bluetooth_print = 0 + 1;
            }
            this.receipt_type = n2;
            this.width = n3;
            this.codepage = n4;
        }

        static /* synthetic */ int access$808(Prints prints) {
            int n = prints.usb_print;
            prints.usb_print = n + 1;
            return n;
        }

        static /* synthetic */ int access$908(Prints prints) {
            int n = prints.bluetooth_print;
            prints.bluetooth_print = n + 1;
            return n;
        }
    }

    private static class Purchase {
        String sku;
        int status;

        private Purchase(String string, int n) {
            this.sku = string;
            this.status = n;
        }
    }

    private static class Receipts {
        private int action;
        private int count = 0;
        private int type = 0;

        private Receipts(int n, int n2, int n3) {
            this.type = n;
            this.action = n2;
            this.count = n3;
        }

        static /* synthetic */ int access$308(Receipts receipts) {
            int n = receipts.count;
            receipts.count = n + 1;
            return n;
        }
    }

    private static class ShortCodes {
        private int action;
        private String code;
        private String formula;
        private int sc_type;

        private ShortCodes(int n, int n2, String string, String string2) {
            this.action = n;
            this.sc_type = n2;
            this.code = string;
            this.formula = string2;
        }
    }

    private static class Virality {
        private int contact_shown = 0;
        private int rated = 0;
        float rating = 0.0f;
        private int rating_shown = 0;
        private int shared = 0;
        private String shown;
        private String vId;

        private Virality() {
        }
    }

}

