package androidx.credentials;

import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.credentials.internal.FrameworkClassParsingException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    @NotNull
    public static final String BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED = "androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED";

    @NotNull
    public static final String BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS = "androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS";

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f12873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f12874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0188b f12877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f12878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f12879h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ b createFrom$default(a aVar, String str, Bundle bundle, Bundle bundle2, boolean z10, String str2, int i10, Object obj) {
            if ((i10 & 16) != 0) {
                str2 = null;
            }
            return aVar.createFrom(str, bundle, bundle2, z10, str2);
        }

        @NotNull
        public final b createFrom(@NotNull String type, @NotNull Bundle credentialData, @NotNull Bundle candidateQueryData, boolean z10) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(credentialData, "credentialData");
            Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
            return createFrom$default(this, type, credentialData, candidateQueryData, z10, null, 16, null);
        }

        public a() {
        }

        @NotNull
        public final b createFrom(@NotNull String type, @NotNull Bundle credentialData, @NotNull Bundle candidateQueryData, boolean z10, String str) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(credentialData, "credentialData");
            Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
            try {
                if (Intrinsics.areEqual(type, l1.TYPE_PASSWORD_CREDENTIAL)) {
                    return f.Companion.createFrom$credentials_release(credentialData, str, candidateQueryData);
                }
                if (!Intrinsics.areEqual(type, p1.TYPE_PUBLIC_KEY_CREDENTIAL)) {
                    throw new FrameworkClassParsingException();
                }
                String string = credentialData.getString(p1.BUNDLE_KEY_SUBTYPE);
                if (string != null && string.hashCode() == 589054771 && string.equals(h.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST)) {
                    return h.Companion.createFrom$credentials_release(credentialData, str, candidateQueryData);
                }
                throw new FrameworkClassParsingException();
            } catch (FrameworkClassParsingException unused) {
                return new d(type, credentialData, candidateQueryData, z10, C0188b.Companion.createFrom(credentialData), credentialData.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false), str, credentialData.getBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.credentials.b$b, reason: collision with other inner class name */
    public static final class C0188b {

        @NotNull
        public static final String BUNDLE_KEY_CREDENTIAL_TYPE_ICON = "androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON";

        @NotNull
        public static final String BUNDLE_KEY_DEFAULT_PROVIDER = "androidx.credentials.BUNDLE_KEY_DEFAULT_PROVIDER";

        @NotNull
        public static final String BUNDLE_KEY_REQUEST_DISPLAY_INFO = "androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO";

        @NotNull
        public static final String BUNDLE_KEY_USER_DISPLAY_NAME = "androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME";

        @NotNull
        public static final String BUNDLE_KEY_USER_ID = "androidx.credentials.BUNDLE_KEY_USER_ID";

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f12880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f12881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Icon f12882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f12883d;

        /* JADX INFO: renamed from: androidx.credentials.b$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final C0188b createFrom(@NotNull Bundle from) {
                Intrinsics.checkNotNullParameter(from, "from");
                try {
                    Bundle bundle = from.getBundle(C0188b.BUNDLE_KEY_REQUEST_DISPLAY_INFO);
                    Intrinsics.checkNotNull(bundle);
                    CharSequence charSequence = bundle.getCharSequence(C0188b.BUNDLE_KEY_USER_ID);
                    CharSequence charSequence2 = bundle.getCharSequence(C0188b.BUNDLE_KEY_USER_DISPLAY_NAME);
                    Icon icon = (Icon) bundle.getParcelable(C0188b.BUNDLE_KEY_CREDENTIAL_TYPE_ICON);
                    String string = bundle.getString(C0188b.BUNDLE_KEY_DEFAULT_PROVIDER);
                    Intrinsics.checkNotNull(charSequence);
                    return new C0188b(charSequence, charSequence2, icon, string);
                } catch (Exception e10) {
                    throw new IllegalArgumentException(e10);
                }
            }

            public a() {
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0188b(@NotNull CharSequence userId) {
            this(userId, (CharSequence) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));
            Intrinsics.checkNotNullParameter(userId, "userId");
        }

        @NotNull
        public static final C0188b createFrom(@NotNull Bundle bundle) {
            return Companion.createFrom(bundle);
        }

        public final Icon getCredentialTypeIcon() {
            return this.f12882c;
        }

        public final String getPreferDefaultProvider() {
            return this.f12883d;
        }

        public final CharSequence getUserDisplayName() {
            return this.f12881b;
        }

        @NotNull
        public final CharSequence getUserId() {
            return this.f12880a;
        }

        @NotNull
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putCharSequence(BUNDLE_KEY_USER_ID, this.f12880a);
            if (!TextUtils.isEmpty(this.f12881b)) {
                bundle.putCharSequence(BUNDLE_KEY_USER_DISPLAY_NAME, this.f12881b);
            }
            if (!TextUtils.isEmpty(this.f12883d)) {
                bundle.putString(BUNDLE_KEY_DEFAULT_PROVIDER, this.f12883d);
            }
            return bundle;
        }

        public C0188b(@NotNull CharSequence userId, CharSequence charSequence, Icon icon, String str) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            this.f12880a = userId;
            this.f12881b = charSequence;
            this.f12882c = icon;
            this.f12883d = str;
            if (userId.length() <= 0) {
                throw new IllegalArgumentException("userId should not be empty");
            }
        }

        public /* synthetic */ C0188b(CharSequence charSequence, CharSequence charSequence2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(charSequence, (i10 & 2) != 0 ? null : charSequence2);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C0188b(@NotNull CharSequence userId, CharSequence charSequence) {
            this(userId, charSequence, (Icon) null, (String) null);
            Intrinsics.checkNotNullParameter(userId, "userId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C0188b(@NotNull CharSequence userId, CharSequence charSequence, String str) {
            this(userId, charSequence, (Icon) null, str);
            Intrinsics.checkNotNullParameter(userId, "userId");
        }
    }

    public b(@NotNull String type, @NotNull Bundle credentialData, @NotNull Bundle candidateQueryData, boolean z10, boolean z11, @NotNull C0188b displayInfo, String str, boolean z12) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(credentialData, "credentialData");
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
        Intrinsics.checkNotNullParameter(displayInfo, "displayInfo");
        this.f12872a = type;
        this.f12873b = credentialData;
        this.f12874c = candidateQueryData;
        this.f12875d = z10;
        this.f12876e = z11;
        this.f12877f = displayInfo;
        this.f12878g = str;
        this.f12879h = z12;
        credentialData.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z11);
        credentialData.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z12);
        candidateQueryData.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z11);
    }

    @NotNull
    public static final b createFrom(@NotNull String str, @NotNull Bundle bundle, @NotNull Bundle bundle2, boolean z10) {
        return Companion.createFrom(str, bundle, bundle2, z10);
    }

    @NotNull
    public final Bundle getCandidateQueryData() {
        return this.f12874c;
    }

    @NotNull
    public final Bundle getCredentialData() {
        return this.f12873b;
    }

    @NotNull
    public final C0188b getDisplayInfo() {
        return this.f12877f;
    }

    public final String getOrigin() {
        return this.f12878g;
    }

    @NotNull
    public final String getType() {
        return this.f12872a;
    }

    public final boolean isAutoSelectAllowed() {
        return this.f12876e;
    }

    public final boolean isSystemProviderRequired() {
        return this.f12875d;
    }

    public final boolean preferImmediatelyAvailableCredentials() {
        return this.f12879h;
    }

    @NotNull
    public static final b createFrom(@NotNull String str, @NotNull Bundle bundle, @NotNull Bundle bundle2, boolean z10, String str2) {
        return Companion.createFrom(str, bundle, bundle2, z10, str2);
    }
}
