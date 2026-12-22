package androidx.credentials;

import android.credentials.PrepareGetCredentialResponse;
import android.os.Build;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class PrepareGetCredentialResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f12862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f12863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f12864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12865e;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f12866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Function0 f12867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Function0 f12868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Function1 f12869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.credentials.PrepareGetCredentialResponse f12870e;

        public final boolean a() {
            android.credentials.PrepareGetCredentialResponse prepareGetCredentialResponse = this.f12870e;
            Intrinsics.checkNotNull(prepareGetCredentialResponse);
            return prepareGetCredentialResponse.hasAuthenticationResults();
        }

        public final boolean b(String str) {
            android.credentials.PrepareGetCredentialResponse prepareGetCredentialResponse = this.f12870e;
            Intrinsics.checkNotNull(prepareGetCredentialResponse);
            return prepareGetCredentialResponse.hasCredentialResults(str);
        }

        @NotNull
        public final PrepareGetCredentialResponse build() {
            return new PrepareGetCredentialResponse(this.f12866a, this.f12867b, this.f12868c, this.f12869d, false, null);
        }

        public final boolean c() {
            android.credentials.PrepareGetCredentialResponse prepareGetCredentialResponse = this.f12870e;
            Intrinsics.checkNotNull(prepareGetCredentialResponse);
            return prepareGetCredentialResponse.hasRemoteResults();
        }

        @NotNull
        public final Builder setFrameworkResponse(android.credentials.PrepareGetCredentialResponse prepareGetCredentialResponse) {
            this.f12870e = prepareGetCredentialResponse;
            if (prepareGetCredentialResponse != null) {
                this.f12869d = new PrepareGetCredentialResponse$Builder$setFrameworkResponse$1(this);
                this.f12868c = new PrepareGetCredentialResponse$Builder$setFrameworkResponse$2(this);
                this.f12867b = new PrepareGetCredentialResponse$Builder$setFrameworkResponse$3(this);
            }
            return this;
        }

        @NotNull
        public final Builder setPendingGetCredentialHandle(@NotNull a handle) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            this.f12866a = handle;
            return this;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PrepareGetCredentialResponse.PendingGetCredentialHandle f12871a;

        public a(PrepareGetCredentialResponse.PendingGetCredentialHandle pendingGetCredentialHandle) {
            this.f12871a = pendingGetCredentialHandle;
            if (Build.VERSION.SDK_INT >= 34) {
                Intrinsics.checkNotNull(pendingGetCredentialHandle);
            }
        }

        public final PrepareGetCredentialResponse.PendingGetCredentialHandle getFrameworkHandle() {
            return this.f12871a;
        }
    }

    public /* synthetic */ PrepareGetCredentialResponse(a aVar, Function0 function0, Function0 function02, Function1 function1, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, function0, function02, function1, z10);
    }

    public final Function1<String, Boolean> getCredentialTypeDelegate() {
        return this.f12864d;
    }

    public final Function0<Boolean> getHasAuthResultsDelegate() {
        return this.f12863c;
    }

    public final Function0<Boolean> getHasRemoteResultsDelegate() {
        return this.f12862b;
    }

    public final a getPendingGetCredentialHandle() {
        return this.f12861a;
    }

    public final boolean hasAuthenticationResults() {
        Function0 function0 = this.f12863c;
        if (function0 != null) {
            return ((Boolean) function0.invoke()).booleanValue();
        }
        return false;
    }

    public final boolean hasCredentialResults(@NotNull String credentialType) {
        Intrinsics.checkNotNullParameter(credentialType, "credentialType");
        Function1 function1 = this.f12864d;
        if (function1 != null) {
            return ((Boolean) function1.invoke(credentialType)).booleanValue();
        }
        return false;
    }

    public final boolean hasRemoteResults() {
        Function0 function0 = this.f12862b;
        if (function0 != null) {
            return ((Boolean) function0.invoke()).booleanValue();
        }
        return false;
    }

    public final boolean isNullHandlesForTest() {
        return this.f12865e;
    }

    public PrepareGetCredentialResponse(a aVar, Function0 function0, Function0 function02, Function1 function1, boolean z10) {
        this.f12861a = aVar;
        this.f12862b = function0;
        this.f12863c = function02;
        this.f12864d = function1;
        this.f12865e = z10;
        if (Build.VERSION.SDK_INT < 34 || z10) {
            return;
        }
        Intrinsics.checkNotNull(aVar);
    }
}
