/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedWriter
 *  java.io.File
 *  java.io.FileFilter
 *  java.io.FileWriter
 *  java.io.IOException
 *  java.io.Writer
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Comparator
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 */
package com.splunk.mint;

import com.splunk.mint.DataSaverResponse;
import com.splunk.mint.Logger;
import com.splunk.mint.Mint;
import com.splunk.mint.MintCallback;
import com.splunk.mint.MintUrls;
import com.splunk.mint.NetSender;
import com.splunk.mint.NetSenderResponse;
import com.splunk.mint.Properties;
import com.splunk.mint.SequentialExecutor;
import com.splunk.mint.SplunkFileFilter;
import com.splunk.mint.Utils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

class DataSaver {
    private static final String LAST_SAVED_NAME = "/Mint-lastsavedfile";
    private static final int MAX_FILES = 3;
    private static final int MAX_FILE_SIZE = 143360;
    private static final SequentialExecutor executor = new SequentialExecutor();

    private DataSaver() {
    }

    static /* synthetic */ String access$100() {
        return DataSaver.getLastSavedName();
    }

    static /* synthetic */ void access$200() {
        DataSaver.deleteOldFiles();
    }

    static /* synthetic */ void access$300(String string2) {
        DataSaver.saveLastSavedName(string2);
    }

    private static void deleteOldFiles() {
        Object[] arrobject = new File(Properties.FILES_PATH).listFiles((FileFilter)SplunkFileFilter.getInstance());
        if (arrobject != null) {
            if (arrobject.length <= 3) {
                return;
            }
            Arrays.sort((Object[])arrobject, (Comparator)new Comparator<File>(){

                public int compare(File file, File file2) {
                    return Long.valueOf((long)file.lastModified()).compareTo(Long.valueOf((long)file2.lastModified()));
                }
            });
            int n = arrobject.length - 3;
            for (int i = 0; i < n; ++i) {
                arrobject[i].delete();
            }
        }
    }

    public static void flush() {
        executor.getExecutor().submit(new Runnable(){

            public void run() {
                DataSaver.flushInternal();
            }
        });
    }

    private static void flushInternal() {
        File[] arrfile;
        if (!Utils.allowedToSendData()) {
            Logger.logInfo("You have enabled the FlushOnlyOverWiFi option and there is no WiFi connection, data will not be sent now.");
            return;
        }
        if (Properties.FILES_PATH != null && !Properties.USER_OPTEDOUT && (arrfile = new File(Properties.FILES_PATH).listFiles((FileFilter)SplunkFileFilter.getInstance())) != null) {
            for (File file : arrfile) {
                String string2;
                NetSenderResponse netSenderResponse = new NetSenderResponse(MintUrls.getURL(), null);
                if (!file.exists()) {
                    netSenderResponse.setException(new Exception("There is no data to be sent. This is not an error."));
                    netSenderResponse.setSentSuccessfully(false);
                    continue;
                }
                try {
                    string2 = Utils.readFile(file.getAbsolutePath());
                }
                catch (Exception exception) {
                    netSenderResponse.setException(exception);
                    netSenderResponse.setSentSuccessfully(false);
                    exception.printStackTrace();
                    if (Mint.mintCallback != null) {
                        Mint.mintCallback.netSenderResponse(netSenderResponse);
                    }
                    string2 = null;
                }
                if (string2 != null && string2.length() != 0) {
                    if (!NetSender.sendBlocking(null, string2, false).getSentSuccessfully().booleanValue()) continue;
                    file.delete();
                    continue;
                }
                if (Mint.mintCallback == null) continue;
                Mint.mintCallback.netSenderResponse(netSenderResponse);
            }
        }
    }

