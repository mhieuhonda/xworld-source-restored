package com.reown.android.verify.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o5.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/reown/android/verify/model/VerifyServerResponse;", a.GPS_DIRECTION_TRUE, "", "<init>", "()V", "error", "Lcom/reown/android/verify/model/VerifyServerResponse$Error;", "getError", "()Lcom/reown/android/verify/model/VerifyServerResponse$Error;", "value", "getValue", "()Ljava/lang/Object;", "RegisterAttestation", "ResolveAttestation", "Error", "Lcom/reown/android/verify/model/VerifyServerResponse$RegisterAttestation;", "Lcom/reown/android/verify/model/VerifyServerResponse$ResolveAttestation;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class VerifyServerResponse<T> {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/reown/android/verify/model/VerifyServerResponse$Error;", "", "message", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0002HÖ\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/reown/android/verify/model/VerifyServerResponse$RegisterAttestation;", "Lcom/reown/android/verify/model/VerifyServerResponse;", "", "error", "Lcom/reown/android/verify/model/VerifyServerResponse$Error;", "value", "<init>", "(Lcom/reown/android/verify/model/VerifyServerResponse$Error;Ljava/lang/String;)V", "getError", "()Lcom/reown/android/verify/model/VerifyServerResponse$Error;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RegisterAttestation extends VerifyServerResponse<String> {
        private final Error error;
        private final String value;

        public RegisterAttestation(@Json(name = "error") Error error, @Json(name = "value") String str) {
            super(null);
            this.error = error;
            this.value = str;
        }

        public static /* synthetic */ RegisterAttestation copy$default(RegisterAttestation registerAttestation, Error error, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                error = registerAttestation.error;
            }
            if ((i10 & 2) != 0) {
                str = registerAttestation.value;
            }
            return registerAttestation.copy(error, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final RegisterAttestation copy(@Json(name = "error") Error error, @Json(name = "value") String value) {
            return new RegisterAttestation(error, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegisterAttestation)) {
                return false;
            }
            RegisterAttestation registerAttestation = (RegisterAttestation) other;
            return Intrinsics.areEqual(this.error, registerAttestation.error) && Intrinsics.areEqual(this.value, registerAttestation.value);
        }

        @Override // com.reown.android.verify.model.VerifyServerResponse
        public Error getError() {
            return this.error;
        }

        public int hashCode() {
            Error error = this.error;
            int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
            String str = this.value;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RegisterAttestation(error=" + this.error + ", value=" + this.value + ")";
        }

        @Override // com.reown.android.verify.model.VerifyServerResponse
        public String getValue() {
            return this.value;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/reown/android/verify/model/VerifyServerResponse$ResolveAttestation;", "Lcom/reown/android/verify/model/VerifyServerResponse;", "Lcom/reown/android/verify/model/Origin;", "error", "Lcom/reown/android/verify/model/VerifyServerResponse$Error;", "value", "<init>", "(Lcom/reown/android/verify/model/VerifyServerResponse$Error;Lcom/reown/android/verify/model/Origin;)V", "getError", "()Lcom/reown/android/verify/model/VerifyServerResponse$Error;", "getValue", "()Lcom/reown/android/verify/model/Origin;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ResolveAttestation extends VerifyServerResponse<Origin> {
        private final Error error;
        private final Origin value;

        public ResolveAttestation(@Json(name = "error") Error error, @Json(name = "value") Origin origin) {
            super(null);
            this.error = error;
            this.value = origin;
        }

        public static /* synthetic */ ResolveAttestation copy$default(ResolveAttestation resolveAttestation, Error error, Origin origin, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                error = resolveAttestation.error;
            }
            if ((i10 & 2) != 0) {
                origin = resolveAttestation.value;
            }
            return resolveAttestation.copy(error, origin);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Origin getValue() {
            return this.value;
        }

        @NotNull
        public final ResolveAttestation copy(@Json(name = "error") Error error, @Json(name = "value") Origin value) {
            return new ResolveAttestation(error, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResolveAttestation)) {
                return false;
            }
            ResolveAttestation resolveAttestation = (ResolveAttestation) other;
            return Intrinsics.areEqual(this.error, resolveAttestation.error) && Intrinsics.areEqual(this.value, resolveAttestation.value);
        }

        @Override // com.reown.android.verify.model.VerifyServerResponse
        public Error getError() {
            return this.error;
        }

        public int hashCode() {
            Error error = this.error;
            int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
            Origin origin = this.value;
            return iHashCode + (origin != null ? origin.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ResolveAttestation(error=" + this.error + ", value=" + this.value + ")";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.reown.android.verify.model.VerifyServerResponse
        public Origin getValue() {
            return this.value;
        }
    }

    public /* synthetic */ VerifyServerResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Error getError();

    public abstract T getValue();

    private VerifyServerResponse() {
    }
}
