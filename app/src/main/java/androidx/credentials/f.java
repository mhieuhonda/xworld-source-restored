package androidx.credentials;

import android.os.Bundle;
import androidx.credentials.b;
import androidx.credentials.internal.FrameworkClassParsingException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends b {

    @NotNull
    public static final String BUNDLE_KEY_ID = "androidx.credentials.BUNDLE_KEY_ID";

    @NotNull
    public static final String BUNDLE_KEY_PASSWORD = "androidx.credentials.BUNDLE_KEY_PASSWORD";

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f12886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f12887j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f createFrom$credentials_release(@NotNull Bundle data, String str, @NotNull Bundle candidateQueryData) throws FrameworkClassParsingException {
            b.C0188b c0188b;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
            try {
                String string = data.getString("androidx.credentials.BUNDLE_KEY_ID");
                Intrinsics.checkNotNull(string);
                String string2 = data.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                Intrinsics.checkNotNull(string2);
                try {
                    c0188b = b.C0188b.Companion.createFrom(data);
                } catch (IllegalArgumentException unused) {
                    c0188b = new b.C0188b(string, null);
                }
                return new f(string, string2, data.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false), c0188b, str, data.getBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false), data, candidateQueryData, null);
            } catch (Exception unused2) {
                throw new FrameworkClassParsingException();
            }
        }

        @NotNull
        public final Bundle toCandidateDataBundle$credentials_release() {
            return new Bundle();
        }

        @NotNull
        public final Bundle toCredentialDataBundle$credentials_release(@NotNull String id2, @NotNull String password) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(password, "password");
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", id2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", password);
            return bundle;
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull String id2, @NotNull String password) {
        this(id2, password, null, false, false, 28, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(password, "password");
    }

    @NotNull
    public final String getId() {
        return this.f12886i;
    }

    @NotNull
    public final String getPassword() {
        return this.f12887j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull String id2, @NotNull String password, String str) {
        this(id2, password, str, false, false, 24, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(password, "password");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull String id2, @NotNull String password, String str, boolean z10) {
        this(id2, password, str, z10, false, 16, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(password, "password");
    }

    public /* synthetic */ f(String str, String str2, boolean z10, b.C0188b c0188b, String str3, boolean z11, Bundle bundle, Bundle bundle2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10, c0188b, str3, z11, bundle, bundle2);
    }

    public /* synthetic */ f(String str, String str2, boolean z10, b.C0188b c0188b, String str3, boolean z11, Bundle bundle, Bundle bundle2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10, c0188b, (i10 & 16) != 0 ? null : str3, z11, (i10 & 64) != 0 ? Companion.toCredentialDataBundle$credentials_release(str, str2) : bundle, (i10 & 128) != 0 ? Companion.toCandidateDataBundle$credentials_release() : bundle2);
    }

    public f(String str, String str2, boolean z10, b.C0188b c0188b, String str3, boolean z11, Bundle bundle, Bundle bundle2) {
        super(l1.TYPE_PASSWORD_CREDENTIAL, bundle, bundle2, false, z10, c0188b, str3, z11);
        this.f12886i = str;
        this.f12887j = str2;
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("password should not be empty");
        }
    }

    public /* synthetic */ f(String str, String str2, String str3, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull String id2, @NotNull String password, String str, boolean z10, boolean z11) {
        this(id2, password, z11, new b.C0188b(id2, null), str, z10, null, null, 192, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(password, "password");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull String id2, @NotNull String password, String str, String str2, boolean z10, boolean z11) {
        this(id2, password, z11, new b.C0188b(id2, null, str2), str, z10, null, null, 192, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(password, "password");
    }
}
