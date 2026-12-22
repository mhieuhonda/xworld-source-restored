package io.adjoe.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.adjoe.core.net.aa;
import io.adjoe.core.net.b9;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.d6;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.k9;
import io.adjoe.core.net.q9;
import io.adjoe.core.net.r9;
import io.adjoe.core.net.w;
import io.adjoe.core.net.y9;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.core.net.z9;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.c1;
import kotlin.collections.m1;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001WB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0015\u0010\u0019J'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u0015\u0010\u001cJ/\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0015\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001f\u0010 J!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b\u001f\u0010$J)\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0018\u001a\u00020%H\u0007¢\u0006\u0004\b\u001f\u0010&J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b)\u0010*J'\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020+H\u0007¢\u0006\u0004\b)\u0010,J\u001f\u0010.\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00100\u001a\u00020\"H\u0007¢\u0006\u0004\b1\u00102J)\u00106\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b6\u00107J3\u00106\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00112\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u00132\b\u00100\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b6\u00108J\u000f\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u0002092\u0006\u0010!\u001a\u00020\u0011H\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u0002092\u0006\u0010!\u001a\u00020\u0011H\u0007¢\u0006\u0004\b>\u0010=J\u0019\u0010?\u001a\u0004\u0018\u00010\u00132\u0006\u0010!\u001a\u00020\u0011H\u0007¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0007¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00042\u0006\u0010D\u001a\u000209H\u0007¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u0002038\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010O\u001a\u0002038FX\u0087\u0004¢\u0006\f\u0012\u0004\bN\u0010\u0003\u001a\u0004\bL\u0010MR\u001a\u0010R\u001a\u0002038FX\u0087\u0004¢\u0006\f\u0012\u0004\bQ\u0010\u0003\u001a\u0004\bP\u0010MR\u001a\u0010V\u001a\u00020\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\bU\u0010\u0003\u001a\u0004\bS\u0010T¨\u0006X"}, d2 = {"Lio/adjoe/sdk/Playtime;", "", "<init>", "()V", "", "removeEventListener", "Lio/adjoe/sdk/PlaytimeEventListener;", "eventListener", "addEventListener", "(Lio/adjoe/sdk/PlaytimeEventListener;)V", "removeCatalogListener", "Lio/adjoe/sdk/PlaytimeCatalogListener;", "catalogListener", "setCatalogListener", "(Lio/adjoe/sdk/PlaytimeCatalogListener;)V", "getCatalogListener", "()Lio/adjoe/sdk/PlaytimeCatalogListener;", "Landroid/content/Context;", "context", "", "sdkHash", "init", "(Landroid/content/Context;Ljava/lang/String;)V", "Lio/adjoe/sdk/PlaytimeInitialisationListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Landroid/content/Context;Ljava/lang/String;Lio/adjoe/sdk/PlaytimeInitialisationListener;)V", "Lio/adjoe/sdk/PlaytimeOptions;", "options", "(Landroid/content/Context;Ljava/lang/String;Lio/adjoe/sdk/PlaytimeOptions;)V", "(Landroid/content/Context;Ljava/lang/String;Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/PlaytimeInitialisationListener;)V", "Landroid/content/Intent;", "getCatalogIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "ctx", "Lio/adjoe/sdk/PlaytimeParams;", "playtimeParams", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;)Landroid/content/Intent;", "Lio/adjoe/sdk/PlaytimeCatalogIntentListener;", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;Lio/adjoe/sdk/PlaytimeCatalogIntentListener;)V", "Landroid/app/Activity;", "activity", "showCatalog", "(Landroid/app/Activity;Lio/adjoe/sdk/PlaytimeOptions;)V", "Lio/adjoe/sdk/PlaytimeCatalogLaunchListener;", "(Landroid/app/Activity;Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/PlaytimeCatalogLaunchListener;)V", "Lio/adjoe/sdk/PlaytimeOptionsListener;", "setPlaytimeOptions", "(Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/PlaytimeOptionsListener;)V", "params", "setUAParams", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;)V", "", "event", "extra", "sendUserEvent", "(Landroid/content/Context;ILjava/lang/String;)V", "(Landroid/content/Context;ILjava/lang/String;Lio/adjoe/sdk/PlaytimeParams;)V", "", "isInitialized", "()Z", "hasAcceptedTOS", "(Landroid/content/Context;)Z", "hasAcceptedUsagePermission", "getUserId", "(Landroid/content/Context;)Ljava/lang/String;", "Lio/adjoe/sdk/PlaytimeStatus;", "getStatus", "()Lio/adjoe/sdk/PlaytimeStatus;", "a", "(Z)V", "teardown", "(Landroid/content/Context;)V", "TAG", "Ljava/lang/String;", "EVENT_TEASER_SHOWN", "I", "getVersion", "()I", "getVersion$annotations", "version", "getPreReleaseVersion", "getPreReleaseVersion$annotations", "preReleaseVersion", "getVersionName", "()Ljava/lang/String;", "getVersionName$annotations", "versionName", "CampaignType", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Playtime {
    public static final int EVENT_TEASER_SHOWN = 14;

    @NotNull
    public static final String TAG = "Playtime";

    @NotNull
    public static final Playtime INSTANCE = new Playtime();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q9 f27606a = (q9) z3.f26773D.getValue();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/Playtime$CampaignType;", "", "ORGANIC", "AFFILIATE", "INCENT", "NETWORK", nd.e.LEVEL_NAME_NONE, "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CampaignType {
        public static final CampaignType AFFILIATE;
        public static final CampaignType INCENT;
        public static final CampaignType NETWORK;
        public static final CampaignType NONE;
        public static final CampaignType ORGANIC;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ CampaignType[] f27607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ kotlin.enums.a f27608b;

        static {
            CampaignType campaignType = new CampaignType("ORGANIC", 0);
            ORGANIC = campaignType;
            CampaignType campaignType2 = new CampaignType("AFFILIATE", 1);
            AFFILIATE = campaignType2;
            CampaignType campaignType3 = new CampaignType("INCENT", 2);
            INCENT = campaignType3;
            CampaignType campaignType4 = new CampaignType("NETWORK", 3);
            NETWORK = campaignType4;
            CampaignType campaignType5 = new CampaignType(nd.e.LEVEL_NAME_NONE, 4);
            NONE = campaignType5;
            CampaignType[] campaignTypeArr = {campaignType, campaignType2, campaignType3, campaignType4, campaignType5};
            f27607a = campaignTypeArr;
            f27608b = kotlin.enums.b.enumEntries(campaignTypeArr);
        }

        public CampaignType(String str, int i10) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return f27608b;
        }

        public static CampaignType valueOf(String str) {
            return (CampaignType) Enum.valueOf(CampaignType.class, str);
        }

        public static CampaignType[] values() {
            return (CampaignType[]) f27607a.clone();
        }
    }

    private Playtime() {
    }

    public static final void a(boolean a10) {
        ((aa) f27606a).f25851a = a10;
    }

    public static final void addEventListener(@NotNull PlaytimeEventListener eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(eventListener, "playtimeEventListener");
        ((z4) z3.G.getValue()).f26807b = eventListener;
    }

    @NotNull
    public static final Intent getCatalogIntent(@NotNull Context context) throws PlaytimeException {
        Intrinsics.checkNotNullParameter(context, "context");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        return getCatalogIntent(context, null);
    }

    public static final PlaytimeCatalogListener getCatalogListener() {
        return ((aa) f27606a).f25853c;
    }

    public static final int getPreReleaseVersion() {
        return 0;
    }

    public static /* synthetic */ void getPreReleaseVersion$annotations() {
    }

    @NotNull
    public static final PlaytimeStatus getStatus() {
        ((aa) f27606a).getClass();
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        Set defaultValue = m1.emptySet();
        Intrinsics.checkNotNullParameter("CampaignsState", v8.a.DID_METHOD_KEY);
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Set<String> set = cfVar.f25970a.get("CampaignsState", p0.toSet(defaultValue));
        boolean z10 = d6.f25985b.get();
        Integer num = (Integer) cfVar.a("tg", Integer.TYPE, null);
        if (num != null && num.intValue() == -1) {
            num = null;
        }
        Boolean bool = (Boolean) cfVar.a("PermanentFraudStatus", Boolean.TYPE, null);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        PlaytimeCampaignsStateUtil playtimeCampaignsStateUtil = PlaytimeCampaignsStateUtil.INSTANCE;
        return new PlaytimeStatus(z10, new PlaytimeStatusDetails(zBooleanValue, playtimeCampaignsStateUtil.isCampaignsAvailable(set), playtimeCampaignsStateUtil.getCampaignState(set), num));
    }

    public static final String getUserId(@NotNull Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (io.adjoe.sdk.internal.o.x(ctx) == null) {
            ((JoeLogger) e7.f26033a.getValue()).info("Cannot retrieve user because the context is null.").withTag(f7.f26059a).log();
            return null;
        }
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        Intrinsics.checkNotNullParameter("g", v8.a.DID_METHOD_KEY);
        Intrinsics.checkNotNullParameter("", "defaultValue");
        return cfVar.f25970a.get("g", "");
    }

    public static final int getVersion() {
        return 40503200;
    }

    public static /* synthetic */ void getVersion$annotations() {
    }

    @NotNull
    public static final String getVersionName() {
        return "4.5.3";
    }

    public static /* synthetic */ void getVersionName$annotations() {
    }

    public static final boolean hasAcceptedTOS(@NotNull Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        Intrinsics.checkNotNullParameter("i", v8.a.DID_METHOD_KEY);
        return cfVar.f25970a.get("i", false);
    }

    public static final boolean hasAcceptedUsagePermission(@NotNull Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context contextX = io.adjoe.sdk.internal.o.x(ctx);
        if (contextX == null) {
            return false;
        }
        return io.adjoe.sdk.internal.o.t(contextX);
    }

    public static final void init(@NotNull Context context, @NotNull String sdkHash) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        LogTag logTag = k9.f26275a;
        k9.a(context, sdkHash, (PlaytimeOptions) null, InitType.EXPLICIT, (PlaytimeInitialisationListener) null, 52);
    }

    public static final boolean isInitialized() {
        ((aa) f27606a).getClass();
        return d6.f25985b.get();
    }

    public static final void removeCatalogListener() {
        ((aa) f27606a).f25853c = null;
    }

    public static final void removeEventListener() {
        ((aa) f27606a).getClass();
        ((z4) z3.G.getValue()).f26807b = null;
    }

    public static final void sendUserEvent(@NotNull Context context, int event, String extra) throws PlaytimeNotInitializedException {
        Intrinsics.checkNotNullParameter(context, "context");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        sendUserEvent(context, event, extra, null);
    }

    public static final void setCatalogListener(@NotNull PlaytimeCatalogListener catalogListener) {
        Intrinsics.checkNotNullParameter(catalogListener, "catalogListener");
        aa aaVar = (aa) f27606a;
        aaVar.getClass();
        Intrinsics.checkNotNullParameter(catalogListener, "playtimeCatalogListener");
        aaVar.f25853c = catalogListener;
    }

    public static final void setPlaytimeOptions(@NotNull PlaytimeOptions options, @NotNull PlaytimeOptionsListener listener) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        k9.a(options, InitType.EXPLICIT, new y9(listener), new z9(listener));
    }

    public static final void setUAParams(@NotNull Context context, @NotNull PlaytimeParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        w.a(params);
    }

    public static final void showCatalog(@NotNull Activity activity, @NotNull PlaytimeOptions options) throws PlaytimeException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(options, "options");
        aa aaVar = (aa) f27606a;
        aaVar.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(options, "options");
        AsyncTimer asyncTimerStartAsyncTimer = ((SDKMonitor) aaVar.f25854d.getValue()).startAsyncTimer(MetricName.PLAYTIME_SHOW_CATALOG);
        try {
            aaVar.a(activity, options);
            AsyncTimer.DefaultImpls.finish$default(asyncTimerStartAsyncTimer, false, 1, null);
        } catch (PlaytimeException e10) {
            asyncTimerStartAsyncTimer.finish(true);
            throw e10;
        }
    }

    public static final void teardown(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        b9 b9Var = b9.f25885a;
        Context context2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getApplicationContext(...)");
        Intrinsics.checkNotNullParameter(context2, "context");
        synchronized (b9Var) {
            if (b9.f25886b) {
                ((JoeLogger) e7.f26033a.getValue()).trace("deinit already in progress, ignoring reentrant call").withTag(f7.f26059a).log();
                return;
            }
            if (!d6.f25985b.get() && !d6.f25987d.get()) {
                ((JoeLogger) e7.f26033a.getValue()).trace("deinit called but SDK is not initialized; nothing to do").withTag(f7.f26059a).log();
                return;
            }
            b9.f25886b = true;
            Unit unit = Unit.INSTANCE;
            try {
                kotlin.i iVar = e7.f26033a;
                JoeLogger.Log logTrace = ((JoeLogger) iVar.getValue()).trace("Playtime SDK de-initialization started");
                LogTag logTag = f7.f26059a;
                logTrace.withTag(logTag).log();
                b9.a();
                b9.a(context2);
                b9.b(context2);
                b9.g();
                b9.b();
                b9.d();
                b9.e();
                b9.f();
                b9.c();
                ((JoeLogger) iVar.getValue()).trace("Playtime SDK de-initialization complete").withTag(logTag).log();
            } finally {
                b9.f25886b = false;
            }
        }
    }

    @NotNull
    public static final Intent getCatalogIntent(@NotNull Context ctx, PlaytimeParams playtimeParams) throws PlaytimeException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        aa aaVar = (aa) f27606a;
        aaVar.getClass();
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (Intent) ((SDKMonitor) aaVar.f25854d.getValue()).measure(MetricName.PLAYTIME_SHOW_CATALOG, new r9(aaVar, ctx, playtimeParams));
    }

    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeInitialisationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LogTag logTag = k9.f26275a;
        k9.a(context, sdkHash, (PlaytimeOptions) null, InitType.EXPLICIT, listener, 36);
    }

    public static final void sendUserEvent(@NotNull Context ctx, int event, String extra, PlaytimeParams params) throws PlaytimeNotInitializedException {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context context = io.adjoe.sdk.internal.o.x(ctx);
        if (!d6.f25985b.get()) {
            ((JoeLogger) e7.f26033a.getValue()).info("Cannot send a user event because the SDK is not initialized.").withTag(f7.f26059a).log();
            throw PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m4890getThrowable();
        }
        if (context == null) {
            ((JoeLogger) e7.f26033a.getValue()).info("Cannot send a user event because the context is null.").withTag(f7.f26059a).log();
            return;
        }
        if (!io.adjoe.sdk.internal.o.q(context) && 14 != event && 12 != event) {
            ((JoeLogger) e7.f26033a.getValue()).info("Cannot send a user event. Please check with Adjoe team about custom integration.").withTag(f7.f26059a).log();
            return;
        }
        w.a(params);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            switch (event) {
                case 1:
                    str = "agb_shown";
                    break;
                case 2:
                    str = "agb_accepted";
                    break;
                case 3:
                    str = "agb_declined";
                    break;
                case 4:
                    str = "usage_permission_accepted";
                    break;
                case 5:
                    str = "usage_permission_denied";
                    break;
                case 6:
                case 11:
                default:
                    return;
                case 7:
                    str = "video_play";
                    if (extra != null) {
                        linkedHashMap.put("VideoAppId", extra);
                    }
                    break;
                case 8:
                    str = "video_pause";
                    if (extra != null) {
                        linkedHashMap.put("VideoAppId", extra);
                    }
                    break;
                case 9:
                    str = "video_ended";
                    if (extra != null) {
                        linkedHashMap.put("VideoAppId", extra);
                    }
                    break;
                case 10:
                    str = "campaigns_screen_shown";
                    break;
                case 12:
                    str = FirebaseAnalytics.Event.APP_OPEN;
                    break;
                case 13:
                    str = "first_impression";
                    break;
                case 14:
                    str = "teaser_shown";
                    break;
            }
            String str2 = str;
            ((JoeLogger) e7.f26033a.getValue()).info("Sending user event \"" + str2 + "\".").withTag(f7.f26059a).log();
            c9 event2 = new c9(str2, (d9) null, c1.emptyMap(), linkedHashMap, params, 34);
            z4 z4Var = (z4) z3.G.getValue();
            z4Var.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(event2, "event");
            z4Var.a(context, event2, null);
        } catch (Exception e10) {
            kotlin.i iVar = e7.f26033a;
            JoeLogger.Log logWarn = ((JoeLogger) iVar.getValue()).warn("Error sending user event");
            LogTag logTag = f7.f26059a;
            logWarn.withTag(logTag).withError(e10).log();
            ((JoeLogger) iVar.getValue()).info("An error occurred while sending a user event.").withTag(logTag).log();
        }
    }

    public static final void getCatalogIntent(@NotNull Context ctx, PlaytimeParams playtimeParams, @NotNull PlaytimeCatalogIntentListener listener) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(listener, "listener");
        aa aaVar = (aa) f27606a;
        aaVar.getClass();
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intent intent = (Intent) ((SDKMonitor) aaVar.f25854d.getValue()).measure(MetricName.PLAYTIME_SHOW_CATALOG, new r9(aaVar, ctx, playtimeParams));
            ((JoeLogger) e7.f26033a.getValue()).info("Playtime Catalog Intent created successfully.").withTag(f7.f26059a).log();
            listener.onCatalogIntentReady(intent);
        } catch (PlaytimeException e10) {
            ((JoeLogger) e7.f26033a.getValue()).info("An error occurred while creating the catalog intent.").withTag(f7.f26059a).log();
            listener.onError(e10);
        }
    }

    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeOptions options) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(options, "options");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(options, "options");
        LogTag logTag = k9.f26275a;
        k9.a(context, sdkHash, options, InitType.EXPLICIT, (PlaytimeInitialisationListener) null, 48);
    }

    public static final void showCatalog(@NotNull Activity activity, @NotNull PlaytimeOptions options, @NotNull PlaytimeCatalogLaunchListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        aa aaVar = (aa) f27606a;
        aaVar.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(options, "options");
            AsyncTimer asyncTimerStartAsyncTimer = ((SDKMonitor) aaVar.f25854d.getValue()).startAsyncTimer(MetricName.PLAYTIME_SHOW_CATALOG);
            try {
                aaVar.a(activity, options);
                AsyncTimer.DefaultImpls.finish$default(asyncTimerStartAsyncTimer, false, 1, null);
                ((JoeLogger) e7.f26033a.getValue()).info("Playtime Catalog launched successfully.").withTag(f7.f26059a).log();
                listener.onCatalogLaunched();
            } catch (PlaytimeException e10) {
                asyncTimerStartAsyncTimer.finish(true);
                throw e10;
            }
        } catch (PlaytimeException e11) {
            ((JoeLogger) e7.f26033a.getValue()).info("An error occurred while launching the catalog.").withTag(f7.f26059a).log();
            listener.onError(e11);
        }
    }

    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeOptions options, @NotNull PlaytimeInitialisationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((aa) f27606a).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LogTag logTag = k9.f26275a;
        k9.a(context, sdkHash, options, InitType.EXPLICIT, listener, 32);
    }
}
