package androidx.credentials.provider;

import android.app.slice.Slice;
import android.app.slice.SliceSpec;
import android.os.Build;
import android.service.credentials.CredentialEntry;
import androidx.credentials.l1;
import androidx.credentials.p1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f12995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f12996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f12998e;

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();

        public static final e0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
            Intrinsics.checkNotNullParameter(credentialEntry, "credentialEntry");
            Slice slice = credentialEntry.getSlice();
            Intrinsics.checkNotNullExpressionValue(slice, "credentialEntry.slice");
            return e0.Companion.fromSlice$credentials_release(slice);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
            Intrinsics.checkNotNullParameter(credentialEntry, "credentialEntry");
            if (Build.VERSION.SDK_INT >= 34) {
                return a.fromCredentialEntry(credentialEntry);
            }
            return null;
        }

        public final e0 fromSlice$credentials_release(@NotNull Slice slice) {
            Intrinsics.checkNotNullParameter(slice, "slice");
            try {
                SliceSpec spec = slice.getSpec();
                String type = spec != null ? spec.getType() : null;
                if (Intrinsics.areEqual(type, l1.TYPE_PASSWORD_CREDENTIAL)) {
                    q0 q0VarFromSlice = q0.Companion.fromSlice(slice);
                    Intrinsics.checkNotNull(q0VarFromSlice);
                    return q0VarFromSlice;
                }
                if (Intrinsics.areEqual(type, p1.TYPE_PUBLIC_KEY_CREDENTIAL)) {
                    y0 y0VarFromSlice = y0.Companion.fromSlice(slice);
                    Intrinsics.checkNotNull(y0VarFromSlice);
                    return y0VarFromSlice;
                }
                p0 p0VarFromSlice = p0.Companion.fromSlice(slice);
                Intrinsics.checkNotNull(p0VarFromSlice);
                return p0VarFromSlice;
            } catch (Exception unused) {
                return p0.Companion.fromSlice(slice);
            }
        }

        public final Slice toSlice$credentials_release(@NotNull e0 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (entry instanceof q0) {
                return q0.Companion.toSlice((q0) entry);
            }
            if (entry instanceof y0) {
                return y0.Companion.toSlice((y0) entry);
            }
            if (entry instanceof p0) {
                return p0.Companion.toSlice((p0) entry);
            }
            return null;
        }

        public b() {
        }
    }

    public e0(@NotNull String type, @NotNull u beginGetCredentialOption, @NotNull CharSequence entryGroupId, boolean z10, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(beginGetCredentialOption, "beginGetCredentialOption");
        Intrinsics.checkNotNullParameter(entryGroupId, "entryGroupId");
        this.f12994a = type;
        this.f12995b = beginGetCredentialOption;
        this.f12996c = entryGroupId;
        this.f12997d = z10;
        this.f12998e = charSequence;
    }

    public static final e0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
        return Companion.fromCredentialEntry(credentialEntry);
    }

    public final CharSequence getAffiliatedDomain() {
        return this.f12998e;
    }

    @NotNull
    public final u getBeginGetCredentialOption() {
        return this.f12995b;
    }

    @NotNull
    public final CharSequence getEntryGroupId() {
        return this.f12996c;
    }

    @NotNull
    public String getType() {
        return this.f12994a;
    }

    public final boolean isDefaultIconPreferredAsSingleProvider() {
        return this.f12997d;
    }

    public /* synthetic */ e0(String str, u uVar, CharSequence charSequence, boolean z10, CharSequence charSequence2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, uVar, charSequence, z10, (i10 & 16) != 0 ? null : charSequence2);
    }
}
