package pro.xworld.app.net.bean;

import a2.k;
import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017B\u0089\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\n\u001a\u00020#J\u0006\u0010\u000b\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u008d\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0013\u00103\u001a\u00020#2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0005HÖ\u0001J\t\u00106\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0017\"\u0004\b!\u0010\"¨\u00068"}, d2 = {"Lpro/xworld/app/net/bean/PostMeta;", "", ShareConstants.RESULT_POST_ID, "", "postType", "", "posterId", "rootPostId", "refPostId", "parentPostId", "isReply", "isAnonymous", "mediaShowType", "lang", "", "originLang", "pubUtc", "isManualAudit", "<init>", "(JIJJJJIIILjava/lang/String;Ljava/lang/String;JI)V", "getPostId", "()J", "getPostType", "()I", "getPosterId", "getRootPostId", "getRefPostId", "getParentPostId", "getMediaShowType", "getLang", "()Ljava/lang/String;", "getOriginLang", "getPubUtc", "setManualAudit", "(I)V", "", "isLive", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PostMeta {
    public static final int SHOW_TYPE_IMAGE = 2;
    public static final int SHOW_TYPE_RICH = 0;
    public static final int SHOW_TYPE_VIDEO = 1;
    public static final int TYPE_POST = 1;

    @SerializedName("is_anonymous")
    private final int isAnonymous;
    private int isManualAudit;

    @SerializedName("is_reply")
    private final int isReply;

    @SerializedName("lang")
    @NotNull
    private final String lang;

    @SerializedName("media_show_type")
    private final int mediaShowType;

    @SerializedName("origin_lang")
    private final String originLang;

    @SerializedName("parent_post_id")
    private final long parentPostId;

    @SerializedName(ShareConstants.WEB_DIALOG_RESULT_PARAM_POST_ID)
    private final long postId;

    @SerializedName("post_type")
    private final int postType;

    @SerializedName("poster_id")
    private final long posterId;

    @SerializedName("pub_utc")
    private final long pubUtc;

    @SerializedName("ref_post_id")
    private final long refPostId;

    @SerializedName("root_post_id")
    private final long rootPostId;

    public PostMeta(long j10, int i10, long j11, long j12, long j13, long j14, int i11, int i12, int i13, @NotNull String lang, String str, long j15, int i14) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        this.postId = j10;
        this.postType = i10;
        this.posterId = j11;
        this.rootPostId = j12;
        this.refPostId = j13;
        this.parentPostId = j14;
        this.isReply = i11;
        this.isAnonymous = i12;
        this.mediaShowType = i13;
        this.lang = lang;
        this.originLang = str;
        this.pubUtc = j15;
        this.isManualAudit = i14;
    }

    public static /* synthetic */ PostMeta copy$default(PostMeta postMeta, long j10, int i10, long j11, long j12, long j13, long j14, int i11, int i12, int i13, String str, String str2, long j15, int i14, int i15, Object obj) {
        long j16 = (i15 & 1) != 0 ? postMeta.postId : j10;
        return postMeta.copy(j16, (i15 & 2) != 0 ? postMeta.postType : i10, (i15 & 4) != 0 ? postMeta.posterId : j11, (i15 & 8) != 0 ? postMeta.rootPostId : j12, (i15 & 16) != 0 ? postMeta.refPostId : j13, (i15 & 32) != 0 ? postMeta.parentPostId : j14, (i15 & 64) != 0 ? postMeta.isReply : i11, (i15 & 128) != 0 ? postMeta.isAnonymous : i12, (i15 & 256) != 0 ? postMeta.mediaShowType : i13, (i15 & 512) != 0 ? postMeta.lang : str, (i15 & 1024) != 0 ? postMeta.originLang : str2, (i15 & 2048) != 0 ? postMeta.pubUtc : j15, (i15 & 4096) != 0 ? postMeta.isManualAudit : i14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPostId() {
        return this.postId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOriginLang() {
        return this.originLang;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getPubUtc() {
        return this.pubUtc;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getIsManualAudit() {
        return this.isManualAudit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPostType() {
        return this.postType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getPosterId() {
        return this.posterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getRootPostId() {
        return this.rootPostId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRefPostId() {
        return this.refPostId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getParentPostId() {
        return this.parentPostId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIsReply() {
        return this.isReply;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIsAnonymous() {
        return this.isAnonymous;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getMediaShowType() {
        return this.mediaShowType;
    }

    @NotNull
    public final PostMeta copy(long postId, int postType, long posterId, long rootPostId, long refPostId, long parentPostId, int isReply, int isAnonymous, int mediaShowType, @NotNull String lang, String originLang, long pubUtc, int isManualAudit) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        return new PostMeta(postId, postType, posterId, rootPostId, refPostId, parentPostId, isReply, isAnonymous, mediaShowType, lang, originLang, pubUtc, isManualAudit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostMeta)) {
            return false;
        }
        PostMeta postMeta = (PostMeta) other;
        return this.postId == postMeta.postId && this.postType == postMeta.postType && this.posterId == postMeta.posterId && this.rootPostId == postMeta.rootPostId && this.refPostId == postMeta.refPostId && this.parentPostId == postMeta.parentPostId && this.isReply == postMeta.isReply && this.isAnonymous == postMeta.isAnonymous && this.mediaShowType == postMeta.mediaShowType && Intrinsics.areEqual(this.lang, postMeta.lang) && Intrinsics.areEqual(this.originLang, postMeta.originLang) && this.pubUtc == postMeta.pubUtc && this.isManualAudit == postMeta.isManualAudit;
    }

    @NotNull
    public final String getLang() {
        return this.lang;
    }

    public final int getMediaShowType() {
        return this.mediaShowType;
    }

    public final String getOriginLang() {
        return this.originLang;
    }

    public final long getParentPostId() {
        return this.parentPostId;
    }

    public final long getPostId() {
        return this.postId;
    }

    public final int getPostType() {
        return this.postType;
    }

    public final long getPosterId() {
        return this.posterId;
    }

    public final long getPubUtc() {
        return this.pubUtc;
    }

    public final long getRefPostId() {
        return this.refPostId;
    }

    public final long getRootPostId() {
        return this.rootPostId;
    }

    public int hashCode() {
        int iA = ((((((((((((((((((k.a(this.postId) * 31) + this.postType) * 31) + k.a(this.posterId)) * 31) + k.a(this.rootPostId)) * 31) + k.a(this.refPostId)) * 31) + k.a(this.parentPostId)) * 31) + this.isReply) * 31) + this.isAnonymous) * 31) + this.mediaShowType) * 31) + this.lang.hashCode()) * 31;
        String str = this.originLang;
        return ((((iA + (str == null ? 0 : str.hashCode())) * 31) + k.a(this.pubUtc)) * 31) + this.isManualAudit;
    }

    public final int isAnonymous() {
        return this.isAnonymous;
    }

    public final boolean isLive() {
        return this.mediaShowType == 1;
    }

    public final int isManualAudit() {
        return this.isManualAudit;
    }

    public final int isReply() {
        return this.isReply;
    }

    public final void setManualAudit(int i10) {
        this.isManualAudit = i10;
    }

    @NotNull
    public String toString() {
        return "PostMeta(postId=" + this.postId + ", postType=" + this.postType + ", posterId=" + this.posterId + ", rootPostId=" + this.rootPostId + ", refPostId=" + this.refPostId + ", parentPostId=" + this.parentPostId + ", isReply=" + this.isReply + ", isAnonymous=" + this.isAnonymous + ", mediaShowType=" + this.mediaShowType + ", lang=" + this.lang + ", originLang=" + this.originLang + ", pubUtc=" + this.pubUtc + ", isManualAudit=" + this.isManualAudit + ')';
    }

    /* JADX INFO: renamed from: isAnonymous, reason: collision with other method in class */
    public final boolean m5987isAnonymous() {
        return this.isAnonymous > 0;
    }

    /* JADX INFO: renamed from: isReply, reason: collision with other method in class */
    public final boolean m5988isReply() {
        return this.isReply > 0;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ PostMeta(long r25, int r27, long r28, long r30, long r32, long r34, int r36, int r37, int r38, java.lang.String r39, java.lang.String r40, long r41, int r43, int r44, kotlin.jvm.internal.DefaultConstructorMarker r45) {
        /*
            r24 = this;
            r0 = r44
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto La
            r5 = r2
            goto Lc
        La:
            r5 = r25
        Lc:
            r1 = r0 & 2
            r4 = 0
            if (r1 == 0) goto L13
            r7 = r4
            goto L15
        L13:
            r7 = r27
        L15:
            r1 = r0 & 4
            if (r1 == 0) goto L1b
            r8 = r2
            goto L1d
        L1b:
            r8 = r28
        L1d:
            r1 = r0 & 8
            if (r1 == 0) goto L23
            r10 = r2
            goto L25
        L23:
            r10 = r30
        L25:
            r1 = r0 & 16
            if (r1 == 0) goto L2b
            r12 = r2
            goto L2d
        L2b:
            r12 = r32
        L2d:
            r1 = r0 & 32
            if (r1 == 0) goto L33
            r14 = r2
            goto L35
        L33:
            r14 = r34
        L35:
            r1 = r0 & 64
            if (r1 == 0) goto L3c
            r16 = r4
            goto L3e
        L3c:
            r16 = r36
        L3e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L45
            r17 = r4
            goto L47
        L45:
            r17 = r37
        L47:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4e
            r18 = r4
            goto L50
        L4e:
            r18 = r38
        L50:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L59
            java.lang.String r1 = ""
            r19 = r1
            goto L5b
        L59:
            r19 = r39
        L5b:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L62
            r21 = r2
            goto L64
        L62:
            r21 = r41
        L64:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L6f
            r23 = r4
            r20 = r40
            r4 = r24
            goto L75
        L6f:
            r23 = r43
            r4 = r24
            r20 = r40
        L75:
            r4.<init>(r5, r7, r8, r10, r12, r14, r16, r17, r18, r19, r20, r21, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.net.bean.PostMeta.<init>(long, int, long, long, long, long, int, int, int, java.lang.String, java.lang.String, long, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
