package androidx.credentials.provider;

import android.os.Build;
import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialRequest;
import androidx.credentials.provider.utils.BeginCreateCredentialUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f13002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CallingAppInfo f13003c;

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();

        public static final void asBundle(@NotNull Bundle bundle, @NotNull p request) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(request, "request");
            bundle.putParcelable("androidx.credentials.provider.BeginCreateCredentialRequest", BeginCreateCredentialUtil.Companion.convertToFrameworkRequest(request));
        }

        public static final p fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            BeginCreateCredentialRequest beginCreateCredentialRequest = (BeginCreateCredentialRequest) bundle.getParcelable("androidx.credentials.provider.BeginCreateCredentialRequest", BeginCreateCredentialRequest.class);
            if (beginCreateCredentialRequest != null) {
                return BeginCreateCredentialUtil.Companion.convertToJetpackRequest$credentials_release(beginCreateCredentialRequest);
            }
            return null;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bundle asBundle(@NotNull p request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Bundle bundle = new Bundle();
            if (Build.VERSION.SDK_INT >= 34) {
                a.asBundle(bundle, request);
            }
            return bundle;
        }

        public final p fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Build.VERSION.SDK_INT >= 34) {
                return a.fromBundle(bundle);
            }
            return null;
        }

        public b() {
        }
    }

    public p(@NotNull String type, @NotNull Bundle candidateQueryData, CallingAppInfo callingAppInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
        this.f13001a = type;
        this.f13002b = candidateQueryData;
        this.f13003c = callingAppInfo;
    }

    @NotNull
    public static final Bundle asBundle(@NotNull p pVar) {
        return Companion.asBundle(pVar);
    }

    public static final p fromBundle(@NotNull Bundle bundle) {
        return Companion.fromBundle(bundle);
    }

    public final CallingAppInfo getCallingAppInfo() {
        return this.f13003c;
    }

    @NotNull
    public final Bundle getCandidateQueryData() {
        return this.f13002b;
    }

    @NotNull
    public final String getType() {
        return this.f13001a;
    }
}
