package androidx.credentials;

import android.content.ComponentName;
import android.os.Bundle;
import androidx.credentials.internal.FrameworkClassParsingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 {

    @NotNull
    public static final String BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS = "androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS";

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ComponentName f12891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12892e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f12893a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f12894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f12896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ComponentName f12897e;

        @NotNull
        public final a addCredentialOption(@NotNull o credentialOption) {
            Intrinsics.checkNotNullParameter(credentialOption, "credentialOption");
            this.f12893a.add(credentialOption);
            return this;
        }

        @NotNull
        public final g1 build() {
            return new g1(kotlin.collections.p0.toList(this.f12893a), this.f12894b, this.f12895c, this.f12897e, this.f12896d);
        }

        @NotNull
        public final a setCredentialOptions(@NotNull List<? extends o> credentialOptions) {
            Intrinsics.checkNotNullParameter(credentialOptions, "credentialOptions");
            this.f12893a = kotlin.collections.p0.toMutableList((Collection) credentialOptions);
            return this;
        }

        @NotNull
        public final a setOrigin(@NotNull String origin) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.f12894b = origin;
            return this;
        }

        @NotNull
        public final a setPreferIdentityDocUi(boolean z10) {
            this.f12895c = z10;
            return this;
        }

        @NotNull
        public final a setPreferImmediatelyAvailableCredentials(boolean z10) {
            this.f12896d = z10;
            return this;
        }

        @NotNull
        public final a setPreferUiBrandingComponentName(ComponentName componentName) {
            this.f12897e = componentName;
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g1 createFrom(@NotNull List<? extends o> credentialOptions, String str, @NotNull Bundle data) throws FrameworkClassParsingException {
            Intrinsics.checkNotNullParameter(credentialOptions, "credentialOptions");
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                boolean z10 = data.getBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI");
                a preferImmediatelyAvailableCredentials = new a().setCredentialOptions(credentialOptions).setPreferIdentityDocUi(z10).setPreferUiBrandingComponentName((ComponentName) data.getParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME")).setPreferImmediatelyAvailableCredentials(data.getBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS"));
                if (str != null) {
                    preferImmediatelyAvailableCredentials.setOrigin(str);
                }
                return preferImmediatelyAvailableCredentials.build();
            } catch (Exception unused) {
                throw new FrameworkClassParsingException();
            }
        }

        @NotNull
        public final Bundle toRequestDataBundle(@NotNull g1 request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Bundle bundle = new Bundle();
            bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", request.getPreferIdentityDocUi());
            bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", request.preferImmediatelyAvailableCredentials());
            bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", request.getPreferUiBrandingComponentName());
            return bundle;
        }

        public b() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g1(@NotNull List<? extends o> credentialOptions) {
        this(credentialOptions, null, false, null, false, 30, null);
        Intrinsics.checkNotNullParameter(credentialOptions, "credentialOptions");
    }

    @NotNull
    public static final g1 createFrom(@NotNull List<? extends o> list, String str, @NotNull Bundle bundle) {
        return Companion.createFrom(list, str, bundle);
    }

    @NotNull
    public static final Bundle toRequestDataBundle(@NotNull g1 g1Var) {
        return Companion.toRequestDataBundle(g1Var);
    }

    @NotNull
    public final List<o> getCredentialOptions() {
        return this.f12888a;
    }

    public final String getOrigin() {
        return this.f12889b;
    }

    public final boolean getPreferIdentityDocUi() {
        return this.f12890c;
    }

    public final ComponentName getPreferUiBrandingComponentName() {
        return this.f12891d;
    }

    public final boolean preferImmediatelyAvailableCredentials() {
        return this.f12892e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g1(@NotNull List<? extends o> credentialOptions, String str) {
        this(credentialOptions, str, false, null, false, 28, null);
        Intrinsics.checkNotNullParameter(credentialOptions, "credentialOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g1(@NotNull List<? extends o> credentialOptions, String str, boolean z10) {
        this(credentialOptions, str, z10, null, false, 24, null);
        Intrinsics.checkNotNullParameter(credentialOptions, "credentialOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g1(@NotNull List<? extends o> credentialOptions, String str, boolean z10, ComponentName componentName) {
        this(credentialOptions, str, z10, componentName, false, 16, null);
        Intrinsics.checkNotNullParameter(credentialOptions, "credentialOptions");
    }

    public g1(@NotNull List<? extends o> credentialOptions, String str, boolean z10, ComponentName componentName, boolean z11) {
        Intrinsics.checkNotNullParameter(credentialOptions, "credentialOptions");
        this.f12888a = credentialOptions;
        this.f12889b = str;
        this.f12890c = z10;
        this.f12891d = componentName;
        this.f12892e = z11;
        if (credentialOptions.isEmpty()) {
            throw new IllegalArgumentException("credentialOptions should not be empty");
        }
    }

    public /* synthetic */ g1(List list, String str, boolean z10, ComponentName componentName, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : componentName, (i10 & 16) != 0 ? false : z11);
    }
}
