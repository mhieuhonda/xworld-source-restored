package com.reown.sign.common.model.vo.clientsync.session.payload;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = false)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionRequestVO;", "", "", "method", "params", "", "expiryTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Long;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionRequestVO;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMethod", "b", "getParams", "c", "Ljava/lang/Long;", "getExpiryTimestamp", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SessionRequestVO {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String method;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final String params;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long expiryTimestamp;

    public SessionRequestVO(@Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull String params, @Json(name = "expiryTimestamp") Long l10) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        this.method = method;
        this.params = params;
        this.expiryTimestamp = l10;
    }

    public static /* synthetic */ SessionRequestVO copy$default(SessionRequestVO sessionRequestVO, String str, String str2, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sessionRequestVO.method;
        }
        if ((i10 & 2) != 0) {
            str2 = sessionRequestVO.params;
        }
        if ((i10 & 4) != 0) {
            l10 = sessionRequestVO.expiryTimestamp;
        }
        return sessionRequestVO.copy(str, str2, l10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParams() {
        return this.params;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getExpiryTimestamp() {
        return this.expiryTimestamp;
    }

    @NotNull
    public final SessionRequestVO copy(@Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull String params, @Json(name = "expiryTimestamp") Long expiryTimestamp) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        return new SessionRequestVO(method, params, expiryTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionRequestVO)) {
            return false;
        }
        SessionRequestVO sessionRequestVO = (SessionRequestVO) other;
        return Intrinsics.areEqual(this.method, sessionRequestVO.method) && Intrinsics.areEqual(this.params, sessionRequestVO.params) && Intrinsics.areEqual(this.expiryTimestamp, sessionRequestVO.expiryTimestamp);
    }

    public final Long getExpiryTimestamp() {
        return this.expiryTimestamp;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final String getParams() {
        return this.params;
    }

    public int hashCode() {
        int iHashCode = ((this.method.hashCode() * 31) + this.params.hashCode()) * 31;
        Long l10 = this.expiryTimestamp;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    @NotNull
    public String toString() {
        return "SessionRequestVO(method=" + this.method + ", params=" + this.params + ", expiryTimestamp=" + this.expiryTimestamp + ")";
    }

    public /* synthetic */ SessionRequestVO(String str, String str2, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : l10);
    }
}
