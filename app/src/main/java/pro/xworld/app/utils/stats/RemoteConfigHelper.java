package pro.xworld.app.utils.stats;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import pro.xworld.app.WorldApplication;
import pro.xworld.app.utils.stats.RemoteConfig;

/* JADX INFO: loaded from: classes8.dex */
public class RemoteConfigHelper {
    private static final String FILE_MULTIPROCESS_DISABLE = "config.multiprocess_disable";
    private static final String FILE_MULTIPROCESS_ENABLE = "config.multiprocess_enable";
    public static final String OBJECT_REMOTE_CONFIG = "object.remote_config";
    private static RemoteConfigHelper mRemoteConfigHelp;
    private RemoteConfig mRemoteConfig;

    private RemoteConfigHelper(Context context) {
        this.mRemoteConfig = null;
        Object objLoadDataFromLocal = SerializeObject.loadDataFromLocal(context, OBJECT_REMOTE_CONFIG, RemoteConfig.class);
        if (objLoadDataFromLocal != null) {
            this.mRemoteConfig = (RemoteConfig) objLoadDataFromLocal;
        }
    }

    public static RemoteConfig.AccountSync defaultAccountSync() {
        RemoteConfig.AccountSync accountSync = new RemoteConfig.AccountSync();
        accountSync.setSyncable(0);
        accountSync.setPollFrequency(0);
        return accountSync;
    }

    public static RemoteConfig.KeepLive defaultKeepLive() {
        RemoteConfig.KeepLive keepLive = new RemoteConfig.KeepLive();
        keepLive.setKeepLive(false);
        keepLive.setReshowNotifyTimeout(0L);
        keepLive.setReshowNotifyCount(0);
        keepLive.setNotifyMaxWhenBoot(3);
        keepLive.setBlockSuspendTime(0L);
        keepLive.setBlockSuspendShowTime(0L);
        keepLive.setBlockKill(false);
        keepLive.setBlockService(false);
        return keepLive;
    }

    private static RemoteConfig.NotifyGuide defaultNotifyGuide() {
        RemoteConfig.NotifyGuide notifyGuide = new RemoteConfig.NotifyGuide();
        notifyGuide.setEnable(false);
        return notifyGuide;
    }

    public static RemoteConfig.WebViewConfig defaultWebVewConfig() {
        RemoteConfig.WebViewConfig webViewConfig = new RemoteConfig.WebViewConfig();
        webViewConfig.setMultiProcess(true);
        return webViewConfig;
    }

    public static RemoteConfig.ArticleImpConfig getArticleImpConfig() {
        RemoteConfig remoteConfig = getInstance(WorldApplication.INSTANCE.instance()).getRemoteConfig();
        if (remoteConfig != null && remoteConfig.getArticleImpConfig() != null) {
            return remoteConfig.getArticleImpConfig();
        }
        RemoteConfig.ArticleImpConfig articleImpConfig = new RemoteConfig.ArticleImpConfig();
        articleImpConfig.setMinImpDuration(300L);
        articleImpConfig.setUploadInterval(5000L);
        return articleImpConfig;
    }

    public static RemoteConfigHelper getInstance(Context context) {
        if (mRemoteConfigHelp == null) {
            mRemoteConfigHelp = new RemoteConfigHelper(context);
        }
        return mRemoteConfigHelp;
    }

    public static boolean isMultiProcess(Context context) {
        if (new File(context.getFilesDir(), FILE_MULTIPROCESS_ENABLE).exists()) {
            return true;
        }
        if (new File(context.getFilesDir(), FILE_MULTIPROCESS_DISABLE).exists()) {
            return false;
        }
        return defaultWebVewConfig().isMultiProcess();
    }

    public static boolean isNewsDetailMultiProcess(Context context) {
        return false;
    }

