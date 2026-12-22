package pro.xworld.app.utils;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 {

    @NotNull
    public static final n0 INSTANCE = new n0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Integer f41514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f41515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f41516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f41517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f41518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f41519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f41520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f41521h;

    @NotNull
    public final String getChannelImageUrl() {
        if (f41520g == null) {
            f41520g = v2.INSTANCE.getNormalInstance().getString(v2.JOIN_CHANNEL_IMAGE, "");
        }
        String str = f41520g;
        return str == null ? "" : str;
    }

    public final int getCreateWalletReward() {
        if (f41514a == null) {
            f41514a = Integer.valueOf(v2.INSTANCE.getNormalInstance().getInt(v2.CREATE_WALLET_REWARD, 10));
        }
        Integer num = f41514a;
        if (num != null) {
            return num.intValue();
        }
        return 10;
    }

    @NotNull
    public final String getFacebookPath() {
        if (f41516c == null) {
            f41516c = v2.INSTANCE.getNormalInstance().getString(v2.JOIN_FACEBOOK_PATH, "");
        }
        String str = f41516c;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getProductPath() {
        if (f41515b == null) {
            f41515b = v2.INSTANCE.getNormalInstance().getString(v2.WEB_PRODUCT_PATH, "task/product");
        }
        String str = f41515b;
        return str == null ? "task/product" : str;
    }

    @NotNull
    public final String getPropStoreUrl() {
        if (f41518e == null) {
            f41518e = v2.INSTANCE.getNormalInstance().getString(v2.PROP_STORE_URL, "");
        }
        String str = f41518e;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getRcmdEntranceUrl() {
        if (f41519f == null) {
            f41519f = v2.INSTANCE.getNormalInstance().getString(v2.RCMD_ENTRANCE_URL, "");
        }
        String str = f41519f;
        return str == null ? "" : str;
    }

    public final int getShowAiAgent() {
        if (f41521h == 0) {
            f41521h = !v2.INSTANCE.getNormalInstance().getBoolean(v2.SHOW_AI_AGENT, false) ? 1 : 2;
        }
        return f41521h;
    }

    @NotNull
    public final String getZaloPath() {
        if (f41517d == null) {
            f41517d = v2.INSTANCE.getNormalInstance().getString(v2.JOIN_ZALO_PATH, "");
        }
        String str = f41517d;
        return str == null ? "" : str;
    }
}
