package androidx.compose.ui.window;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecureFlagPolicy f10853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10855e;

    public b() {
        this(false, false, null, false, false, 31, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10851a == bVar.f10851a && this.f10852b == bVar.f10852b && this.f10853c == bVar.f10853c && this.f10854d == bVar.f10854d && this.f10855e == bVar.f10855e;
    }

    public final boolean getDecorFitsSystemWindows() {
        return this.f10855e;
    }

    public final boolean getDismissOnBackPress() {
        return this.f10851a;
    }

    public final boolean getDismissOnClickOutside() {
        return this.f10852b;
    }

    @NotNull
    public final SecureFlagPolicy getSecurePolicy() {
        return this.f10853c;
    }

    public final boolean getUsePlatformDefaultWidth() {
        return this.f10854d;
    }

    public int hashCode() {
        return (((((((androidx.compose.animation.f.a(this.f10851a) * 31) + androidx.compose.animation.f.a(this.f10852b)) * 31) + this.f10853c.hashCode()) * 31) + androidx.compose.animation.f.a(this.f10854d)) * 31) + androidx.compose.animation.f.a(this.f10855e);
    }

    public b(boolean z10, boolean z11, @NotNull SecureFlagPolicy secureFlagPolicy, boolean z12, boolean z13) {
        this.f10851a = z10;
        this.f10852b = z11;
        this.f10853c = secureFlagPolicy;
        this.f10854d = z12;
        this.f10855e = z13;
    }

    public /* synthetic */ b(boolean z10, boolean z11, SecureFlagPolicy secureFlagPolicy, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? SecureFlagPolicy.Inherit : secureFlagPolicy, (i10 & 8) != 0 ? true : z12, (i10 & 16) != 0 ? true : z13);
    }

    public /* synthetic */ b(boolean z10, boolean z11, SecureFlagPolicy secureFlagPolicy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? SecureFlagPolicy.Inherit : secureFlagPolicy);
    }

    public b(boolean z10, boolean z11, @NotNull SecureFlagPolicy secureFlagPolicy) {
        this(z10, z11, secureFlagPolicy, true, true);
    }
}