    public static void setMultiProcess(Context context, boolean z10) {
        File file = new File(context.getFilesDir(), FILE_MULTIPROCESS_ENABLE);
        File file2 = new File(context.getFilesDir(), FILE_MULTIPROCESS_DISABLE);
        if (z10) {
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            file2.delete();
            return;
        }
        file.delete();
        if (file2.exists()) {
            return;
        }
        try {
            file2.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    @NonNull
    public RemoteConfig.AccountSync getAccountSync() {
        RemoteConfig remoteConfig = this.mRemoteConfig;
        RemoteConfig.AccountSync accountSync = remoteConfig != null ? remoteConfig.getAccountSync() : null;
        return accountSync == null ? defaultAccountSync() : accountSync;
    }

    @NonNull
    public RemoteConfig.Config getConfig() {
        RemoteConfig remoteConfig = this.mRemoteConfig;
        RemoteConfig.Config config = remoteConfig != null ? remoteConfig.getConfig() : null;
        if (config != null) {
            return config;
        }
        RemoteConfig.Config config2 = new RemoteConfig.Config();
        config2.setRefreshFreq(0L);
        config2.setVersion("");
        return config2;
    }

    @NonNull
    public RemoteConfig.KeepLive getKeepLive() {
        RemoteConfig remoteConfig = this.mRemoteConfig;
        RemoteConfig.KeepLive keepLive = remoteConfig != null ? remoteConfig.getKeepLive() : null;
        return keepLive == null ? defaultKeepLive() : keepLive;
    }

    @NonNull
    public RemoteConfig.NotifyGuide getNotifyGuide() {
        RemoteConfig remoteConfig = this.mRemoteConfig;
        RemoteConfig.NotifyGuide notifyGuide = remoteConfig != null ? remoteConfig.getNotifyGuide() : null;
        return notifyGuide == null ? defaultNotifyGuide() : notifyGuide;
    }

    public RemoteConfig getRemoteConfig() {
        return this.mRemoteConfig;
    }

    @NonNull
    public RemoteConfig.URLSConfig getURLSConfig() {
        RemoteConfig remoteConfig = this.mRemoteConfig;
        RemoteConfig.URLSConfig urlsConfig = remoteConfig != null ? remoteConfig.getUrlsConfig() : null;
        return urlsConfig == null ? new RemoteConfig.URLSConfig() : urlsConfig;
    }

    @NonNull
    public RemoteConfig.WebViewConfig getWebViewConfig() {
        RemoteConfig remoteConfig = this.mRemoteConfig;
        RemoteConfig.WebViewConfig webViewConfig = remoteConfig != null ? remoteConfig.getWebViewConfig() : null;
        return webViewConfig == null ? defaultWebVewConfig() : webViewConfig;
    }

    public boolean needUploadLog(String str) {
        RemoteConfig remoteConfig = this.mRemoteConfig;
        JsonObject uploadLog = remoteConfig != null ? remoteConfig.getUploadLog() : null;
        if (uploadLog == null || !uploadLog.has(str)) {
            return true;
        }
        try {
            return uploadLog.get(str).getAsBoolean();
        } catch (Exception unused) {
            return true;
        }
    }

    public void reloadFromDisk(Context context) {
        Object objLoadDataFromLocal = SerializeObject.loadDataFromLocal(context, OBJECT_REMOTE_CONFIG, RemoteConfig.class);
        if (objLoadDataFromLocal != null) {
            this.mRemoteConfig = (RemoteConfig) objLoadDataFromLocal;
        }
    }

    public void setRemoteConfig(final Context context, final RemoteConfig remoteConfig) {
        this.mRemoteConfig = remoteConfig;
        new Thread() { // from class: pro.xworld.app.utils.stats.RemoteConfigHelper.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws Throwable {
                SerializeObject.saveDataToLocal(context, RemoteConfigHelper.OBJECT_REMOTE_CONFIG, remoteConfig);
                RemoteConfigHelper.setMultiProcess(context, RemoteConfigHelper.this.getWebViewConfig().isMultiProcess());
            }
        }.start();
    }
}
