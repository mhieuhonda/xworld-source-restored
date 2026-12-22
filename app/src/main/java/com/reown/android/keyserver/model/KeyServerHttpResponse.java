package com.reown.android.keyserver.model;

import com.reown.android.keyserver.model.KeyServerResponse;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o5.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u0010*\u0004\b\u0000\u0010\u00012\u00020\u0002:\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0006\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/reown/android/keyserver/model/KeyServerHttpResponse;", a.GPS_DIRECTION_TRUE, "", "<init>", "()V", "status", "", "getStatus", "()Ljava/lang/String;", "error", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "getError", "()Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "value", "getValue", "()Ljava/lang/Object;", "Companion", "RegisterInvite", "UnregisterInvite", "ResolveInvite", "RegisterIdentity", "UnregisterIdentity", "ResolveIdentity", "Error", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$RegisterIdentity;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$RegisterInvite;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$ResolveIdentity;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$ResolveInvite;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$UnregisterIdentity;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$UnregisterInvite;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class KeyServerHttpResponse<T> {

    @NotNull
    public static final String SUCCESS_STATUS = "SUCCESS";

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "", "message", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error {

        @NotNull
        private final String message;

        @NotNull
        private final String name;

        public Error(@Json(name = "message") @NotNull String message, @Json(name = "name") @NotNull String name) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(name, "name");
            this.message = message;
            this.name = name;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = error.message;
            }
            if ((i10 & 2) != 0) {
                str2 = error.name;
            }
            return error.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final Error copy(@Json(name = "message") @NotNull String message, @Json(name = "name") @NotNull String name) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Error(message, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.name, error.name);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(message=" + this.message + ", name=" + this.name + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/reown/android/keyserver/model/KeyServerHttpResponse$RegisterIdentity;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse;", "", "status", "error", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "value", "<init>", "(Ljava/lang/String;Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getError", "()Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RegisterIdentity extends KeyServerHttpResponse<String> {
        private final Error error;

        @NotNull
        private final String status;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegisterIdentity(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") String str) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.error = error;
            this.value = str;
        }

        public static /* synthetic */ RegisterIdentity copy$default(RegisterIdentity registerIdentity, String str, Error error, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = registerIdentity.status;
            }
            if ((i10 & 2) != 0) {
                error = registerIdentity.error;
            }
            if ((i10 & 4) != 0) {
                str2 = registerIdentity.value;
            }
            return registerIdentity.copy(str, error, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final RegisterIdentity copy(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") String value) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new RegisterIdentity(status, error, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegisterIdentity)) {
                return false;
            }
            RegisterIdentity registerIdentity = (RegisterIdentity) other;
            return Intrinsics.areEqual(this.status, registerIdentity.status) && Intrinsics.areEqual(this.error, registerIdentity.error) && Intrinsics.areEqual(this.value, registerIdentity.value);
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public Error getError() {
            return this.error;
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        @NotNull
        public String getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            Error error = this.error;
            int iHashCode2 = (iHashCode + (error == null ? 0 : error.hashCode())) * 31;
            String str = this.value;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RegisterIdentity(status=" + this.status + ", error=" + this.error + ", value=" + this.value + ")";
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public String getValue() {
            return this.value;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/reown/android/keyserver/model/KeyServerHttpResponse$RegisterInvite;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse;", "", "status", "error", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "value", "<init>", "(Ljava/lang/String;Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getError", "()Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RegisterInvite extends KeyServerHttpResponse<String> {
        private final Error error;

        @NotNull
        private final String status;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegisterInvite(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") String str) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.error = error;
            this.value = str;
        }

        public static /* synthetic */ RegisterInvite copy$default(RegisterInvite registerInvite, String str, Error error, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = registerInvite.status;
            }
            if ((i10 & 2) != 0) {
                error = registerInvite.error;
            }
            if ((i10 & 4) != 0) {
                str2 = registerInvite.value;
            }
            return registerInvite.copy(str, error, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final RegisterInvite copy(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") String value) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new RegisterInvite(status, error, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegisterInvite)) {
                return false;
            }
            RegisterInvite registerInvite = (RegisterInvite) other;
            return Intrinsics.areEqual(this.status, registerInvite.status) && Intrinsics.areEqual(this.error, registerInvite.error) && Intrinsics.areEqual(this.value, registerInvite.value);
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public Error getError() {
            return this.error;
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        @NotNull
        public String getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            Error error = this.error;
            int iHashCode2 = (iHashCode + (error == null ? 0 : error.hashCode())) * 31;
            String str = this.value;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RegisterInvite(status=" + this.status + ", error=" + this.error + ", value=" + this.value + ")";
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public String getValue() {
            return this.value;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0002HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/reown/android/keyserver/model/KeyServerHttpResponse$ResolveIdentity;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse;", "Lcom/reown/android/keyserver/model/KeyServerResponse$ResolveIdentity;", "status", "", "error", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "value", "<init>", "(Ljava/lang/String;Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;Lcom/reown/android/keyserver/model/KeyServerResponse$ResolveIdentity;)V", "getStatus", "()Ljava/lang/String;", "getError", "()Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "getValue", "()Lcom/reown/android/keyserver/model/KeyServerResponse$ResolveIdentity;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ResolveIdentity extends KeyServerHttpResponse<KeyServerResponse.ResolveIdentity> {
        private final Error error;

        @NotNull
        private final String status;

        @NotNull
        private final KeyServerResponse.ResolveIdentity value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResolveIdentity(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") @NotNull KeyServerResponse.ResolveIdentity value) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(value, "value");
            this.status = status;
            this.error = error;
            this.value = value;
        }

        public static /* synthetic */ ResolveIdentity copy$default(ResolveIdentity resolveIdentity, String str, Error error, KeyServerResponse.ResolveIdentity resolveIdentity2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = resolveIdentity.status;
            }
            if ((i10 & 2) != 0) {
                error = resolveIdentity.error;
            }
            if ((i10 & 4) != 0) {
                resolveIdentity2 = resolveIdentity.value;
            }
            return resolveIdentity.copy(str, error, resolveIdentity2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final KeyServerResponse.ResolveIdentity getValue() {
            return this.value;
        }

        @NotNull
        public final ResolveIdentity copy(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") @NotNull KeyServerResponse.ResolveIdentity value) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(value, "value");
            return new ResolveIdentity(status, error, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResolveIdentity)) {
                return false;
            }
            ResolveIdentity resolveIdentity = (ResolveIdentity) other;
            return Intrinsics.areEqual(this.status, resolveIdentity.status) && Intrinsics.areEqual(this.error, resolveIdentity.error) && Intrinsics.areEqual(this.value, resolveIdentity.value);
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public Error getError() {
            return this.error;
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        @NotNull
        public String getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            Error error = this.error;
            return ((iHashCode + (error == null ? 0 : error.hashCode())) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResolveIdentity(status=" + this.status + ", error=" + this.error + ", value=" + this.value + ")";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        @NotNull
        public KeyServerResponse.ResolveIdentity getValue() {
            return this.value;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0002HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/reown/android/keyserver/model/KeyServerHttpResponse$ResolveInvite;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse;", "Lcom/reown/android/keyserver/model/KeyServerResponse$ResolveInvite;", "status", "", "error", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "value", "<init>", "(Ljava/lang/String;Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;Lcom/reown/android/keyserver/model/KeyServerResponse$ResolveInvite;)V", "getStatus", "()Ljava/lang/String;", "getError", "()Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "getValue", "()Lcom/reown/android/keyserver/model/KeyServerResponse$ResolveInvite;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ResolveInvite extends KeyServerHttpResponse<KeyServerResponse.ResolveInvite> {
        private final Error error;

        @NotNull
        private final String status;

        @NotNull
        private final KeyServerResponse.ResolveInvite value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResolveInvite(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") @NotNull KeyServerResponse.ResolveInvite value) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(value, "value");
            this.status = status;
            this.error = error;
            this.value = value;
        }

        public static /* synthetic */ ResolveInvite copy$default(ResolveInvite resolveInvite, String str, Error error, KeyServerResponse.ResolveInvite resolveInvite2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = resolveInvite.status;
            }
            if ((i10 & 2) != 0) {
                error = resolveInvite.error;
            }
            if ((i10 & 4) != 0) {
                resolveInvite2 = resolveInvite.value;
            }
            return resolveInvite.copy(str, error, resolveInvite2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final KeyServerResponse.ResolveInvite getValue() {
            return this.value;
        }

        @NotNull
        public final ResolveInvite copy(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") @NotNull KeyServerResponse.ResolveInvite value) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(value, "value");
            return new ResolveInvite(status, error, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResolveInvite)) {
                return false;
            }
            ResolveInvite resolveInvite = (ResolveInvite) other;
            return Intrinsics.areEqual(this.status, resolveInvite.status) && Intrinsics.areEqual(this.error, resolveInvite.error) && Intrinsics.areEqual(this.value, resolveInvite.value);
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public Error getError() {
            return this.error;
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        @NotNull
        public String getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            Error error = this.error;
            return ((iHashCode + (error == null ? 0 : error.hashCode())) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResolveInvite(status=" + this.status + ", error=" + this.error + ", value=" + this.value + ")";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        @NotNull
        public KeyServerResponse.ResolveInvite getValue() {
            return this.value;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/reown/android/keyserver/model/KeyServerHttpResponse$UnregisterIdentity;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse;", "", "status", "error", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "value", "<init>", "(Ljava/lang/String;Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getError", "()Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnregisterIdentity extends KeyServerHttpResponse<String> {
        private final Error error;

        @NotNull
        private final String status;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnregisterIdentity(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") String str) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.error = error;
            this.value = str;
        }

        public static /* synthetic */ UnregisterIdentity copy$default(UnregisterIdentity unregisterIdentity, String str, Error error, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = unregisterIdentity.status;
            }
            if ((i10 & 2) != 0) {
                error = unregisterIdentity.error;
            }
            if ((i10 & 4) != 0) {
                str2 = unregisterIdentity.value;
            }
            return unregisterIdentity.copy(str, error, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final UnregisterIdentity copy(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") String value) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new UnregisterIdentity(status, error, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnregisterIdentity)) {
                return false;
            }
            UnregisterIdentity unregisterIdentity = (UnregisterIdentity) other;
            return Intrinsics.areEqual(this.status, unregisterIdentity.status) && Intrinsics.areEqual(this.error, unregisterIdentity.error) && Intrinsics.areEqual(this.value, unregisterIdentity.value);
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public Error getError() {
            return this.error;
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        @NotNull
        public String getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            Error error = this.error;
            int iHashCode2 = (iHashCode + (error == null ? 0 : error.hashCode())) * 31;
            String str = this.value;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UnregisterIdentity(status=" + this.status + ", error=" + this.error + ", value=" + this.value + ")";
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public String getValue() {
            return this.value;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/reown/android/keyserver/model/KeyServerHttpResponse$UnregisterInvite;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse;", "", "status", "error", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "value", "<init>", "(Ljava/lang/String;Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getError", "()Lcom/reown/android/keyserver/model/KeyServerHttpResponse$Error;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnregisterInvite extends KeyServerHttpResponse<String> {
        private final Error error;

        @NotNull
        private final String status;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnregisterInvite(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") String str) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.error = error;
            this.value = str;
        }

        public static /* synthetic */ UnregisterInvite copy$default(UnregisterInvite unregisterInvite, String str, Error error, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = unregisterInvite.status;
            }
            if ((i10 & 2) != 0) {
                error = unregisterInvite.error;
            }
            if ((i10 & 4) != 0) {
                str2 = unregisterInvite.value;
            }
            return unregisterInvite.copy(str, error, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final UnregisterInvite copy(@Json(name = "status") @NotNull String status, @Json(name = "error") Error error, @Json(name = "value") String value) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new UnregisterInvite(status, error, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnregisterInvite)) {
                return false;
            }
            UnregisterInvite unregisterInvite = (UnregisterInvite) other;
            return Intrinsics.areEqual(this.status, unregisterInvite.status) && Intrinsics.areEqual(this.error, unregisterInvite.error) && Intrinsics.areEqual(this.value, unregisterInvite.value);
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public Error getError() {
            return this.error;
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        @NotNull
        public String getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            Error error = this.error;
            int iHashCode2 = (iHashCode + (error == null ? 0 : error.hashCode())) * 31;
            String str = this.value;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UnregisterInvite(status=" + this.status + ", error=" + this.error + ", value=" + this.value + ")";
        }

        @Override // com.reown.android.keyserver.model.KeyServerHttpResponse
        public String getValue() {
            return this.value;
        }
    }

    public /* synthetic */ KeyServerHttpResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Error getError();

    @NotNull
    public abstract String getStatus();

    public abstract T getValue();

    private KeyServerHttpResponse() {
    }
}
