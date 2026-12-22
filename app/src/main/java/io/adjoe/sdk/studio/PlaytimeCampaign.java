package io.adjoe.sdk.studio;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.tapjoy.TJAdUnitConstants;
import io.adjoe.joshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\bm\b\u0087\b\u0018\u00002\u00020\u0001:\u0012\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001B×\u0001\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u001a\u0012\u0006\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010#J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0012\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010#J\u0012\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b1\u0010*J\u0012\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b6\u00105J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010#J\u0012\u00108\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u001aHÆ\u0003¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u001aHÆ\u0003¢\u0006\u0004\b>\u0010;J\u0010\u0010?\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b?\u0010@J\u008a\u0002\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bC\u0010#J\u0010\u0010D\u001a\u00020\tHÖ\u0001¢\u0006\u0004\bD\u0010EJ\u001a\u0010G\u001a\u00020\u001a2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bG\u0010HR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010#\"\u0004\bL\u0010MR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010J\u001a\u0004\bO\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u0010J\u001a\u0004\bS\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bT\u0010J\u001a\u0004\bU\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bV\u0010J\u001a\u0004\bW\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u0010J\u001a\u0004\b\\\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b]\u0010J\u001a\u0004\b^\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010J\u001a\u0004\bc\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bd\u0010J\u001a\u0004\be\u0010#R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bf\u0010Y\u001a\u0004\bg\u0010*R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u00103R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u00105R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bn\u0010l\u001a\u0004\bo\u00105R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bp\u0010J\u001a\u0004\bq\u0010#R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u00109R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\b\u001b\u0010;R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010=\"\u0004\bz\u0010{R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b|\u0010v\u001a\u0004\b\u001e\u0010;R\u0017\u0010\u001f\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b}\u0010~\u001a\u0004\b\u007f\u0010@¨\u0006\u0089\u0001"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign;", "", "", "campaignUUID", "appName", "appDescription", "appID", "installedAt", "uninstalledAt", "", "rewardingExpiresAfter", "rewardingExpiresAt", "campaignExpiresAt", "Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "eventConfig", "appCategory", "campaignType", "featuredPosition", "", FirebaseAnalytics.Param.SCORE, "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", RichContent.RICH_TYPE_IMAGE, "video", "iconImage", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "promotion", "", "isCompleted", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;", "status", "isCpa", "cpa", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;ZLio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;ZF)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "component9", "component10", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "component11", "component12", "component13", "component14", "()Ljava/lang/Float;", "component15", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "component16", "component17", "component18", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "component19", "()Z", "component20", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;", "component21", "component22", "()F", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;ZLio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;ZF)Lio/adjoe/sdk/studio/PlaytimeCampaign;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCampaignUUID", "setCampaignUUID", "(Ljava/lang/String;)V", "b", "getAppName", "c", "getAppDescription", "d", "getAppID", "e", "getInstalledAt", "f", "getUninstalledAt", "g", "Ljava/lang/Integer;", "getRewardingExpiresAfter", "h", "getRewardingExpiresAt", "i", "getCampaignExpiresAt", "j", "Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "getEventConfig", "k", "getAppCategory", "l", "getCampaignType", "m", "getFeaturedPosition", "n", "Ljava/lang/Float;", "getScore", "o", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "getImage", "p", "getVideo", "q", "getIconImage", "r", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "getPromotion", "s", "Z", "t", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;", "getStatus", "setStatus", "(Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;)V", "u", "v", "F", "getCpa", "EventConfig", "PlaytimeCampaignStatus", "PlaytimeCashbackConfig", "PlaytimeCashbackReward", "PlaytimeCashbackRewardEvent", "PlaytimeMedia", "PlaytimePromotion", "PlaytimeRewardAction", "PlaytimeRewardActionMultiplier", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeCampaign {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public String campaignUUID;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String appName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String appDescription;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String appID;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String installedAt;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final String uninstalledAt;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Integer rewardingExpiresAfter;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final String rewardingExpiresAt;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final String campaignExpiresAt;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final EventConfig eventConfig;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final String appCategory;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final String campaignType;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final Integer featuredPosition;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final Float score;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final PlaytimeMedia image;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final PlaytimeMedia video;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final String iconImage;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final PlaytimePromotion promotion;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final boolean isCompleted;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public PlaytimeCampaignStatus status;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final boolean isCpa;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public final float cpa;

    @JsonClass
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0018J\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0012\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0012\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0012\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b'\u0010\u001dJÌ\u0001\u0010(\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b7\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\b;\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b@\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bD\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\"R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\bH\u00104\u001a\u0004\bI\u0010\u0018R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bJ\u0010=\u001a\u0004\bK\u0010\u001dR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bL\u0010=\u001a\u0004\bM\u0010\u001dR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bN\u0010=\u001a\u0004\bO\u0010\u001dR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bP\u0010=\u001a\u0004\bQ\u0010\u001d¨\u0006R"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "", "", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardAction;", "sequentialActions", "bonusActions", "timeBasedActions", "cpaActions", "", "totalCoinsCollected", "totalCoinsPossible", "secondsToNextLevel", "totalOriginalCoinsPossible", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "cashbackReward", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardActionMultiplier;", "multipliersActions", "totalSequentialCoins", "totalOriginalSequentialCoins", "totalBonusCoins", "totalOriginalBonusCoins", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "component9", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getSequentialActions", "b", "getBonusActions", "c", "getTimeBasedActions", "d", "getCpaActions", "e", "Ljava/lang/Integer;", "getTotalCoinsCollected", "f", "getTotalCoinsPossible", "g", "getSecondsToNextLevel", "h", "getTotalOriginalCoinsPossible", "i", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "getCashbackReward", "j", "getMultipliersActions", "k", "getTotalSequentialCoins", "l", "getTotalOriginalSequentialCoins", "m", "getTotalBonusCoins", "n", "getTotalOriginalBonusCoins", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class EventConfig {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final List sequentialActions;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final List bonusActions;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final List timeBasedActions;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final List cpaActions;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final Integer totalCoinsCollected;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final Integer totalCoinsPossible;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public final Integer secondsToNextLevel;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public final Integer totalOriginalCoinsPossible;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        public final PlaytimeCashbackConfig cashbackReward;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        public final List multipliersActions;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        public final Integer totalSequentialCoins;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        public final Integer totalOriginalSequentialCoins;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        public final Integer totalBonusCoins;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        public final Integer totalOriginalBonusCoins;

        public EventConfig(@NotNull List<PlaytimeRewardAction> sequentialActions, @NotNull List<PlaytimeRewardAction> bonusActions, @NotNull List<PlaytimeRewardAction> timeBasedActions, @NotNull List<PlaytimeRewardAction> cpaActions, Integer num, Integer num2, Integer num3, Integer num4, PlaytimeCashbackConfig playtimeCashbackConfig, @NotNull List<PlaytimeRewardActionMultiplier> multipliersActions, Integer num5, Integer num6, Integer num7, Integer num8) {
            Intrinsics.checkNotNullParameter(sequentialActions, "sequentialActions");
            Intrinsics.checkNotNullParameter(bonusActions, "bonusActions");
            Intrinsics.checkNotNullParameter(timeBasedActions, "timeBasedActions");
            Intrinsics.checkNotNullParameter(cpaActions, "cpaActions");
            Intrinsics.checkNotNullParameter(multipliersActions, "multipliersActions");
            this.sequentialActions = sequentialActions;
            this.bonusActions = bonusActions;
            this.timeBasedActions = timeBasedActions;
            this.cpaActions = cpaActions;
            this.totalCoinsCollected = num;
            this.totalCoinsPossible = num2;
            this.secondsToNextLevel = num3;
            this.totalOriginalCoinsPossible = num4;
            this.cashbackReward = playtimeCashbackConfig;
            this.multipliersActions = multipliersActions;
            this.totalSequentialCoins = num5;
            this.totalOriginalSequentialCoins = num6;
            this.totalBonusCoins = num7;
            this.totalOriginalBonusCoins = num8;
        }

        @NotNull
        public final List<PlaytimeRewardAction> component1() {
            return this.sequentialActions;
        }

        @NotNull
        public final List<PlaytimeRewardActionMultiplier> component10() {
            return this.multipliersActions;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getTotalSequentialCoins() {
            return this.totalSequentialCoins;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getTotalOriginalSequentialCoins() {
            return this.totalOriginalSequentialCoins;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getTotalBonusCoins() {
            return this.totalBonusCoins;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Integer getTotalOriginalBonusCoins() {
            return this.totalOriginalBonusCoins;
        }

        @NotNull
        public final List<PlaytimeRewardAction> component2() {
            return this.bonusActions;
        }

        @NotNull
        public final List<PlaytimeRewardAction> component3() {
            return this.timeBasedActions;
        }

        @NotNull
        public final List<PlaytimeRewardAction> component4() {
            return this.cpaActions;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getTotalCoinsCollected() {
            return this.totalCoinsCollected;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getTotalCoinsPossible() {
            return this.totalCoinsPossible;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getSecondsToNextLevel() {
            return this.secondsToNextLevel;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getTotalOriginalCoinsPossible() {
            return this.totalOriginalCoinsPossible;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final PlaytimeCashbackConfig getCashbackReward() {
            return this.cashbackReward;
        }

        @NotNull
        public final EventConfig copy(@NotNull List<PlaytimeRewardAction> sequentialActions, @NotNull List<PlaytimeRewardAction> bonusActions, @NotNull List<PlaytimeRewardAction> timeBasedActions, @NotNull List<PlaytimeRewardAction> cpaActions, Integer totalCoinsCollected, Integer totalCoinsPossible, Integer secondsToNextLevel, Integer totalOriginalCoinsPossible, PlaytimeCashbackConfig cashbackReward, @NotNull List<PlaytimeRewardActionMultiplier> multipliersActions, Integer totalSequentialCoins, Integer totalOriginalSequentialCoins, Integer totalBonusCoins, Integer totalOriginalBonusCoins) {
            Intrinsics.checkNotNullParameter(sequentialActions, "sequentialActions");
            Intrinsics.checkNotNullParameter(bonusActions, "bonusActions");
            Intrinsics.checkNotNullParameter(timeBasedActions, "timeBasedActions");
            Intrinsics.checkNotNullParameter(cpaActions, "cpaActions");
            Intrinsics.checkNotNullParameter(multipliersActions, "multipliersActions");
            return new EventConfig(sequentialActions, bonusActions, timeBasedActions, cpaActions, totalCoinsCollected, totalCoinsPossible, secondsToNextLevel, totalOriginalCoinsPossible, cashbackReward, multipliersActions, totalSequentialCoins, totalOriginalSequentialCoins, totalBonusCoins, totalOriginalBonusCoins);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventConfig)) {
                return false;
            }
            EventConfig eventConfig = (EventConfig) other;
            return Intrinsics.areEqual(this.sequentialActions, eventConfig.sequentialActions) && Intrinsics.areEqual(this.bonusActions, eventConfig.bonusActions) && Intrinsics.areEqual(this.timeBasedActions, eventConfig.timeBasedActions) && Intrinsics.areEqual(this.cpaActions, eventConfig.cpaActions) && Intrinsics.areEqual(this.totalCoinsCollected, eventConfig.totalCoinsCollected) && Intrinsics.areEqual(this.totalCoinsPossible, eventConfig.totalCoinsPossible) && Intrinsics.areEqual(this.secondsToNextLevel, eventConfig.secondsToNextLevel) && Intrinsics.areEqual(this.totalOriginalCoinsPossible, eventConfig.totalOriginalCoinsPossible) && Intrinsics.areEqual(this.cashbackReward, eventConfig.cashbackReward) && Intrinsics.areEqual(this.multipliersActions, eventConfig.multipliersActions) && Intrinsics.areEqual(this.totalSequentialCoins, eventConfig.totalSequentialCoins) && Intrinsics.areEqual(this.totalOriginalSequentialCoins, eventConfig.totalOriginalSequentialCoins) && Intrinsics.areEqual(this.totalBonusCoins, eventConfig.totalBonusCoins) && Intrinsics.areEqual(this.totalOriginalBonusCoins, eventConfig.totalOriginalBonusCoins);
        }

        @NotNull
        public final List<PlaytimeRewardAction> getBonusActions() {
            return this.bonusActions;
        }

        public final PlaytimeCashbackConfig getCashbackReward() {
            return this.cashbackReward;
        }

        @NotNull
        public final List<PlaytimeRewardAction> getCpaActions() {
            return this.cpaActions;
        }

        @NotNull
        public final List<PlaytimeRewardActionMultiplier> getMultipliersActions() {
            return this.multipliersActions;
        }

        public final Integer getSecondsToNextLevel() {
            return this.secondsToNextLevel;
        }

        @NotNull
        public final List<PlaytimeRewardAction> getSequentialActions() {
            return this.sequentialActions;
        }

        @NotNull
        public final List<PlaytimeRewardAction> getTimeBasedActions() {
            return this.timeBasedActions;
        }

        public final Integer getTotalBonusCoins() {
            return this.totalBonusCoins;
        }

        public final Integer getTotalCoinsCollected() {
            return this.totalCoinsCollected;
        }

        public final Integer getTotalCoinsPossible() {
            return this.totalCoinsPossible;
        }

        public final Integer getTotalOriginalBonusCoins() {
            return this.totalOriginalBonusCoins;
        }

        public final Integer getTotalOriginalCoinsPossible() {
            return this.totalOriginalCoinsPossible;
        }

        public final Integer getTotalOriginalSequentialCoins() {
            return this.totalOriginalSequentialCoins;
        }

        public final Integer getTotalSequentialCoins() {
            return this.totalSequentialCoins;
        }

        public int hashCode() {
            int iHashCode = (this.cpaActions.hashCode() + ((this.timeBasedActions.hashCode() + ((this.bonusActions.hashCode() + (this.sequentialActions.hashCode() * 31)) * 31)) * 31)) * 31;
            Integer num = this.totalCoinsCollected;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.totalCoinsPossible;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.secondsToNextLevel;
            int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.totalOriginalCoinsPossible;
            int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
            PlaytimeCashbackConfig playtimeCashbackConfig = this.cashbackReward;
            int iHashCode6 = (this.multipliersActions.hashCode() + ((iHashCode5 + (playtimeCashbackConfig == null ? 0 : playtimeCashbackConfig.hashCode())) * 31)) * 31;
            Integer num5 = this.totalSequentialCoins;
            int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.totalOriginalSequentialCoins;
            int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
            Integer num7 = this.totalBonusCoins;
            int iHashCode9 = (iHashCode8 + (num7 == null ? 0 : num7.hashCode())) * 31;
            Integer num8 = this.totalOriginalBonusCoins;
            return iHashCode9 + (num8 != null ? num8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EventConfig(sequentialActions=" + this.sequentialActions + ", bonusActions=" + this.bonusActions + ", timeBasedActions=" + this.timeBasedActions + ", cpaActions=" + this.cpaActions + ", totalCoinsCollected=" + this.totalCoinsCollected + ", totalCoinsPossible=" + this.totalCoinsPossible + ", secondsToNextLevel=" + this.secondsToNextLevel + ", totalOriginalCoinsPossible=" + this.totalOriginalCoinsPossible + ", cashbackReward=" + this.cashbackReward + ", multipliersActions=" + this.multipliersActions + ", totalSequentialCoins=" + this.totalSequentialCoins + ", totalOriginalSequentialCoins=" + this.totalOriginalSequentialCoins + ", totalBonusCoins=" + this.totalBonusCoins + ", totalOriginalBonusCoins=" + this.totalOriginalBonusCoins + ')';
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;", "", "AVAIlABLE", "PENDING", "INSTALLED", "FAILED", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PlaytimeCampaignStatus {
        public static final PlaytimeCampaignStatus AVAIlABLE;
        public static final PlaytimeCampaignStatus FAILED;
        public static final PlaytimeCampaignStatus INSTALLED;
        public static final PlaytimeCampaignStatus PENDING;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ PlaytimeCampaignStatus[] f27896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ kotlin.enums.a f27897b;

        static {
            PlaytimeCampaignStatus playtimeCampaignStatus = new PlaytimeCampaignStatus("AVAIlABLE", 0);
            AVAIlABLE = playtimeCampaignStatus;
            PlaytimeCampaignStatus playtimeCampaignStatus2 = new PlaytimeCampaignStatus("PENDING", 1);
            PENDING = playtimeCampaignStatus2;
            PlaytimeCampaignStatus playtimeCampaignStatus3 = new PlaytimeCampaignStatus("INSTALLED", 2);
            INSTALLED = playtimeCampaignStatus3;
            PlaytimeCampaignStatus playtimeCampaignStatus4 = new PlaytimeCampaignStatus("FAILED", 3);
            FAILED = playtimeCampaignStatus4;
            PlaytimeCampaignStatus[] playtimeCampaignStatusArr = {playtimeCampaignStatus, playtimeCampaignStatus2, playtimeCampaignStatus3, playtimeCampaignStatus4};
            f27896a = playtimeCampaignStatusArr;
            f27897b = kotlin.enums.b.enumEntries(playtimeCampaignStatusArr);
        }

        public PlaytimeCampaignStatus(String str, int i10) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return f27897b;
        }

        public static PlaytimeCampaignStatus valueOf(String str) {
            return (PlaytimeCampaignStatus) Enum.valueOf(PlaytimeCampaignStatus.class, str);
        }

        public static PlaytimeCampaignStatus[] values() {
            return (PlaytimeCampaignStatus[]) f27896a.clone();
        }
    }

    @JsonClass
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014JX\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\u0014¨\u0006/"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "", "", "exchangeRate", "", "cashbackDescription", "maxLimitPerCampaignUSD", "maxLimitPerCampaignCoins", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "completedRewards", "pendingRewards", "<init>", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;)V", "component1", "()Ljava/lang/Float;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "component6", "copy", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Float;", "getExchangeRate", "b", "Ljava/lang/String;", "getCashbackDescription", "c", "getMaxLimitPerCampaignUSD", "d", "getMaxLimitPerCampaignCoins", "e", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "getCompletedRewards", "f", "getPendingRewards", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeCashbackConfig {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Float exchangeRate;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String cashbackDescription;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final Float maxLimitPerCampaignUSD;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final Float maxLimitPerCampaignCoins;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final PlaytimeCashbackReward completedRewards;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final PlaytimeCashbackReward pendingRewards;

        public PlaytimeCashbackConfig(Float f10, String str, Float f11, Float f12, PlaytimeCashbackReward playtimeCashbackReward, PlaytimeCashbackReward playtimeCashbackReward2) {
            this.exchangeRate = f10;
            this.cashbackDescription = str;
            this.maxLimitPerCampaignUSD = f11;
            this.maxLimitPerCampaignCoins = f12;
            this.completedRewards = playtimeCashbackReward;
            this.pendingRewards = playtimeCashbackReward2;
        }

        public static /* synthetic */ PlaytimeCashbackConfig copy$default(PlaytimeCashbackConfig playtimeCashbackConfig, Float f10, String str, Float f11, Float f12, PlaytimeCashbackReward playtimeCashbackReward, PlaytimeCashbackReward playtimeCashbackReward2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = playtimeCashbackConfig.exchangeRate;
            }
            if ((i10 & 2) != 0) {
                str = playtimeCashbackConfig.cashbackDescription;
            }
            if ((i10 & 4) != 0) {
                f11 = playtimeCashbackConfig.maxLimitPerCampaignUSD;
            }
            if ((i10 & 8) != 0) {
                f12 = playtimeCashbackConfig.maxLimitPerCampaignCoins;
            }
            if ((i10 & 16) != 0) {
                playtimeCashbackReward = playtimeCashbackConfig.completedRewards;
            }
            if ((i10 & 32) != 0) {
                playtimeCashbackReward2 = playtimeCashbackConfig.pendingRewards;
            }
            PlaytimeCashbackReward playtimeCashbackReward3 = playtimeCashbackReward;
            PlaytimeCashbackReward playtimeCashbackReward4 = playtimeCashbackReward2;
            return playtimeCashbackConfig.copy(f10, str, f11, f12, playtimeCashbackReward3, playtimeCashbackReward4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Float getExchangeRate() {
            return this.exchangeRate;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCashbackDescription() {
            return this.cashbackDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getMaxLimitPerCampaignUSD() {
            return this.maxLimitPerCampaignUSD;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Float getMaxLimitPerCampaignCoins() {
            return this.maxLimitPerCampaignCoins;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PlaytimeCashbackReward getCompletedRewards() {
            return this.completedRewards;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final PlaytimeCashbackReward getPendingRewards() {
            return this.pendingRewards;
        }

        @NotNull
        public final PlaytimeCashbackConfig copy(Float exchangeRate, String cashbackDescription, Float maxLimitPerCampaignUSD, Float maxLimitPerCampaignCoins, PlaytimeCashbackReward completedRewards, PlaytimeCashbackReward pendingRewards) {
            return new PlaytimeCashbackConfig(exchangeRate, cashbackDescription, maxLimitPerCampaignUSD, maxLimitPerCampaignCoins, completedRewards, pendingRewards);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeCashbackConfig)) {
                return false;
            }
            PlaytimeCashbackConfig playtimeCashbackConfig = (PlaytimeCashbackConfig) other;
            return Intrinsics.areEqual((Object) this.exchangeRate, (Object) playtimeCashbackConfig.exchangeRate) && Intrinsics.areEqual(this.cashbackDescription, playtimeCashbackConfig.cashbackDescription) && Intrinsics.areEqual((Object) this.maxLimitPerCampaignUSD, (Object) playtimeCashbackConfig.maxLimitPerCampaignUSD) && Intrinsics.areEqual((Object) this.maxLimitPerCampaignCoins, (Object) playtimeCashbackConfig.maxLimitPerCampaignCoins) && Intrinsics.areEqual(this.completedRewards, playtimeCashbackConfig.completedRewards) && Intrinsics.areEqual(this.pendingRewards, playtimeCashbackConfig.pendingRewards);
        }

        public final String getCashbackDescription() {
            return this.cashbackDescription;
        }

        public final PlaytimeCashbackReward getCompletedRewards() {
            return this.completedRewards;
        }

        public final Float getExchangeRate() {
            return this.exchangeRate;
        }

        public final Float getMaxLimitPerCampaignCoins() {
            return this.maxLimitPerCampaignCoins;
        }

        public final Float getMaxLimitPerCampaignUSD() {
            return this.maxLimitPerCampaignUSD;
        }

        public final PlaytimeCashbackReward getPendingRewards() {
            return this.pendingRewards;
        }

        public int hashCode() {
            Float f10 = this.exchangeRate;
            int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
            String str = this.cashbackDescription;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Float f11 = this.maxLimitPerCampaignUSD;
            int iHashCode3 = (iHashCode2 + (f11 == null ? 0 : f11.hashCode())) * 31;
            Float f12 = this.maxLimitPerCampaignCoins;
            int iHashCode4 = (iHashCode3 + (f12 == null ? 0 : f12.hashCode())) * 31;
            PlaytimeCashbackReward playtimeCashbackReward = this.completedRewards;
            int iHashCode5 = (iHashCode4 + (playtimeCashbackReward == null ? 0 : playtimeCashbackReward.hashCode())) * 31;
            PlaytimeCashbackReward playtimeCashbackReward2 = this.pendingRewards;
            return iHashCode5 + (playtimeCashbackReward2 != null ? playtimeCashbackReward2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PlaytimeCashbackConfig(exchangeRate=" + this.exchangeRate + ", cashbackDescription=" + this.cashbackDescription + ", maxLimitPerCampaignUSD=" + this.maxLimitPerCampaignUSD + ", maxLimitPerCampaignCoins=" + this.maxLimitPerCampaignCoins + ", completedRewards=" + this.completedRewards + ", pendingRewards=" + this.pendingRewards + ')';
        }
    }

    @JsonClass
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "", "", "totalCoins", "", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackRewardEvent;", DbParams.TABLE_EVENTS, "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "getTotalCoins", "b", "Ljava/util/List;", "getEvents", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeCashbackReward {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Integer totalCoins;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final List events;

        public PlaytimeCashbackReward(Integer num, @NotNull List<PlaytimeCashbackRewardEvent> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            this.totalCoins = num;
            this.events = events;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PlaytimeCashbackReward copy$default(PlaytimeCashbackReward playtimeCashbackReward, Integer num, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = playtimeCashbackReward.totalCoins;
            }
            if ((i10 & 2) != 0) {
                list = playtimeCashbackReward.events;
            }
            return playtimeCashbackReward.copy(num, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getTotalCoins() {
            return this.totalCoins;
        }

        @NotNull
        public final List<PlaytimeCashbackRewardEvent> component2() {
            return this.events;
        }

        @NotNull
        public final PlaytimeCashbackReward copy(Integer totalCoins, @NotNull List<PlaytimeCashbackRewardEvent> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            return new PlaytimeCashbackReward(totalCoins, events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeCashbackReward)) {
                return false;
            }
            PlaytimeCashbackReward playtimeCashbackReward = (PlaytimeCashbackReward) other;
            return Intrinsics.areEqual(this.totalCoins, playtimeCashbackReward.totalCoins) && Intrinsics.areEqual(this.events, playtimeCashbackReward.events);
        }

        @NotNull
        public final List<PlaytimeCashbackRewardEvent> getEvents() {
            return this.events;
        }

        public final Integer getTotalCoins() {
            return this.totalCoins;
        }

        public int hashCode() {
            Integer num = this.totalCoins;
            return this.events.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        @NotNull
        public String toString() {
            return "PlaytimeCashbackReward(totalCoins=" + this.totalCoins + ", events=" + this.events + ')';
        }
    }

    @JsonClass
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackRewardEvent;", "", "", "coins", "", "processAt", "receivedAt", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackRewardEvent;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "getCoins", "b", "Ljava/lang/String;", "getProcessAt", "c", "getReceivedAt", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeCashbackRewardEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Integer coins;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String processAt;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final String receivedAt;

        public PlaytimeCashbackRewardEvent(Integer num, String str, String str2) {
            this.coins = num;
            this.processAt = str;
            this.receivedAt = str2;
        }

        public static /* synthetic */ PlaytimeCashbackRewardEvent copy$default(PlaytimeCashbackRewardEvent playtimeCashbackRewardEvent, Integer num, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = playtimeCashbackRewardEvent.coins;
            }
            if ((i10 & 2) != 0) {
                str = playtimeCashbackRewardEvent.processAt;
            }
            if ((i10 & 4) != 0) {
                str2 = playtimeCashbackRewardEvent.receivedAt;
            }
            return playtimeCashbackRewardEvent.copy(num, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getCoins() {
            return this.coins;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProcessAt() {
            return this.processAt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReceivedAt() {
            return this.receivedAt;
        }

        @NotNull
        public final PlaytimeCashbackRewardEvent copy(Integer coins, String processAt, String receivedAt) {
            return new PlaytimeCashbackRewardEvent(coins, processAt, receivedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeCashbackRewardEvent)) {
                return false;
            }
            PlaytimeCashbackRewardEvent playtimeCashbackRewardEvent = (PlaytimeCashbackRewardEvent) other;
            return Intrinsics.areEqual(this.coins, playtimeCashbackRewardEvent.coins) && Intrinsics.areEqual(this.processAt, playtimeCashbackRewardEvent.processAt) && Intrinsics.areEqual(this.receivedAt, playtimeCashbackRewardEvent.receivedAt);
        }

        public final Integer getCoins() {
            return this.coins;
        }

        public final String getProcessAt() {
            return this.processAt;
        }

        public final String getReceivedAt() {
            return this.receivedAt;
        }

        public int hashCode() {
            Integer num = this.coins;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.processAt;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.receivedAt;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PlaytimeCashbackRewardEvent(coins=" + this.coins + ", processAt=" + this.processAt + ", receivedAt=" + this.receivedAt + ')';
        }
    }

    @JsonClass
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "", "", TJAdUnitConstants.String.PORTRAIT, TJAdUnitConstants.String.LANDSCAPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPortrait", "b", "getLandscape", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeMedia {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final String portrait;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String landscape;

        public PlaytimeMedia(String str, String str2) {
            this.portrait = str;
            this.landscape = str2;
        }

        public static /* synthetic */ PlaytimeMedia copy$default(PlaytimeMedia playtimeMedia, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = playtimeMedia.portrait;
            }
            if ((i10 & 2) != 0) {
                str2 = playtimeMedia.landscape;
            }
            return playtimeMedia.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPortrait() {
            return this.portrait;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLandscape() {
            return this.landscape;
        }

        @NotNull
        public final PlaytimeMedia copy(String portrait, String landscape) {
            return new PlaytimeMedia(portrait, landscape);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeMedia)) {
                return false;
            }
            PlaytimeMedia playtimeMedia = (PlaytimeMedia) other;
            return Intrinsics.areEqual(this.portrait, playtimeMedia.portrait) && Intrinsics.areEqual(this.landscape, playtimeMedia.landscape);
        }

        public final String getLandscape() {
            return this.landscape;
        }

        public final String getPortrait() {
            return this.portrait;
        }

        public int hashCode() {
            String str = this.portrait;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.landscape;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PlaytimeMedia(portrait=" + this.portrait + ", landscape=" + this.landscape + ')';
        }
    }

    @JsonClass
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010\r¨\u0006,"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "", "", "name", "promotionDescription", "", "boostFactor", "startTime", "endTime", "targetingType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Float;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "getPromotionDescription", "c", "Ljava/lang/Float;", "getBoostFactor", "d", "getStartTime", "e", "getEndTime", "f", "getTargetingType", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimePromotion {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String promotionDescription;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final Float boostFactor;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final String startTime;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final String endTime;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final String targetingType;

        public PlaytimePromotion(String str, String str2, Float f10, String str3, String str4, String str5) {
            this.name = str;
            this.promotionDescription = str2;
            this.boostFactor = f10;
            this.startTime = str3;
            this.endTime = str4;
            this.targetingType = str5;
        }

        public static /* synthetic */ PlaytimePromotion copy$default(PlaytimePromotion playtimePromotion, String str, String str2, Float f10, String str3, String str4, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = playtimePromotion.name;
            }
            if ((i10 & 2) != 0) {
                str2 = playtimePromotion.promotionDescription;
            }
            if ((i10 & 4) != 0) {
                f10 = playtimePromotion.boostFactor;
            }
            if ((i10 & 8) != 0) {
                str3 = playtimePromotion.startTime;
            }
            if ((i10 & 16) != 0) {
                str4 = playtimePromotion.endTime;
            }
            if ((i10 & 32) != 0) {
                str5 = playtimePromotion.targetingType;
            }
            String str6 = str4;
            String str7 = str5;
            return playtimePromotion.copy(str, str2, f10, str3, str6, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPromotionDescription() {
            return this.promotionDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getBoostFactor() {
            return this.boostFactor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStartTime() {
            return this.startTime;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEndTime() {
            return this.endTime;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTargetingType() {
            return this.targetingType;
        }

        @NotNull
        public final PlaytimePromotion copy(String name, String promotionDescription, Float boostFactor, String startTime, String endTime, String targetingType) {
            return new PlaytimePromotion(name, promotionDescription, boostFactor, startTime, endTime, targetingType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimePromotion)) {
                return false;
            }
            PlaytimePromotion playtimePromotion = (PlaytimePromotion) other;
            return Intrinsics.areEqual(this.name, playtimePromotion.name) && Intrinsics.areEqual(this.promotionDescription, playtimePromotion.promotionDescription) && Intrinsics.areEqual((Object) this.boostFactor, (Object) playtimePromotion.boostFactor) && Intrinsics.areEqual(this.startTime, playtimePromotion.startTime) && Intrinsics.areEqual(this.endTime, playtimePromotion.endTime) && Intrinsics.areEqual(this.targetingType, playtimePromotion.targetingType);
        }

        public final Float getBoostFactor() {
            return this.boostFactor;
        }

        public final String getEndTime() {
            return this.endTime;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPromotionDescription() {
            return this.promotionDescription;
        }

        public final String getStartTime() {
            return this.startTime;
        }

        public final String getTargetingType() {
            return this.targetingType;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.promotionDescription;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Float f10 = this.boostFactor;
            int iHashCode3 = (iHashCode2 + (f10 == null ? 0 : f10.hashCode())) * 31;
            String str3 = this.startTime;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.endTime;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.targetingType;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PlaytimePromotion(name=" + this.name + ", promotionDescription=" + this.promotionDescription + ", boostFactor=" + this.boostFactor + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", targetingType=" + this.targetingType + ')';
        }
    }

    @JsonClass
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b@\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0017JÀ\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0017J\u0010\u0010,\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b,\u0010\u001eJ\u001a\u0010.\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b9\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u00101\u001a\u0004\b@\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bA\u00106\u001a\u0004\bB\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bD\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bE\u00106\u001a\u0004\bF\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bG\u00106\u001a\u0004\bH\u0010\u001aR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bI\u00106\u001a\u0004\bJ\u0010\u001aR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b\u0011\u0010&R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bM\u0010L\u001a\u0004\b\u0012\u0010&R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bN\u00101\u001a\u0004\bO\u0010\u0017¨\u0006P"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardAction;", "", "", "name", "taskDescription", "", FirebaseAnalytics.Param.LEVEL, "taskType", "playDuration", "amount", "rewardedAt", "rewardsCount", "completedRewards", "timedCoinsDuration", "timedCoins", "originalCoins", "", "isTimed", "isRewardedForPromotion", "boosterExpiresAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "()I", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/lang/Boolean;", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardAction;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "getTaskDescription", "c", "Ljava/lang/Integer;", "getLevel", "d", "getTaskType", "e", "getPlayDuration", "f", "I", "getAmount", "g", "getRewardedAt", "h", "getRewardsCount", "i", "getCompletedRewards", "j", "getTimedCoinsDuration", "k", "getTimedCoins", "l", "getOriginalCoins", "m", "Ljava/lang/Boolean;", "n", "o", "getBoosterExpiresAt", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeRewardAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String taskDescription;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final Integer level;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final String taskType;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final Integer playDuration;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final int amount;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public final String rewardedAt;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public final Integer rewardsCount;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        public final Integer completedRewards;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        public final Integer timedCoinsDuration;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        public final Integer timedCoins;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        public final Integer originalCoins;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        public final Boolean isTimed;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        public final Boolean isRewardedForPromotion;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        public final String boosterExpiresAt;

        public PlaytimeRewardAction(String str, String str2, Integer num, @NotNull String taskType, Integer num2, int i10, String str3, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Boolean bool, Boolean bool2, String str4) {
            Intrinsics.checkNotNullParameter(taskType, "taskType");
            this.name = str;
            this.taskDescription = str2;
            this.level = num;
            this.taskType = taskType;
            this.playDuration = num2;
            this.amount = i10;
            this.rewardedAt = str3;
            this.rewardsCount = num3;
            this.completedRewards = num4;
            this.timedCoinsDuration = num5;
            this.timedCoins = num6;
            this.originalCoins = num7;
            this.isTimed = bool;
            this.isRewardedForPromotion = bool2;
            this.boosterExpiresAt = str4;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Integer getTimedCoinsDuration() {
            return this.timedCoinsDuration;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getTimedCoins() {
            return this.timedCoins;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getOriginalCoins() {
            return this.originalCoins;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Boolean getIsTimed() {
            return this.isTimed;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Boolean getIsRewardedForPromotion() {
            return this.isRewardedForPromotion;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getBoosterExpiresAt() {
            return this.boosterExpiresAt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTaskDescription() {
            return this.taskDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getLevel() {
            return this.level;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTaskType() {
            return this.taskType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getPlayDuration() {
            return this.playDuration;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getRewardedAt() {
            return this.rewardedAt;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getRewardsCount() {
            return this.rewardsCount;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Integer getCompletedRewards() {
            return this.completedRewards;
        }

        @NotNull
        public final PlaytimeRewardAction copy(String name, String taskDescription, Integer level, @NotNull String taskType, Integer playDuration, int amount, String rewardedAt, Integer rewardsCount, Integer completedRewards, Integer timedCoinsDuration, Integer timedCoins, Integer originalCoins, Boolean isTimed, Boolean isRewardedForPromotion, String boosterExpiresAt) {
            Intrinsics.checkNotNullParameter(taskType, "taskType");
            return new PlaytimeRewardAction(name, taskDescription, level, taskType, playDuration, amount, rewardedAt, rewardsCount, completedRewards, timedCoinsDuration, timedCoins, originalCoins, isTimed, isRewardedForPromotion, boosterExpiresAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeRewardAction)) {
                return false;
            }
            PlaytimeRewardAction playtimeRewardAction = (PlaytimeRewardAction) other;
            return Intrinsics.areEqual(this.name, playtimeRewardAction.name) && Intrinsics.areEqual(this.taskDescription, playtimeRewardAction.taskDescription) && Intrinsics.areEqual(this.level, playtimeRewardAction.level) && Intrinsics.areEqual(this.taskType, playtimeRewardAction.taskType) && Intrinsics.areEqual(this.playDuration, playtimeRewardAction.playDuration) && this.amount == playtimeRewardAction.amount && Intrinsics.areEqual(this.rewardedAt, playtimeRewardAction.rewardedAt) && Intrinsics.areEqual(this.rewardsCount, playtimeRewardAction.rewardsCount) && Intrinsics.areEqual(this.completedRewards, playtimeRewardAction.completedRewards) && Intrinsics.areEqual(this.timedCoinsDuration, playtimeRewardAction.timedCoinsDuration) && Intrinsics.areEqual(this.timedCoins, playtimeRewardAction.timedCoins) && Intrinsics.areEqual(this.originalCoins, playtimeRewardAction.originalCoins) && Intrinsics.areEqual(this.isTimed, playtimeRewardAction.isTimed) && Intrinsics.areEqual(this.isRewardedForPromotion, playtimeRewardAction.isRewardedForPromotion) && Intrinsics.areEqual(this.boosterExpiresAt, playtimeRewardAction.boosterExpiresAt);
        }

        public final int getAmount() {
            return this.amount;
        }

        public final String getBoosterExpiresAt() {
            return this.boosterExpiresAt;
        }

        public final Integer getCompletedRewards() {
            return this.completedRewards;
        }

        public final Integer getLevel() {
            return this.level;
        }

        public final String getName() {
            return this.name;
        }

        public final Integer getOriginalCoins() {
            return this.originalCoins;
        }

        public final Integer getPlayDuration() {
            return this.playDuration;
        }

        public final String getRewardedAt() {
            return this.rewardedAt;
        }

        public final Integer getRewardsCount() {
            return this.rewardsCount;
        }

        public final String getTaskDescription() {
            return this.taskDescription;
        }

        @NotNull
        public final String getTaskType() {
            return this.taskType;
        }

        public final Integer getTimedCoins() {
            return this.timedCoins;
        }

        public final Integer getTimedCoinsDuration() {
            return this.timedCoinsDuration;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.taskDescription;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.level;
            int iHashCode3 = (this.taskType.hashCode() + ((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31)) * 31;
            Integer num2 = this.playDuration;
            int iHashCode4 = (this.amount + ((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31)) * 31;
            String str3 = this.rewardedAt;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num3 = this.rewardsCount;
            int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.completedRewards;
            int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.timedCoinsDuration;
            int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.timedCoins;
            int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
            Integer num7 = this.originalCoins;
            int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
            Boolean bool = this.isTimed;
            int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isRewardedForPromotion;
            int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str4 = this.boosterExpiresAt;
            return iHashCode12 + (str4 != null ? str4.hashCode() : 0);
        }

        public final Boolean isRewardedForPromotion() {
            return this.isRewardedForPromotion;
        }

        public final Boolean isTimed() {
            return this.isTimed;
        }

        @NotNull
        public String toString() {
            return "PlaytimeRewardAction(name=" + this.name + ", taskDescription=" + this.taskDescription + ", level=" + this.level + ", taskType=" + this.taskType + ", playDuration=" + this.playDuration + ", amount=" + this.amount + ", rewardedAt=" + this.rewardedAt + ", rewardsCount=" + this.rewardsCount + ", completedRewards=" + this.completedRewards + ", timedCoinsDuration=" + this.timedCoinsDuration + ", timedCoins=" + this.timedCoins + ", originalCoins=" + this.originalCoins + ", isTimed=" + this.isTimed + ", isRewardedForPromotion=" + this.isRewardedForPromotion + ", boosterExpiresAt=" + this.boosterExpiresAt + ')';
        }
    }

    @JsonClass
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010JX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010\u0010¨\u0006+"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardActionMultiplier;", "", "", "eventName", "eventDescription", "", "multiplierFactorPercentage", "multiplierLevels", "status", "usedLevels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardActionMultiplier;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEventName", "b", "getEventDescription", "c", "Ljava/lang/Integer;", "getMultiplierFactorPercentage", "d", "getMultiplierLevels", "e", "getStatus", "f", "getUsedLevels", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeRewardActionMultiplier {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final String eventName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String eventDescription;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final Integer multiplierFactorPercentage;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final Integer multiplierLevels;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final String status;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final Integer usedLevels;

        public PlaytimeRewardActionMultiplier(String str, String str2, Integer num, Integer num2, String str3, Integer num3) {
            this.eventName = str;
            this.eventDescription = str2;
            this.multiplierFactorPercentage = num;
            this.multiplierLevels = num2;
            this.status = str3;
            this.usedLevels = num3;
        }

        public static /* synthetic */ PlaytimeRewardActionMultiplier copy$default(PlaytimeRewardActionMultiplier playtimeRewardActionMultiplier, String str, String str2, Integer num, Integer num2, String str3, Integer num3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = playtimeRewardActionMultiplier.eventName;
            }
            if ((i10 & 2) != 0) {
                str2 = playtimeRewardActionMultiplier.eventDescription;
            }
            if ((i10 & 4) != 0) {
                num = playtimeRewardActionMultiplier.multiplierFactorPercentage;
            }
            if ((i10 & 8) != 0) {
                num2 = playtimeRewardActionMultiplier.multiplierLevels;
            }
            if ((i10 & 16) != 0) {
                str3 = playtimeRewardActionMultiplier.status;
            }
            if ((i10 & 32) != 0) {
                num3 = playtimeRewardActionMultiplier.usedLevels;
            }
            String str4 = str3;
            Integer num4 = num3;
            return playtimeRewardActionMultiplier.copy(str, str2, num, num2, str4, num4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEventDescription() {
            return this.eventDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getMultiplierFactorPercentage() {
            return this.multiplierFactorPercentage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getMultiplierLevels() {
            return this.multiplierLevels;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getUsedLevels() {
            return this.usedLevels;
        }

        @NotNull
        public final PlaytimeRewardActionMultiplier copy(String eventName, String eventDescription, Integer multiplierFactorPercentage, Integer multiplierLevels, String status, Integer usedLevels) {
            return new PlaytimeRewardActionMultiplier(eventName, eventDescription, multiplierFactorPercentage, multiplierLevels, status, usedLevels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeRewardActionMultiplier)) {
                return false;
            }
            PlaytimeRewardActionMultiplier playtimeRewardActionMultiplier = (PlaytimeRewardActionMultiplier) other;
            return Intrinsics.areEqual(this.eventName, playtimeRewardActionMultiplier.eventName) && Intrinsics.areEqual(this.eventDescription, playtimeRewardActionMultiplier.eventDescription) && Intrinsics.areEqual(this.multiplierFactorPercentage, playtimeRewardActionMultiplier.multiplierFactorPercentage) && Intrinsics.areEqual(this.multiplierLevels, playtimeRewardActionMultiplier.multiplierLevels) && Intrinsics.areEqual(this.status, playtimeRewardActionMultiplier.status) && Intrinsics.areEqual(this.usedLevels, playtimeRewardActionMultiplier.usedLevels);
        }

        public final String getEventDescription() {
            return this.eventDescription;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final Integer getMultiplierFactorPercentage() {
            return this.multiplierFactorPercentage;
        }

        public final Integer getMultiplierLevels() {
            return this.multiplierLevels;
        }

        public final String getStatus() {
            return this.status;
        }

        public final Integer getUsedLevels() {
            return this.usedLevels;
        }

        public int hashCode() {
            String str = this.eventName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eventDescription;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.multiplierFactorPercentage;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.multiplierLevels;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str3 = this.status;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num3 = this.usedLevels;
            return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PlaytimeRewardActionMultiplier(eventName=" + this.eventName + ", eventDescription=" + this.eventDescription + ", multiplierFactorPercentage=" + this.multiplierFactorPercentage + ", multiplierLevels=" + this.multiplierLevels + ", status=" + this.status + ", usedLevels=" + this.usedLevels + ')';
        }
    }

    public PlaytimeCampaign(String str, @NotNull String appName, @NotNull String appDescription, @NotNull String appID, String str2, String str3, Integer num, String str4, String str5, EventConfig eventConfig, String str6, String str7, Integer num2, Float f10, PlaytimeMedia playtimeMedia, PlaytimeMedia playtimeMedia2, String str8, PlaytimePromotion playtimePromotion, boolean z10, @NotNull PlaytimeCampaignStatus status, boolean z11, float f11) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appDescription, "appDescription");
        Intrinsics.checkNotNullParameter(appID, "appID");
        Intrinsics.checkNotNullParameter(status, "status");
        this.campaignUUID = str;
        this.appName = appName;
        this.appDescription = appDescription;
        this.appID = appID;
        this.installedAt = str2;
        this.uninstalledAt = str3;
        this.rewardingExpiresAfter = num;
        this.rewardingExpiresAt = str4;
        this.campaignExpiresAt = str5;
        this.eventConfig = eventConfig;
        this.appCategory = str6;
        this.campaignType = str7;
        this.featuredPosition = num2;
        this.score = f10;
        this.image = playtimeMedia;
        this.video = playtimeMedia2;
        this.iconImage = str8;
        this.promotion = playtimePromotion;
        this.isCompleted = z10;
        this.status = status;
        this.isCpa = z11;
        this.cpa = f11;
    }

    public static /* synthetic */ PlaytimeCampaign copy$default(PlaytimeCampaign playtimeCampaign, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, EventConfig eventConfig, String str9, String str10, Integer num2, Float f10, PlaytimeMedia playtimeMedia, PlaytimeMedia playtimeMedia2, String str11, PlaytimePromotion playtimePromotion, boolean z10, PlaytimeCampaignStatus playtimeCampaignStatus, boolean z11, float f11, int i10, Object obj) {
        float f12;
        boolean z12;
        String str12 = (i10 & 1) != 0 ? playtimeCampaign.campaignUUID : str;
        String str13 = (i10 & 2) != 0 ? playtimeCampaign.appName : str2;
        String str14 = (i10 & 4) != 0 ? playtimeCampaign.appDescription : str3;
        String str15 = (i10 & 8) != 0 ? playtimeCampaign.appID : str4;
        String str16 = (i10 & 16) != 0 ? playtimeCampaign.installedAt : str5;
        String str17 = (i10 & 32) != 0 ? playtimeCampaign.uninstalledAt : str6;
        Integer num3 = (i10 & 64) != 0 ? playtimeCampaign.rewardingExpiresAfter : num;
        String str18 = (i10 & 128) != 0 ? playtimeCampaign.rewardingExpiresAt : str7;
        String str19 = (i10 & 256) != 0 ? playtimeCampaign.campaignExpiresAt : str8;
        EventConfig eventConfig2 = (i10 & 512) != 0 ? playtimeCampaign.eventConfig : eventConfig;
        String str20 = (i10 & 1024) != 0 ? playtimeCampaign.appCategory : str9;
        String str21 = (i10 & 2048) != 0 ? playtimeCampaign.campaignType : str10;
        Integer num4 = (i10 & 4096) != 0 ? playtimeCampaign.featuredPosition : num2;
        Float f13 = (i10 & 8192) != 0 ? playtimeCampaign.score : f10;
        String str22 = str12;
        PlaytimeMedia playtimeMedia3 = (i10 & 16384) != 0 ? playtimeCampaign.image : playtimeMedia;
        PlaytimeMedia playtimeMedia4 = (i10 & 32768) != 0 ? playtimeCampaign.video : playtimeMedia2;
        String str23 = (i10 & 65536) != 0 ? playtimeCampaign.iconImage : str11;
        PlaytimePromotion playtimePromotion2 = (i10 & 131072) != 0 ? playtimeCampaign.promotion : playtimePromotion;
        boolean z13 = (i10 & 262144) != 0 ? playtimeCampaign.isCompleted : z10;
        PlaytimeCampaignStatus playtimeCampaignStatus2 = (i10 & 524288) != 0 ? playtimeCampaign.status : playtimeCampaignStatus;
        boolean z14 = (i10 & 1048576) != 0 ? playtimeCampaign.isCpa : z11;
        if ((i10 & 2097152) != 0) {
            z12 = z14;
            f12 = playtimeCampaign.cpa;
        } else {
            f12 = f11;
            z12 = z14;
        }
        return playtimeCampaign.copy(str22, str13, str14, str15, str16, str17, num3, str18, str19, eventConfig2, str20, str21, num4, f13, playtimeMedia3, playtimeMedia4, str23, playtimePromotion2, z13, playtimeCampaignStatus2, z12, f12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCampaignUUID() {
        return this.campaignUUID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final EventConfig getEventConfig() {
        return this.eventConfig;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAppCategory() {
        return this.appCategory;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCampaignType() {
        return this.campaignType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getFeaturedPosition() {
        return this.featuredPosition;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Float getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final PlaytimeMedia getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final PlaytimeMedia getVideo() {
        return this.video;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getIconImage() {
        return this.iconImage;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final PlaytimePromotion getPromotion() {
        return this.promotion;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final PlaytimeCampaignStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsCpa() {
        return this.isCpa;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final float getCpa() {
        return this.cpa;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppDescription() {
        return this.appDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppID() {
        return this.appID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInstalledAt() {
        return this.installedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUninstalledAt() {
        return this.uninstalledAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getRewardingExpiresAfter() {
        return this.rewardingExpiresAfter;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRewardingExpiresAt() {
        return this.rewardingExpiresAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCampaignExpiresAt() {
        return this.campaignExpiresAt;
    }

    @NotNull
    public final PlaytimeCampaign copy(String campaignUUID, @NotNull String appName, @NotNull String appDescription, @NotNull String appID, String installedAt, String uninstalledAt, Integer rewardingExpiresAfter, String rewardingExpiresAt, String campaignExpiresAt, EventConfig eventConfig, String appCategory, String campaignType, Integer featuredPosition, Float score, PlaytimeMedia image, PlaytimeMedia video, String iconImage, PlaytimePromotion promotion, boolean isCompleted, @NotNull PlaytimeCampaignStatus status, boolean isCpa, float cpa) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appDescription, "appDescription");
        Intrinsics.checkNotNullParameter(appID, "appID");
        Intrinsics.checkNotNullParameter(status, "status");
        return new PlaytimeCampaign(campaignUUID, appName, appDescription, appID, installedAt, uninstalledAt, rewardingExpiresAfter, rewardingExpiresAt, campaignExpiresAt, eventConfig, appCategory, campaignType, featuredPosition, score, image, video, iconImage, promotion, isCompleted, status, isCpa, cpa);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeCampaign)) {
            return false;
        }
        PlaytimeCampaign playtimeCampaign = (PlaytimeCampaign) other;
        return Intrinsics.areEqual(this.campaignUUID, playtimeCampaign.campaignUUID) && Intrinsics.areEqual(this.appName, playtimeCampaign.appName) && Intrinsics.areEqual(this.appDescription, playtimeCampaign.appDescription) && Intrinsics.areEqual(this.appID, playtimeCampaign.appID) && Intrinsics.areEqual(this.installedAt, playtimeCampaign.installedAt) && Intrinsics.areEqual(this.uninstalledAt, playtimeCampaign.uninstalledAt) && Intrinsics.areEqual(this.rewardingExpiresAfter, playtimeCampaign.rewardingExpiresAfter) && Intrinsics.areEqual(this.rewardingExpiresAt, playtimeCampaign.rewardingExpiresAt) && Intrinsics.areEqual(this.campaignExpiresAt, playtimeCampaign.campaignExpiresAt) && Intrinsics.areEqual(this.eventConfig, playtimeCampaign.eventConfig) && Intrinsics.areEqual(this.appCategory, playtimeCampaign.appCategory) && Intrinsics.areEqual(this.campaignType, playtimeCampaign.campaignType) && Intrinsics.areEqual(this.featuredPosition, playtimeCampaign.featuredPosition) && Intrinsics.areEqual((Object) this.score, (Object) playtimeCampaign.score) && Intrinsics.areEqual(this.image, playtimeCampaign.image) && Intrinsics.areEqual(this.video, playtimeCampaign.video) && Intrinsics.areEqual(this.iconImage, playtimeCampaign.iconImage) && Intrinsics.areEqual(this.promotion, playtimeCampaign.promotion) && this.isCompleted == playtimeCampaign.isCompleted && this.status == playtimeCampaign.status && this.isCpa == playtimeCampaign.isCpa && Float.compare(this.cpa, playtimeCampaign.cpa) == 0;
    }

    public final String getAppCategory() {
        return this.appCategory;
    }

    @NotNull
    public final String getAppDescription() {
        return this.appDescription;
    }

    @NotNull
    public final String getAppID() {
        return this.appID;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    public final String getCampaignExpiresAt() {
        return this.campaignExpiresAt;
    }

    public final String getCampaignType() {
        return this.campaignType;
    }

    public final String getCampaignUUID() {
        return this.campaignUUID;
    }

    public final float getCpa() {
        return this.cpa;
    }

    public final EventConfig getEventConfig() {
        return this.eventConfig;
    }

    public final Integer getFeaturedPosition() {
        return this.featuredPosition;
    }

    public final String getIconImage() {
        return this.iconImage;
    }

    public final PlaytimeMedia getImage() {
        return this.image;
    }

    public final String getInstalledAt() {
        return this.installedAt;
    }

    public final PlaytimePromotion getPromotion() {
        return this.promotion;
    }

    public final Integer getRewardingExpiresAfter() {
        return this.rewardingExpiresAfter;
    }

    public final String getRewardingExpiresAt() {
        return this.rewardingExpiresAt;
    }

    public final Float getScore() {
        return this.score;
    }

    @NotNull
    public final PlaytimeCampaignStatus getStatus() {
        return this.status;
    }

    public final String getUninstalledAt() {
        return this.uninstalledAt;
    }

    public final PlaytimeMedia getVideo() {
        return this.video;
    }

    public int hashCode() {
        String str = this.campaignUUID;
        int iHashCode = (this.appID.hashCode() + ((this.appDescription.hashCode() + ((this.appName.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31;
        String str2 = this.installedAt;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uninstalledAt;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.rewardingExpiresAfter;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.rewardingExpiresAt;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.campaignExpiresAt;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        EventConfig eventConfig = this.eventConfig;
        int iHashCode7 = (iHashCode6 + (eventConfig == null ? 0 : eventConfig.hashCode())) * 31;
        String str6 = this.appCategory;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.campaignType;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.featuredPosition;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f10 = this.score;
        int iHashCode11 = (iHashCode10 + (f10 == null ? 0 : f10.hashCode())) * 31;
        PlaytimeMedia playtimeMedia = this.image;
        int iHashCode12 = (iHashCode11 + (playtimeMedia == null ? 0 : playtimeMedia.hashCode())) * 31;
        PlaytimeMedia playtimeMedia2 = this.video;
        int iHashCode13 = (iHashCode12 + (playtimeMedia2 == null ? 0 : playtimeMedia2.hashCode())) * 31;
        String str8 = this.iconImage;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PlaytimePromotion playtimePromotion = this.promotion;
        return Float.floatToIntBits(this.cpa) + ((androidx.compose.animation.f.a(this.isCpa) + ((this.status.hashCode() + ((androidx.compose.animation.f.a(this.isCompleted) + ((iHashCode14 + (playtimePromotion != null ? playtimePromotion.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final boolean isCpa() {
        return this.isCpa;
    }

    public final void setCampaignUUID(String str) {
        this.campaignUUID = str;
    }

    public final void setStatus(@NotNull PlaytimeCampaignStatus playtimeCampaignStatus) {
        Intrinsics.checkNotNullParameter(playtimeCampaignStatus, "<set-?>");
        this.status = playtimeCampaignStatus;
    }

    @NotNull
    public String toString() {
        return "PlaytimeCampaign(campaignUUID=" + this.campaignUUID + ", appName=" + this.appName + ", appDescription=" + this.appDescription + ", appID=" + this.appID + ", installedAt=" + this.installedAt + ", uninstalledAt=" + this.uninstalledAt + ", rewardingExpiresAfter=" + this.rewardingExpiresAfter + ", rewardingExpiresAt=" + this.rewardingExpiresAt + ", campaignExpiresAt=" + this.campaignExpiresAt + ", eventConfig=" + this.eventConfig + ", appCategory=" + this.appCategory + ", campaignType=" + this.campaignType + ", featuredPosition=" + this.featuredPosition + ", score=" + this.score + ", image=" + this.image + ", video=" + this.video + ", iconImage=" + this.iconImage + ", promotion=" + this.promotion + ", isCompleted=" + this.isCompleted + ", status=" + this.status + ", isCpa=" + this.isCpa + ", cpa=" + this.cpa + ')';
    }
}
