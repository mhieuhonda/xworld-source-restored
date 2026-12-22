package io.adjoe.sdk.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import io.adjoe.core.net.Cif;
import io.adjoe.core.net.bd;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.q5;
import io.adjoe.core.net.r5;
import io.adjoe.core.net.x4;
import io.adjoe.core.net.z3;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.custom.AppDetails;
import io.adjoe.sdk.custom.CampaignEngagementType;
import io.adjoe.sdk.custom.PlaytimeAdvancePlusConfig;
import io.adjoe.sdk.custom.PlaytimeAdvancePlusEvent;
import io.adjoe.sdk.custom.PlaytimeCPAConfig;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseRewardConfig;
import io.adjoe.sdk.custom.PlaytimeStreakInfo;
import java.util.Date;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class PlaytimePartnerApp extends g {

    public interface ClickListener {
        void onAlreadyClicking();

        void onError(Exception exc);

        void onFinished();
    }

    public static final class Promotion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f27765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f27766b;

        public Promotion(@NonNull JSONObject jSONObject) {
            this.f27765a = jSONObject.optString("Name");
            this.f27766b = jSONObject.optString("Description");
        }

        public String getDescription() {
            return this.f27766b;
        }

        public String getName() {
            return this.f27765a;
        }
    }

    public static final class RewardLevel implements Comparable<RewardLevel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f27768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f27769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f27770d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f27771e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Date f27772f;

        public RewardLevel(int i10, long j10, long j11, long j12, String str, Date date) {
            this.f27767a = i10;
            this.f27768b = j10;
            this.f27769c = j11;
            this.f27770d = j12;
            this.f27771e = str;
            this.f27772f = date;
        }

        public long getCoinsWithoutPromotion() {
            return this.f27770d;
        }

        public int getLevel() {
            return this.f27767a;
        }

        public Date getRewardedAt() {
            return this.f27772f;
        }

        public long getSeconds() {
            return this.f27768b;
        }

        public long getValue() {
            return this.f27769c;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NonNull RewardLevel rewardLevel) {
            int i10 = this.f27767a;
            int i11 = rewardLevel.f27767a;
            LogTag logTag = o.f27854a;
            if (i10 < i11) {
                return -1;
            }
            return i10 == i11 ? 0 : 1;
        }
    }

    public interface ViewListener {
        void onAlreadyViewing();

        void onError();

        void onFinished();
    }

    public PlaytimePartnerApp(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Date date, Date date2, Date date3, Date date4, int i10, List list, x4 x4Var, Promotion promotion, boolean z10, String str9, String str10, boolean z11, Date date5, double d10, String str11, String str12, String str13, int i11, int i12, int i13, int i14, int i15, float f10, String str14, boolean z12, AppDetails appDetails) {
        super(str, str2, str3, str4, str5, str6, str7, str8, date, date2, date3, date4, i10, list, x4Var, promotion, z10, str9, str10, z11, date5, d10, str11, str12, str13, i11, i12, i13, i14, i15, f10, str14, z12, appDetails);
    }

    @Override // io.adjoe.sdk.internal.g
    @SuppressLint({"SyntheticAccessor"})
    public /* bridge */ /* synthetic */ void executeClick(Context context, FrameLayout frameLayout, PlaytimeParams playtimeParams, ClickListener clickListener) {
        super.executeClick(context, frameLayout, playtimeParams, clickListener);
    }

    public void executeEngagementClick(@NonNull Context context, ClickListener clickListener) {
        Context contextX = o.x(context);
        if (contextX == null) {
            Exception exc = new Exception("Could not execute engagement click for " + this.f27816b + " because the context is null.");
            ((JoeLogger) e7.f26033a.getValue()).info(exc.getMessage()).withTag(f7.f26059a).log();
            if (clickListener != null) {
                clickListener.onError(exc);
                return;
            }
            return;
        }
        if (!bd.a()) {
            Exception exc2 = new Exception("Could not execute engagement click for " + this.f27816b + " because API was not called on the main process");
            ((JoeLogger) e7.f26033a.getValue()).info(exc2.getMessage()).withTag(f7.f26059a).log();
            if (clickListener != null) {
                clickListener.onError(exc2);
                return;
            }
            return;
        }
        if (this.f27814a + 1200000 < System.currentTimeMillis()) {
            Exception exc3 = new Exception("Could not execute engagement click for " + this.f27816b + " because the campaign list is stale.");
            ((JoeLogger) e7.f26033a.getValue()).info(exc3.getMessage()).withTag(f7.f26059a).log();
            if (clickListener != null) {
                clickListener.onError(exc3);
                return;
            }
            return;
        }
        try {
            if (!this.f27812E.getAndSet(true)) {
                if (!Cif.a(this.K)) {
                    a(contextX, new PlaytimeParams.Builder().setUaNetwork(null).setUaChannel(null).build(), CampaignEngagementType.Engage.INSTANCE, clickListener);
                }
                this.f27812E.set(false);
            } else if (clickListener != null) {
                clickListener.onAlreadyClicking();
            } else {
                ((JoeLogger) e7.f26033a.getValue()).info("Engagement click is still being executed").withData("packageName", this.f27816b).withTag(f7.f26059a).log();
            }
        } catch (Exception e10) {
            kotlin.i iVar = e7.f26033a;
            ((JoeLogger) iVar.getValue()).warn("Unexpected error").withTag(g.f27808b0).withError(e10).log();
            Exception exc4 = new Exception("An error occurred while executing click for " + this.f27816b + " (5).");
            ((JoeLogger) iVar.getValue()).info(exc4.getMessage()).withTag(f7.f26059a).log();
            if (clickListener != null) {
                clickListener.onError(exc4);
            }
            this.f27812E.set(false);
        }
    }

    public void executeShowCampaignDetailClick(Context context, ClickListener clickListener) {
        PlaytimePartnerApp playtimePartnerApp;
        Context contextX = o.x(context);
        if (contextX == null) {
            Exception exc = new Exception("Could not show detail for " + this.f27816b + " because the context is null.");
            ((JoeLogger) e7.f26033a.getValue()).info(exc.getMessage()).withTag(f7.f26059a).log();
            if (clickListener != null) {
                clickListener.onError(exc);
                return;
            }
            return;
        }
        if (this.G.getAndSet(true)) {
            if (clickListener != null) {
                clickListener.onAlreadyClicking();
                return;
            } else {
                ((JoeLogger) e7.f26033a.getValue()).info("Showing detail is still being executed").withData("packageName", this.f27816b).withTag(f7.f26059a).log();
                return;
            }
        }
        try {
            playtimePartnerApp = this;
            try {
                z3.b().a(contextX, playtimePartnerApp, CampaignEngagementType.Engage.INSTANCE, new r5(q5.f26483c), new c(this, clickListener));
            } catch (Exception unused) {
                clickListener.onError(null);
                playtimePartnerApp.G.set(false);
            }
        } catch (Exception unused2) {
            playtimePartnerApp = this;
        }
    }

    @Override // io.adjoe.sdk.internal.g
    public /* bridge */ /* synthetic */ void executeView(Context context, FrameLayout frameLayout, PlaytimeParams playtimeParams, ViewListener viewListener) {
        super.executeView(context, frameLayout, playtimeParams, viewListener);
    }

    public int getAdvanceDailyLimit() {
        return this.O;
    }

    public String getAdvancePlusActionDescription() {
        return this.S;
    }

    public int getAdvancePlusCoins() {
        return this.Q;
    }

    public PlaytimeAdvancePlusConfig getAdvancePlusConfig() {
        return this.T;
    }

    public String getAdvancePlusRewardedAction() {
        return this.R;
    }

    public int getAdvanceRewardCoins() {
        return this.f27839y;
    }

    public int getAdvanceTotalLimit() {
        return this.P;
    }

    public String getAppCategory() {
        return this.f27835u;
    }

    public AppDetails getAppDetails() {
        return this.C;
    }

    public PlaytimeCPAConfig getCPAConfig() {
        x4 x4Var = this.f27828n;
        if (x4Var != null) {
            return x4Var.f26718d;
        }
        return null;
    }

    public String getCampaignType() {
        return this.M;
    }

    public String getCampaignUUID() {
        return this.f27817c;
    }

    public String getClickRedirectWebURL() {
        return this.f27838x;
    }

    public int getCoinStreakMaxCoinAmount() {
        return this.V;
    }

    public int getCoinsCollected() {
        return this.f27840z;
    }

    public Date getCreatedAt() {
        return this.f27833s;
    }

    public String getDescription() {
        return this.f27819e;
    }

    public PlaytimePromoEvent getEvent() {
        return this.N;
    }

    public Date getExpiresAt() {
        return this.f27826l;
    }

    public String getIconURL() {
        return this.f27820f;
    }

    public PlaytimeInAppPurchaseRewardConfig getInAppPurchaseRewardConfig() {
        x4 x4Var = this.f27828n;
        if (x4Var != null) {
            return x4Var.f26716b;
        }
        return null;
    }

    public Date getInstallDate() {
        return this.f27823i;
    }

    public String getLandscapeImageURL() {
        return this.f27821g;
    }

    public double getMultiplier() {
        return this.f27834t;
    }

    public String getName() {
        return this.f27818d;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042 A[Catch: Exception -> 0x0051, TRY_LEAVE, TryCatch #0 {Exception -> 0x0051, blocks: (B:3:0x0003, B:7:0x000e, B:17:0x0036, B:18:0x003c, B:20:0x0042, B:10:0x0015, B:13:0x0023, B:16:0x0034), top: B:29:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.adjoe.sdk.internal.PlaytimePartnerApp.RewardLevel getNextRewardLevel(@androidx.annotation.NonNull android.content.Context r9) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            android.content.Context r9 = r9.getApplicationContext()     // Catch: java.lang.Exception -> L51
            java.util.List r3 = r8.f27827m     // Catch: java.lang.Exception -> L51
            if (r3 == 0) goto L53
            if (r9 != 0) goto Le
            goto L53
        Le:
            java.lang.String r3 = r8.f27816b     // Catch: java.lang.Exception -> L51
            io.adjoe.logger.LogTag r4 = io.adjoe.sdk.internal.o.f27854a     // Catch: java.lang.Exception -> L51
            if (r3 != 0) goto L15
            goto L21
        L15:
            io.adjoe.core.net.td r4 = io.adjoe.core.net.fe.f26095b     // Catch: java.lang.Exception -> L51
            io.adjoe.core.net.fe r5 = r4.a(r9)     // Catch: java.lang.Exception -> L51
            io.adjoe.core.net.g7 r5 = r5.c(r3)     // Catch: java.lang.Exception -> L51
            if (r5 != 0) goto L23
        L21:
            r9 = -1
            goto L36
        L23:
            io.adjoe.core.net.fe r9 = r4.a(r9)     // Catch: java.lang.Exception -> L51
            long r4 = r5.f26133m     // Catch: java.lang.Exception -> L51
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r6
            io.adjoe.core.net.gd r9 = r9.a(r3, r4)     // Catch: java.lang.Exception -> L51
            if (r9 != 0) goto L34
            r9 = r1
            goto L36
        L34:
            int r9 = r9.f26142a     // Catch: java.lang.Exception -> L51
        L36:
            java.util.List r3 = r8.f27827m     // Catch: java.lang.Exception -> L51
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Exception -> L51
        L3c:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Exception -> L51
            if (r4 == 0) goto L6b
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Exception -> L51
            io.adjoe.sdk.internal.PlaytimePartnerApp$RewardLevel r4 = (io.adjoe.sdk.internal.PlaytimePartnerApp.RewardLevel) r4     // Catch: java.lang.Exception -> L51
            int r5 = r4.getLevel()     // Catch: java.lang.Exception -> L51
            int r6 = r9 + 1
            if (r5 != r6) goto L3c
            return r4
        L51:
            r9 = move-exception
            goto L54
        L53:
            return r2
        L54:
            kotlin.i r3 = io.adjoe.core.net.e7.f26033a
            java.lang.Object r3 = r3.getValue()
            io.adjoe.logger.JoeLogger r3 = (io.adjoe.logger.JoeLogger) r3
            java.lang.String r4 = "Unexpected error"
            io.adjoe.logger.JoeLogger$Log r3 = r3.warn(r4)
            io.adjoe.logger.LogTag[] r0 = new io.adjoe.logger.LogTag[r0]
            io.adjoe.logger.LogTag r4 = io.adjoe.sdk.internal.g.f27808b0
            r0[r1] = r4
            io.adjoe.core.net.o.a(r3, r0, r9)
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.PlaytimePartnerApp.getNextRewardLevel(android.content.Context):io.adjoe.sdk.internal.PlaytimePartnerApp$RewardLevel");
    }

    public Date getOfferExpiresAt() {
        return this.f27825k;
    }

    public int getOriginalTotalRewardCoins() {
        return this.f27810B;
    }

    @Override // io.adjoe.sdk.internal.g
    public String getPackageName() {
        return this.f27816b;
    }

    public String getPortraitImageURL() {
        return this.f27836v;
    }

    public String getPortraitVideoURL() {
        return this.f27837w;
    }

    public int getPosition() {
        return this.f27813H;
    }

    @Deprecated
    public int getPostInstallEventRewardCoins() {
        return this.f27839y;
    }

    public Promotion getPromotion() {
        return this.Z;
    }

    public String getPromotionTargetingType() {
        return this.f27815a0;
    }

    public long getRemainingUntilNextReward(@NonNull Context context) {
        try {
            long jA = o.a(context.getApplicationContext(), this.f27816b);
            if (jA < 0) {
                return -1L;
            }
            return jA;
        } catch (Exception e10) {
            io.adjoe.core.net.o.a(((JoeLogger) e7.f26033a.getValue()).warn("Unexpected error"), new LogTag[]{g.f27808b0}, e10);
            return -1L;
        }
    }

    public List getRewardConfig() {
        return this.f27827m;
    }

    public int getRewardingExpiresAfter() {
        return this.X;
    }

    public float getScore() {
        return this.I;
    }

    public Integer getSecondsToNextLevel() {
        x4 x4Var = this.f27828n;
        if (x4Var != null) {
            return x4Var.f26717c;
        }
        return null;
    }

    public String getStatus() {
        return this.J;
    }

    public PlaytimeStreakInfo getStreakInfo() {
        return this.W;
    }

    public TimedRewardMultiplierConfig getTimedRewardMultiplierConfig() {
        x4 x4Var = this.f27828n;
        if (x4Var != null) {
            return x4Var.f26715a;
        }
        return null;
    }

    public int getTotalRewardCoins() {
        return this.A;
    }

    public Date getUninstallDate() {
        return this.f27824j;
    }

    public String getVideoURL() {
        return this.f27822h;
    }

    public boolean isBoostedEvent(PlaytimeAdvancePlusEvent playtimeAdvancePlusEvent) {
        return playtimeAdvancePlusEvent.getTimedCoins() > 0 && playtimeAdvancePlusEvent.getTimedCoinsDuration() > 0;
    }

    public boolean isBoostedEventExpired(PlaytimeAdvancePlusEvent playtimeAdvancePlusEvent) {
        if (isBoostedEvent(playtimeAdvancePlusEvent)) {
            return this.f27823i != null && System.currentTimeMillis() - this.f27823i.getTime() > playtimeAdvancePlusEvent.getTimedCoinsDurationInMillis();
        }
        return true;
    }

    public boolean isCompleted() {
        return this.Y;
    }

    public boolean isInAppPurchaseEnabled() {
        return this.f27832r;
    }

    public boolean isInCoinStreakExperiment() {
        return this.U;
    }

    public void launchApp(@NonNull Context context) throws PlaytimeException {
        o.b(context, this.f27816b);
    }

    public void setPromotionTargetingType(String str) {
        this.f27815a0 = str;
    }

    public long timeToExpireBoostedEventInSeconds(PlaytimeAdvancePlusEvent playtimeAdvancePlusEvent) {
        if (!isBoostedEvent(playtimeAdvancePlusEvent)) {
            return 0L;
        }
        if (this.f27823i == null) {
            return playtimeAdvancePlusEvent.getTimedCoinsDurationInMillis() / 1000;
        }
        long timedCoinsDurationInMillis = playtimeAdvancePlusEvent.getTimedCoinsDurationInMillis() - (System.currentTimeMillis() - this.f27823i.getTime());
        if (timedCoinsDurationInMillis <= 0) {
            return 0L;
        }
        return timedCoinsDurationInMillis / 1000;
    }

    @SuppressLint({"SyntheticAccessor"})
    @Deprecated
    public void executeClick(Context context, FrameLayout frameLayout, String str, String str2, ClickListener clickListener) {
        executeClick(context, frameLayout, new PlaytimeParams.Builder().setUaNetwork(str).setUaChannel(str2).build(), clickListener);
    }

    @Deprecated
    public void executeView(Context context, FrameLayout frameLayout, String str, String str2, ViewListener viewListener) {
        executeView(context.getApplicationContext(), frameLayout, new PlaytimeParams.Builder().setUaNetwork(str).setUaChannel(str2).build(), viewListener);
    }

    public void executeClick(@NonNull Context context, FrameLayout frameLayout, ClickListener clickListener) {
        executeClick(context, frameLayout, null, null, clickListener);
    }

    public void executeView(@NonNull Context context, FrameLayout frameLayout, ViewListener viewListener) {
        executeView(context.getApplicationContext(), frameLayout, new PlaytimeParams.Builder().build(), viewListener);
    }

    public void executeView(@NonNull Context context, boolean z10, ViewListener viewListener) {
        if (z10) {
            this.f27811D.set(false);
            this.F.set(false);
        }
        executeView(context.getApplicationContext(), null, new PlaytimeParams.Builder().build(), viewListener);
    }
}
