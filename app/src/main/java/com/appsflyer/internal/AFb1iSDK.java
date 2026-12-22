package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public final class AFb1iSDK {
    private static String AFInAppEventParameterName;

    private static String AFInAppEventType(File file) throws Throwable {
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        byte[] bArr2 = null;
        randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
            } catch (IOException e10) {
                e = e10;
                bArr = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bArr2 = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr2);
            randomAccessFile.close();
            try {
                randomAccessFile.close();
            } catch (IOException e11) {
                AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e11);
            }
        } catch (IOException e12) {
            e = e12;
            bArr = bArr2;
            randomAccessFile2 = randomAccessFile;
            AFLogger.afErrorLog("Exception while reading InstallationFile: ", e);
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException e13) {
                    AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e13);
                }
            }
            bArr2 = bArr;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException e14) {
                    AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e14);
                }
            }
            throw th;
        }
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return new String(bArr2, Charset.defaultCharset());
    }

    public static synchronized String AFKeystoreWrapper(AFd1tSDK aFd1tSDK, AFd1xSDK aFd1xSDK) {
        if (aFd1tSDK.AFInAppEventType == null) {
            return AFInAppEventParameterName;
        }
        if (AFInAppEventParameterName == null) {
            String strAFKeystoreWrapper = aFd1xSDK.AFKeystoreWrapper("AF_INSTALLATION", (String) null);
            if (strAFKeystoreWrapper != null) {
                AFInAppEventParameterName = strAFKeystoreWrapper;
            } else {
                try {
                    File file = new File(aFd1tSDK.AFInAppEventType.getFilesDir(), "AF_INSTALLATION");
                    if (file.exists()) {
                        AFInAppEventParameterName = AFInAppEventType(file);
                        file.delete();
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(jCurrentTimeMillis);
                        sb2.append("-");
                        sb2.append(Math.abs(new SecureRandom().nextLong()));
                        AFInAppEventParameterName = sb2.toString();
                    }
                    aFd1xSDK.valueOf("AF_INSTALLATION", AFInAppEventParameterName);
                } catch (Exception e10) {
                    AFLogger.afErrorLog("Error getting AF unique ID", e10);
                }
            }
            if (AFInAppEventParameterName != null) {
                AppsFlyerProperties.getInstance().set("uid", AFInAppEventParameterName);
            }
        }
        return AFInAppEventParameterName;
    }
}
