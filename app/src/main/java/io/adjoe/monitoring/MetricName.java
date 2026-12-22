package io.adjoe.monitoring;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lio/adjoe/monitoring/MetricName;", "", "metric", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMetric", "()Ljava/lang/String;", "REWARDS_CONNECT_INIT", "REWARDS_CONNECT_AUTO_INIT", "REWARDS_CONNECT_PASSKEY_LOGIN", "PLAYTIME_INIT", "PLAYTIME_AUTO_INIT", "PLAYTIME_SHOW_CATALOG", "PLAYTIME_GET_CAMPAIGNS", "PLAYTIME_GET_CAMPAIGNS_WITH_TOKENS", "PLAYTIME_GET_INSTALLED_CAMPAIGNS", "PLAYTIME_OPEN_IN_STORE", "PLAYTIME_OPEN_INSTALLED_CAMPAIGN", "PLAYTIME_SHOW_APP_DETAILS", "PLAYTIME_SHOW_INSTALLED_APPS", "PLAYTIME_OPEN_CHATBOT", "PLAYTIME_PASSKEY_REGISTER", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MetricName {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MetricName[] $VALUES;

    @NotNull
    private final String metric;
    public static final MetricName REWARDS_CONNECT_INIT = new MetricName("REWARDS_CONNECT_INIT", 0, "RewardsConnectInit");
    public static final MetricName REWARDS_CONNECT_AUTO_INIT = new MetricName("REWARDS_CONNECT_AUTO_INIT", 1, "RewardsConnectAutoInit");
    public static final MetricName REWARDS_CONNECT_PASSKEY_LOGIN = new MetricName("REWARDS_CONNECT_PASSKEY_LOGIN", 2, "RewardsConnectPasskeyLogin");
    public static final MetricName PLAYTIME_INIT = new MetricName("PLAYTIME_INIT", 3, "PlaytimeInit");
    public static final MetricName PLAYTIME_AUTO_INIT = new MetricName("PLAYTIME_AUTO_INIT", 4, "PlaytimeAutoInit");
    public static final MetricName PLAYTIME_SHOW_CATALOG = new MetricName("PLAYTIME_SHOW_CATALOG", 5, "PlaytimeShowCatalog");
    public static final MetricName PLAYTIME_GET_CAMPAIGNS = new MetricName("PLAYTIME_GET_CAMPAIGNS", 6, "PlaytimeGetCampaigns");
    public static final MetricName PLAYTIME_GET_CAMPAIGNS_WITH_TOKENS = new MetricName("PLAYTIME_GET_CAMPAIGNS_WITH_TOKENS", 7, "PlaytimeGetCampaignsWithTokens");
    public static final MetricName PLAYTIME_GET_INSTALLED_CAMPAIGNS = new MetricName("PLAYTIME_GET_INSTALLED_CAMPAIGNS", 8, "PlaytimeGetInstalledCampaigns");
    public static final MetricName PLAYTIME_OPEN_IN_STORE = new MetricName("PLAYTIME_OPEN_IN_STORE", 9, "PlaytimeOpenInStore");
    public static final MetricName PLAYTIME_OPEN_INSTALLED_CAMPAIGN = new MetricName("PLAYTIME_OPEN_INSTALLED_CAMPAIGN", 10, "PlaytimeOpenInstalledCampaign");
    public static final MetricName PLAYTIME_SHOW_APP_DETAILS = new MetricName("PLAYTIME_SHOW_APP_DETAILS", 11, "PlaytimeShowAppDetails");
    public static final MetricName PLAYTIME_SHOW_INSTALLED_APPS = new MetricName("PLAYTIME_SHOW_INSTALLED_APPS", 12, "PlaytimeShowInstalledApps");
    public static final MetricName PLAYTIME_OPEN_CHATBOT = new MetricName("PLAYTIME_OPEN_CHATBOT", 13, "PlaytimeOpenChatBot");
    public static final MetricName PLAYTIME_PASSKEY_REGISTER = new MetricName("PLAYTIME_PASSKEY_REGISTER", 14, "PlaytimePasskeyRegister");

    private static final /* synthetic */ MetricName[] $values() {
        return new MetricName[]{REWARDS_CONNECT_INIT, REWARDS_CONNECT_AUTO_INIT, REWARDS_CONNECT_PASSKEY_LOGIN, PLAYTIME_INIT, PLAYTIME_AUTO_INIT, PLAYTIME_SHOW_CATALOG, PLAYTIME_GET_CAMPAIGNS, PLAYTIME_GET_CAMPAIGNS_WITH_TOKENS, PLAYTIME_GET_INSTALLED_CAMPAIGNS, PLAYTIME_OPEN_IN_STORE, PLAYTIME_OPEN_INSTALLED_CAMPAIGN, PLAYTIME_SHOW_APP_DETAILS, PLAYTIME_SHOW_INSTALLED_APPS, PLAYTIME_OPEN_CHATBOT, PLAYTIME_PASSKEY_REGISTER};
    }

    static {
        MetricName[] metricNameArr$values = $values();
        $VALUES = metricNameArr$values;
        $ENTRIES = b.enumEntries(metricNameArr$values);
    }

    private MetricName(String str, int i10, String str2) {
        this.metric = str2;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static MetricName valueOf(String str) {
        return (MetricName) Enum.valueOf(MetricName.class, str);
    }

    public static MetricName[] values() {
        return (MetricName[]) $VALUES.clone();
    }

    @NotNull
    public final String getMetric() {
        return this.metric;
    }
}
