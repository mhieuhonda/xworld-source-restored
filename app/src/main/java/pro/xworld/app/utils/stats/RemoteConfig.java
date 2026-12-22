package pro.xworld.app.utils.stats;

import androidx.annotation.Keep;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.tapjoy.TapjoyConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class RemoteConfig {
    private ABTest abTest;
    private AccountSync accountSync;
    private AdvancedTools advancedTools;

    @SerializedName("ap_config")
    private ApplistConfig applistConfig;
    private ArticleImpConfig articleImpConfig;

    @SerializedName("remote_config")
    private Config config;
    private DanikulaVideoCache danikulaVideoCache;
    private JsonElement domainLevels;
    private int ggddCount;
    private KeepLive keepLive;
    private LocationGuide locationGuide;
    private int noRateAfterIgnoreTimes;

    @SerializedName("notification")
    private NotificationConfig notificationConfig;
    private NotifyGuide notifyGuide;
    private PrefetchPage[] prefetchPages;
    private PreinstallConfig preinstall;
    private int pullNotifyInterval;
    private PullNotifyScene[] pullNotifyScenes;
    private RewardedVideoConfig[] rewardedVideos;

    @SerializedName("h5_entrance_config")
    private SettingsEnter[] settingsEnters;
    private TestFunction testFunction;

    @SerializedName(TapjoyConstants.TJC_DEVICE_THEME)
    private ThemeConfig themeConfig;
    private JsonObject uploadLog;
    private URLSConfig urlsConfig;
    private UserVerifyTypeConfig userVerifyTypeConfig;

    @SerializedName("webview_config")
    private WebViewConfig webViewConfig;

    public static class ABTest {
        public static final String HOMEPAGE_AB_DISCOVER = "discover";
        private String homepageOnLoginSucc;

        public boolean canEqual(Object obj) {
            return obj instanceof ABTest;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ABTest)) {
                return false;
            }
            ABTest aBTest = (ABTest) obj;
            if (!aBTest.canEqual(this)) {
                return false;
            }
            String homepageOnLoginSucc = getHomepageOnLoginSucc();
            String homepageOnLoginSucc2 = aBTest.getHomepageOnLoginSucc();
            return homepageOnLoginSucc != null ? homepageOnLoginSucc.equals(homepageOnLoginSucc2) : homepageOnLoginSucc2 == null;
        }

        public String getHomepageOnLoginSucc() {
            return this.homepageOnLoginSucc;
        }

        public int hashCode() {
            String homepageOnLoginSucc = getHomepageOnLoginSucc();
            return 59 + (homepageOnLoginSucc == null ? 43 : homepageOnLoginSucc.hashCode());
        }

        public void setHomepageOnLoginSucc(String str) {
            this.homepageOnLoginSucc = str;
        }

        public String toString() {
            return "RemoteConfig.ABTest(homepageOnLoginSucc=" + getHomepageOnLoginSucc() + ")";
        }
    }

    public static class AccountSync {
        private int syncable = 0;
        private int pollFrequency = 0;

        public int getPollFrequency() {
            return this.pollFrequency;
        }

        public int getSyncable() {
            return this.syncable;
        }

        public void setPollFrequency(int i10) {
            this.pollFrequency = i10;
        }

        public void setSyncable(int i10) {
            this.syncable = i10;
        }

        public String toString() {
            return "RemoteConfig.AccountSync(syncable=" + getSyncable() + ", pollFrequency=" + getPollFrequency() + ")";
        }
    }

    public static class AdvancedTools {
        private boolean enabled;

        public boolean canEqual(Object obj) {
            return obj instanceof AdvancedTools;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AdvancedTools)) {
                return false;
            }
            AdvancedTools advancedTools = (AdvancedTools) obj;
            return advancedTools.canEqual(this) && isEnabled() == advancedTools.isEnabled();
        }

        public int hashCode() {
            return 59 + (isEnabled() ? 79 : 97);
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public void setEnabled(boolean z10) {
            this.enabled = z10;
        }

        public String toString() {
            return "RemoteConfig.AdvancedTools(enabled=" + isEnabled() + ")";
        }
    }

    public static class ApplistConfig {
        public static int DEFAULT_INTERVAL = 259200;
        private boolean enable;
        private int interval;

        public int getInterval() {
            return this.interval;
        }

        public boolean isEnable() {
            return this.enable;
        }

        public String toString() {
            return "RemoteConfig.ApplistConfig(enable=" + isEnable() + ", interval=" + getInterval() + ")";
        }
    }

    public static class ArticleImpConfig {
        private long minImpDuration;
        private float minImpRate;
        private long uploadInterval;

        public boolean canEqual(Object obj) {
            return obj instanceof ArticleImpConfig;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ArticleImpConfig)) {
                return false;
            }
            ArticleImpConfig articleImpConfig = (ArticleImpConfig) obj;
            return articleImpConfig.canEqual(this) && getMinImpDuration() == articleImpConfig.getMinImpDuration() && Float.compare(getMinImpRate(), articleImpConfig.getMinImpRate()) == 0 && getUploadInterval() == articleImpConfig.getUploadInterval();
        }

        public long getMinImpDuration() {
            return this.minImpDuration;
        }

        public float getMinImpRate() {
            return this.minImpRate;
        }

        public long getUploadInterval() {
            return this.uploadInterval;
        }

        public int hashCode() {
            long minImpDuration = getMinImpDuration();
            int iFloatToIntBits = ((((int) (minImpDuration ^ (minImpDuration >>> 32))) + 59) * 59) + Float.floatToIntBits(getMinImpRate());
            long uploadInterval = getUploadInterval();
            return (iFloatToIntBits * 59) + ((int) ((uploadInterval >>> 32) ^ uploadInterval));
        }

        public void setMinImpDuration(long j10) {
            this.minImpDuration = j10;
        }

        public void setMinImpRate(float f10) {
            this.minImpRate = f10;
        }

        public void setUploadInterval(long j10) {
            this.uploadInterval = j10;
        }

        public String toString() {
            return "RemoteConfig.ArticleImpConfig(minImpDuration=" + getMinImpDuration() + ", minImpRate=" + getMinImpRate() + ", uploadInterval=" + getUploadInterval() + ")";
        }
    }

    public static class Config {
        private int maxJacketCount;
        private long refreshFreq;
        private String version;

        public int getMaxJacketCount() {
            return this.maxJacketCount;
        }

        public long getRefreshFreq() {
            return this.refreshFreq;
        }

        public String getVersion() {
            return this.version;
        }

        public void setMaxJacketCount(int i10) {
            this.maxJacketCount = i10;
        }

        public void setRefreshFreq(long j10) {
            this.refreshFreq = j10;
        }

        public void setVersion(String str) {
            this.version = str;
        }

        public String toString() {
            return "RemoteConfig.Config(refreshFreq=" + getRefreshFreq() + ", version=" + getVersion() + ", maxJacketCount=" + getMaxJacketCount() + ")";
        }
    }

    public static class DanikulaVideoCache {
        private int cacheFilesCount;
        private int cacheSize;
        private int exposureTime;
        private boolean isClearCache;
        private int partialLoadingConcurrentThreadCount;

        public boolean canEqual(Object obj) {
            return obj instanceof DanikulaVideoCache;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DanikulaVideoCache)) {
                return false;
            }
            DanikulaVideoCache danikulaVideoCache = (DanikulaVideoCache) obj;
            return danikulaVideoCache.canEqual(this) && getCacheSize() == danikulaVideoCache.getCacheSize() && getCacheFilesCount() == danikulaVideoCache.getCacheFilesCount() && getPartialLoadingConcurrentThreadCount() == danikulaVideoCache.getPartialLoadingConcurrentThreadCount() && getExposureTime() == danikulaVideoCache.getExposureTime() && isClearCache() == danikulaVideoCache.isClearCache();
        }

        public int getCacheFilesCount() {
            return this.cacheFilesCount;
        }

        public int getCacheSize() {
            return this.cacheSize;
        }

        public int getExposureTime() {
            return this.exposureTime;
        }

        public int getPartialLoadingConcurrentThreadCount() {
            return this.partialLoadingConcurrentThreadCount;
        }

        public int hashCode() {
            return ((((((((getCacheSize() + 59) * 59) + getCacheFilesCount()) * 59) + getPartialLoadingConcurrentThreadCount()) * 59) + getExposureTime()) * 59) + (isClearCache() ? 79 : 97);
        }

        public boolean isClearCache() {
            return this.isClearCache;
        }

        public void setCacheFilesCount(int i10) {
            this.cacheFilesCount = i10;
        }

        public void setCacheSize(int i10) {
            this.cacheSize = i10;
        }

        public void setClearCache(boolean z10) {
            this.isClearCache = z10;
        }

        public void setExposureTime(int i10) {
            this.exposureTime = i10;
        }

        public void setPartialLoadingConcurrentThreadCount(int i10) {
            this.partialLoadingConcurrentThreadCount = i10;
        }

        public String toString() {
            return "RemoteConfig.DanikulaVideoCache(cacheSize=" + getCacheSize() + ", cacheFilesCount=" + getCacheFilesCount() + ", partialLoadingConcurrentThreadCount=" + getPartialLoadingConcurrentThreadCount() + ", exposureTime=" + getExposureTime() + ", isClearCache=" + isClearCache() + ")";
        }
    }

    public static class KeepLive {
        private boolean keepLive = false;
        private long reshowNotifyTimeout = 0;
        private int reshowNotifyCount = 0;
        private int notifyMaxWhenBoot = 3;
        private long blockSuspendTime = 0;
        private long blockSuspendShowTime = 0;
        private boolean blockKill = false;
        private boolean blockService = false;

        public boolean canEqual(Object obj) {
            return obj instanceof KeepLive;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof KeepLive)) {
                return false;
            }
            KeepLive keepLive = (KeepLive) obj;
            return keepLive.canEqual(this) && isKeepLive() == keepLive.isKeepLive() && getReshowNotifyTimeout() == keepLive.getReshowNotifyTimeout() && getReshowNotifyCount() == keepLive.getReshowNotifyCount() && getNotifyMaxWhenBoot() == keepLive.getNotifyMaxWhenBoot() && getBlockSuspendTime() == keepLive.getBlockSuspendTime() && getBlockSuspendShowTime() == keepLive.getBlockSuspendShowTime() && isBlockKill() == keepLive.isBlockKill() && isBlockService() == keepLive.isBlockService();
        }

        public long getBlockSuspendShowTime() {
            return this.blockSuspendShowTime;
        }

        public long getBlockSuspendTime() {
            return this.blockSuspendTime;
        }

        public int getNotifyMaxWhenBoot() {
            return this.notifyMaxWhenBoot;
        }

        public int getReshowNotifyCount() {
            return this.reshowNotifyCount;
        }

        public long getReshowNotifyTimeout() {
            return this.reshowNotifyTimeout;
        }

        public int hashCode() {
            int i10 = isKeepLive() ? 79 : 97;
            long reshowNotifyTimeout = getReshowNotifyTimeout();
            int reshowNotifyCount = ((((((i10 + 59) * 59) + ((int) (reshowNotifyTimeout ^ (reshowNotifyTimeout >>> 32)))) * 59) + getReshowNotifyCount()) * 59) + getNotifyMaxWhenBoot();
            long blockSuspendTime = getBlockSuspendTime();
            int i11 = (reshowNotifyCount * 59) + ((int) (blockSuspendTime ^ (blockSuspendTime >>> 32)));
            long blockSuspendShowTime = getBlockSuspendShowTime();
            return (((((i11 * 59) + ((int) (blockSuspendShowTime ^ (blockSuspendShowTime >>> 32)))) * 59) + (isBlockKill() ? 79 : 97)) * 59) + (isBlockService() ? 79 : 97);
        }

        public boolean isBlockKill() {
            return this.blockKill;
        }

        public boolean isBlockService() {
            return this.blockService;
        }

        public boolean isKeepLive() {
            return this.keepLive;
        }

        public void setBlockKill(boolean z10) {
            this.blockKill = z10;
        }

        public void setBlockService(boolean z10) {
            this.blockService = z10;
        }

        public void setBlockSuspendShowTime(long j10) {
            this.blockSuspendShowTime = j10;
        }

        public void setBlockSuspendTime(long j10) {
            this.blockSuspendTime = j10;
        }

        public void setKeepLive(boolean z10) {
            this.keepLive = z10;
        }

        public void setNotifyMaxWhenBoot(int i10) {
            this.notifyMaxWhenBoot = i10;
        }

        public void setReshowNotifyCount(int i10) {
            this.reshowNotifyCount = i10;
        }

        public void setReshowNotifyTimeout(long j10) {
            this.reshowNotifyTimeout = j10;
        }

        public String toString() {
            return "RemoteConfig.KeepLive(keepLive=" + isKeepLive() + ", reshowNotifyTimeout=" + getReshowNotifyTimeout() + ", reshowNotifyCount=" + getReshowNotifyCount() + ", notifyMaxWhenBoot=" + getNotifyMaxWhenBoot() + ", blockSuspendTime=" + getBlockSuspendTime() + ", blockSuspendShowTime=" + getBlockSuspendShowTime() + ", blockKill=" + isBlockKill() + ", blockService=" + isBlockService() + ")";
        }
    }

    public static class LocationGuide {
        public static int DEFAULT_INTERVAL_DAYS = 1;
        private boolean enable;
        private int intervalDays;

        public int getIntervalDays() {
            int i10 = this.intervalDays;
            return i10 == 0 ? DEFAULT_INTERVAL_DAYS : i10;
        }

        public boolean isEnable() {
            return this.enable;
        }
    }

    public static class NotificationConfig {

        @SerializedName("history_articles")
        private int historyArticles;

        @SerializedName("max_count")
        private int maxCount;

        @SerializedName("min_interval")
        private int minInterval;

        public boolean canEqual(Object obj) {
            return obj instanceof NotificationConfig;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NotificationConfig)) {
                return false;
            }
            NotificationConfig notificationConfig = (NotificationConfig) obj;
            return notificationConfig.canEqual(this) && getMaxCount() == notificationConfig.getMaxCount() && getMinInterval() == notificationConfig.getMinInterval() && getHistoryArticles() == notificationConfig.getHistoryArticles();
        }

        public int getHistoryArticles() {
            return this.historyArticles;
        }

        public int getMaxCount() {
            return this.maxCount;
        }

        public int getMinInterval() {
            return this.minInterval;
        }

        public int hashCode() {
            return ((((getMaxCount() + 59) * 59) + getMinInterval()) * 59) + getHistoryArticles();
        }

        public void setHistoryArticles(int i10) {
            this.historyArticles = i10;
        }

        public void setMaxCount(int i10) {
            this.maxCount = i10;
        }

        public void setMinInterval(int i10) {
            this.minInterval = i10;
        }

        public String toString() {
            return "RemoteConfig.NotificationConfig(maxCount=" + getMaxCount() + ", minInterval=" + getMinInterval() + ", historyArticles=" + getHistoryArticles() + ")";
        }
    }

    public static class NotifyGuide {
        private boolean enable = false;
        private String guideImage;
        private long guideInterval;

        public String getGuideImage() {
            return this.guideImage;
        }

        public long getGuideInterval() {
            return this.guideInterval;
        }

        public boolean isEnable() {
            return this.enable;
        }

        public void setEnable(boolean z10) {
            this.enable = z10;
        }

        public void setGuideImage(String str) {
            this.guideImage = str;
        }

        public void setGuideInterval(long j10) {
            this.guideInterval = j10;
        }

        public String toString() {
            return "RemoteConfig.NotifyGuide(enable=" + isEnable() + ", guideInterval=" + getGuideInterval() + ", guideImage=" + getGuideImage() + ")";
        }
    }

    public static class PrefetchPage {
        private int maxAge;
        private String url;

        public PrefetchPage(String str, int i10) {
            this.url = str;
            this.maxAge = i10;
        }

        public int getMaxAge() {
            return this.maxAge;
        }

        public String getUrl() {
            return this.url;
        }
    }

    public static class PreinstallConfig {
        private long beginTime;
        private boolean lowMemory;

        public long getBeginTime() {
            return this.beginTime;
        }

        public boolean isLowMemory() {
            return this.lowMemory;
        }
    }

    public enum PullNotifyScene {
        SCREEN_ON("screen_on"),
        UNLOCK("unlock");

        public final String paramValue;

        PullNotifyScene(String str) {
            this.paramValue = str;
        }
    }

    public static class RewardedVideoConfig {
        private String placement;
        private String source;

        public boolean canEqual(Object obj) {
            return obj instanceof RewardedVideoConfig;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RewardedVideoConfig)) {
                return false;
            }
            RewardedVideoConfig rewardedVideoConfig = (RewardedVideoConfig) obj;
            if (!rewardedVideoConfig.canEqual(this)) {
                return false;
            }
            String source = getSource();
            String source2 = rewardedVideoConfig.getSource();
            if (source != null ? !source.equals(source2) : source2 != null) {
                return false;
            }
            String placement = getPlacement();
            String placement2 = rewardedVideoConfig.getPlacement();
            return placement != null ? placement.equals(placement2) : placement2 == null;
        }

        public String getPlacement() {
            return this.placement;
        }

        public String getSource() {
            return this.source;
        }

        public int hashCode() {
            String source = getSource();
            int iHashCode = source == null ? 43 : source.hashCode();
            String placement = getPlacement();
            return ((iHashCode + 59) * 59) + (placement != null ? placement.hashCode() : 43);
        }

        public void setPlacement(String str) {
            this.placement = str;
        }

        public void setSource(String str) {
            this.source = str;
        }

        public String toString() {
            return "RemoteConfig.RewardedVideoConfig(source=" + getSource() + ", placement=" + getPlacement() + ")";
        }
    }

    public static class ScoreConfig {
        private String link;
        private boolean openScore;

        public String getLink() {
            return this.link;
        }

        public boolean isOpenScore() {
            return this.openScore;
        }

        public String toString() {
            return "RemoteConfig.ScoreConfig(openScore=" + isOpenScore() + ", link=" + getLink() + ")";
        }
    }

    @Keep
    public static class SettingsEnter {
        private String icon;
        private String identifier;
        private String title;
        private String type;
        private String url;

        public boolean canEqual(Object obj) {
            return obj instanceof SettingsEnter;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SettingsEnter)) {
                return false;
            }
            SettingsEnter settingsEnter = (SettingsEnter) obj;
            if (!settingsEnter.canEqual(this)) {
                return false;
            }
            String type = getType();
            String type2 = settingsEnter.getType();
            if (type != null ? !type.equals(type2) : type2 != null) {
                return false;
            }
            String identifier = getIdentifier();
            String identifier2 = settingsEnter.getIdentifier();
            if (identifier != null ? !identifier.equals(identifier2) : identifier2 != null) {
                return false;
            }
            String title = getTitle();
            String title2 = settingsEnter.getTitle();
            if (title != null ? !title.equals(title2) : title2 != null) {
                return false;
            }
            String icon = getIcon();
            String icon2 = settingsEnter.getIcon();
            if (icon != null ? !icon.equals(icon2) : icon2 != null) {
                return false;
            }
            String url = getUrl();
            String url2 = settingsEnter.getUrl();
            return url != null ? url.equals(url2) : url2 == null;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getIdentifier() {
            return this.identifier;
        }

        public String getTitle() {
            return this.title;
        }

        public String getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String type = getType();
            int iHashCode = type == null ? 43 : type.hashCode();
            String identifier = getIdentifier();
            int iHashCode2 = ((iHashCode + 59) * 59) + (identifier == null ? 43 : identifier.hashCode());
            String title = getTitle();
            int iHashCode3 = (iHashCode2 * 59) + (title == null ? 43 : title.hashCode());
            String icon = getIcon();
            int iHashCode4 = (iHashCode3 * 59) + (icon == null ? 43 : icon.hashCode());
            String url = getUrl();
            return (iHashCode4 * 59) + (url != null ? url.hashCode() : 43);
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setIdentifier(String str) {
            this.identifier = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setType(String str) {
            this.type = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String toString() {
            return "RemoteConfig.SettingsEnter(type=" + getType() + ", identifier=" + getIdentifier() + ", title=" + getTitle() + ", icon=" + getIcon() + ", url=" + getUrl() + ")";
        }
    }

    public static class TestFunction {
        public boolean canEqual(Object obj) {
            return obj instanceof TestFunction;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof TestFunction) && ((TestFunction) obj).canEqual(this);
        }

        public int hashCode() {
            return 1;
        }

        public String toString() {
            return "RemoteConfig.TestFunction()";
        }
    }

    public static class ThemeConfig {
        private String appbarBackground;
        private String personalBackground;

        public String getAppbarBackground() {
            return this.appbarBackground;
        }

        public String getPersonalBackground() {
            return this.personalBackground;
        }
    }

    public static class TreeConfig {
        private String image;
        private String link;

        public String getImage() {
            return this.image;
        }

        public String getLink() {
            return this.link;
        }

        public String toString() {
            return "RemoteConfig.TreeConfig(image=" + getImage() + ", link=" + getLink() + ")";
        }
    }

    public static class URLSConfig {
    }

    public static class UserVerifyTypeConfig {

        @SerializedName("verify_type")
        private UserVerifyType[] verifyTypes;

        public static class UserVerifyType {
            private String avatarIcon;
            private int type;

            public String getAvatarIcon() {
                return this.avatarIcon;
            }

            public int getType() {
                return this.type;
            }

            public String toString() {
                return "RemoteConfig.UserVerifyTypeConfig.UserVerifyType(type=" + getType() + ", avatarIcon=" + getAvatarIcon() + ")";
            }
        }

        public UserVerifyType[] getVerifyTypes() {
            return this.verifyTypes;
        }

        public String toString() {
            return "RemoteConfig.UserVerifyTypeConfig(verifyTypes=" + Arrays.deepToString(getVerifyTypes()) + ")";
        }
    }

    public static class WebViewConfig {
        private boolean fastPrepare = true;
        private boolean multiProcess;

        public boolean canEqual(Object obj) {
            return obj instanceof WebViewConfig;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WebViewConfig)) {
                return false;
            }
            WebViewConfig webViewConfig = (WebViewConfig) obj;
            return webViewConfig.canEqual(this) && isMultiProcess() == webViewConfig.isMultiProcess() && isFastPrepare() == webViewConfig.isFastPrepare();
        }

        public int hashCode() {
            return (((isMultiProcess() ? 79 : 97) + 59) * 59) + (isFastPrepare() ? 79 : 97);
        }

        public boolean isFastPrepare() {
            return this.fastPrepare;
        }

        public boolean isMultiProcess() {
            return this.multiProcess;
        }

        public void setFastPrepare(boolean z10) {
            this.fastPrepare = z10;
        }

        public void setMultiProcess(boolean z10) {
            this.multiProcess = z10;
        }

        public String toString() {
            return "RemoteConfig.WebViewConfig(multiProcess=" + isMultiProcess() + ", fastPrepare=" + isFastPrepare() + ")";
        }
    }

    public boolean canEqual(Object obj) {
        return obj instanceof RemoteConfig;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemoteConfig)) {
            return false;
        }
        RemoteConfig remoteConfig = (RemoteConfig) obj;
        if (!remoteConfig.canEqual(this) || getPullNotifyInterval() != remoteConfig.getPullNotifyInterval() || getGgddCount() != remoteConfig.getGgddCount() || getNoRateAfterIgnoreTimes() != remoteConfig.getNoRateAfterIgnoreTimes()) {
            return false;
        }
        Config config = getConfig();
        Config config2 = remoteConfig.getConfig();
        if (config != null ? !config.equals(config2) : config2 != null) {
            return false;
        }
        KeepLive keepLive = getKeepLive();
        KeepLive keepLive2 = remoteConfig.getKeepLive();
        if (keepLive != null ? !keepLive.equals(keepLive2) : keepLive2 != null) {
            return false;
        }
        AccountSync accountSync = getAccountSync();
        AccountSync accountSync2 = remoteConfig.getAccountSync();
        if (accountSync != null ? !accountSync.equals(accountSync2) : accountSync2 != null) {
            return false;
        }
        NotifyGuide notifyGuide = getNotifyGuide();
        NotifyGuide notifyGuide2 = remoteConfig.getNotifyGuide();
        if (notifyGuide != null ? !notifyGuide.equals(notifyGuide2) : notifyGuide2 != null) {
            return false;
        }
        JsonObject uploadLog = getUploadLog();
        JsonObject uploadLog2 = remoteConfig.getUploadLog();
        if (uploadLog != null ? !uploadLog.equals(uploadLog2) : uploadLog2 != null) {
            return false;
        }
        WebViewConfig webViewConfig = getWebViewConfig();
        WebViewConfig webViewConfig2 = remoteConfig.getWebViewConfig();
        if (webViewConfig != null ? !webViewConfig.equals(webViewConfig2) : webViewConfig2 != null) {
            return false;
        }
        if (!Arrays.deepEquals(getPullNotifyScenes(), remoteConfig.getPullNotifyScenes())) {
            return false;
        }
        URLSConfig urlsConfig = getUrlsConfig();
        URLSConfig urlsConfig2 = remoteConfig.getUrlsConfig();
        if (urlsConfig != null ? !urlsConfig.equals(urlsConfig2) : urlsConfig2 != null) {
            return false;
        }
        UserVerifyTypeConfig userVerifyTypeConfig = getUserVerifyTypeConfig();
        UserVerifyTypeConfig userVerifyTypeConfig2 = remoteConfig.getUserVerifyTypeConfig();
        if (userVerifyTypeConfig != null ? !userVerifyTypeConfig.equals(userVerifyTypeConfig2) : userVerifyTypeConfig2 != null) {
            return false;
        }
        JsonElement domainLevels = getDomainLevels();
        JsonElement domainLevels2 = remoteConfig.getDomainLevels();
        if (domainLevels != null ? !domainLevels.equals(domainLevels2) : domainLevels2 != null) {
            return false;
        }
        ThemeConfig themeConfig = getThemeConfig();
        ThemeConfig themeConfig2 = remoteConfig.getThemeConfig();
        if (themeConfig != null ? !themeConfig.equals(themeConfig2) : themeConfig2 != null) {
            return false;
        }
        if (!Arrays.deepEquals(getPrefetchPages(), remoteConfig.getPrefetchPages())) {
            return false;
        }
        PreinstallConfig preinstall = getPreinstall();
        PreinstallConfig preinstall2 = remoteConfig.getPreinstall();
        if (preinstall != null ? !preinstall.equals(preinstall2) : preinstall2 != null) {
            return false;
        }
        ApplistConfig applistConfig = getApplistConfig();
        ApplistConfig applistConfig2 = remoteConfig.getApplistConfig();
        if (applistConfig != null ? !applistConfig.equals(applistConfig2) : applistConfig2 != null) {
            return false;
        }
        LocationGuide locationGuide = getLocationGuide();
        LocationGuide locationGuide2 = remoteConfig.getLocationGuide();
        if (locationGuide != null ? !locationGuide.equals(locationGuide2) : locationGuide2 != null) {
            return false;
        }
        ArticleImpConfig articleImpConfig = getArticleImpConfig();
        ArticleImpConfig articleImpConfig2 = remoteConfig.getArticleImpConfig();
        if (articleImpConfig != null ? !articleImpConfig.equals(articleImpConfig2) : articleImpConfig2 != null) {
            return false;
        }
        NotificationConfig notificationConfig = getNotificationConfig();
        NotificationConfig notificationConfig2 = remoteConfig.getNotificationConfig();
        if (notificationConfig != null ? !notificationConfig.equals(notificationConfig2) : notificationConfig2 != null) {
            return false;
        }
        AdvancedTools advancedTools = getAdvancedTools();
        AdvancedTools advancedTools2 = remoteConfig.getAdvancedTools();
        if (advancedTools != null ? !advancedTools.equals(advancedTools2) : advancedTools2 != null) {
            return false;
        }
        if (!Arrays.deepEquals(getRewardedVideos(), remoteConfig.getRewardedVideos())) {
            return false;
        }
        TestFunction testFunction = getTestFunction();
        TestFunction testFunction2 = remoteConfig.getTestFunction();
        if (testFunction != null ? !testFunction.equals(testFunction2) : testFunction2 != null) {
            return false;
        }
        DanikulaVideoCache danikulaVideoCache = getDanikulaVideoCache();
        DanikulaVideoCache danikulaVideoCache2 = remoteConfig.getDanikulaVideoCache();
        if (danikulaVideoCache != null ? !danikulaVideoCache.equals(danikulaVideoCache2) : danikulaVideoCache2 != null) {
            return false;
        }
        if (!Arrays.deepEquals(getSettingsEnters(), remoteConfig.getSettingsEnters())) {
            return false;
        }
        ABTest abTest = getAbTest();
        ABTest abTest2 = remoteConfig.getAbTest();
        return abTest != null ? abTest.equals(abTest2) : abTest2 == null;
    }

    public ABTest getAbTest() {
        return this.abTest;
    }

    public AccountSync getAccountSync() {
        return this.accountSync;
    }

    public AdvancedTools getAdvancedTools() {
        return this.advancedTools;
    }

    public ApplistConfig getApplistConfig() {
        return this.applistConfig;
    }

    public ArticleImpConfig getArticleImpConfig() {
        return this.articleImpConfig;
    }

    public Config getConfig() {
        return this.config;
    }

    public DanikulaVideoCache getDanikulaVideoCache() {
        return this.danikulaVideoCache;
    }

    public JsonElement getDomainLevels() {
        return this.domainLevels;
    }

    public int getGgddCount() {
        return this.ggddCount;
    }

    public KeepLive getKeepLive() {
        return this.keepLive;
    }

    public LocationGuide getLocationGuide() {
        return this.locationGuide;
    }

    public int getNoRateAfterIgnoreTimes() {
        return this.noRateAfterIgnoreTimes;
    }

    public NotificationConfig getNotificationConfig() {
        return this.notificationConfig;
    }

    public NotifyGuide getNotifyGuide() {
        return this.notifyGuide;
    }

    public PrefetchPage[] getPrefetchPages() {
        return this.prefetchPages;
    }

    public PreinstallConfig getPreinstall() {
        return this.preinstall;
    }

    public int getPullNotifyInterval() {
        return this.pullNotifyInterval;
    }

    public PullNotifyScene[] getPullNotifyScenes() {
        return this.pullNotifyScenes;
    }

    public RewardedVideoConfig[] getRewardedVideos() {
        return this.rewardedVideos;
    }

    public SettingsEnter[] getSettingsEnters() {
        return this.settingsEnters;
    }

    public TestFunction getTestFunction() {
        return this.testFunction;
    }

    public ThemeConfig getThemeConfig() {
        return this.themeConfig;
    }

    public JsonObject getUploadLog() {
        return this.uploadLog;
    }

    public URLSConfig getUrlsConfig() {
        return this.urlsConfig;
    }

    public UserVerifyTypeConfig getUserVerifyTypeConfig() {
        return this.userVerifyTypeConfig;
    }

    public WebViewConfig getWebViewConfig() {
        return this.webViewConfig;
    }

    public int hashCode() {
        int pullNotifyInterval = ((((getPullNotifyInterval() + 59) * 59) + getGgddCount()) * 59) + getNoRateAfterIgnoreTimes();
        Config config = getConfig();
        int iHashCode = (pullNotifyInterval * 59) + (config == null ? 43 : config.hashCode());
        KeepLive keepLive = getKeepLive();
        int iHashCode2 = (iHashCode * 59) + (keepLive == null ? 43 : keepLive.hashCode());
        AccountSync accountSync = getAccountSync();
        int iHashCode3 = (iHashCode2 * 59) + (accountSync == null ? 43 : accountSync.hashCode());
        NotifyGuide notifyGuide = getNotifyGuide();
        int iHashCode4 = (iHashCode3 * 59) + (notifyGuide == null ? 43 : notifyGuide.hashCode());
        JsonObject uploadLog = getUploadLog();
        int iHashCode5 = (iHashCode4 * 59) + (uploadLog == null ? 43 : uploadLog.hashCode());
        WebViewConfig webViewConfig = getWebViewConfig();
        int iHashCode6 = (((iHashCode5 * 59) + (webViewConfig == null ? 43 : webViewConfig.hashCode())) * 59) + Arrays.deepHashCode(getPullNotifyScenes());
        URLSConfig urlsConfig = getUrlsConfig();
        int iHashCode7 = (iHashCode6 * 59) + (urlsConfig == null ? 43 : urlsConfig.hashCode());
        UserVerifyTypeConfig userVerifyTypeConfig = getUserVerifyTypeConfig();
        int iHashCode8 = (iHashCode7 * 59) + (userVerifyTypeConfig == null ? 43 : userVerifyTypeConfig.hashCode());
        JsonElement domainLevels = getDomainLevels();
        int iHashCode9 = (iHashCode8 * 59) + (domainLevels == null ? 43 : domainLevels.hashCode());
        ThemeConfig themeConfig = getThemeConfig();
        int iHashCode10 = (((iHashCode9 * 59) + (themeConfig == null ? 43 : themeConfig.hashCode())) * 59) + Arrays.deepHashCode(getPrefetchPages());
        PreinstallConfig preinstall = getPreinstall();
        int iHashCode11 = (iHashCode10 * 59) + (preinstall == null ? 43 : preinstall.hashCode());
        ApplistConfig applistConfig = getApplistConfig();
        int iHashCode12 = (iHashCode11 * 59) + (applistConfig == null ? 43 : applistConfig.hashCode());
        LocationGuide locationGuide = getLocationGuide();
        int iHashCode13 = (iHashCode12 * 59) + (locationGuide == null ? 43 : locationGuide.hashCode());
        ArticleImpConfig articleImpConfig = getArticleImpConfig();
        int iHashCode14 = (iHashCode13 * 59) + (articleImpConfig == null ? 43 : articleImpConfig.hashCode());
        NotificationConfig notificationConfig = getNotificationConfig();
        int iHashCode15 = (iHashCode14 * 59) + (notificationConfig == null ? 43 : notificationConfig.hashCode());
        AdvancedTools advancedTools = getAdvancedTools();
        int iHashCode16 = (((iHashCode15 * 59) + (advancedTools == null ? 43 : advancedTools.hashCode())) * 59) + Arrays.deepHashCode(getRewardedVideos());
        TestFunction testFunction = getTestFunction();
        int iHashCode17 = (iHashCode16 * 59) + (testFunction == null ? 43 : testFunction.hashCode());
        DanikulaVideoCache danikulaVideoCache = getDanikulaVideoCache();
        int iHashCode18 = (((iHashCode17 * 59) + (danikulaVideoCache == null ? 43 : danikulaVideoCache.hashCode())) * 59) + Arrays.deepHashCode(getSettingsEnters());
        ABTest abTest = getAbTest();
        return (iHashCode18 * 59) + (abTest != null ? abTest.hashCode() : 43);
    }

    public void setAbTest(ABTest aBTest) {
        this.abTest = aBTest;
    }

    public void setAccountSync(AccountSync accountSync) {
        this.accountSync = accountSync;
    }

    public void setAdvancedTools(AdvancedTools advancedTools) {
        this.advancedTools = advancedTools;
    }

    public void setApplistConfig(ApplistConfig applistConfig) {
        this.applistConfig = applistConfig;
    }

    public void setArticleImpConfig(ArticleImpConfig articleImpConfig) {
        this.articleImpConfig = articleImpConfig;
    }

    public void setConfig(Config config) {
        this.config = config;
    }

    public void setDanikulaVideoCache(DanikulaVideoCache danikulaVideoCache) {
        this.danikulaVideoCache = danikulaVideoCache;
    }

    public void setDomainLevels(JsonElement jsonElement) {
        this.domainLevels = jsonElement;
    }

    public void setGgddCount(int i10) {
        this.ggddCount = i10;
    }

    public void setKeepLive(KeepLive keepLive) {
        this.keepLive = keepLive;
    }

    public void setLocationGuide(LocationGuide locationGuide) {
        this.locationGuide = locationGuide;
    }

    public void setNoRateAfterIgnoreTimes(int i10) {
        this.noRateAfterIgnoreTimes = i10;
    }

    public void setNotificationConfig(NotificationConfig notificationConfig) {
        this.notificationConfig = notificationConfig;
    }

    public void setNotifyGuide(NotifyGuide notifyGuide) {
        this.notifyGuide = notifyGuide;
    }

    public void setPrefetchPages(PrefetchPage[] prefetchPageArr) {
        this.prefetchPages = prefetchPageArr;
    }

    public void setPreinstall(PreinstallConfig preinstallConfig) {
        this.preinstall = preinstallConfig;
    }

    public void setPullNotifyInterval(int i10) {
        this.pullNotifyInterval = i10;
    }

    public void setPullNotifyScenes(PullNotifyScene[] pullNotifySceneArr) {
        this.pullNotifyScenes = pullNotifySceneArr;
    }

    public void setRewardedVideos(RewardedVideoConfig[] rewardedVideoConfigArr) {
        this.rewardedVideos = rewardedVideoConfigArr;
    }

    public void setSettingsEnters(SettingsEnter[] settingsEnterArr) {
        this.settingsEnters = settingsEnterArr;
    }

    public void setTestFunction(TestFunction testFunction) {
        this.testFunction = testFunction;
    }

    public void setThemeConfig(ThemeConfig themeConfig) {
        this.themeConfig = themeConfig;
    }

    public void setUploadLog(JsonObject jsonObject) {
        this.uploadLog = jsonObject;
    }

    public void setUrlsConfig(URLSConfig uRLSConfig) {
        this.urlsConfig = uRLSConfig;
    }

    public void setUserVerifyTypeConfig(UserVerifyTypeConfig userVerifyTypeConfig) {
        this.userVerifyTypeConfig = userVerifyTypeConfig;
    }

    public void setWebViewConfig(WebViewConfig webViewConfig) {
        this.webViewConfig = webViewConfig;
    }

    public String toString() {
        return "RemoteConfig(config=" + getConfig() + ", keepLive=" + getKeepLive() + ", accountSync=" + getAccountSync() + ", notifyGuide=" + getNotifyGuide() + ", uploadLog=" + getUploadLog() + ", webViewConfig=" + getWebViewConfig() + ", pullNotifyInterval=" + getPullNotifyInterval() + ", pullNotifyScenes=" + Arrays.deepToString(getPullNotifyScenes()) + ", ggddCount=" + getGgddCount() + ", urlsConfig=" + getUrlsConfig() + ", userVerifyTypeConfig=" + getUserVerifyTypeConfig() + ", domainLevels=" + getDomainLevels() + ", themeConfig=" + getThemeConfig() + ", prefetchPages=" + Arrays.deepToString(getPrefetchPages()) + ", preinstall=" + getPreinstall() + ", applistConfig=" + getApplistConfig() + ", locationGuide=" + getLocationGuide() + ", articleImpConfig=" + getArticleImpConfig() + ", notificationConfig=" + getNotificationConfig() + ", advancedTools=" + getAdvancedTools() + ", rewardedVideos=" + Arrays.deepToString(getRewardedVideos()) + ", testFunction=" + getTestFunction() + ", danikulaVideoCache=" + getDanikulaVideoCache() + ", settingsEnters=" + Arrays.deepToString(getSettingsEnters()) + ", abTest=" + getAbTest() + ", noRateAfterIgnoreTimes=" + getNoRateAfterIgnoreTimes() + ")";
    }
}
