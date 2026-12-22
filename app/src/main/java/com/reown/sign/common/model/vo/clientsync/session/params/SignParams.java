package com.reown.sign.common.model.vo.clientsync.session.params;

import a2.k;
import com.reown.android.internal.common.model.Namespace;
import com.reown.android.internal.common.model.Redirect;
import com.reown.android.internal.common.model.RelayProtocolOptions;
import com.reown.android.internal.common.model.SessionProposer;
import com.reown.android.internal.common.model.params.CoreSignParams;
import com.reown.sign.common.model.vo.clientsync.common.PayloadParams;
import com.reown.sign.common.model.vo.clientsync.common.Requester;
import com.reown.sign.common.model.vo.clientsync.common.SessionParticipant;
import com.reown.sign.common.model.vo.clientsync.session.payload.SessionEventVO;
import com.reown.sign.common.model.vo.clientsync.session.payload.SessionRequestVO;
import com.sensorsdata.analytics.android.sdk.plugin.property.beans.SAPropertyFilter;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.ok.android.sdk.d;
import w9.e;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SignParams extends CoreSignParams {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$EventParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionEventVO;", "event", "", "chainId", "<init>", "(Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionEventVO;Ljava/lang/String;)V", "component1", "()Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionEventVO;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionEventVO;Ljava/lang/String;)Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$EventParams;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionEventVO;", "getEvent", "b", "Ljava/lang/String;", "getChainId", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EventParams extends SignParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final SessionEventVO event;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String chainId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EventParams(@Json(name = "event") @NotNull SessionEventVO event, @Json(name = "chainId") @NotNull String chainId) {
            super(null);
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.event = event;
            this.chainId = chainId;
        }

        public static /* synthetic */ EventParams copy$default(EventParams eventParams, SessionEventVO sessionEventVO, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                sessionEventVO = eventParams.event;
            }
            if ((i10 & 2) != 0) {
                str = eventParams.chainId;
            }
            return eventParams.copy(sessionEventVO, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SessionEventVO getEvent() {
            return this.event;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getChainId() {
            return this.chainId;
        }

        @NotNull
        public final EventParams copy(@Json(name = "event") @NotNull SessionEventVO event, @Json(name = "chainId") @NotNull String chainId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new EventParams(event, chainId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventParams)) {
                return false;
            }
            EventParams eventParams = (EventParams) other;
            return Intrinsics.areEqual(this.event, eventParams.event) && Intrinsics.areEqual(this.chainId, eventParams.chainId);
        }

        @NotNull
        public final String getChainId() {
            return this.chainId;
        }

        @NotNull
        public final SessionEventVO getEvent() {
            return this.event;
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.chainId.hashCode();
        }

        @NotNull
        public String toString() {
            return "EventParams(event=" + this.event + ", chainId=" + this.chainId + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$ExtendParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams;", "", "expiry", "<init>", "(J)V", "component1", "()J", "copy", "(J)Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$ExtendParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getExpiry", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExtendParams extends SignParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long expiry;

        public ExtendParams(@Json(name = "expiry") long j10) {
            super(null);
            this.expiry = j10;
        }

        public static /* synthetic */ ExtendParams copy$default(ExtendParams extendParams, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = extendParams.expiry;
            }
            return extendParams.copy(j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final ExtendParams copy(@Json(name = "expiry") long expiry) {
            return new ExtendParams(expiry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExtendParams) && this.expiry == ((ExtendParams) other).expiry;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        public int hashCode() {
            return k.a(this.expiry);
        }

        @NotNull
        public String toString() {
            return "ExtendParams(expiry=" + this.expiry + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u000fR\u0017\u0010)\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0014R\u0019\u0010,\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010\u0014R\u0019\u00101\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionAuthenticateParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams;", "Lcom/reown/sign/common/model/vo/clientsync/common/Requester;", "requester", "Lcom/reown/sign/common/model/vo/clientsync/common/PayloadParams;", "authPayload", "", "expiryTimestamp", "<init>", "(Lcom/reown/sign/common/model/vo/clientsync/common/Requester;Lcom/reown/sign/common/model/vo/clientsync/common/PayloadParams;J)V", "component1", "()Lcom/reown/sign/common/model/vo/clientsync/common/Requester;", "component2", "()Lcom/reown/sign/common/model/vo/clientsync/common/PayloadParams;", "component3", "()J", "copy", "(Lcom/reown/sign/common/model/vo/clientsync/common/Requester;Lcom/reown/sign/common/model/vo/clientsync/common/PayloadParams;J)Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionAuthenticateParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/sign/common/model/vo/clientsync/common/Requester;", "getRequester", "b", "Lcom/reown/sign/common/model/vo/clientsync/common/PayloadParams;", "getAuthPayload", "c", "J", "getExpiryTimestamp", "d", "Ljava/lang/String;", "getMetadataUrl", "metadataUrl", "e", "getAppLink", "appLink", "f", "Ljava/lang/Boolean;", "getLinkMode", "()Ljava/lang/Boolean;", "linkMode", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionAuthenticateParams extends SignParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final Requester requester;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final PayloadParams authPayload;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final long expiryTimestamp;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final String metadataUrl;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final String appLink;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final Boolean linkMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SessionAuthenticateParams(@Json(name = "requester") @NotNull Requester requester, @Json(name = "authPayload") @NotNull PayloadParams authPayload, @Json(name = "expiryTimestamp") long j10) {
            super(0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(requester, "requester");
            Intrinsics.checkNotNullParameter(authPayload, "authPayload");
            this.requester = requester;
            this.authPayload = authPayload;
            this.expiryTimestamp = j10;
            this.metadataUrl = requester.getMetadata().getUrl();
            Redirect redirect = requester.getMetadata().getRedirect();
            this.appLink = redirect != null ? redirect.getUniversal() : null;
            Redirect redirect2 = requester.getMetadata().getRedirect();
            this.linkMode = redirect2 != null ? Boolean.valueOf(redirect2.getLinkMode()) : null;
        }

        public static /* synthetic */ SessionAuthenticateParams copy$default(SessionAuthenticateParams sessionAuthenticateParams, Requester requester, PayloadParams payloadParams, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                requester = sessionAuthenticateParams.requester;
            }
            if ((i10 & 2) != 0) {
                payloadParams = sessionAuthenticateParams.authPayload;
            }
            if ((i10 & 4) != 0) {
                j10 = sessionAuthenticateParams.expiryTimestamp;
            }
            return sessionAuthenticateParams.copy(requester, payloadParams, j10);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Requester getRequester() {
            return this.requester;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PayloadParams getAuthPayload() {
            return this.authPayload;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getExpiryTimestamp() {
            return this.expiryTimestamp;
        }

        @NotNull
        public final SessionAuthenticateParams copy(@Json(name = "requester") @NotNull Requester requester, @Json(name = "authPayload") @NotNull PayloadParams authPayload, @Json(name = "expiryTimestamp") long expiryTimestamp) {
            Intrinsics.checkNotNullParameter(requester, "requester");
            Intrinsics.checkNotNullParameter(authPayload, "authPayload");
            return new SessionAuthenticateParams(requester, authPayload, expiryTimestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionAuthenticateParams)) {
                return false;
            }
            SessionAuthenticateParams sessionAuthenticateParams = (SessionAuthenticateParams) other;
            return Intrinsics.areEqual(this.requester, sessionAuthenticateParams.requester) && Intrinsics.areEqual(this.authPayload, sessionAuthenticateParams.authPayload) && this.expiryTimestamp == sessionAuthenticateParams.expiryTimestamp;
        }

        public final String getAppLink() {
            return this.appLink;
        }

        @NotNull
        public final PayloadParams getAuthPayload() {
            return this.authPayload;
        }

        public final long getExpiryTimestamp() {
            return this.expiryTimestamp;
        }

        public final Boolean getLinkMode() {
            return this.linkMode;
        }

        @NotNull
        public final String getMetadataUrl() {
            return this.metadataUrl;
        }

        @NotNull
        public final Requester getRequester() {
            return this.requester;
        }

        public int hashCode() {
            return (((this.requester.hashCode() * 31) + this.authPayload.hashCode()) * 31) + k.a(this.expiryTimestamp);
        }

        @NotNull
        public String toString() {
            return "SessionAuthenticateParams(requester=" + this.requester + ", authPayload=" + this.authPayload + ", expiryTimestamp=" + this.expiryTimestamp + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0016\b\u0001\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0016\b\u0001\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u001e\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0094\u0001\u0010\u001d\u001a\u00020\u00002\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0003\u0010\u000b\u001a\u00020\n2\u0016\b\u0003\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0016\b\u0003\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0013R%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010\u0013R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0018R%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010\u0013R%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b7\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001c¨\u0006;"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionProposeParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams;", "", "", "Lcom/reown/android/internal/common/model/Namespace$Proposal;", "requiredNamespaces", "optionalNamespaces", "", "Lcom/reown/android/internal/common/model/RelayProtocolOptions;", "relays", "Lcom/reown/android/internal/common/model/SessionProposer;", "proposer", SAPropertyFilter.PROPERTIES, "scopedProperties", "", "expiryTimestamp", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lcom/reown/android/internal/common/model/SessionProposer;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;)V", "component1", "()Ljava/util/Map;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lcom/reown/android/internal/common/model/SessionProposer;", "component5", "component6", "component7", "()Ljava/lang/Long;", "copy", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lcom/reown/android/internal/common/model/SessionProposer;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;)Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionProposeParams;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "getRequiredNamespaces", "b", "getOptionalNamespaces", "c", "Ljava/util/List;", "getRelays", "d", "Lcom/reown/android/internal/common/model/SessionProposer;", "getProposer", "e", "getProperties", "f", "getScopedProperties", "g", "Ljava/lang/Long;", "getExpiryTimestamp", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionProposeParams extends SignParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final Map requiredNamespaces;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final Map optionalNamespaces;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final List relays;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SessionProposer proposer;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        public final Map properties;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        public final Map scopedProperties;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        public final Long expiryTimestamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionProposeParams(@Json(name = "requiredNamespaces") @NotNull Map<String, Namespace.Proposal> requiredNamespaces, @Json(name = "optionalNamespaces") Map<String, Namespace.Proposal> map, @Json(name = "relays") @NotNull List<RelayProtocolOptions> relays, @Json(name = "proposer") @NotNull SessionProposer proposer, @Json(name = "sessionProperties") Map<String, String> map2, @Json(name = "scopedProperties") Map<String, String> map3, @Json(name = "expiryTimestamp") Long l10) {
            super(null);
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(relays, "relays");
            Intrinsics.checkNotNullParameter(proposer, "proposer");
            this.requiredNamespaces = requiredNamespaces;
            this.optionalNamespaces = map;
            this.relays = relays;
            this.proposer = proposer;
            this.properties = map2;
            this.scopedProperties = map3;
            this.expiryTimestamp = l10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SessionProposeParams copy$default(SessionProposeParams sessionProposeParams, Map map, Map map2, List list, SessionProposer sessionProposer, Map map3, Map map4, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                map = sessionProposeParams.requiredNamespaces;
            }
            if ((i10 & 2) != 0) {
                map2 = sessionProposeParams.optionalNamespaces;
            }
            if ((i10 & 4) != 0) {
                list = sessionProposeParams.relays;
            }
            if ((i10 & 8) != 0) {
                sessionProposer = sessionProposeParams.proposer;
            }
            if ((i10 & 16) != 0) {
                map3 = sessionProposeParams.properties;
            }
            if ((i10 & 32) != 0) {
                map4 = sessionProposeParams.scopedProperties;
            }
            if ((i10 & 64) != 0) {
                l10 = sessionProposeParams.expiryTimestamp;
            }
            Map map5 = map4;
            Long l11 = l10;
            Map map6 = map3;
            List list2 = list;
            return sessionProposeParams.copy(map, map2, list2, sessionProposer, map6, map5, l11);
        }

        @NotNull
        public final Map<String, Namespace.Proposal> component1() {
            return this.requiredNamespaces;
        }

        public final Map<String, Namespace.Proposal> component2() {
            return this.optionalNamespaces;
        }

        @NotNull
        public final List<RelayProtocolOptions> component3() {
            return this.relays;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final SessionProposer getProposer() {
            return this.proposer;
        }

        public final Map<String, String> component5() {
            return this.properties;
        }

        public final Map<String, String> component6() {
            return this.scopedProperties;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Long getExpiryTimestamp() {
            return this.expiryTimestamp;
        }

        @NotNull
        public final SessionProposeParams copy(@Json(name = "requiredNamespaces") @NotNull Map<String, Namespace.Proposal> requiredNamespaces, @Json(name = "optionalNamespaces") Map<String, Namespace.Proposal> optionalNamespaces, @Json(name = "relays") @NotNull List<RelayProtocolOptions> relays, @Json(name = "proposer") @NotNull SessionProposer proposer, @Json(name = "sessionProperties") Map<String, String> properties, @Json(name = "scopedProperties") Map<String, String> scopedProperties, @Json(name = "expiryTimestamp") Long expiryTimestamp) {
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(relays, "relays");
            Intrinsics.checkNotNullParameter(proposer, "proposer");
            return new SessionProposeParams(requiredNamespaces, optionalNamespaces, relays, proposer, properties, scopedProperties, expiryTimestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionProposeParams)) {
                return false;
            }
            SessionProposeParams sessionProposeParams = (SessionProposeParams) other;
            return Intrinsics.areEqual(this.requiredNamespaces, sessionProposeParams.requiredNamespaces) && Intrinsics.areEqual(this.optionalNamespaces, sessionProposeParams.optionalNamespaces) && Intrinsics.areEqual(this.relays, sessionProposeParams.relays) && Intrinsics.areEqual(this.proposer, sessionProposeParams.proposer) && Intrinsics.areEqual(this.properties, sessionProposeParams.properties) && Intrinsics.areEqual(this.scopedProperties, sessionProposeParams.scopedProperties) && Intrinsics.areEqual(this.expiryTimestamp, sessionProposeParams.expiryTimestamp);
        }

        public final Long getExpiryTimestamp() {
            return this.expiryTimestamp;
        }

        public final Map<String, Namespace.Proposal> getOptionalNamespaces() {
            return this.optionalNamespaces;
        }

        public final Map<String, String> getProperties() {
            return this.properties;
        }

        @NotNull
        public final SessionProposer getProposer() {
            return this.proposer;
        }

        @NotNull
        public final List<RelayProtocolOptions> getRelays() {
            return this.relays;
        }

        @NotNull
        public final Map<String, Namespace.Proposal> getRequiredNamespaces() {
            return this.requiredNamespaces;
        }

        public final Map<String, String> getScopedProperties() {
            return this.scopedProperties;
        }

        public int hashCode() {
            int iHashCode = this.requiredNamespaces.hashCode() * 31;
            Map map = this.optionalNamespaces;
            int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.relays.hashCode()) * 31) + this.proposer.hashCode()) * 31;
            Map map2 = this.properties;
            int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
            Map map3 = this.scopedProperties;
            int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
            Long l10 = this.expiryTimestamp;
            return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SessionProposeParams(requiredNamespaces=" + this.requiredNamespaces + ", optionalNamespaces=" + this.optionalNamespaces + ", relays=" + this.relays + ", proposer=" + this.proposer + ", properties=" + this.properties + ", scopedProperties=" + this.scopedProperties + ", expiryTimestamp=" + this.expiryTimestamp + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u000bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u000b¨\u0006)"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionRequestParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionRequestVO;", "request", "", "chainId", "<init>", "(Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionRequestVO;Ljava/lang/String;)V", "component1", "()Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionRequestVO;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionRequestVO;Ljava/lang/String;)Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionRequestParams;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/sign/common/model/vo/clientsync/session/payload/SessionRequestVO;", "getRequest", "b", "Ljava/lang/String;", "getChainId", "", "c", "Ljava/lang/Long;", "getExpiry", "()Ljava/lang/Long;", "expiry", "d", "getRpcMethod", "rpcMethod", "e", "getRpcParams", "rpcParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionRequestParams extends SignParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final SessionRequestVO request;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String chainId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final Long expiry;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final String rpcMethod;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final String rpcParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionRequestParams(@Json(name = "request") @NotNull SessionRequestVO request, @Json(name = "chainId") @NotNull String chainId) {
            super(null);
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.request = request;
            this.chainId = chainId;
            this.expiry = request.getExpiryTimestamp();
            this.rpcMethod = request.getMethod();
            this.rpcParams = request.getParams();
        }

        public static /* synthetic */ SessionRequestParams copy$default(SessionRequestParams sessionRequestParams, SessionRequestVO sessionRequestVO, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                sessionRequestVO = sessionRequestParams.request;
            }
            if ((i10 & 2) != 0) {
                str = sessionRequestParams.chainId;
            }
            return sessionRequestParams.copy(sessionRequestVO, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SessionRequestVO getRequest() {
            return this.request;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getChainId() {
            return this.chainId;
        }

        @NotNull
        public final SessionRequestParams copy(@Json(name = "request") @NotNull SessionRequestVO request, @Json(name = "chainId") @NotNull String chainId) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new SessionRequestParams(request, chainId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionRequestParams)) {
                return false;
            }
            SessionRequestParams sessionRequestParams = (SessionRequestParams) other;
            return Intrinsics.areEqual(this.request, sessionRequestParams.request) && Intrinsics.areEqual(this.chainId, sessionRequestParams.chainId);
        }

        @NotNull
        public final String getChainId() {
            return this.chainId;
        }

        public final Long getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final SessionRequestVO getRequest() {
            return this.request;
        }

        @NotNull
        public final String getRpcMethod() {
            return this.rpcMethod;
        }

        @NotNull
        public final String getRpcParams() {
            return this.rpcParams;
        }

        public int hashCode() {
            return (this.request.hashCode() * 31) + this.chainId.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionRequestParams(request=" + this.request + ", chainId=" + this.chainId + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0001\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0016\b\u0001\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0001\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015Jt\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\u0014\b\u0003\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0003\u0010\u000b\u001a\u00020\n2\u0016\b\u0003\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0003\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0013R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0017R%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u0010\u0015R%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010\u0015¨\u00066"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionSettleParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams;", "Lcom/reown/android/internal/common/model/RelayProtocolOptions;", "relay", "Lcom/reown/sign/common/model/vo/clientsync/common/SessionParticipant;", "controller", "", "", "Lcom/reown/android/internal/common/model/Namespace$Session;", "namespaces", "", "expiry", SAPropertyFilter.PROPERTIES, "scopedProperties", "<init>", "(Lcom/reown/android/internal/common/model/RelayProtocolOptions;Lcom/reown/sign/common/model/vo/clientsync/common/SessionParticipant;Ljava/util/Map;JLjava/util/Map;Ljava/util/Map;)V", "component1", "()Lcom/reown/android/internal/common/model/RelayProtocolOptions;", "component2", "()Lcom/reown/sign/common/model/vo/clientsync/common/SessionParticipant;", "component3", "()Ljava/util/Map;", "component4", "()J", "component5", "component6", "copy", "(Lcom/reown/android/internal/common/model/RelayProtocolOptions;Lcom/reown/sign/common/model/vo/clientsync/common/SessionParticipant;Ljava/util/Map;JLjava/util/Map;Ljava/util/Map;)Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionSettleParams;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/android/internal/common/model/RelayProtocolOptions;", "getRelay", "b", "Lcom/reown/sign/common/model/vo/clientsync/common/SessionParticipant;", "getController", "c", "Ljava/util/Map;", "getNamespaces", "d", "J", "getExpiry", "e", "getProperties", "f", "getScopedProperties", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionSettleParams extends SignParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final RelayProtocolOptions relay;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final SessionParticipant controller;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final Map namespaces;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final long expiry;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        public final Map properties;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        public final Map scopedProperties;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionSettleParams(@Json(name = "relay") @NotNull RelayProtocolOptions relay, @Json(name = "controller") @NotNull SessionParticipant controller, @Json(name = "namespaces") @NotNull Map<String, Namespace.Session> namespaces, @Json(name = "expiry") long j10, @Json(name = "sessionProperties") Map<String, String> map, @Json(name = "scopedProperties") Map<String, String> map2) {
            super(null);
            Intrinsics.checkNotNullParameter(relay, "relay");
            Intrinsics.checkNotNullParameter(controller, "controller");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.relay = relay;
            this.controller = controller;
            this.namespaces = namespaces;
            this.expiry = j10;
            this.properties = map;
            this.scopedProperties = map2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SessionSettleParams copy$default(SessionSettleParams sessionSettleParams, RelayProtocolOptions relayProtocolOptions, SessionParticipant sessionParticipant, Map map, long j10, Map map2, Map map3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                relayProtocolOptions = sessionSettleParams.relay;
            }
            if ((i10 & 2) != 0) {
                sessionParticipant = sessionSettleParams.controller;
            }
            if ((i10 & 4) != 0) {
                map = sessionSettleParams.namespaces;
            }
            if ((i10 & 8) != 0) {
                j10 = sessionSettleParams.expiry;
            }
            if ((i10 & 16) != 0) {
                map2 = sessionSettleParams.properties;
            }
            if ((i10 & 32) != 0) {
                map3 = sessionSettleParams.scopedProperties;
            }
            long j11 = j10;
            Map map4 = map;
            return sessionSettleParams.copy(relayProtocolOptions, sessionParticipant, map4, j11, map2, map3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RelayProtocolOptions getRelay() {
            return this.relay;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SessionParticipant getController() {
            return this.controller;
        }

        @NotNull
        public final Map<String, Namespace.Session> component3() {
            return this.namespaces;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getExpiry() {
            return this.expiry;
        }

        public final Map<String, String> component5() {
            return this.properties;
        }

        public final Map<String, String> component6() {
            return this.scopedProperties;
        }

        @NotNull
        public final SessionSettleParams copy(@Json(name = "relay") @NotNull RelayProtocolOptions relay, @Json(name = "controller") @NotNull SessionParticipant controller, @Json(name = "namespaces") @NotNull Map<String, Namespace.Session> namespaces, @Json(name = "expiry") long expiry, @Json(name = "sessionProperties") Map<String, String> properties, @Json(name = "scopedProperties") Map<String, String> scopedProperties) {
            Intrinsics.checkNotNullParameter(relay, "relay");
            Intrinsics.checkNotNullParameter(controller, "controller");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new SessionSettleParams(relay, controller, namespaces, expiry, properties, scopedProperties);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionSettleParams)) {
                return false;
            }
            SessionSettleParams sessionSettleParams = (SessionSettleParams) other;
            return Intrinsics.areEqual(this.relay, sessionSettleParams.relay) && Intrinsics.areEqual(this.controller, sessionSettleParams.controller) && Intrinsics.areEqual(this.namespaces, sessionSettleParams.namespaces) && this.expiry == sessionSettleParams.expiry && Intrinsics.areEqual(this.properties, sessionSettleParams.properties) && Intrinsics.areEqual(this.scopedProperties, sessionSettleParams.scopedProperties);
        }

        @NotNull
        public final SessionParticipant getController() {
            return this.controller;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final Map<String, Namespace.Session> getNamespaces() {
            return this.namespaces;
        }

        public final Map<String, String> getProperties() {
            return this.properties;
        }

        @NotNull
        public final RelayProtocolOptions getRelay() {
            return this.relay;
        }

        public final Map<String, String> getScopedProperties() {
            return this.scopedProperties;
        }

        public int hashCode() {
            int iHashCode = ((((((this.relay.hashCode() * 31) + this.controller.hashCode()) * 31) + this.namespaces.hashCode()) * 31) + k.a(this.expiry)) * 31;
            Map map = this.properties;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Map map2 = this.scopedProperties;
            return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SessionSettleParams(relay=" + this.relay + ", controller=" + this.controller + ", namespaces=" + this.namespaces + ", expiry=" + this.expiry + ", properties=" + this.properties + ", scopedProperties=" + this.scopedProperties + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$UpdateNamespacesParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams;", "", "", "Lcom/reown/android/internal/common/model/Namespace$Session;", "namespaces", "<init>", "(Ljava/util/Map;)V", "a", "Ljava/util/Map;", "getNamespaces", "()Ljava/util/Map;", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateNamespacesParams extends SignParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Map namespaces;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateNamespacesParams(@Json(name = "namespaces") @NotNull Map<String, Namespace.Session> namespaces) {
            super(null);
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.namespaces = namespaces;
        }

        @NotNull
        public final Map<String, Namespace.Session> getNamespaces() {
            return this.namespaces;
        }
    }

    public static final class a extends SignParams {
        public a() {
            super(null);
        }
    }

    public /* synthetic */ SignParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$DeleteParams;", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams;", "", d.PARAM_CODE, "", "message", "<init>", "(ILjava/lang/String;)V", "a", "I", "getCode", "()I", "b", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeleteParams extends SignParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final int code;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String message;

        public /* synthetic */ DeleteParams(int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? e.getDefaultId(IntCompanionObject.INSTANCE) : i10, str);
        }

        public final int getCode() {
            return this.code;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteParams(@Json(name = d.PARAM_CODE) int i10, @Json(name = "message") @NotNull String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = i10;
            this.message = message;
        }
    }

    public SignParams() {
    }
}