    private static String getLastSavedName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Properties.FILES_PATH);
        stringBuilder.append(LAST_SAVED_NAME);
        File file = new File(stringBuilder.toString());
        try {
            String string2 = Utils.readFile(file.getAbsolutePath()).trim();
            return string2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static void save(final String string2) {
        executor.getExecutor().submit(new Runnable(){

            /*
             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public void run() {
                block25 : {
                    block27 : {
                        block26 : {
                            if (Properties.USER_OPTEDOUT != false) return;
                            var1_1 = DataSaver.access$100();
                            if (var1_1 != null && var1_1.length() != 0) {
                                var15_2 = new StringBuilder();
                                var15_2.append(Properties.FILES_PATH);
                                var15_2.append("/");
                                var15_2.append(var1_1);
                                var2_3 = new File(var15_2.toString());
                            } else {
                                var2_3 = new File(SplunkFileFilter.createNewFile());
                            }
                            if (var2_3.length() >= 143360L) {
                                var2_3 = new File(SplunkFileFilter.createNewFile());
                                var3_4 = true;
                            } else {
                                var3_4 = false;
                            }
                            try {
                                if (!var2_3.exists()) {
                                    var2_3.createNewFile();
                                    DataSaver.access$200();
                                }
                            }
                            catch (IOException var4_5) {
                                var4_5.printStackTrace();
                            }
                            var5_6 = new DataSaverResponse(string2, var2_3.getAbsolutePath());
                            var6_7 = null;
                            var7_8 = new BufferedWriter((Writer)new FileWriter(var2_3, true));
                            var7_8.append((CharSequence)string2);
                            var7_8.flush();
                            var7_8.close();
                            DataSaver.access$300(var2_3.getName());
                            try {
                                var7_8.close();
                            }
                            catch (IOException var13_9) {
                                var13_9.printStackTrace();
                            }
                            var5_6.setSavedSuccessfully(true);
                            if (Mint.mintCallback != null) {
                                Mint.mintCallback.dataSaverResponse(var5_6);
                            }
                            if (var3_4 == false) return;
                            break block27;
                            catch (Throwable var10_10) {
                                var6_7 = var7_8;
                                break block25;
                            }
                            catch (IOException var8_13) {
                                var6_7 = var7_8;
                                ** GOTO lbl-1000
                            }
                            catch (Throwable var10_11) {
                                break block25;
                            }
                            catch (IOException var8_14) {
                                // empty catch block
                            }
lbl-1000: // 2 sources:
                            {
                                var8_15.printStackTrace();
                                var5_6.setException((Exception)var8_15);
                                var5_6.setSavedSuccessfully(false);
                                if (Mint.mintCallback != null) {
                                    Mint.mintCallback.dataSaverResponse(var5_6);
                                }
                                if (var6_7 == null) break block26;
                            }
                            try {
                                var6_7.close();
                            }
                            catch (IOException var9_16) {
                                var9_16.printStackTrace();
                            }
                        }
                        var5_6.setSavedSuccessfully(true);
                        if (Mint.mintCallback != null) {
                            Mint.mintCallback.dataSaverResponse(var5_6);
                        }
                        if (var3_4 == false) return;
                    }
                    DataSaver.flush();
                    return;
                }
                if (var6_7 != null) {
                    try {
                        var6_7.close();
                    }
                    catch (IOException var11_17) {
                        var11_17.printStackTrace();
                    }
                }
                var5_6.setSavedSuccessfully(true);
                if (Mint.mintCallback != null) {
                    Mint.mintCallback.dataSaverResponse(var5_6);
                }
                if (var3_4 == false) throw var10_12;
                DataSaver.flush();
                throw var10_12;
            }
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static void saveLastSavedName(String var0) {
        block16 : {
            var1_1 = new StringBuilder();
            var1_1.append(Properties.FILES_PATH);
            var1_1.append("/Mint-lastsavedfile");
            var4_2 = new File(var1_1.toString());
            if (!var4_2.exists()) {
                try {
                    var4_2.delete();
                    var4_2.createNewFile();
                }
                catch (IOException var11_3) {
                    var11_3.printStackTrace();
                }
            }
            var5_4 = null;
            var6_5 = new BufferedWriter((Writer)new FileWriter(var4_2));
            var6_5.write(var0.trim());
            var6_5.flush();
            var6_5.close();
            var6_5.close();
            return;
            catch (Throwable var9_6) {
                var5_4 = var6_5;
                break block16;
            }
            catch (IOException var7_9) {
                var5_4 = var6_5;
                ** GOTO lbl-1000
            }
            catch (Throwable var9_7) {
                break block16;
            }
            catch (IOException var7_10) {
                // empty catch block
            }
lbl-1000: // 2 sources:
            {
                Logger.logWarning("There was a problem saving the last saved file name");
                if (Mint.DEBUG) {
                    var7_11.printStackTrace();
                }
                if (var5_4 == null) return;
            }
            try {
                var5_4.close();
                return;
            }
            catch (IOException var8_12) {
                var8_12.printStackTrace();
            }
            return;
        }
        if (var5_4 == null) throw var9_8;
        try {
            var5_4.close();
            throw var9_8;
        }
        catch (IOException var10_13) {
            var10_13.printStackTrace();
        }
        throw var9_8;
    }

}

