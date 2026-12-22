package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v2 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextFieldColors f7743c;

    public /* synthetic */ v2(long j10, long j11, TextFieldColors textFieldColors, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, textFieldColors);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(v2.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.material3.SearchBarColors");
        v2 v2Var = (v2) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7741a, v2Var.f7741a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7742b, v2Var.f7742b) && Intrinsics.areEqual(this.f7743c, v2Var.f7743c);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1990getContainerColor0d7_KjU() {
        return this.f7741a;
    }

    /* JADX INFO: renamed from: getDividerColor-0d7_KjU, reason: not valid java name */
    public final long m1991getDividerColor0d7_KjU() {
        return this.f7742b;
    }

    @NotNull
    public final TextFieldColors getInputFieldColors() {
        return this.f7743c;
    }

    public int hashCode() {
        return (((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7741a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7742b)) * 31) + this.f7743c.hashCode();
    }

    public v2(long j10, long j11, TextFieldColors textFieldColors) {
        this.f7741a = j10;
        this.f7742b = j11;
        this.f7743c = textFieldColors;
    }
}
