package pro.xworld.app.net.base;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class UserAgentManager {
    private static final String UA_FILE_NAME = "useragent";
    private static boolean sInitedFromWeb = false;
    private static String sUserAgent;

    public static synchronized String getUserAgent(final Context context) {
        try {
            System.currentTimeMillis();
            if (TextUtils.isEmpty(sUserAgent)) {
                sUserAgent = readCacheUserAgent(context);
            }
            if (TextUtils.isEmpty(sUserAgent)) {
                sInitedFromWeb = true;
                String webUserAgent = readWebUserAgent(context);
                sUserAgent = webUserAgent;
                writeCacheUserAgent(context, webUserAgent);
            }
            if (!sInitedFromWeb) {
                sInitedFromWeb = true;
                new Thread() { // from class: pro.xworld.app.net.base.UserAgentManager.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        String unused = UserAgentManager.sUserAgent = UserAgentManager.readWebUserAgent(context);
                        UserAgentManager.writeCacheUserAgent(context, UserAgentManager.sUserAgent);
                        String unused2 = UserAgentManager.sUserAgent;
                    }
                }.start();
            }
            System.currentTimeMillis();
        } catch (Throwable th2) {
            throw th2;
        }
        return sUserAgent;
    }

    private static String readCacheUserAgent(Context context) {
        File file = new File(context.getFilesDir(), UA_FILE_NAME);
        if (!file.exists()) {
            return null;
        }
        try {
            return he.d.readFileToString(file, "utf-8");
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String readWebUserAgent(Context context) {
        return System.getProperty("http.agent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean writeCacheUserAgent(Context context, String str) {
        File file = new File(context.getFilesDir(), UA_FILE_NAME);
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    return false;
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        try {
            he.d.write(file, str, "utf-8");
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
