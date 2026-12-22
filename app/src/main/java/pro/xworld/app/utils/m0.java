package pro.xworld.app.utils;

import android.content.res.Resources;
import com.alphawallet.app.C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;
import pro.xworld.app.WorldApplication;
import pro.xworld.app.net.bean.HomeTopRight;
import pro.xworld.app.net.bean.StoreBanner;
import pro.xworld.app.net.normal.NetHelper;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 {

    @NotNull
    public static final a Companion = new a(null);
    public static final kotlin.i Y = kotlin.j.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: pro.xworld.app.utils.l0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return m0.e();
        }
    });

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f41481B;
    public List C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public List f41482D;
    public boolean J;
    public boolean K;
    public boolean O;
    public String P;
    public final String V;
    public final String W;
    public String X;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f41486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f41487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f41488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f41490f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f41492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f41493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f41494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f41495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f41496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f41497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f41498n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f41500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f41501q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f41503s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f41504t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f41507w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f41509y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f41510z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f41485a = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f41491g = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f41499o = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f41502r = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f41505u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f41506v = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f41508x = "";
    public final HashMap A = new HashMap();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f41483E = "https://xworlds.link";
    public final String F = "loginAT";
    public final String G = "bindAT";

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final String f41484H = "login_telegram";
    public final String I = "bind_telegram";
    public final String L = "717963E89EFD725E52E0CD";
    public final String M = "8DF4177162914A6B0E526D";
    public final String N = "51365FA8DDD2D67763809B";
    public long Q = -1;
    public String R = "";
    public String S = "";
    public final List T = kotlin.collections.f0.listOf((Object[]) new String[]{C.TELEGRAM_PACKAGE_NAME, "org.telegram.messenger.web", "org.thunderdog.challegram", "org.telegram.plus", "org.telegram.messenges", "the.best.gram", "org.vidogram.messenger", "org.vidogram.lite", "com.iMe.android"});
    public final List U = kotlin.collections.f0.listOf((Object[]) new String[]{"com.facebook.katana", "com.facebook.lite"});

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getInstance$annotations() {
        }

        @NotNull
        public final m0 getInstance() {
            return (m0) m0.Y.getValue();
        }

        public a() {
        }
    }

    public m0() {
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = "717963E89EFD725E52E0CD".substring(0, 18);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        String strSubstring2 = "717963E89EFD725E52E0CD".substring(20);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        this.V = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        String strSubstring3 = "8DF4177162914A6B0E526D".substring(0, 18);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        sb3.append(strSubstring3);
        String strSubstring4 = "8DF4177162914A6B0E526D".substring(20);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        sb3.append(strSubstring4);
        this.W = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        String strSubstring5 = "51365FA8DDD2D67763809B".substring(0, 18);
        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
        sb4.append(strSubstring5);
        String strSubstring6 = "51365FA8DDD2D67763809B".substring(20);
        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
        sb4.append(strSubstring6);
        this.X = sb4.toString();
    }

    public static /* synthetic */ String c(m0 m0Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 16;
        }
        return m0Var.b(i10);
    }

    public static final m0 e() {
        return new m0();
    }

    @NotNull
    public static final m0 getInstance() {
        return Companion.getInstance();
    }

    public final String b(int i10) {
        List listPlus = kotlin.collections.p0.plus((Collection) kotlin.collections.p0.plus((Iterable) new kotlin.ranges.b('A', 'Z'), (Iterable) new kotlin.ranges.b('a', 'z')), (Iterable) new kotlin.ranges.b('0', '9'));
        IntRange intRange = new IntRange(1, i10);
        ArrayList arrayList = new ArrayList(kotlin.collections.g0.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((kotlin.collections.w0) it).nextInt();
            Character ch2 = (Character) kotlin.collections.p0.random(listPlus, Random.INSTANCE);
            ch2.charValue();
            arrayList.add(ch2);
        }
        return kotlin.collections.p0.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public final String checkTelegram(@NotNull String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        v2 v2Var = v2.INSTANCE;
        String string = v2Var.getNormalInstance().getString(v2.TELEGRAM_BOT, "");
        if (string == null || string.length() == 0) {
            return "";
        }
        if (Intrinsics.areEqual(state, this.f41484H)) {
            v2Var.getCollectionInstance().put(v2.STATE_TELEGRAM, this.f41484H);
            return string;
        }
        if (Intrinsics.areEqual(state, this.I)) {
            v2Var.getCollectionInstance().put(v2.STATE_TELEGRAM, this.I);
        }
        return string;
    }

    public final String d() {
        String language;
        Locale local = z0.getLocal(Resources.getSystem().getConfiguration());
        return (local == null || (language = local.getLanguage()) == null) ? "en-US" : language;
    }

    @NotNull
    public final String getAfAdset() {
        return this.f41506v;
    }

    @NotNull
    public final String getApShareVideo() {
        return this.S;
    }

    @NotNull
    public final String getApShareWebPath() {
        return this.R;
    }

    public final long getApTaskId() {
        return this.Q;
    }

    @NotNull
    public final String getAuthorizeTelegramLinkToApp(@NotNull String bot) {
        Intrinsics.checkNotNullParameter(bot, "bot");
        return "tg://resolve?domain=" + bot + "&start=start";
    }

    @NotNull
    public final String getAuthorizeTelegramLinkToWeb(@NotNull String bot) {
        Intrinsics.checkNotNullParameter(bot, "bot");
        return "https://t.me/" + bot + "?start=start";
    }

    @NotNull
    public final String getAuthorizeTwitterLink(@NotNull String stateTwitter) {
        Intrinsics.checkNotNullParameter(stateTwitter, "stateTwitter");
        String str = stateTwitter + c(this, 0, 1, null);
        String string = WorldApplication.INSTANCE.instance().getString(R$string.twitter_client_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = "scope=offline.access%20users.read%20tweet.read&state=" + str + "&code_challenge=challenge&code_challenge_method=plain";
        if (Intrinsics.areEqual(stateTwitter, this.F)) {
            v2.INSTANCE.getCollectionInstance().put(v2.LOGIN_STATE_TWITTER, str);
        } else if (Intrinsics.areEqual(stateTwitter, this.G)) {
            v2.INSTANCE.getCollectionInstance().put(v2.BIND_STATE_TWITTER, str);
        }
        return "https://twitter.com/i/oauth2/authorize?response_type=code&client_id=" + string + "&redirect_uri=" + this.f41483E + '&' + str2;
    }

    public final boolean getCq() {
        return this.J;
    }

    public final boolean getCrm() {
        return this.K;
    }

    public final boolean getDarkModel() {
        return this.O;
    }

    @NotNull
    public final String getDebugWeb() {
        return this.f41508x;
    }

    @NotNull
    public final HashMap<String, String> getDeeplinkProducts() {
        return this.A;
    }

    @NotNull
    public final String getDpContent() {
        return this.f41491g;
    }

    @NotNull
    public final List<String> getFacebookList() {
        return this.U;
    }

    public final boolean getGotoDeeplink() {
        return this.f41489e;
    }

    public final boolean getGotoEvent() {
        return this.f41495k;
    }

    public final boolean getGotoNormal() {
        return this.f41497m;
    }

    public final boolean getGotoPost() {
        return this.f41492h;
    }

    public final boolean getGotoSetField() {
        return this.f41494j;
    }

    public final boolean getGotoTgAccount() {
        return this.f41503s;
    }

    public final boolean getGotoXAccount() {
        return this.f41500p;
    }

    @NotNull
    public final String getH5Language() {
        String str;
        if (this.f41486b == null) {
            setLanguage();
        }
        String str2 = this.f41486b;
        str = "en-US";
        if (str2 != null) {
            str = kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "zh", false, 2, (Object) null) ? "zh-CN" : "en-US";
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "vi", false, 2, (Object) null)) {
                str = "vi-VN";
            }
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "pt", false, 2, (Object) null)) {
                str = "pt-BR";
            }
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "id", false, 2, (Object) null) || kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "in", false, 2, (Object) null)) {
                str = "id-ID";
            }
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "th", false, 2, (Object) null)) {
                str = "th-TH";
            }
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "ms", false, 2, (Object) null)) {
                str = "ms-MY";
            }
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "ru", false, 2, (Object) null)) {
                str = "ru-RU";
            }
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "es", false, 2, (Object) null)) {
                str = "es-MX";
            }
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "ko", false, 2, (Object) null)) {
                str = "ko-KR";
            }
            if (kotlin.text.e0.contains$default((CharSequence) str2, (CharSequence) "ja", false, 2, (Object) null)) {
                return "ja-JP";
            }
        }
        return str;
    }

    @NotNull
    public final String getH5PopUrl() {
        return "https://game-sg.flygame.io/pvp_popup/index.html?locale=" + getH5Language();
    }

    @NotNull
    public final String getH5Url() {
        return "https://web.xworld.pro/" + getH5Language();
    }

    @NotNull
    public final String getH5Url1() {
        return "https://web.xworld.pro";
    }

    public final boolean getHasShowedDeeplink() {
        return this.f41490f;
    }

    public final boolean getHasShowedEvent() {
        return this.f41496l;
    }

    public final boolean getHasShowedNormal() {
        return this.f41498n;
    }

    public final boolean getHasShowedPost() {
        return this.f41493i;
    }

    public final boolean getHasShowedTgAccount() {
        return this.f41504t;
    }

    public final boolean getHasShowedXAccount() {
        return this.f41501q;
    }

    public final List<HomeTopRight> getHomeTopRight() {
        return this.f41482D;
    }

    public final String getLanguage() {
        return this.f41486b;
    }

    public final boolean getNeedCheckTwoPermission() {
        return this.f41481B;
    }

    public final String getNewbieGuideStep1() {
        return this.P;
    }

    @NotNull
    public final String getNormalLink() {
        return this.f41499o;
    }

    @NotNull
    public final String getQ() {
        return this.V;
    }

    @NotNull
    public final String getQ1() {
        return this.W;
    }

    @NotNull
    public final String getQ2() {
        return this.X;
    }

    @NotNull
    public final String getRedirectAccount() {
        return this.f41483E;
    }

    public final long getStartTime() {
        return this.f41507w;
    }

    @NotNull
    public final String getStateBindTelegram() {
        return this.I;
    }

    @NotNull
    public final String getStateBindTwitter() {
        return this.G;
    }

    @NotNull
    public final String getStateLoginTelegram() {
        return this.f41484H;
    }

    @NotNull
    public final String getStateLoginTwitter() {
        return this.F;
    }

    public final List<StoreBanner> getStoreBanner() {
        return this.C;
    }

    @NotNull
    public final List<String> getTelegramList() {
        return this.T;
    }

    public final String getTempGamePkg() {
        return this.f41509y;
    }

    public final String getTempGameProductId() {
        return this.f41510z;
    }

    public final String getTempPartnerRelayData() {
        return this.f41487c;
    }

    public final String getTempPartnerScore() {
        return this.f41488d;
    }

    @NotNull
    public final String getTgDeeplink() {
        return this.f41505u;
    }

    @NotNull
    public final String getXDeeplink() {
        return this.f41502r;
    }

    public final void setAfAdset(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41506v = str;
    }

    public final void setApShareVideo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.S = str;
    }

    public final void setApShareWebPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.R = str;
    }

    public final void setApTaskId(long j10) {
        this.Q = j10;
    }

    public final void setCq(boolean z10) {
        this.J = z10;
    }

    public final void setCrm(boolean z10) {
        this.K = z10;
    }

    public final void setDarkModel(boolean z10) {
        this.O = z10;
    }

    public final void setDebugWeb(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41508x = str;
    }

    public final void setDpContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41491g = str;
    }

    public final void setGotoDeeplink(boolean z10) {
        this.f41489e = z10;
    }

    public final void setGotoEvent(boolean z10) {
        this.f41495k = z10;
    }

    public final void setGotoNormal(boolean z10) {
        this.f41497m = z10;
    }

    public final void setGotoPost(boolean z10) {
        this.f41492h = z10;
    }

    public final void setGotoSetField(boolean z10) {
        this.f41494j = z10;
    }

    public final void setGotoTgAccount(boolean z10) {
        this.f41503s = z10;
    }

    public final void setGotoXAccount(boolean z10) {
        this.f41500p = z10;
    }

    public final void setHasShowedDeeplink(boolean z10) {
        this.f41490f = z10;
    }

    public final void setHasShowedEvent(boolean z10) {
        this.f41496l = z10;
    }

    public final void setHasShowedNormal(boolean z10) {
        this.f41498n = z10;
    }

    public final void setHasShowedPost(boolean z10) {
        this.f41493i = z10;
    }

    public final void setHasShowedTgAccount(boolean z10) {
        this.f41504t = z10;
    }

    public final void setHasShowedXAccount(boolean z10) {
        this.f41501q = z10;
    }

    public final void setHomeTopRight(List<HomeTopRight> list) {
        this.f41482D = list;
    }

    public final void setLanguage(String str) {
        this.f41486b = str;
    }

    public final void setNeedCheckTwoPermission(boolean z10) {
        this.f41481B = z10;
    }

    public final void setNewbieGuideStep1(String str) {
        this.P = str;
    }

    public final void setNormalLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41499o = str;
    }

    public final void setQ2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.X = str;
    }

    public final void setStartTime(long j10) {
        this.f41507w = j10;
    }

    public final void setStoreBanner(List<StoreBanner> list) {
        this.C = list;
    }

    public final void setTempGamePkg(String str) {
        this.f41509y = str;
    }

    public final void setTempGameProductId(String str) {
        this.f41510z = str;
    }

    public final void setTempPartnerRelayData(String str) {
        this.f41487c = str;
    }

    public final void setTempPartnerScore(String str) {
        this.f41488d = str;
    }

    public final void setTgDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41505u = str;
    }

    public final void setXDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41502r = str;
    }

    public final void setLanguage() {
        if (this.f41486b == null) {
            synchronized (this.f41485a) {
                this.f41486b = d();
                Unit unit = Unit.INSTANCE;
            }
        }
        NetHelper.Companion companion = NetHelper.INSTANCE;
        companion.getInstance().setLanguage(getH5Language());
        NetHelper companion2 = companion.getInstance();
        String countryCode = pro.xworld.app.c.getCountryCode();
        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
        companion2.setCountryCode(countryCode);
    }
}
