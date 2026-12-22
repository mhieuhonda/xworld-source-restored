package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements y {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f4398c;

    public c1() {
        this(0, 0, null, 7, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c1) {
            c1 c1Var = (c1) obj;
            if (c1Var.f4396a == this.f4396a && c1Var.f4397b == this.f4397b && Intrinsics.areEqual(c1Var.f4398c, this.f4398c)) {
                return true;
            }
        }
        return false;
    }

    public final int getDelay() {
        return this.f4397b;
    }

    public final int getDurationMillis() {
        return this.f4396a;
    }

    @NotNull
    public final z getEasing() {
        return this.f4398c;
    }

    public int hashCode() {
        return (((this.f4396a * 31) + this.f4398c.hashCode()) * 31) + this.f4397b;
    }

    public c1(int i10, int i11, @NotNull z zVar) {
        this.f4396a = i10;
        this.f4397b = i11;
        this.f4398c = zVar;
    }

    @Override // androidx.compose.animation.core.y, androidx.compose.animation.core.c0, androidx.compose.animation.core.f
    @NotNull
    public <V extends n> v1 vectorize(@NotNull d1 d1Var) {
        return new v1(this.f4396a, this.f4397b, this.f4398c);
    }

    public /* synthetic */ c1(int i10, int i11, z zVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 300 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? b0.getFastOutSlowInEasing() : zVar);
    }
}
