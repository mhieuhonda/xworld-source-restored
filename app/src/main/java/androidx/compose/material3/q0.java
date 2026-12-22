package androidx.compose.material3;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f7657d = new LinkedHashMap();

    public q0(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.f7654a = str;
        this.f7655b = str2;
        this.f7656c = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.areEqual(this.f7654a, q0Var.f7654a) && Intrinsics.areEqual(this.f7655b, q0Var.f7655b) && Intrinsics.areEqual(this.f7656c, q0Var.f7656c);
    }

    @Override // androidx.compose.material3.p0
    public String formatDate(Long l10, @NotNull Locale locale, boolean z10) {
        if (l10 == null) {
            return null;
        }
        return a0.formatWithSkeleton(l10.longValue(), z10 ? this.f7656c : this.f7655b, locale, this.f7657d);
    }

    @Override // androidx.compose.material3.p0
    public String formatMonthYear(Long l10, @NotNull Locale locale) {
        if (l10 == null) {
            return null;
        }
        return a0.formatWithSkeleton(l10.longValue(), this.f7654a, locale, this.f7657d);
    }

    @NotNull
    public final String getSelectedDateDescriptionSkeleton() {
        return this.f7656c;
    }

    @NotNull
    public final String getSelectedDateSkeleton() {
        return this.f7655b;
    }

    @NotNull
    public final String getYearSelectionSkeleton() {
        return this.f7654a;
    }

    public int hashCode() {
        return (((this.f7654a.hashCode() * 31) + this.f7655b.hashCode()) * 31) + this.f7656c.hashCode();
    }
}
