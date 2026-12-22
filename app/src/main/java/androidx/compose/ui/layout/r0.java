package androidx.compose.ui.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.m f9410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f9411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9412c;

    public r0(@NotNull androidx.compose.ui.m mVar, @NotNull s sVar, Object obj) {
        this.f9410a = mVar;
        this.f9411b = sVar;
        this.f9412c = obj;
    }

    @NotNull
    public final s getCoordinates() {
        return this.f9411b;
    }

    public final Object getExtra() {
        return this.f9412c;
    }

    @NotNull
    public final androidx.compose.ui.m getModifier() {
        return this.f9410a;
    }

    @NotNull
    public String toString() {
        return "ModifierInfo(" + this.f9410a + ", " + this.f9411b + ", " + this.f9412c + ')';
    }

    public /* synthetic */ r0(androidx.compose.ui.m mVar, s sVar, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, sVar, (i10 & 4) != 0 ? null : obj);
    }
}
